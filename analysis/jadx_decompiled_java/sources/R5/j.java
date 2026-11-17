package R5;

import H5.A;
import H5.z;
import T4.AbstractC0390o;
import W5.C0432h;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private static volatile j f4342a;

    /* renamed from: b, reason: collision with root package name */
    private static final Logger f4343b;

    /* renamed from: c, reason: collision with root package name */
    public static final a f4344c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        private final j d() {
            S5.e.f4438c.b();
            j jVarA = R5.a.f4313f.a();
            if (jVarA != null) {
                return jVarA;
            }
            j jVarA2 = b.f4316g.a();
            m.c(jVarA2);
            return jVarA2;
        }

        private final j e() {
            i iVarA;
            c cVarA;
            d dVarB;
            if (j() && (dVarB = d.f4325f.b()) != null) {
                return dVarB;
            }
            if (i() && (cVarA = c.f4322f.a()) != null) {
                return cVarA;
            }
            if (k() && (iVarA = i.f4340f.a()) != null) {
                return iVarA;
            }
            h hVarA = h.f4338e.a();
            if (hVarA != null) {
                return hVarA;
            }
            j jVarA = e.f4328i.a();
            return jVarA != null ? jVarA : new j();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final j f() {
            return h() ? d() : e();
        }

        private final boolean i() {
            Provider provider = Security.getProviders()[0];
            m.e(provider, "Security.getProviders()[0]");
            return m.b("BC", provider.getName());
        }

        private final boolean j() {
            Provider provider = Security.getProviders()[0];
            m.e(provider, "Security.getProviders()[0]");
            return m.b("Conscrypt", provider.getName());
        }

        private final boolean k() {
            Provider provider = Security.getProviders()[0];
            m.e(provider, "Security.getProviders()[0]");
            return m.b("OpenJSSE", provider.getName());
        }

        public final List b(List protocols) {
            m.f(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((A) obj) != A.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC0390o.q(arrayList, 10));
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj2 = arrayList.get(i6);
                i6++;
                arrayList2.add(((A) obj2).toString());
            }
            return arrayList2;
        }

        public final byte[] c(List protocols) {
            m.f(protocols, "protocols");
            C0432h c0432h = new C0432h();
            for (String str : b(protocols)) {
                c0432h.writeByte(str.length());
                c0432h.H(str);
            }
            return c0432h.o();
        }

        public final j g() {
            return j.f4342a;
        }

        public final boolean h() {
            return m.b("Dalvik", System.getProperty("java.vm.name"));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        f4344c = aVar;
        f4342a = aVar.f();
        f4343b = Logger.getLogger(z.class.getName());
    }

    public static /* synthetic */ void l(j jVar, String str, int i6, Throwable th, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i7 & 2) != 0) {
            i6 = 4;
        }
        if ((i7 & 4) != 0) {
            th = null;
        }
        jVar.k(str, i6, th);
    }

    public void b(SSLSocket sslSocket) {
        m.f(sslSocket, "sslSocket");
    }

    public U5.c c(X509TrustManager trustManager) {
        m.f(trustManager, "trustManager");
        return new U5.a(d(trustManager));
    }

    public U5.e d(X509TrustManager trustManager) {
        m.f(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        m.e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new U5.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sslSocket, String str, List protocols) {
        m.f(sslSocket, "sslSocket");
        m.f(protocols, "protocols");
    }

    public void f(Socket socket, InetSocketAddress address, int i6) throws IOException {
        m.f(socket, "socket");
        m.f(address, "address");
        socket.connect(address, i6);
    }

    public final String g() {
        return "OkHttp";
    }

    public String h(SSLSocket sslSocket) {
        m.f(sslSocket, "sslSocket");
        return null;
    }

    public Object i(String closer) {
        m.f(closer, "closer");
        if (f4343b.isLoggable(Level.FINE)) {
            return new Throwable(closer);
        }
        return null;
    }

    public boolean j(String hostname) {
        m.f(hostname, "hostname");
        return true;
    }

    public void k(String message, int i6, Throwable th) {
        m.f(message, "message");
        f4343b.log(i6 == 5 ? Level.WARNING : Level.INFO, message, th);
    }

    public void m(String message, Object obj) {
        m.f(message, "message");
        if (obj == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        k(message, 5, (Throwable) obj);
    }

    public SSLContext n() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        m.e(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory o(X509TrustManager trustManager) throws KeyManagementException {
        m.f(trustManager, "trustManager");
        try {
            SSLContext sSLContextN = n();
            sSLContextN.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = sSLContextN.getSocketFactory();
            m.e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e6) {
            throw new AssertionError("No System TLS: " + e6, e6);
        }
    }

    public X509TrustManager p() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        factory.init((KeyStore) null);
        m.e(factory, "factory");
        TrustManager[] trustManagers = factory.getTrustManagers();
        m.c(trustManagers);
        if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager != null) {
                return (X509TrustManager) trustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        m.e(string, "java.util.Arrays.toString(this)");
        sb.append(string);
        throw new IllegalStateException(sb.toString().toString());
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        m.e(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
