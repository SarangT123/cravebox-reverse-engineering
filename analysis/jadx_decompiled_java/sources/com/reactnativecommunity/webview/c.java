package com.reactnativecommunity.webview;

import android.R;
import android.content.ComponentCallbacks2;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.modules.core.PermissionAwareActivity;
import com.facebook.react.modules.core.PermissionListener;
import com.facebook.react.modules.dialog.AlertFragment;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.reactnativecommunity.webview.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c extends WebChromeClient implements LifecycleEventListener {

    /* renamed from: z, reason: collision with root package name */
    protected static final FrameLayout.LayoutParams f14213z = new FrameLayout.LayoutParams(-1, -1, 17);

    /* renamed from: m, reason: collision with root package name */
    protected d f14214m;

    /* renamed from: n, reason: collision with root package name */
    protected View f14215n;

    /* renamed from: o, reason: collision with root package name */
    protected WebChromeClient.CustomViewCallback f14216o;

    /* renamed from: p, reason: collision with root package name */
    protected PermissionRequest f14217p;

    /* renamed from: q, reason: collision with root package name */
    protected List f14218q;

    /* renamed from: r, reason: collision with root package name */
    protected GeolocationPermissions.Callback f14219r;

    /* renamed from: s, reason: collision with root package name */
    protected String f14220s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f14221t = false;

    /* renamed from: u, reason: collision with root package name */
    protected List f14222u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    protected d.C0223d f14223v = null;

    /* renamed from: w, reason: collision with root package name */
    protected boolean f14224w = false;

    /* renamed from: x, reason: collision with root package name */
    protected boolean f14225x = false;

    /* renamed from: y, reason: collision with root package name */
    private PermissionListener f14226y = new PermissionListener() { // from class: com.reactnativecommunity.webview.b
        @Override // com.facebook.react.modules.core.PermissionListener
        public final boolean onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
            return this.f14212m.d(i6, strArr, iArr);
        }
    };

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends WebViewClient {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ WebView f14227a;

        a(WebView webView) {
            this.f14227a = webView;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("targetUrl", str);
            WebView webView2 = this.f14227a;
            ((d) webView2).g(webView2, new p4.i(p.a(this.f14227a), writableMapCreateMap));
            return true;
        }
    }

    public c(d dVar) {
        this.f14214m = dVar;
    }

    private PermissionAwareActivity b() {
        ComponentCallbacks2 currentActivity = this.f14214m.getThemedReactContext().getCurrentActivity();
        if (currentActivity == null) {
            throw new IllegalStateException("Tried to use permissions API while not attached to an Activity.");
        }
        if (currentActivity instanceof PermissionAwareActivity) {
            return (PermissionAwareActivity) currentActivity;
        }
        throw new IllegalStateException("Tried to use permissions API but the host Activity doesn't implement PermissionAwareActivity.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean d(int i6, String[] strArr, int[] iArr) {
        PermissionRequest permissionRequest;
        List list;
        List list2;
        List list3;
        List list4;
        GeolocationPermissions.Callback callback;
        String str;
        this.f14221t = false;
        boolean z6 = false;
        for (int i7 = 0; i7 < strArr.length; i7++) {
            String str2 = strArr[i7];
            boolean z7 = iArr[i7] == 0;
            if (str2.equals("android.permission.ACCESS_FINE_LOCATION") && (callback = this.f14219r) != null && (str = this.f14220s) != null) {
                if (z7) {
                    callback.invoke(str, true, false);
                } else {
                    callback.invoke(str, false, false);
                }
                this.f14219r = null;
                this.f14220s = null;
            }
            if (str2.equals("android.permission.RECORD_AUDIO")) {
                if (z7 && (list4 = this.f14218q) != null) {
                    list4.add("android.webkit.resource.AUDIO_CAPTURE");
                }
                z6 = true;
            }
            if (str2.equals("android.permission.CAMERA")) {
                if (z7 && (list3 = this.f14218q) != null) {
                    list3.add("android.webkit.resource.VIDEO_CAPTURE");
                }
                z6 = true;
            }
            if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (z7 && (list2 = this.f14218q) != null) {
                    list2.add("android.webkit.resource.PROTECTED_MEDIA_ID");
                }
                z6 = true;
            }
        }
        if (z6 && (permissionRequest = this.f14217p) != null && (list = this.f14218q) != null) {
            permissionRequest.grant((String[]) list.toArray(new String[0]));
            this.f14217p = null;
            this.f14218q = null;
        }
        if (this.f14222u.isEmpty()) {
            return true;
        }
        e(this.f14222u);
        return false;
    }

    private synchronized void e(List list) {
        if (this.f14221t) {
            this.f14222u.addAll(list);
            return;
        }
        PermissionAwareActivity permissionAwareActivityB = b();
        this.f14221t = true;
        permissionAwareActivityB.requestPermissions((String[]) list.toArray(new String[0]), 3, this.f14226y);
        this.f14222u.clear();
    }

    protected ViewGroup c() {
        return (ViewGroup) this.f14214m.getThemedReactContext().getCurrentActivity().findViewById(R.id.content);
    }

    public void f(boolean z6) {
        this.f14224w = z6;
    }

    public void g(boolean z6) {
        this.f14225x = z6;
    }

    public void h(d.C0223d c0223d) {
        this.f14223v = c0223d;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (ReactBuildConfig.DEBUG) {
            return super.onConsoleMessage(consoleMessage);
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z6, boolean z7, Message message) {
        WebView webView2 = new WebView(webView.getContext());
        if (this.f14225x) {
            webView2.setWebViewClient(new a(webView));
        }
        ((WebView.WebViewTransport) message.obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (androidx.core.content.a.a(this.f14214m.getThemedReactContext(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
            callback.invoke(str, true, false);
            return;
        }
        this.f14219r = callback;
        this.f14220s = str;
        e(Collections.singletonList("android.permission.ACCESS_FINE_LOCATION"));
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        View view = this.f14215n;
        if (view == null || view.getSystemUiVisibility() == 7942) {
            return;
        }
        this.f14215n.setSystemUiVisibility(7942);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        this.f14218q = new ArrayList();
        ArrayList arrayList = new ArrayList();
        String[] resources = permissionRequest.getResources();
        int length = resources.length;
        int i6 = 0;
        while (true) {
            String str = null;
            if (i6 >= length) {
                break;
            }
            String str2 = resources[i6];
            if (str2.equals("android.webkit.resource.AUDIO_CAPTURE")) {
                str = "android.permission.RECORD_AUDIO";
            } else if (str2.equals("android.webkit.resource.VIDEO_CAPTURE")) {
                str = "android.permission.CAMERA";
            } else if (str2.equals("android.webkit.resource.PROTECTED_MEDIA_ID")) {
                if (this.f14224w) {
                    this.f14218q.add(str2);
                } else {
                    str = "android.webkit.resource.PROTECTED_MEDIA_ID";
                }
            }
            if (str != null) {
                if (androidx.core.content.a.a(this.f14214m.getThemedReactContext(), str) == 0) {
                    this.f14218q.add(str2);
                } else {
                    arrayList.add(str);
                }
            }
            i6++;
        }
        if (arrayList.isEmpty()) {
            permissionRequest.grant((String[]) this.f14218q.toArray(new String[0]));
            this.f14218q = null;
        } else {
            this.f14217p = permissionRequest;
            e(arrayList);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i6) {
        super.onProgressChanged(webView, i6);
        String url = webView.getUrl();
        if (this.f14223v.a()) {
            return;
        }
        int iA = p.a(webView);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("target", iA);
        writableMapCreateMap.putString(AlertFragment.ARG_TITLE, webView.getTitle());
        writableMapCreateMap.putString("url", url);
        writableMapCreateMap.putBoolean("canGoBack", webView.canGoBack());
        writableMapCreateMap.putBoolean("canGoForward", webView.canGoForward());
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, i6 / 100.0f);
        UIManagerHelper.getEventDispatcherForReactTag(this.f14214m.getThemedReactContext(), iA).dispatchEvent(new p4.f(iA, writableMapCreateMap));
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        return ((RNCWebViewModule) this.f14214m.getThemedReactContext().getNativeModule(RNCWebViewModule.class)).startPhotoPickerIntent(valueCallback, fileChooserParams.getAcceptTypes(), fileChooserParams.getMode() == 1, fileChooserParams.isCaptureEnabled());
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }
}
