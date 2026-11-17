package J1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    private static final f f2633c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f2634a;

    /* renamed from: b, reason: collision with root package name */
    private final long f2635b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f2636a = 0;

        /* renamed from: b, reason: collision with root package name */
        private long f2637b = 0;

        a() {
        }

        public f a() {
            return new f(this.f2636a, this.f2637b);
        }

        public a b(long j6) {
            this.f2637b = j6;
            return this;
        }

        public a c(long j6) {
            this.f2636a = j6;
            return this;
        }
    }

    f(long j6, long j7) {
        this.f2634a = j6;
        this.f2635b = j7;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f2635b;
    }

    public long b() {
        return this.f2634a;
    }
}
