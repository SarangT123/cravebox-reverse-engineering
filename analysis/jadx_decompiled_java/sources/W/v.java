package W;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class v implements u {

    /* renamed from: a, reason: collision with root package name */
    final WebViewProviderFactoryBoundaryInterface f5037a;

    public v(WebViewProviderFactoryBoundaryInterface webViewProviderFactoryBoundaryInterface) {
        this.f5037a = webViewProviderFactoryBoundaryInterface;
    }

    @Override // W.u
    public String[] a() {
        return this.f5037a.getSupportedFeatures();
    }

    @Override // W.u
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) Y5.a.a(WebViewProviderBoundaryInterface.class, this.f5037a.createWebView(webView));
    }

    @Override // W.u
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) Y5.a.a(StaticsBoundaryInterface.class, this.f5037a.getStatics());
    }

    @Override // W.u
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) Y5.a.a(WebkitToCompatConverterBoundaryInterface.class, this.f5037a.getWebkitToCompatConverter());
    }
}
