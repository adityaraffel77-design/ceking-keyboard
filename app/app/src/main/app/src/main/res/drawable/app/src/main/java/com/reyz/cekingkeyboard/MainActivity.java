package com.reyz.cekingkeyboard;

import android.app.Activity;
import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.WebView;

public class MainActivity extends Activity {
  WebView w;
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
    w = new WebView(this);
    setContentView(w);
    w.getSettings().setJavaScriptEnabled(true);
    w.setFocusable(true);
    w.setFocusableInTouchMode(true);
    w.loadUrl("file:///android_asset/index.html");
    w.requestFocus();
  }
  @Override public void onWindowFocusChanged(boolean f) {
    super.onWindowFocusChanged(f);
    if (f && w != null) w.requestFocus();
  }
}
