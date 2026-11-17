package S5;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n extends h {

    /* renamed from: j, reason: collision with root package name */
    public static final a f4458j = new a(null);

    /* renamed from: h, reason: collision with root package name */
    private final Class f4459h;

    /* renamed from: i, reason: collision with root package name */
    private final Class f4460i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public static /* synthetic */ m b(a aVar, String str, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        public final m a(String packageName) throws ClassNotFoundException {
            kotlin.jvm.internal.m.f(packageName, "packageName");
            try {
                Class<?> cls = Class.forName(packageName + ".OpenSSLSocketImpl");
                Class<?> cls2 = Class.forName(packageName + ".OpenSSLSocketFactoryImpl");
                Class<?> paramsClass = Class.forName(packageName + ".SSLParametersImpl");
                kotlin.jvm.internal.m.e(paramsClass, "paramsClass");
                return new n(cls, cls2, paramsClass);
            } catch (Exception e6) {
                R5.j.f4344c.g().k("unable to load android socket classes", 5, e6);
                return null;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Class sslSocketClass, Class sslSocketFactoryClass, Class paramClass) {
        super(sslSocketClass);
        kotlin.jvm.internal.m.f(sslSocketClass, "sslSocketClass");
        kotlin.jvm.internal.m.f(sslSocketFactoryClass, "sslSocketFactoryClass");
        kotlin.jvm.internal.m.f(paramClass, "paramClass");
        this.f4459h = sslSocketFactoryClass;
        this.f4460i = paramClass;
    }
}
