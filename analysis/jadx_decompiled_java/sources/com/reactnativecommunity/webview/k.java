package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.progressbar.ProgressBarContainerView;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import m5.C1711d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: C, reason: collision with root package name */
    public static final a f14270C = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f14273a;

    /* renamed from: d, reason: collision with root package name */
    private boolean f14276d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14277e;

    /* renamed from: f, reason: collision with root package name */
    private String f14278f;

    /* renamed from: g, reason: collision with root package name */
    private String f14279g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f14280h;

    /* renamed from: i, reason: collision with root package name */
    private ReadableMap f14281i;

    /* renamed from: j, reason: collision with root package name */
    private String f14282j;

    /* renamed from: k, reason: collision with root package name */
    private String f14283k;

    /* renamed from: b, reason: collision with root package name */
    private final String f14274b = "RNCWebViewManagerImpl";

    /* renamed from: c, reason: collision with root package name */
    private h f14275c = new h() { // from class: com.reactnativecommunity.webview.i
        @Override // com.reactnativecommunity.webview.h
        public final void a(WebView webView) {
            k.k(webView);
        }
    };

    /* renamed from: l, reason: collision with root package name */
    private final String f14284l = "UTF-8";

    /* renamed from: m, reason: collision with root package name */
    private final String f14285m = "text/html";

    /* renamed from: n, reason: collision with root package name */
    private final String f14286n = "POST";

    /* renamed from: o, reason: collision with root package name */
    private final String f14287o = "about:blank";

    /* renamed from: p, reason: collision with root package name */
    private final String f14288p = "Downloading";

    /* renamed from: q, reason: collision with root package name */
    private final String f14289q = "Cannot download files as permission was denied. Please provide permission to write to storage, in order to download files.";

    /* renamed from: r, reason: collision with root package name */
    private final int f14290r = 1;

    /* renamed from: s, reason: collision with root package name */
    private final int f14291s = 2;

    /* renamed from: t, reason: collision with root package name */
    private final int f14292t = 3;

    /* renamed from: u, reason: collision with root package name */
    private final int f14293u = 4;

    /* renamed from: v, reason: collision with root package name */
    private final int f14294v = 5;

    /* renamed from: w, reason: collision with root package name */
    private final int f14295w = 6;

    /* renamed from: x, reason: collision with root package name */
    private final int f14296x = 7;

    /* renamed from: y, reason: collision with root package name */
    private final int f14297y = 8;

    /* renamed from: z, reason: collision with root package name */
    private final int f14298z = ProgressBarContainerView.MAX_PROGRESS;

    /* renamed from: A, reason: collision with root package name */
    private final int f14271A = 1001;

    /* renamed from: B, reason: collision with root package name */
    private final int f14272B = 1002;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b extends com.reactnativecommunity.webview.c {
        b(d dVar) {
            super(dVar);
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c extends com.reactnativecommunity.webview.c {

        /* renamed from: A, reason: collision with root package name */
        final /* synthetic */ Activity f14299A;

        /* renamed from: B, reason: collision with root package name */
        final /* synthetic */ int f14300B;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d dVar, Activity activity, int i6) {
            super(dVar);
            this.f14299A = activity;
            this.f14300B = i6;
        }

        @Override // android.webkit.WebChromeClient
        public Bitmap getDefaultVideoPoster() {
            return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (this.f14215n == null) {
                return;
            }
            ViewGroup viewGroupC = c();
            if (viewGroupC.getRootView() != this.f14214m.getRootView()) {
                this.f14214m.getRootView().setVisibility(0);
            } else {
                this.f14214m.setVisibility(0);
            }
            this.f14299A.getWindow().clearFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
            viewGroupC.removeView(this.f14215n);
            this.f14216o.onCustomViewHidden();
            this.f14215n = null;
            this.f14216o = null;
            this.f14299A.setRequestedOrientation(this.f14300B);
            this.f14214m.getThemedReactContext().removeLifecycleEventListener(this);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            kotlin.jvm.internal.m.f(view, "view");
            kotlin.jvm.internal.m.f(callback, "callback");
            if (this.f14215n != null) {
                callback.onCustomViewHidden();
                return;
            }
            this.f14215n = view;
            this.f14216o = callback;
            this.f14299A.setRequestedOrientation(-1);
            this.f14215n.setSystemUiVisibility(7942);
            this.f14299A.getWindow().setFlags(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING);
            this.f14215n.setBackgroundColor(-16777216);
            ViewGroup viewGroupC = c();
            viewGroupC.addView(this.f14215n, com.reactnativecommunity.webview.c.f14213z);
            if (viewGroupC.getRootView() != this.f14214m.getRootView()) {
                this.f14214m.getRootView().setVisibility(8);
            } else {
                this.f14214m.setVisibility(8);
            }
            this.f14214m.getThemedReactContext().addLifecycleEventListener(this);
        }
    }

    public k(boolean z6) {
        this.f14273a = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(d dVar, k kVar, String str, String str2, String str3, String str4, long j6) {
        RNCWebViewModule rNCWebViewModule = (RNCWebViewModule) dVar.getReactApplicationContext().getNativeModule(RNCWebViewModule.class);
        if (rNCWebViewModule == null) {
            return;
        }
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
            String strA = q.a(str, str3, str4);
            kotlin.jvm.internal.m.c(strA);
            String strB = l.a().b(strA, "_");
            String str5 = "Downloading " + strB;
            try {
                URL url = new URL(str);
                request.addRequestHeader("Cookie", CookieManager.getInstance().getCookie(url.getProtocol() + "://" + url.getHost()));
            } catch (MalformedURLException e6) {
                Log.w(kVar.f14274b, "Error getting cookie for DownloadManager", e6);
            }
            request.addRequestHeader("User-Agent", str2);
            request.setTitle(strB);
            request.setDescription(str5);
            request.allowScanningByMediaScanner();
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strB);
            rNCWebViewModule.setDownloadRequest(request);
            if (rNCWebViewModule.grantFileDownloaderPermissions(kVar.h(), kVar.i())) {
                rNCWebViewModule.downloadFile(kVar.h());
            }
        } catch (IllegalArgumentException e7) {
            Log.w(kVar.f14274b, "Unsupported URI, aborting download", e7);
        }
    }

    private final void g0(p pVar) {
        d webView = pVar.getWebView();
        if (this.f14282j != null) {
            webView.getSettings().setUserAgentString(this.f14282j);
        } else if (this.f14283k != null) {
            webView.getSettings().setUserAgentString(this.f14283k);
        } else {
            webView.getSettings().setUserAgentString(WebSettings.getDefaultUserAgent(webView.getContext()));
        }
    }

    private final String h() {
        String str = this.f14278f;
        return str == null ? this.f14288p : str;
    }

    private final String i() {
        String str = this.f14279g;
        return str == null ? this.f14289q : str;
    }

    private final void i0(d dVar) {
        Activity currentActivity = dVar.getThemedReactContext().getCurrentActivity();
        if (this.f14276d && currentActivity != null) {
            c cVar = new c(dVar, currentActivity, currentActivity.getRequestedOrientation());
            cVar.f(this.f14277e);
            cVar.g(this.f14280h);
            dVar.setWebChromeClient(cVar);
            return;
        }
        com.reactnativecommunity.webview.c cVar2 = (com.reactnativecommunity.webview.c) dVar.getWebChromeClient();
        if (cVar2 != null) {
            cVar2.onHideCustomView();
        }
        b bVar = new b(dVar);
        bVar.f(this.f14277e);
        bVar.g(this.f14280h);
        dVar.setWebChromeClient(bVar);
    }

    private final void j(p pVar, ReadableMap readableMap) {
        byte[] bytes;
        d webView = pVar.getWebView();
        if (readableMap != null) {
            boolean zHasKey = readableMap.hasKey("html");
            String string = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (zHasKey) {
                String string2 = readableMap.getString("html");
                if (readableMap.hasKey("baseUrl")) {
                    string = readableMap.getString("baseUrl");
                }
                kotlin.jvm.internal.m.c(string2);
                webView.loadDataWithBaseURL(string, string2, this.f14285m, this.f14284l, null);
                return;
            }
            if (readableMap.hasKey("uri")) {
                String string3 = readableMap.getString("uri");
                String url = webView.getUrl();
                if (url == null || !kotlin.jvm.internal.m.b(url, string3)) {
                    if (readableMap.hasKey("method") && AbstractC1715h.w(readableMap.getString("method"), this.f14286n, true)) {
                        if (readableMap.hasKey("body")) {
                            String string4 = readableMap.getString("body");
                            try {
                                kotlin.jvm.internal.m.c(string4);
                                Charset charsetForName = Charset.forName("UTF-8");
                                kotlin.jvm.internal.m.e(charsetForName, "forName(...)");
                                bytes = string4.getBytes(charsetForName);
                                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                            } catch (UnsupportedEncodingException unused) {
                                kotlin.jvm.internal.m.c(string4);
                                bytes = string4.getBytes(C1711d.f16504b);
                                kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                            }
                        } else {
                            bytes = null;
                        }
                        if (bytes == null) {
                            bytes = new byte[0];
                        }
                        kotlin.jvm.internal.m.c(string3);
                        webView.postUrl(string3, bytes);
                        return;
                    }
                    HashMap map = new HashMap();
                    if (readableMap.hasKey("headers")) {
                        if (this.f14273a) {
                            ReadableArray array = readableMap.getArray("headers");
                            kotlin.jvm.internal.m.c(array);
                            Iterator<Object> it = array.toArrayList().iterator();
                            kotlin.jvm.internal.m.e(it, "iterator(...)");
                            while (it.hasNext()) {
                                Object next = it.next();
                                kotlin.jvm.internal.m.d(next, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
                                HashMap map2 = (HashMap) next;
                                String str = (String) map2.get(StackTraceHelper.NAME_KEY);
                                if (str == null) {
                                    str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                                }
                                String str2 = (String) map2.get("value");
                                if (str2 == null) {
                                    str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                                }
                                Locale ENGLISH = Locale.ENGLISH;
                                kotlin.jvm.internal.m.e(ENGLISH, "ENGLISH");
                                String lowerCase = str.toLowerCase(ENGLISH);
                                kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
                                if (kotlin.jvm.internal.m.b("user-agent", lowerCase)) {
                                    webView.getSettings().setUserAgentString(str2);
                                } else {
                                    map.put(str, str2);
                                }
                            }
                        } else {
                            ReadableMap map3 = readableMap.getMap("headers");
                            kotlin.jvm.internal.m.c(map3);
                            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map3.keySetIterator();
                            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                                Locale ENGLISH2 = Locale.ENGLISH;
                                kotlin.jvm.internal.m.e(ENGLISH2, "ENGLISH");
                                String lowerCase2 = strNextKey.toLowerCase(ENGLISH2);
                                kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
                                if (kotlin.jvm.internal.m.b("user-agent", lowerCase2)) {
                                    webView.getSettings().setUserAgentString(map3.getString(strNextKey));
                                } else {
                                    map.put(strNextKey, map3.getString(strNextKey));
                                }
                            }
                        }
                    }
                    kotlin.jvm.internal.m.c(string3);
                    webView.loadUrl(string3, map);
                    return;
                }
                return;
            }
        }
        webView.loadUrl(this.f14287o);
    }

    public final void A(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setGeolocationEnabled(z6);
    }

    public final void B(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        this.f14280h = z6;
        i0(webView);
    }

    public final void C(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setHasScrollEvent(z6);
    }

    public final void D(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        if (z6) {
            CookieManager.getInstance().removeAllCookies(null);
            webView.getSettings().setCacheMode(2);
            webView.clearHistory();
            webView.clearCache(true);
            webView.clearFormData();
            webView.getSettings().setSavePassword(false);
            webView.getSettings().setSaveFormData(false);
        }
    }

    public final void E(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f14233m = str;
    }

    public final void F(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f14234n = str;
    }

    public final void G(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f14238r = z6;
    }

    public final void H(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f14237q = z6;
    }

    public final void I(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setInjectedJavaScriptObject(str);
    }

    public final void J(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setJavaScriptCanOpenWindowsAutomatically(z6);
    }

    public final void K(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setJavaScriptEnabled(z6);
    }

    public final void L(String str) {
        this.f14279g = str;
    }

    public final void M(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setMediaPlaybackRequiresUserGesture(z6);
    }

    public final void N(p viewWrapper, ReadableArray readableArray) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        if (readableArray == null) {
            webView.setMenuCustomItems(null);
            return;
        }
        ArrayList<Object> arrayList = readableArray.toArrayList();
        kotlin.jvm.internal.m.d(arrayList, "null cannot be cast to non-null type kotlin.collections.List<kotlin.collections.Map<kotlin.String, kotlin.String>>");
        webView.setMenuCustomItems(arrayList);
    }

    public final void O(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setMessagingEnabled(z6);
    }

    public final void P(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f14240t = str;
    }

    public final void Q(p viewWrapper, int i6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setMinimumFontSize(i6);
    }

    public final void R(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        if (str == null || kotlin.jvm.internal.m.b(ReactScrollViewHelper.OVER_SCROLL_NEVER, str)) {
            webView.getSettings().setMixedContentMode(1);
        } else if (kotlin.jvm.internal.m.b(ReactScrollViewHelper.OVER_SCROLL_ALWAYS, str)) {
            webView.getSettings().setMixedContentMode(0);
        } else if (kotlin.jvm.internal.m.b("compatibility", str)) {
            webView.getSettings().setMixedContentMode(2);
        }
    }

    public final void S(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().f14246z = z6;
    }

    public final void T(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        int i6 = 0;
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode == -1414557169) {
                str.equals(ReactScrollViewHelper.OVER_SCROLL_ALWAYS);
            } else if (iHashCode != 104712844) {
                if (iHashCode == 951530617 && str.equals("content")) {
                    i6 = 1;
                }
            } else if (str.equals(ReactScrollViewHelper.OVER_SCROLL_NEVER)) {
                i6 = 2;
            }
        }
        webView.setOverScrollMode(i6);
    }

    public final void U(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        if (V.f.a("PAYMENT_REQUEST")) {
            V.d.d(webView.getSettings(), z6);
        }
    }

    public final void V(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setSaveFormData(!z6);
    }

    public final void W(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        webView.getSettings().setLoadWithOverviewMode(z6);
        webView.getSettings().setUseWideViewPort(z6);
    }

    public final void X(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setBuiltInZoomControls(z6);
    }

    public final void Y(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setDisplayZoomControls(z6);
    }

    public final void Z(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setSupportMultipleWindows(z6);
    }

    public final void a0(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setHorizontalScrollBarEnabled(z6);
    }

    public final void b0(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setVerticalScrollBarEnabled(z6);
    }

    public final d c(ThemedReactContext context) {
        kotlin.jvm.internal.m.f(context, "context");
        return new d(context);
    }

    public final void c0(p viewWrapper, ReadableMap readableMap) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        this.f14281i = readableMap;
    }

    public final p d(ThemedReactContext context) {
        kotlin.jvm.internal.m.f(context, "context");
        return e(context, c(context));
    }

    public final void d0(p viewWrapper, int i6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setTextZoom(i6);
    }

    public final p e(ThemedReactContext context, final d webView) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(webView, "webView");
        i0(webView);
        context.addLifecycleEventListener(webView);
        this.f14275c.a(webView);
        WebSettings settings = webView.getSettings();
        kotlin.jvm.internal.m.e(settings, "getSettings(...)");
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setDomStorageEnabled(true);
        settings.setSupportMultipleWindows(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (ReactBuildConfig.DEBUG) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
        webView.setDownloadListener(new DownloadListener() { // from class: com.reactnativecommunity.webview.j
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j6) {
                k.f(webView, this, str, str2, str3, str4, j6);
            }
        });
        return new p(context, webView);
    }

    public final void e0(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        CookieManager.getInstance().setAcceptThirdPartyCookies(viewWrapper.getWebView(), z6);
    }

    public final void f0(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        this.f14282j = str;
        g0(viewWrapper);
    }

    public final Map g() {
        return MapBuilder.builder().put("goBack", Integer.valueOf(this.f14290r)).put("goForward", Integer.valueOf(this.f14291s)).put("reload", Integer.valueOf(this.f14292t)).put("stopLoading", Integer.valueOf(this.f14293u)).put("postMessage", Integer.valueOf(this.f14294v)).put("injectJavaScript", Integer.valueOf(this.f14295w)).put("loadUrl", Integer.valueOf(this.f14296x)).put("requestFocus", Integer.valueOf(this.f14297y)).put("clearFormData", Integer.valueOf(this.f14298z)).put("clearCache", Integer.valueOf(this.f14271A)).put("clearHistory", Integer.valueOf(this.f14272B)).build();
    }

    public final void h0(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        WebView.setWebContentsDebuggingEnabled(z6);
    }

    public final void l(p viewWrapper) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        ReadableMap readableMap = this.f14281i;
        if (readableMap != null) {
            j(viewWrapper, readableMap);
        }
        this.f14281i = null;
    }

    public final void m(p viewWrapper) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        webView.getThemedReactContext().removeLifecycleEventListener(webView);
        webView.c();
        webView.f14231C = null;
    }

    public final void n(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowFileAccess(z6);
    }

    public final void o(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowFileAccessFromFileURLs(z6);
    }

    public final void p(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setAllowUniversalAccessFromFileURLs(z6);
    }

    public final void q(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        this.f14276d = z6;
        i0(webView);
    }

    public final void r(p viewWrapper, boolean z6) {
        WebChromeClient webChromeClient;
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        this.f14277e = z6;
        if (Build.VERSION.SDK_INT < 26 || (webChromeClient = webView.getWebChromeClient()) == null || !(webChromeClient instanceof com.reactnativecommunity.webview.c)) {
            return;
        }
        ((com.reactnativecommunity.webview.c) webChromeClient).f(z6);
    }

    public final void s(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setLayerType(kotlin.jvm.internal.m.b(str, "hardware") ? 2 : kotlin.jvm.internal.m.b(str, "software") ? 1 : 0, null);
    }

    public final void t(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        if (str != null) {
            this.f14283k = WebSettings.getDefaultUserAgent(viewWrapper.getWebView().getContext()) + " " + str;
        } else {
            this.f14283k = null;
        }
        g0(viewWrapper);
    }

    public final void u(p viewWrapper, ReadableMap readableMap) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().setBasicAuthCredential((readableMap != null && readableMap.hasKey("username") && readableMap.hasKey("password")) ? new com.reactnativecommunity.webview.a(readableMap.getString("username"), readableMap.getString("password")) : null);
    }

    public final void v(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setCacheMode(z6 ? -1 : 2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void w(p viewWrapper, String str) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        WebSettings settings = viewWrapper.getWebView().getSettings();
        int i6 = -1;
        if (str != null) {
            switch (str.hashCode()) {
                case -2059164003:
                    if (str.equals("LOAD_NO_CACHE")) {
                        i6 = 2;
                        break;
                    }
                    break;
                case -1215135800:
                    str.equals("LOAD_DEFAULT");
                    break;
                case -873877826:
                    if (str.equals("LOAD_CACHE_ELSE_NETWORK")) {
                        i6 = 1;
                        break;
                    }
                    break;
                case 1548620642:
                    if (str.equals("LOAD_CACHE_ONLY")) {
                        i6 = 3;
                        break;
                    }
                    break;
            }
        }
        settings.setCacheMode(i6);
    }

    public final void x(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        viewWrapper.getWebView().getSettings().setDomStorageEnabled(z6);
    }

    public final void y(String str) {
        this.f14278f = str;
    }

    public final void z(p viewWrapper, boolean z6) {
        kotlin.jvm.internal.m.f(viewWrapper, "viewWrapper");
        d webView = viewWrapper.getWebView();
        if (Build.VERSION.SDK_INT > 28) {
            if (V.f.a("FORCE_DARK")) {
                V.d.b(webView.getSettings(), z6 ? 2 : 0);
            }
            if (z6 && V.f.a("FORCE_DARK_STRATEGY")) {
                V.d.c(webView.getSettings(), 2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(WebView webView) {
    }
}
