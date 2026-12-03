package com.scribbleshowdown.tv;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A tiny web server for the local network.
 *
 * GET /       the game page (from the app's assets)
 * GET /info   {"ip":"192.168.1.23","port":8080} so the screen can show the address
 * GET /ws     a WebSocket relay: every connected page is a peer.
 *
 * Relay protocol (text frames, client to server):
 *   "P{...}"  this peer's whole presence object
 *   "M{...}"  a message, forwarded to every other peer
 *   "K"       keepalive, ignored
 * Server to client: {"k":"hello","id":..}, {"k":"peers","list":[{"peer":..,"p":{..}}]},
 * {"k":"msg","from":..,"m":{..}}.
 *
 * Plain Java with no Android imports, so it also runs on a desktop JVM for testing.
 */
public final class GameServer {

    public interface AssetSource {
        InputStream open(String path) throws IOException;
    }

    private static final Charset UTF8 = Charset.forName("UTF-8");
    private static final String WS_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11";
    private static final int MAX_FRAME = 1 << 20;

    private final AssetSource assets;
    private final ExecutorService pool = Executors.newCachedThreadPool();
    private final List<Client> clients = new CopyOnWriteArrayList<Client>();
    private final AtomicInteger ids = new AtomicInteger();
    private volatile boolean running;
    private ServerSocket server;
    private int port;

    public GameServer(AssetSource assets) {
        this.assets = assets;
    }

    /** Binds the first free port from {@code preferred} upward and returns it. */
    public synchronized int start(int preferred) throws IOException {
        if (running) return port;
        IOException last = null;
        for (int p = preferred; p < preferred + 20; p++) {
            try {
                ServerSocket s = new ServerSocket();
                s.setReuseAddress(true);
                s.bind(new InetSocketAddress(p));
                server = s;
                port = p;
                break;
            } catch (IOException e) {
                last = e;
            }
        }
        if (server == null) throw last != null ? last : new IOException("No free port");
        running = true;
        pool.execute(new Runnable() {
            @Override public void run() { acceptLoop(); }
        });
        return port;
    }

    public int getPort() { return port; }

    public boolean isRunning() { return running; }

    public synchronized void stop() {
        running = false;
        try { if (server != null) server.close(); } catch (IOException ignored) { }
        for (Client c : clients) c.close();
        clients.clear();
        pool.shutdownNow();
    }

    private void acceptLoop() {
        while (running) {
            try {
                final Socket s = server.accept();
                s.setTcpNoDelay(true);
                pool.execute(new Runnable() {
                    @Override public void run() { handle(s); }
                });
            } catch (IOException e) {
                if (!running) return;
            }
        }
    }

    private void handle(Socket s) {
        try {
            InputStream in = new BufferedInputStream(s.getInputStream());
            OutputStream out = new BufferedOutputStream(s.getOutputStream());
            String line = readLine(in);
            if (line == null) { s.close(); return; }
            String[] parts = line.split(" ");
            if (parts.length < 2) { s.close(); return; }
            Map<String, String> headers = new HashMap<String, String>();
            String h;
            while ((h = readLine(in)) != null && h.length() > 0) {
                int i = h.indexOf(':');
                if (i > 0) headers.put(h.substring(0, i).trim().toLowerCase(Locale.ROOT), h.substring(i + 1).trim());
            }
            String path = parts[1];
            int q = path.indexOf('?');
            if (q >= 0) path = path.substring(0, q);
            String upgrade = headers.get("upgrade");
            if (upgrade != null && upgrade.equalsIgnoreCase("websocket") && path.equals("/ws")) {
                websocket(s, in, out, headers.get("sec-websocket-key"));
            } else {
                serve(s, out, parts[0], path);
            }
        } catch (Exception e) {
            try { s.close(); } catch (IOException ignored) { }
        }
    }

    // ---------------------------------------------------------------- HTTP

    private void serve(Socket s, OutputStream out, String method, String path) throws IOException {
        try {
            if (!method.equals("GET") && !method.equals("HEAD")) {
                respond(out, 405, "text/plain", "Method not allowed".getBytes(UTF8));
            } else if (path.equals("/") || path.equals("/index.html")) {
                respond(out, 200, "text/html; charset=utf-8", readAll(assets.open("web/index.html")));
            } else if (path.equals("/info")) {
                String ip = lanAddress();
                String json = "{\"ip\":" + (ip == null ? "null" : "\"" + ip + "\"") + ",\"port\":" + port + "}";
                respond(out, 200, "application/json", json.getBytes(UTF8));
            } else {
                respond(out, 404, "text/plain", "Not found".getBytes(UTF8));
            }
        } finally {
            s.close();
        }
    }

    private static void respond(OutputStream out, int code, String type, byte[] body) throws IOException {
        String status = code == 200 ? "OK" : code == 404 ? "Not Found" : "Error";
        String head = "HTTP/1.1 " + code + " " + status + "\r\n"
                + "Content-Type: " + type + "\r\n"
                + "Content-Length: " + body.length + "\r\n"
                + "Cache-Control: no-store\r\n"
                + "Connection: close\r\n\r\n";
        out.write(head.getBytes(UTF8));
        out.write(body);
        out.flush();
    }

    // ----------------------------------------------------------- WebSocket

    private void websocket(Socket s, InputStream in, OutputStream out, String key) throws Exception {
        if (key == null) { s.close(); return; }
        MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
        String accept = base64(sha1.digest((key + WS_GUID).getBytes(UTF8)));
        out.write(("HTTP/1.1 101 Switching Protocols\r\n"
                + "Upgrade: websocket\r\n"
                + "Connection: Upgrade\r\n"
                + "Sec-WebSocket-Accept: " + accept + "\r\n\r\n").getBytes(UTF8));
        out.flush();

        Client c = new Client(s, out, "c" + ids.incrementAndGet());
        clients.add(c);
        c.sendText("{\"k\":\"hello\",\"id\":\"" + c.id + "\"}");
        broadcastPeers();
        try {
            String msg;
            while ((msg = readMessage(in, c)) != null) {
                if (msg.length() < 2) continue;
                char kind = msg.charAt(0);
                String body = msg.substring(1);
                if (!body.startsWith("{") || !body.endsWith("}")) continue;
                if (kind == 'P') {
                    if (body.length() <= 8192) { c.presence = body; broadcastPeers(); }
                } else if (kind == 'M') {
                    String wrapped = "{\"k\":\"msg\",\"from\":\"" + c.id + "\",\"m\":" + body + "}";
                    for (Client o : clients) if (o != c) o.sendText(wrapped);
                }
            }
        } catch (IOException ignored) {
            // connection dropped
        } finally {
            clients.remove(c);
            c.close();
            broadcastPeers();
        }
    }

    private void broadcastPeers() {
        StringBuilder sb = new StringBuilder("{\"k\":\"peers\",\"list\":[");
        boolean first = true;
        for (Client c : clients) {
            if (!first) sb.append(',');
            first = false;
            sb.append("{\"peer\":\"").append(c.id).append("\",\"p\":").append(c.presence).append('}');
        }
        sb.append("]}");
        String s = sb.toString();
        for (Client c : clients) c.sendText(s);
    }

    /** Reads one complete text message; answers pings; returns null on close. */
    private static String readMessage(InputStream in, Client c) throws IOException {
        ByteArrayOutputStream msg = new ByteArrayOutputStream();
        while (true) {
            int b0 = in.read();
            int b1 = in.read();
            if (b0 < 0 || b1 < 0) return null;
            boolean fin = (b0 & 0x80) != 0;
            int op = b0 & 0x0F;
            boolean masked = (b1 & 0x80) != 0;
            long len = b1 & 0x7F;
            if (len == 126) {
                len = (readByte(in) << 8) | readByte(in);
            } else if (len == 127) {
                len = 0;
                for (int i = 0; i < 8; i++) len = (len << 8) | readByte(in);
            }
            if (len < 0 || len > MAX_FRAME) throw new IOException("Frame too large");
            byte[] mask = new byte[4];
            if (masked) readFully(in, mask);
            byte[] data = new byte[(int) len];
            readFully(in, data);
            if (masked) for (int i = 0; i < data.length; i++) data[i] ^= mask[i & 3];
            if (op == 0x8) return null;
            if (op == 0x9) { c.send(0xA, data); continue; }
            if (op == 0xA) continue;
            if (op == 0x1 || op == 0x2) msg.reset();
            msg.write(data);
            if (msg.size() > MAX_FRAME) throw new IOException("Message too large");
            if (fin) return new String(msg.toByteArray(), UTF8);
        }
    }

    private static final class Client {
        final Socket socket;
        final OutputStream out;
        final String id;
        volatile String presence = "{}";
        private volatile boolean closed;

        Client(Socket socket, OutputStream out, String id) {
            this.socket = socket;
            this.out = out;
            this.id = id;
        }

        void sendText(String s) { send(0x1, s.getBytes(UTF8)); }

        synchronized void send(int op, byte[] payload) {
            if (closed) return;
            try {
                out.write(0x80 | op);
                int n = payload.length;
                if (n < 126) {
                    out.write(n);
                } else if (n < 65536) {
                    out.write(126);
                    out.write((n >>> 8) & 0xFF);
                    out.write(n & 0xFF);
                } else {
                    out.write(127);
                    for (int i = 7; i >= 0; i--) out.write(i >= 4 ? 0 : (n >>> (8 * i)) & 0xFF);
                }
                out.write(payload);
                out.flush();
            } catch (IOException e) {
                close();
            }
        }

        void close() {
            if (closed) return;
            closed = true;
            try { socket.close(); } catch (IOException ignored) { }
        }
    }

    // ------------------------------------------------------------- helpers

    private static int readByte(InputStream in) throws IOException {
        int b = in.read();
        if (b < 0) throw new EOFException();
        return b;
    }

    private static void readFully(InputStream in, byte[] buf) throws IOException {
        int off = 0;
        while (off < buf.length) {
            int r = in.read(buf, off, buf.length - off);
            if (r < 0) throw new EOFException();
            off += r;
        }
    }

    private static String readLine(InputStream in) throws IOException {
        StringBuilder sb = new StringBuilder();
        int b;
        while ((b = in.read()) >= 0) {
            if (b == '\n') break;
            if (b != '\r') sb.append((char) b);
            if (sb.length() > 8192) throw new IOException("Header too long");
        }
        if (b < 0 && sb.length() == 0) return null;
        return sb.toString();
    }

    private static byte[] readAll(InputStream in) throws IOException {
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[16384];
            int r;
            while ((r = in.read(buf)) >= 0) out.write(buf, 0, r);
            return out.toByteArray();
        } finally {
            in.close();
        }
    }

    private static final char[] B64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();

    static String base64(byte[] d) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < d.length; i += 3) {
            int b = (d[i] & 0xFF) << 16;
            if (i + 1 < d.length) b |= (d[i + 1] & 0xFF) << 8;
            if (i + 2 < d.length) b |= d[i + 2] & 0xFF;
            sb.append(B64[(b >> 18) & 63]).append(B64[(b >> 12) & 63]);
            sb.append(i + 1 < d.length ? B64[(b >> 6) & 63] : '=');
            sb.append(i + 2 < d.length ? B64[b & 63] : '=');
        }
        return sb.toString();
    }

    /** The device's address on the local network, preferring Wi-Fi and Ethernet. */
    public static String lanAddress() {
        String fallback = null;
        try {
            for (NetworkInterface ni : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (!ni.isUp() || ni.isLoopback()) continue;
                String name = ni.getName() == null ? "" : ni.getName();
                for (InetAddress a : Collections.list(ni.getInetAddresses())) {
                    if (!(a instanceof Inet4Address) || a.isLoopbackAddress()) continue;
                    String ip = a.getHostAddress();
                    if (name.startsWith("wlan") || name.startsWith("eth")) return ip;
                    if (fallback == null || a.isSiteLocalAddress()) fallback = ip;
                }
            }
        } catch (Exception ignored) { }
        return fallback;
    }
}
