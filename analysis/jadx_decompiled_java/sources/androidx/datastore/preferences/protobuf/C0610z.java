package androidx.datastore.preferences.protobuf;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0610z implements X {

    /* renamed from: b, reason: collision with root package name */
    private static final G f8623b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final G f8624a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.z$a */
    class a implements G {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.G
        public F a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.G
        public boolean b(Class cls) {
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.z$b */
    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8625a;

        static {
            int[] iArr = new int[Q.values().length];
            f8625a = iArr;
            try {
                iArr[Q.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.z$c */
    private static class c implements G {

        /* renamed from: a, reason: collision with root package name */
        private G[] f8626a;

        c(G... gArr) {
            this.f8626a = gArr;
        }

        @Override // androidx.datastore.preferences.protobuf.G
        public F a(Class cls) {
            for (G g6 : this.f8626a) {
                if (g6.b(cls)) {
                    return g6.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.G
        public boolean b(Class cls) {
            for (G g6 : this.f8626a) {
                if (g6.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C0610z() {
        this(c());
    }

    private static boolean b(F f6) {
        return b.f8625a[f6.c().ordinal()] != 1;
    }

    private static G c() {
        return new c(r.c(), d());
    }

    private static G d() {
        if (S.f8358d) {
            return f8623b;
        }
        try {
            return (G) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f8623b;
        }
    }

    private static W e(Class cls, F f6) {
        if (f(cls)) {
            return K.N(cls, f6, O.b(), AbstractC0609y.b(), Y.K(), b(f6) ? AbstractC0600o.b() : null, E.b());
        }
        M mA = O.a();
        AbstractC0598m abstractC0598mA = null;
        InterfaceC0607w interfaceC0607wA = AbstractC0609y.a();
        c0 c0VarJ = Y.J();
        if (b(f6)) {
            abstractC0598mA = AbstractC0600o.a();
        }
        return K.N(cls, f6, mA, interfaceC0607wA, c0VarJ, abstractC0598mA, E.a());
    }

    private static boolean f(Class cls) {
        return S.f8358d || AbstractC0603s.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public W a(Class cls) {
        Y.G(cls);
        F fA = this.f8624a.a(cls);
        return fA.a() ? f(cls) ? L.l(Y.K(), AbstractC0600o.b(), fA.b()) : L.l(Y.J(), AbstractC0600o.a(), fA.b()) : e(cls, fA);
    }

    private C0610z(G g6) {
        this.f8624a = (G) AbstractC0604t.b(g6, "messageInfoFactory");
    }
}
