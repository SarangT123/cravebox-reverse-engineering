package J1;

import n3.InterfaceC1726c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    private static final c f2609c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final long f2610a;

    /* renamed from: b, reason: collision with root package name */
    private final b f2611b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private long f2612a = 0;

        /* renamed from: b, reason: collision with root package name */
        private b f2613b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f2612a, this.f2613b);
        }

        public a b(long j6) {
            this.f2612a = j6;
            return this;
        }

        public a c(b bVar) {
            this.f2613b = bVar;
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum b implements InterfaceC1726c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* renamed from: m, reason: collision with root package name */
        private final int f2622m;

        b(int i6) {
            this.f2622m = i6;
        }

        @Override // n3.InterfaceC1726c
        public int c() {
            return this.f2622m;
        }
    }

    c(long j6, b bVar) {
        this.f2610a = j6;
        this.f2611b = bVar;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f2610a;
    }

    public b b() {
        return this.f2611b;
    }
}
