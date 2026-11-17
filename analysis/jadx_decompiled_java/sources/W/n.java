package W;

import V.e;
import android.net.Uri;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class n implements WebMessageListenerBoundaryInterface {

    /* renamed from: a, reason: collision with root package name */
    private final e.a f4957a;

    public n(e.a aVar) {
        this.f4957a = aVar;
    }

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override // org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface
    public void onPostMessage(WebView webView, InvocationHandler invocationHandler, Uri uri, boolean z6, InvocationHandler invocationHandler2) {
        V.b bVarB = m.b((WebMessageBoundaryInterface) Y5.a.a(WebMessageBoundaryInterface.class, invocationHandler));
        if (bVarB != null) {
            this.f4957a.a(webView, bVarB, uri, z6, k.b(invocationHandler2));
        }
    }
}
