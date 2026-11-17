package com.reactnativecommunity.webview;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.os.SystemClock;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.dialog.AlertFragment;
import com.facebook.react.uimanager.UIManagerHelper;
import com.reactnativecommunity.webview.d;
import com.reactnativecommunity.webview.m;
import java.util.concurrent.atomic.AtomicReference;
import p4.C1806a;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g extends WebViewClient {

    /* renamed from: d, reason: collision with root package name */
    private static String f14264d = "RNCWebViewClient";

    /* renamed from: a, reason: collision with root package name */
    protected boolean f14265a = false;

    /* renamed from: b, reason: collision with root package name */
    protected d.C0223d f14266b = null;

    /* renamed from: c, reason: collision with root package name */
    protected a f14267c = null;

    protected WritableMap a(WebView webView, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", p.a(webView));
        writableMapCreateMap.putString("url", str);
        writableMapCreateMap.putBoolean("loading", (this.f14265a || webView.getProgress() == 100) ? false : true);
        writableMapCreateMap.putString(AlertFragment.ARG_TITLE, webView.getTitle());
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        return writableMapCreateMap;
    }

    protected void b(WebView webView, String str) {
        int iA = p.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new p4.e(iA, a(webView, str)));
    }

    public void c(WebView webView, int i6, String str, String str2) {
        WritableMap writableMapA = a(webView, str2);
        writableMapA.putDouble("code", i6);
        writableMapA.putString("description", str);
        int iA = p.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new C1806a(iA, writableMapA));
    }

    public void d(a aVar) {
        this.f14267c = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z6) {
        super.doUpdateVisitedHistory(webView, str, z6);
        ((d) webView).g(webView, new p4.g(p.a(webView), a(webView, str)));
    }

    public void e(d.C0223d c0223d) {
        this.f14266b = c0223d;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (CookieManager.getInstance().getCookie(str) != null) {
            CookieManager.getInstance().flush();
        }
        if (this.f14265a) {
            return;
        }
        ((d) webView).a();
        b(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        this.f14265a = false;
        ((d) webView).b();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i6, String str, String str2) {
        super.onReceivedError(webView, i6, str, str2);
        this.f14265a = true;
        b(webView, str2);
        WritableMap writableMapA = a(webView, str2);
        writableMapA.putDouble("code", i6);
        writableMapA.putString("description", str);
        int iA = p.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new p4.d(iA, writableMapA));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        a aVar = this.f14267c;
        if (aVar != null) {
            httpAuthHandler.proceed(aVar.f14210a, aVar.f14211b);
        } else {
            super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        if (webResourceRequest.isForMainFrame()) {
            WritableMap writableMapA = a(webView, webResourceRequest.getUrl().toString());
            writableMapA.putInt("statusCode", webResourceResponse.getStatusCode());
            writableMapA.putString("description", webResourceResponse.getReasonPhrase());
            int iA = p.a(webView);
            UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new p4.c(iA, writableMapA));
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String url = webView.getUrl();
        String url2 = sslError.getUrl();
        sslErrorHandler.cancel();
        int primaryError = sslError.getPrimaryError();
        String str = "SSL error: " + (primaryError != 0 ? primaryError != 1 ? primaryError != 2 ? primaryError != 3 ? primaryError != 4 ? primaryError != 5 ? "Unknown SSL Error" : "A generic error occurred" : "The date of the certificate is invalid" : "The certificate authority is not trusted" : "Hostname mismatch" : "The certificate has expired" : "The certificate is not yet valid");
        if (url.equalsIgnoreCase(url2)) {
            onReceivedError(webView, primaryError, str, url2);
            return;
        }
        Log.w(f14264d, "Resource blocked from loading due to SSL error. Blocked URL: " + url2);
        c(webView, primaryError, str, url2);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        super.onRenderProcessGone(webView, renderProcessGoneDetail);
        if (renderProcessGoneDetail.didCrash()) {
            Log.e(f14264d, "The WebView rendering process crashed.");
        } else {
            Log.w(f14264d, "The WebView rendering process was killed by the system.");
        }
        if (webView == null) {
            return true;
        }
        WritableMap writableMapA = a(webView, webView.getUrl());
        writableMapA.putBoolean("didCrash", renderProcessGoneDetail.didCrash());
        int iA = p.a(webView);
        UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new p4.j(iA, writableMapA));
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        d dVar = (d) webView;
        if (dVar.getReactApplicationContext().getJavaScriptContextHolder().get() == 0 || dVar.f14241u == null) {
            AbstractC1855a.I(f14264d, "Couldn't use blocking synchronous call for onShouldStartLoadWithRequest due to debugging or missing Catalyst instance, falling back to old event-and-load.");
            this.f14266b.b(true);
            int iA = p.a(webView);
            UIManagerHelper.getEventDispatcherForReactTag((ReactContext) webView.getContext(), iA).dispatchEvent(new p4.k(iA, a(webView, str)));
            return true;
        }
        r.c cVarB = m.f14302s.b();
        Double d6 = (Double) cVarB.f17077a;
        double dDoubleValue = d6.doubleValue();
        AtomicReference atomicReference = (AtomicReference) cVarB.f17078b;
        WritableMap writableMapA = a(webView, str);
        writableMapA.putDouble("lockIdentifier", dDoubleValue);
        dVar.f(writableMapA);
        try {
            synchronized (atomicReference) {
                try {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    while (atomicReference.get() == m.d.a.UNDECIDED) {
                        if (SystemClock.elapsedRealtime() - jElapsedRealtime > 250) {
                            AbstractC1855a.I(f14264d, "Did not receive response to shouldOverrideUrlLoading in time, defaulting to allow loading.");
                            m.f14302s.c(d6);
                            return false;
                        }
                        atomicReference.wait(250L);
                    }
                    boolean z6 = atomicReference.get() == m.d.a.SHOULD_OVERRIDE;
                    m.f14302s.c(d6);
                    return z6;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (InterruptedException e6) {
            AbstractC1855a.n(f14264d, "shouldOverrideUrlLoading was interrupted while waiting for result.", e6);
            m.f14302s.c(d6);
            return false;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }
}
