package R5;

import S5.k;
import S5.l;
import S5.m;
import T4.AbstractC0390o;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends j {

    /* renamed from: e, reason: collision with root package name */
    private static final boolean f4312e;

    /* renamed from: f, reason: collision with root package name */
    public static final C0087a f4313f = new C0087a(null);

    /* renamed from: d, reason: collision with root package name */
    private final List f4314d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: R5.a$a, reason: collision with other inner class name */
    public static final class C0087a {
        private C0087a() {
        }

        public final j a() {
            if (b()) {
                return new a();
            }
            return null;
        }

        public final boolean b() {
            return a.f4312e;
        }

        public /* synthetic */ C0087a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        f4312e = j.f4344c.h() && Build.VERSION.SDK_INT >= 29;
    }

    public a() {
        List listL = AbstractC0390o.l(S5.c.f4432a.a(), new l(S5.h.f4441g.d()), new l(k.f4455b.a()), new l(S5.i.f4449b.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            if (((m) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.f4314d = arrayList;
    }

    @Override // R5.j
    public U5.c c(X509TrustManager trustManager) {
        kotlin.jvm.internal.m.f(trustManager, "trustManager");
        S5.d dVarA = S5.d.f4433d.a(trustManager);
        return dVarA != null ? dVarA : super.c(trustManager);
    }

    @Override // R5.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        kotlin.jvm.internal.m.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.m.f(protocols, "protocols");
        Iterator it = this.f4314d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((m) next).b(sslSocket)) {
                    break;
                }
            }
        }
        m mVar = (m) next;
        if (mVar != null) {
            mVar.d(sslSocket, str, protocols);
        }
    }

    @Override // R5.j
    public String h(SSLSocket sslSocket) {
        Object next;
        kotlin.jvm.internal.m.f(sslSocket, "sslSocket");
        Iterator it = this.f4314d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((m) next).b(sslSocket)) {
                break;
            }
        }
        m mVar = (m) next;
        if (mVar != null) {
            return mVar.c(sslSocket);
        }
        return null;
    }

    @Override // R5.j
    public boolean j(String hostname) {
        kotlin.jvm.internal.m.f(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }
}
