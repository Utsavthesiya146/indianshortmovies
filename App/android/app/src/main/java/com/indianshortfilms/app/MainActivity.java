package com.indianshortfilms.app;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.getcapacitor.BridgeActivity;
import com.getcapacitor.BridgeWebViewClient;
import com.getcapacitor.WebViewListener;

public class MainActivity extends BridgeActivity {

    private static final String APP_ENHANCE_JS =
        "(function(){" +
        "try{" +
        "document.documentElement.classList.add('is-native-app');" +
        "var cssId='ism-native-app-style';" +
        "if(!document.getElementById(cssId)){" +
        "var st=document.createElement('style');" +
        "st.id=cssId;" +
        "st.textContent=" +
        "'html,body{width:100%!important;max-width:100%!important;overflow-x:clip!important;}'+" +
        "'main,header,footer,section,.nf-rows-container,.nf-row,.nf-track-wrap{max-width:100%!important;min-width:0!important;}'+" +
        "'main{overflow-x:hidden!important;}'+" +
        "'header#siteHeader>div{padding-left:10px!important;padding-right:10px!important;}'+" +
        "'header#siteHeader>div>div{flex-wrap:nowrap!important;height:56px!important;min-height:56px!important;gap:6px!important;}'+" +
        "'header#siteHeader a.group{flex-shrink:1!important;min-width:0!important;}'+" +
        "'header#siteHeader a.group>div:first-child{white-space:nowrap!important;flex-wrap:nowrap!important;display:flex!important;align-items:center!important;}'+" +
        "'header#siteHeader a.group span.font-display{font-size:15.5px!important;line-height:1!important;}'+" +
        "'header#siteHeader a.group span.relative>span{width:5.5px!important;height:5.5px!important;top:3px!important;}'+" +
        "'header#siteHeader a.group>div:first-child>div{padding:2px 6px!important;margin:0 3px!important;border-radius:6px!important;}'+" +
        "'header#siteHeader a.group>div:first-child>div span{font-size:10.5px!important;}'+" +
        "'header#siteHeader a.group>div:first-child>div>div{width:11px!important;height:11px!important;}'+" +
        "'header#siteHeader>div>div>div:last-child{flex-wrap:nowrap!important;flex-shrink:0!important;gap:4px!important;}'+" +
        "'header#siteHeader>div>div>div:last-child a{padding:5px 8px!important;font-size:11px!important;white-space:nowrap!important;}'+" +
        "'header#siteHeader>div>div>div:last-child button{padding:5px!important;}'+" +
        "'.site-header-spacer{height:56px!important;}'+" +
        "'.nf-card-sub{white-space:nowrap!important;overflow:hidden!important;gap:4px!important;}'+" +
        "'.nf-card-sub>span:not(:last-child){flex-shrink:0!important;}'+" +
        "'#language-filter-chips,#genre-filter-chips{flex-wrap:nowrap!important;overflow-x:auto!important;max-width:100%!important;min-width:0!important;}'+" +
        "'@media (max-width:640px){.nf-hero{min-height:380px!important;padding:2.75rem 0 2.5rem!important;}}'+" +
        "'footer:not(#ism-app-footer),#web-full-footer{display:none!important;}'+" +
        "'#ism-bottom-nav{position:fixed;bottom:0;left:0;right:0;z-index:9990;background:rgba(12,14,22,0.97);backdrop-filter:blur(16px);-webkit-backdrop-filter:blur(16px);border-top:1px solid rgba(255,255,255,0.1);padding:6px 6px calc(6px + env(safe-area-inset-bottom,0px));display:grid;grid-template-columns:repeat(5,1fr);align-items:end;box-shadow:0 -10px 30px rgba(0,0,0,0.65);}'+" +
        "'#ism-bottom-nav .bn-item{display:flex;flex-direction:column;align-items:center;justify-content:center;gap:3px;padding:5px 2px;border-radius:10px;color:#8e95a5;text-decoration:none;font-size:10px;font-weight:600;background:transparent;border:none;cursor:pointer;line-height:1.1;-webkit-tap-highlight-color:transparent;}'+" +
        "'#ism-bottom-nav .bn-item.active{color:#ffffff;background:rgba(229,9,20,0.14);}'+" +
        "'#ism-bottom-nav .bn-item.active svg{color:#e50914;stroke:#e50914;}'+" +
        "'#ism-bottom-nav .bn-center-wrap{display:flex;flex-direction:column;align-items:center;justify-content:flex-end;gap:3px;text-decoration:none;background:transparent;border:none;cursor:pointer;padding:0 2px 3px;-webkit-tap-highlight-color:transparent;}'+" +
        "'#ism-bottom-nav .bn-fab{width:48px;height:48px;border-radius:50%;margin-top:-24px;background:linear-gradient(135deg,#e50914,#dc2626,#9333ea);border:3.5px solid #08090c;display:flex;align-items:center;justify-content:center;color:#ffffff;box-shadow:0 6px 18px rgba(229,9,20,0.55);}'+" +
        "'#ism-bottom-nav .bn-center-label{font-size:10px;font-weight:700;color:#e5e7eb;line-height:1.1;}';" +
        "(document.head||document.documentElement).appendChild(st);" +
        "}" +
        "var oldFooters=document.querySelectorAll('footer:not(#ism-app-footer)');" +
        "for(var i=0;i<oldFooters.length;i++){oldFooters[i].style.display='none';}" +
        "if(!document.getElementById('ism-app-footer')&&document.body){" +
        "var f=document.createElement('footer');" +
        "f.id='ism-app-footer';" +
        "f.style.cssText='margin-top:20px;border-top:1px solid rgba(255,255,255,0.1);background:#06070a;padding:18px 14px calc(86px + env(safe-area-inset-bottom,0px));text-align:center;';" +
        "f.innerHTML='<p style=\"color:#9ca3af;font-size:12px;line-height:1.6;margin:0;\">© 2026 Indian Short Films. All rights reserved. With love ❤️ <a href=\"https://webhostingbaba.com/\" target=\"_blank\" rel=\"noopener\" style=\"color:#e50914;font-weight:700;text-decoration:none;margin-left:3px;\">HOSTING BABA</a></p>';" +
        "var m=document.querySelector('main');" +
        "if(m&&m.parentNode){m.parentNode.insertBefore(f,m.nextSibling);}else{document.body.appendChild(f);}" +
        "}" +
        "if(!document.getElementById('ism-bottom-nav')&&document.body){" +
        "var p=(location.pathname||'').toLowerCase();" +
        "var isHome=(p==='/'||p.endsWith('/index.php')||p==='');" +
        "var isDiscover=(p.indexOf('discover.php')!==-1);" +
        "var isList=(p.indexOf('watchlist.php')!==-1);" +
        "var isProfile=(p.indexOf('profile.php')!==-1);" +
        "var isLoggedIn=!!(localStorage.getItem('user_email')||document.querySelector('#nav-auth-container a[href*=\"profile.php\"]'));" +
        "var nav=document.createElement('nav');" +
        "nav.id='ism-bottom-nav';" +
        "nav.innerHTML=" +
        "'<a href=\"./index.php\" class=\"bn-item'+(isHome?' active':'')+'\"><svg width=\"20\" height=\"20\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><path d=\"m3 9 9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z\"/><polyline points=\"9 22 9 12 15 12 15 22\"/></svg><span>Home</span></a>'+" +
        "'<a href=\"./discover.php\" class=\"bn-item'+(isDiscover?' active':'')+'\"><svg width=\"20\" height=\"20\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><circle cx=\"12\" cy=\"12\" r=\"10\"/><polygon points=\"16.24 7.76 14.12 14.12 7.76 16.24 9.88 9.88 16.24 7.76\"/></svg><span>Browse</span></a>'+" +
        "'<button type=\"button\" id=\"ism-bn-submit\" class=\"bn-center-wrap\"><span class=\"bn-fab\"><svg width=\"22\" height=\"22\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2.6\" stroke-linecap=\"round\"><line x1=\"12\" y1=\"5\" x2=\"12\" y2=\"19\"/><line x1=\"5\" y1=\"12\" x2=\"19\" y2=\"12\"/></svg></span><span class=\"bn-center-label\">Submit</span></button>'+" +
        "'<a href=\"./watchlist.php\" class=\"bn-item'+(isList?' active':'')+'\"><svg width=\"20\" height=\"20\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><path d=\"M19 21l-7-5-7 5V5a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2z\"/></svg><span>My List</span></a>'+" +
        "'<button type=\"button\" id=\"ism-bn-profile\" class=\"bn-item'+(isProfile?' active':'')+'\"><svg width=\"20\" height=\"20\" viewBox=\"0 0 24 24\" fill=\"none\" stroke=\"currentColor\" stroke-width=\"2\" stroke-linecap=\"round\" stroke-linejoin=\"round\"><path d=\"M19 21v-2a4 4 0 0 0-4-4H9a4 4 0 0 0-4 4v2\"/><circle cx=\"12\" cy=\"7\" r=\"4\"/></svg><span>'+(isLoggedIn?'Profile':'Login')+'</span></button>';" +
        "document.body.appendChild(nav);" +
        "var subBtn=document.getElementById('ism-bn-submit');" +
        "if(subBtn){subBtn.addEventListener('click',function(){if(typeof openSubmitFilmModal==='function'){openSubmitFilmModal();}});}" +
        "var profBtn=document.getElementById('ism-bn-profile');" +
        "if(profBtn){profBtn.addEventListener('click',function(){if(localStorage.getItem('user_email')||document.querySelector('#nav-auth-container a[href*=\"profile.php\"]')){location.href='./profile.php';}else if(typeof openLoginModal==='function'){openLoginModal();}});}" +
        "}" +
        "}catch(e){}" +
        "})();";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Window window = getWindow();
        WindowCompat.setDecorFitsSystemWindows(window, true);

        int cinemaDark = Color.parseColor("#08090C");
        window.setStatusBarColor(cinemaDark);
        window.setNavigationBarColor(cinemaDark);

        View decorView = window.getDecorView();
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, decorView);
        if (controller != null) {
            controller.setAppearanceLightStatusBars(false);
            controller.setAppearanceLightNavigationBars(false);
        }

        if (this.bridge != null && this.bridge.getWebView() != null) {
            WebView webView = this.bridge.getWebView();
            webView.setBackgroundColor(cinemaDark);

            this.bridge.addWebViewListener(new WebViewListener() {
                @Override
                public void onPageLoaded(WebView view) {
                    view.evaluateJavascript(APP_ENHANCE_JS, null);
                }
            });

            this.bridge.setWebViewClient(new BridgeWebViewClient(this.bridge) {
                @Override
                public void onPageStarted(WebView view, String url, Bitmap favicon) {
                    super.onPageStarted(view, url, favicon);
                }

                @Override
                public void onPageCommitVisible(WebView view, String url) {
                    super.onPageCommitVisible(view, url);
                    view.evaluateJavascript(APP_ENHANCE_JS, null);
                }

                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    view.evaluateJavascript(APP_ENHANCE_JS, null);
                }
            });
        }
    }
}
