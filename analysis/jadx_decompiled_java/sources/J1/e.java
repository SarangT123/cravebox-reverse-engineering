package J1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    private static final e f2628c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f2629a;

    /* renamed from: b, reason: collision with root package name */
    private final long f2630b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f2631a = 0;

        /* renamed from: b, reason: collision with root package name */
        private long f2632b = 0;

        a() {
        }

        public e a() {
            return new e(this.f2631a, this.f2632b);
        }

        public a b(long j6) {
            this.f2631a = j6;
            return this;
        }

        public a c(long j6) {
            this.f2632b = j6;
            return this;
        }
    }

    e(long j6, long j7) {
        this.f2629a = j6;
        this.f2630b = j7;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f2629a;
    }

    public long b() {
        return this.f2630b;
    }
}
