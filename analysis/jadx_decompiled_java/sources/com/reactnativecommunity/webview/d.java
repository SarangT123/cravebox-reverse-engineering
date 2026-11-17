package com.reactnativecommunity.webview;

import V.e;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.ContentSizeChangeEvent;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.scroll.OnScrollDispatchHelper;
import com.facebook.react.views.scroll.ScrollEvent;
import com.facebook.react.views.scroll.ScrollEventType;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import r0.AbstractC1855a;
import u2.L;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d extends WebView implements LifecycleEventListener {

    /* renamed from: A, reason: collision with root package name */
    protected C0223d f14229A;

    /* renamed from: B, reason: collision with root package name */
    protected List f14230B;

    /* renamed from: C, reason: collision with root package name */
    WebChromeClient f14231C;

    /* renamed from: D, reason: collision with root package name */
    protected String f14232D;

    /* renamed from: m, reason: collision with root package name */
    protected String f14233m;

    /* renamed from: n, reason: collision with root package name */
    protected String f14234n;

    /* renamed from: o, reason: collision with root package name */
    protected e f14235o;

    /* renamed from: p, reason: collision with root package name */
    protected e.a f14236p;

    /* renamed from: q, reason: collision with root package name */
    protected boolean f14237q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f14238r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f14239s;

    /* renamed from: t, reason: collision with root package name */
    protected String f14240t;

    /* renamed from: u, reason: collision with root package name */
    protected RNCWebViewMessagingModule f14241u;

    /* renamed from: v, reason: collision with root package name */
    protected g f14242v;

    /* renamed from: w, reason: collision with root package name */
    protected boolean f14243w;

    /* renamed from: x, reason: collision with root package name */
    private OnScrollDispatchHelper f14244x;

    /* renamed from: y, reason: collision with root package name */
    protected boolean f14245y;

    /* renamed from: z, reason: collision with root package name */
    protected boolean f14246z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements e.a {
        b() {
        }

        @Override // V.e.a
        public void a(WebView webView, V.b bVar, Uri uri, boolean z6, V.a aVar) {
            d.this.j(bVar.b(), uri.toString());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ WebView f14254m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ String f14255n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ String f14256o;

        c(WebView webView, String str, String str2) {
            this.f14254m = webView;
            this.f14255n = str;
            this.f14256o = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            g gVar = d.this.f14242v;
            if (gVar == null) {
                return;
            }
            WritableMap writableMapA = gVar.a(this.f14254m, this.f14255n);
            writableMapA.putString("data", this.f14256o);
            d dVar = d.this;
            if (dVar.f14241u != null) {
                dVar.e(writableMapA);
            } else {
                dVar.g(this.f14254m, new p4.h(p.a(this.f14254m), writableMapA));
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.reactnativecommunity.webview.d$d, reason: collision with other inner class name */
    protected static class C0223d {

        /* renamed from: a, reason: collision with root package name */
        private boolean f14258a = false;

        protected C0223d() {
        }

        public boolean a() {
            return this.f14258a;
        }

        public void b(boolean z6) {
            this.f14258a = z6;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected class e {

        /* renamed from: a, reason: collision with root package name */
        private String f14259a = "RNCWebViewBridge";

        /* renamed from: b, reason: collision with root package name */
        d f14260b;

        e(d dVar) {
            this.f14260b = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str) {
            d dVar = this.f14260b;
            dVar.j(str, dVar.getUrl());
        }

        @JavascriptInterface
        public void postMessage(final String str) {
            if (this.f14260b.getMessagingEnabled()) {
                this.f14260b.post(new Runnable() { // from class: com.reactnativecommunity.webview.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f14262m.b(str);
                    }
                });
            } else {
                AbstractC1855a.I(this.f14259a, "ReactNativeWebView.postMessage method was called but messaging is disabled. Pass an onMessage handler to the WebView.");
            }
        }
    }

    public d(ThemedReactContext themedReactContext) {
        super(themedReactContext);
        this.f14236p = null;
        this.f14237q = true;
        this.f14238r = true;
        this.f14239s = false;
        this.f14243w = false;
        this.f14245y = false;
        this.f14246z = false;
        this.f14232D = null;
        this.f14241u = (RNCWebViewMessagingModule) ((ThemedReactContext) getContext()).getReactApplicationContext().getJSModule(RNCWebViewMessagingModule.class);
        this.f14229A = new C0223d();
    }

    private void i() {
        String str;
        if (getSettings().getJavaScriptEnabled()) {
            StringBuilder sb = new StringBuilder();
            sb.append("(function(){\n    window.ReactNativeWebView = window.ReactNativeWebView || {};\n    window.ReactNativeWebView.injectedObjectJson = function () { return ");
            if (this.f14232D == null) {
                str = null;
            } else {
                str = "`" + this.f14232D + "`";
            }
            sb.append(str);
            sb.append("; };\n})();");
            h(sb.toString());
        }
    }

    public void a() {
        String str;
        if (!getSettings().getJavaScriptEnabled() || (str = this.f14233m) == null || TextUtils.isEmpty(str)) {
            return;
        }
        h("(function() {\n" + this.f14233m + ";\n})();");
        i();
    }

    public void b() {
        String str;
        if (!getSettings().getJavaScriptEnabled() || (str = this.f14234n) == null || TextUtils.isEmpty(str)) {
            return;
        }
        h("(function() {\n" + this.f14234n + ";\n})();");
        i();
    }

    protected void c() {
        setWebViewClient(null);
        destroy();
    }

    protected void d(d dVar) {
        if (V.f.a("WEB_MESSAGE_LISTENER")) {
            if (this.f14236p == null) {
                this.f14236p = new b();
                V.e.a(dVar, "ReactNativeWebView", L.a(new Object[]{"*"}), this.f14236p);
            }
        } else if (this.f14235o == null) {
            e eVar = new e(dVar);
            this.f14235o = eVar;
            addJavascriptInterface(eVar, "ReactNativeWebView");
        }
        i();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        WebChromeClient webChromeClient = this.f14231C;
        if (webChromeClient != null) {
            webChromeClient.onHideCustomView();
        }
        super.destroy();
    }

    protected void e(WritableMap writableMap) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMap);
        writableNativeMap.putString("messagingModuleName", this.f14240t);
        this.f14241u.onMessage(writableNativeMap);
    }

    protected boolean f(WritableMap writableMap) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        writableNativeMap.putMap("nativeEvent", writableMap);
        writableNativeMap.putString("messagingModuleName", this.f14240t);
        this.f14241u.onShouldStartLoadWithRequest(writableNativeMap);
        return true;
    }

    protected void g(WebView webView, Event event) {
        UIManagerHelper.getEventDispatcherForReactTag(getThemedReactContext(), p.a(webView)).dispatchEvent(event);
    }

    public boolean getMessagingEnabled() {
        return this.f14239s;
    }

    public g getRNCWebViewClient() {
        return this.f14242v;
    }

    public ReactApplicationContext getReactApplicationContext() {
        return getThemedReactContext().getReactApplicationContext();
    }

    public ThemedReactContext getThemedReactContext() {
        return (ThemedReactContext) getContext();
    }

    @Override // android.webkit.WebView
    public WebChromeClient getWebChromeClient() {
        return this.f14231C;
    }

    protected void h(String str) {
        evaluateJavascript(str, null);
    }

    public void j(String str, String str2) {
        getThemedReactContext();
        if (this.f14242v != null) {
            post(new c(this, str2, str));
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("data", str);
        if (this.f14241u != null) {
            e(writableMapCreateMap);
        } else {
            g(this, new p4.h(p.a(this), writableMapCreateMap));
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        c();
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onScrollChanged(int i6, int i7, int i8, int i9) {
        super.onScrollChanged(i6, i7, i8, i9);
        if (this.f14245y) {
            if (this.f14244x == null) {
                this.f14244x = new OnScrollDispatchHelper();
            }
            if (this.f14244x.onScrollChanged(i6, i7)) {
                g(this, ScrollEvent.obtain(p.a(this), ScrollEventType.SCROLL, i6, i7, this.f14244x.getXFlingVelocity(), this.f14244x.getYFlingVelocity(), computeHorizontalScrollRange(), computeVerticalScrollRange(), getWidth(), getHeight()));
            }
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        if (this.f14243w) {
            g(this, new ContentSizeChangeEvent(p.a(this), i6, i7));
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f14246z) {
            requestDisallowInterceptTouchEvent(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBasicAuthCredential(com.reactnativecommunity.webview.a aVar) {
        this.f14242v.d(aVar);
    }

    public void setHasScrollEvent(boolean z6) {
        this.f14245y = z6;
    }

    public void setInjectedJavaScriptObject(String str) {
        this.f14232D = str;
        i();
    }

    public void setMenuCustomItems(List<Map<String, String>> list) {
        this.f14230B = list;
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void setMessagingEnabled(boolean z6) {
        if (this.f14239s == z6) {
            return;
        }
        this.f14239s = z6;
        if (z6) {
            d(this);
        }
    }

    public void setNestedScrollEnabled(boolean z6) {
        this.f14246z = z6;
    }

    public void setSendContentSizeChangeEvents(boolean z6) {
        this.f14243w = z6;
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        this.f14231C = webChromeClient;
        super.setWebChromeClient(webChromeClient);
        if (webChromeClient instanceof com.reactnativecommunity.webview.c) {
            ((com.reactnativecommunity.webview.c) webChromeClient).h(this.f14229A);
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        super.setWebViewClient(webViewClient);
        if (webViewClient instanceof g) {
            g gVar = (g) webViewClient;
            this.f14242v = gVar;
            gVar.e(this.f14229A);
        }
    }

    @Override // android.view.View
    public ActionMode startActionMode(ActionMode.Callback callback, int i6) {
        return this.f14230B == null ? super.startActionMode(callback, i6) : super.startActionMode(new a(callback), i6);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends ActionMode.Callback2 {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ActionMode.Callback f14247a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.reactnativecommunity.webview.d$a$a, reason: collision with other inner class name */
        class C0222a implements ValueCallback {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ MenuItem f14249a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ WritableMap f14250b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ ActionMode f14251c;

            C0222a(MenuItem menuItem, WritableMap writableMap, ActionMode actionMode) {
                this.f14249a = menuItem;
                this.f14250b = writableMap;
                this.f14251c = actionMode;
            }

            @Override // android.webkit.ValueCallback
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onReceiveValue(String str) throws JSONException {
                String string;
                Map map = (Map) d.this.f14230B.get(this.f14249a.getItemId());
                this.f14250b.putString("label", (String) map.get("label"));
                this.f14250b.putString("key", (String) map.get("key"));
                try {
                    string = new JSONObject(str).getString("selection");
                } catch (JSONException unused) {
                    string = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                }
                this.f14250b.putString("selectedText", string);
                d dVar = d.this;
                dVar.g(dVar, new p4.b(p.a(d.this), this.f14250b));
                this.f14251c.finish();
            }
        }

        a(ActionMode.Callback callback) {
            this.f14247a = callback;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            d.this.evaluateJavascript("(function(){return {selection: window.getSelection().toString()} })()", new C0222a(menuItem, Arguments.createMap(), actionMode));
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            for (int i6 = 0; i6 < d.this.f14230B.size(); i6++) {
                menu.add(0, i6, i6, (CharSequence) ((Map) d.this.f14230B.get(i6)).get("label"));
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback2
        public void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
            ActionMode.Callback callback = this.f14247a;
            if (callback instanceof ActionMode.Callback2) {
                ((ActionMode.Callback2) callback).onGetContentRect(actionMode, view, rect);
            } else {
                super.onGetContentRect(actionMode, view, rect);
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
        }
    }
}
