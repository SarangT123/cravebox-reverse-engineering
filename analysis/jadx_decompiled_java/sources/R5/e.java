package R5;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e extends j {

    /* renamed from: i, reason: collision with root package name */
    public static final b f4328i = new b(null);

    /* renamed from: d, reason: collision with root package name */
    private final Method f4329d;

    /* renamed from: e, reason: collision with root package name */
    private final Method f4330e;

    /* renamed from: f, reason: collision with root package name */
    private final Method f4331f;

    /* renamed from: g, reason: collision with root package name */
    private final Class f4332g;

    /* renamed from: h, reason: collision with root package name */
    private final Class f4333h;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4334a;

        /* renamed from: b, reason: collision with root package name */
        private String f4335b;

        /* renamed from: c, reason: collision with root package name */
        private final List f4336c;

        public a(List protocols) {
            m.f(protocols, "protocols");
            this.f4336c = protocols;
        }

        public final String a() {
            return this.f4335b;
        }

        public final boolean b() {
            return this.f4334a;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object proxy, Method method, Object[] objArr) {
            m.f(proxy, "proxy");
            m.f(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (m.b(name, "supports") && m.b(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (m.b(name, "unsupported") && m.b(Void.TYPE, returnType)) {
                this.f4334a = true;
                return null;
            }
            if (m.b(name, "protocols") && objArr.length == 0) {
                return this.f4336c;
            }
            if ((m.b(name, "selectProtocol") || m.b(name, "select")) && m.b(String.class, returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    if (obj == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
                    }
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i6 = 0;
                        while (true) {
                            Object obj2 = list.get(i6);
                            if (obj2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                            }
                            String str = (String) obj2;
                            if (!this.f4336c.contains(str)) {
                                if (i6 == size) {
                                    break;
                                }
                                i6++;
                            } else {
                                this.f4335b = str;
                                return str;
                            }
                        }
                    }
                    String str2 = (String) this.f4336c.get(0);
                    this.f4335b = str2;
                    return str2;
                }
            }
            if ((!m.b(name, "protocolSelected") && !m.b(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            if (obj3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
            this.f4335b = (String) obj3;
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public final j a() {
            String jvmVersion = System.getProperty("java.specification.version", "unknown");
            try {
                m.e(jvmVersion, "jvmVersion");
                if (Integer.parseInt(jvmVersion) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                Method getMethod = cls.getMethod("get", SSLSocket.class);
                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                m.e(putMethod, "putMethod");
                m.e(getMethod, "getMethod");
                m.e(removeMethod, "removeMethod");
                m.e(clientProviderClass, "clientProviderClass");
                m.e(serverProviderClass, "serverProviderClass");
                return new e(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public e(Method putMethod, Method getMethod, Method removeMethod, Class clientProviderClass, Class serverProviderClass) {
        m.f(putMethod, "putMethod");
        m.f(getMethod, "getMethod");
        m.f(removeMethod, "removeMethod");
        m.f(clientProviderClass, "clientProviderClass");
        m.f(serverProviderClass, "serverProviderClass");
        this.f4329d = putMethod;
        this.f4330e = getMethod;
        this.f4331f = removeMethod;
        this.f4332g = clientProviderClass;
        this.f4333h = serverProviderClass;
    }

    @Override // R5.j
    public void b(SSLSocket sslSocket) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(sslSocket, "sslSocket");
        try {
            this.f4331f.invoke(null, sslSocket);
        } catch (IllegalAccessException e6) {
            throw new AssertionError("failed to remove ALPN", e6);
        } catch (InvocationTargetException e7) {
            throw new AssertionError("failed to remove ALPN", e7);
        }
    }

    @Override // R5.j
    public void e(SSLSocket sslSocket, String str, List protocols) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(sslSocket, "sslSocket");
        m.f(protocols, "protocols");
        try {
            this.f4329d.invoke(null, sslSocket, Proxy.newProxyInstance(j.class.getClassLoader(), new Class[]{this.f4332g, this.f4333h}, new a(j.f4344c.b(protocols))));
        } catch (IllegalAccessException e6) {
            throw new AssertionError("failed to set ALPN", e6);
        } catch (InvocationTargetException e7) {
            throw new AssertionError("failed to set ALPN", e7);
        }
    }

    @Override // R5.j
    public String h(SSLSocket sslSocket) throws IllegalArgumentException {
        m.f(sslSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f4330e.invoke(null, sslSocket));
            if (invocationHandler == null) {
                throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            }
            a aVar = (a) invocationHandler;
            if (!aVar.b() && aVar.a() == null) {
                j.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                return null;
            }
            if (aVar.b()) {
                return null;
            }
            return aVar.a();
        } catch (IllegalAccessException e6) {
            throw new AssertionError("failed to get ALPN selected protocol", e6);
        } catch (InvocationTargetException e7) {
            throw new AssertionError("failed to get ALPN selected protocol", e7);
        }
    }
}
