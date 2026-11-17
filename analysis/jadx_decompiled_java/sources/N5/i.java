package N5;

import H5.B;
import H5.u;
import java.net.Proxy;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f3456a = new i();

    private i() {
    }

    private final boolean b(B b6, Proxy.Type type) {
        return !b6.k() && type == Proxy.Type.HTTP;
    }

    public final String a(B request, Proxy.Type proxyType) {
        m.f(request, "request");
        m.f(proxyType, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(request.l());
        sb.append(' ');
        i iVar = f3456a;
        if (iVar.b(request, proxyType)) {
            sb.append(request.p());
        } else {
            sb.append(iVar.c(request.p()));
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String c(u url) {
        m.f(url, "url");
        String strD = url.d();
        String strF = url.f();
        if (strF == null) {
            return strD;
        }
        return strD + '?' + strF;
    }
}
