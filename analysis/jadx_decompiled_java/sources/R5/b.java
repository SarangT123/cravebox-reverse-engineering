package R5;

import S5.k;
import S5.l;
import S5.n;
import T4.AbstractC0390o;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends j {

    /* renamed from: f, reason: collision with root package name */
    private static final boolean f4315f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f4316g = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private final List f4317d;

    /* renamed from: e, reason: collision with root package name */
    private final S5.j f4318e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public final j a() {
            if (b()) {
                return new b();
            }
            return null;
        }

        public final boolean b() {
            return b.f4315f;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: R5.b$b, reason: collision with other inner class name */
    public static final class C0088b implements U5.e {

        /* renamed from: a, reason: collision with root package name */
        private final X509TrustManager f4319a;

        /* renamed from: b, reason: collision with root package name */
        private final Method f4320b;

        public C0088b(X509TrustManager trustManager, Method findByIssuerAndSignatureMethod) {
            m.f(trustManager, "trustManager");
            m.f(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.f4319a = trustManager;
            this.f4320b = findByIssuerAndSignatureMethod;
        }

        @Override // U5.e
        public X509Certificate a(X509Certificate cert) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            m.f(cert, "cert");
            try {
                Object objInvoke = this.f4320b.invoke(this.f4319a, cert);
                if (objInvoke != null) {
                    return ((TrustAnchor) objInvoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e6) {
                throw new AssertionError("unable to get issues and signature", e6);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0088b)) {
                return false;
            }
            C0088b c0088b = (C0088b) obj;
            return m.b(this.f4319a, c0088b.f4319a) && m.b(this.f4320b, c0088b.f4320b);
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f4319a;
            int iHashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f4320b;
            return iHashCode + (method != null ? method.hashCode() : 0);
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f4319a + ", findByIssuerAndSignatureMethod=" + this.f4320b + ")";
        }
    }

    static {
        boolean z6 = false;
        if (j.f4344c.h() && Build.VERSION.SDK_INT < 30) {
            z6 = true;
        }
        f4315f = z6;
    }

    public b() {
        List listL = AbstractC0390o.l(n.a.b(n.f4458j, null, 1, null), new l(S5.h.f4441g.d()), new l(k.f4455b.a()), new l(S5.i.f4449b.a()));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listL) {
            if (((S5.m) obj).a()) {
                arrayList.add(obj);
            }
        }
        this.f4317d = arrayList;
        this.f4318e = S5.j.f4450d.a();
    }

    @Override // R5.j
    public U5.c c(X509TrustManager trustManager) {
        m.f(trustManager, "trustManager");
        S5.d dVarA = S5.d.f4433d.a(trustManager);
        return dVarA != null ? dVarA : super.c(trustManager);
    }

    @Override // R5.j
    public U5.e d(X509TrustManager trustManager) throws NoSuchMethodException, SecurityException {
        m.f(trustManager, "trustManager");
        try {
            Method method = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            m.e(method, "method");
            method.setAccessible(true);
            return new C0088b(trustManager, method);
        } catch (NoSuchMethodException unused) {
            return super.d(trustManager);
        }
    }

    @Override // R5.j
    public void e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        m.f(sslSocket, "sslSocket");
        m.f(protocols, "protocols");
        Iterator it = this.f4317d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((S5.m) next).b(sslSocket)) {
                    break;
                }
            }
        }
        S5.m mVar = (S5.m) next;
        if (mVar != null) {
            mVar.d(sslSocket, str, protocols);
        }
    }

    @Override // R5.j
    public void f(Socket socket, InetSocketAddress address, int i6) throws IOException {
        m.f(socket, "socket");
        m.f(address, "address");
        try {
            socket.connect(address, i6);
        } catch (ClassCastException e6) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e6;
            }
            throw new IOException("Exception in connect", e6);
        }
    }

    @Override // R5.j
    public String h(SSLSocket sslSocket) {
        Object next;
        m.f(sslSocket, "sslSocket");
        Iterator it = this.f4317d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((S5.m) next).b(sslSocket)) {
                break;
            }
        }
        S5.m mVar = (S5.m) next;
        if (mVar != null) {
            return mVar.c(sslSocket);
        }
        return null;
    }

    @Override // R5.j
    public Object i(String closer) {
        m.f(closer, "closer");
        return this.f4318e.a(closer);
    }

    @Override // R5.j
    public boolean j(String hostname) {
        m.f(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // R5.j
    public void m(String message, Object obj) {
        m.f(message, "message");
        if (this.f4318e.b(obj)) {
            return;
        }
        j.l(this, message, 5, null, 4, null);
    }
}
