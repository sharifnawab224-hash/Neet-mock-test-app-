package com.careervill.neetmock;
import android.app.Activity;import android.os.Bundle;import android.webkit.WebView;import android.webkit.WebSettings;import android.webkit.WebChromeClient;
public class MainActivity extends Activity{
@Override public void onCreate(Bundle b){super.onCreate(b);WebView w=new WebView(this);setContentView(w);WebSettings s=w.getSettings();s.setJavaScriptEnabled(true);s.setDomStorageEnabled(true);s.setAllowFileAccess(true);w.setWebChromeClient(new WebChromeClient());w.loadUrl("file:///android_asset/index.html");}
@Override public void onBackPressed(){setContentView(getWindow().getDecorView());super.onBackPressed();}
}
