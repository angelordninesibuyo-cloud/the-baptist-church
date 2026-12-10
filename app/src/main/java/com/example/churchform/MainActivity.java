package com.example.churchform;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private static final String FORM_URL =
            "https://script.google.com/macros/s/AKfycbxTfB-V0qog5MdOiuoZY-x9FT1gd9uw5XlQurQ_gAldlChYgA-DLRcJwL7WxEMwGCfqVg/exec";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webView);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                hideAppsScriptBanner(view);
            }
        });

        webView.loadUrl(FORM_URL);

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack();
                } else {
                    finish();
                }
            }
        });
    }

    private void hideAppsScriptBanner(WebView view) {
        String js = "(function() {" +
                "  const style = document.createElement('style');" +
                "  style.innerHTML = `" +
                "    [role='banner']," +
                "    div[aria-label*='Google Apps Script']," +
                "    div[data-banner]" +
                "    { display: none !important; visibility: hidden !important; height: 0 !important; }" +
                "  `;" +
                "  (document.head || document.documentElement).appendChild(style);" +
                "  const phrases = ['This application was created by a Google Apps Script user', 'Report abuse'];" +
                "  document.querySelectorAll('div, header, section').forEach(el => {" +
                "    const txt = (el.innerText || '').trim();" +
                "    if (txt.length > 0 && txt.length < 220 && phrases.some(p => txt.includes(p))) {" +
                "      el.style.setProperty('display', 'none', 'important');" +
                "      el.style.setProperty('visibility', 'hidden', 'important');" +
                "      el.style.setProperty('height', '0', 'important');" +
                "    }" +
                "  });" +
                "})();";

        view.evaluateJavascript(js, null);
    }
}
