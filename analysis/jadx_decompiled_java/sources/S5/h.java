package S5;

import S5.l;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h implements m {

    /* renamed from: f, reason: collision with root package name */
    private static final l.a f4440f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f4441g;

    /* renamed from: a, reason: collision with root package name */
    private final Method f4442a;

    /* renamed from: b, reason: collision with root package name */
    private final Method f4443b;

    /* renamed from: c, reason: collision with root package name */
    private final Method f4444c;

    /* renamed from: d, reason: collision with root package name */
    private final Method f4445d;

    /* renamed from: e, reason: collision with root package name */
    private final Class f4446e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: S5.h$a$a, reason: collision with other inner class name */
        public static final class C0090a implements l.a {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f4447a;

            C0090a(String str) {
                this.f4447a = str;
            }

            @Override // S5.l.a
            public boolean b(SSLSocket sslSocket) {
                kotlin.jvm.internal.m.f(sslSocket, "sslSocket");
                String name = sslSocket.getClass().getName();
                kotlin.jvm.internal.m.e(name, "sslSocket.javaClass.name");
                return AbstractC1715h.H(name, this.f4447a + '.', false, 2, null);
            }

            @Override // S5.l.a
            public m c(SSLSocket sslSocket) {
                kotlin.jvm.internal.m.f(sslSocket, "sslSocket");
                return h.f4441g.b(sslSocket.getClass());
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final h b(Class cls) {
            Class superclass = cls;
            while (superclass != null && !kotlin.jvm.internal.m.b(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
                }
            }
            kotlin.jvm.internal.m.c(superclass);
            return new h(superclass);
        }

        public final l.a c(String packageName) {
            kotlin.jvm.internal.m.f(packageName, "packageName");
            return new C0090a(packageName);
        }

        public final l.a d() {
            return h.f4440f;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        f4441g = aVar;
        f4440f = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public h(Class sslSocketClass) throws NoSuchMethodException, SecurityException {
        kotlin.jvm.internal.m.f(sslSocketClass, "sslSocketClass");
        this.f4446e = sslSocketClass;
        Method declaredMethod = sslSocketClass.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        kotlin.jvm.internal.m.e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f4442a = declaredMethod;
        this.f4443b = sslSocketClass.getMethod("setHostname", String.class);
        this.f4444c = sslSocketClass.getMethod("getAlpnSelectedProtocol", null);
        this.f4445d = sslSocketClass.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // S5.m
    public boolean a() {
        return R5.b.f4316g.b();
    }

    @Override // S5.m
    public boolean b(SSLSocket sslSocket) {
        kotlin.jvm.internal.m.f(sslSocket, "sslSocket");
        return this.f4446e.isInstance(sslSocket);
    }

    @Override // S5.m
    public String c(SSLSocket sslSocket) {
        kotlin.jvm.internal.m.f(sslSocket, "sslSocket");
        if (!b(sslSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.f4444c.invoke(sslSocket, null);
            if (bArr == null) {
                return null;
            }
            Charset charset = StandardCharsets.UTF_8;
            kotlin.jvm.internal.m.e(charset, "StandardCharsets.UTF_8");
            return new String(bArr, charset);
        } catch (IllegalAccessException e6) {
            throw new AssertionError(e6);
        } catch (NullPointerException e7) {
            if (kotlin.jvm.internal.m.b(e7.getMessage(), "ssl == null")) {
                return null;
            }
            throw e7;
        } catch (InvocationTargetException e8) {
            throw new AssertionError(e8);
        }
    }

    @Override // S5.m
    public void d(SSLSocket sslSocket, String str, List protocols) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.m.f(sslSocket, "sslSocket");
        kotlin.jvm.internal.m.f(protocols, "protocols");
        if (b(sslSocket)) {
            try {
                this.f4442a.invoke(sslSocket, Boolean.TRUE);
                if (str != null) {
                    this.f4443b.invoke(sslSocket, str);
                }
                this.f4445d.invoke(sslSocket, R5.j.f4344c.c(protocols));
            } catch (IllegalAccessException e6) {
                throw new AssertionError(e6);
            } catch (InvocationTargetException e7) {
                throw new AssertionError(e7);
            }
        }
    }
}
