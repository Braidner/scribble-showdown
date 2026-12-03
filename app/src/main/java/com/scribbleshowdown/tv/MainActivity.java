package com.scribbleshowdown.tv;

import android.app.Activity;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.io.IOException;
import java.io.InputStream;

/** Full-screen projector view. Also starts the local server the iPad connects to. */
public class MainActivity extends Activity {

    private static final String TAG = "ScribbleShowdown";
    private static final int PORT = 8080;
    private static GameServer server;

    private WebView web;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        web = new WebView(this);
        web.setBackgroundColor(Color.rgb(0x14, 0x16, 0x1f));
        WebSettings ws = web.getSettings();
        ws.setJavaScriptEnabled(true);
        ws.setDomStorageEnabled(true);
        ws.setMediaPlaybackRequiresUserGesture(false);
        web.setWebViewClient(new WebViewClient());
        setContentView(web);
        hideSystemBars();

        final AssetManager assets = getAssets();
        new Thread(new Runnable() {
            @Override public void run() {
                final int port = ensureServer(assets);
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        if (web == null) return;
                        if (port > 0) {
                            web.loadUrl("http://127.0.0.1:" + port + "/?tv=1#screen");
                        } else {
                            web.loadData("<body style='background:#14161f;color:#eef0f8;font:28px sans-serif;padding:48px'>"
                                    + "Scribble Showdown could not start its local server. Restart the app.</body>",
                                    "text/html", "utf-8");
                        }
                    }
                });
            }
        }, "server-start").start();
    }

    private static synchronized int ensureServer(final AssetManager assets) {
        if (server != null && server.isRunning()) return server.getPort();
        server = new GameServer(new GameServer.AssetSource() {
            @Override public InputStream open(String path) throws IOException { return assets.open(path); }
        });
        try {
            return server.start(PORT);
        } catch (IOException e) {
            Log.e(TAG, "Server failed to start", e);
            server = null;
            return -1;
        }
    }

    @SuppressWarnings("deprecation")
    private void hideSystemBars() {
        View decor = getWindow().getDecorView();
        int flags = View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION;
        if (Build.VERSION.SDK_INT >= 19) flags |= View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY;
        decor.setSystemUiVisibility(flags);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) hideSystemBars();
    }

    @Override
    protected void onDestroy() {
        if (web != null) {
            web.destroy();
            web = null;
        }
        if (isFinishing() && !isChangingConfigurations()) {
            synchronized (MainActivity.class) {
                if (server != null) { server.stop(); server = null; }
            }
        }
        super.onDestroy();
    }
}
