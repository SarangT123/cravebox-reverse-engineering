package W;

import V.e;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    final WebViewProviderBoundaryInterface f5036a;

    public t(WebViewProviderBoundaryInterface webViewProviderBoundaryInterface) {
        this.f5036a = webViewProviderBoundaryInterface;
    }

    public void a(String str, String[] strArr, e.a aVar) {
        this.f5036a.addWebMessageListener(str, strArr, Y5.a.c(new n(aVar)));
    }
}
