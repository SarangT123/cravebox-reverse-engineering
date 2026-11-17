package A3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    private final long f68a;

    /* renamed from: b, reason: collision with root package name */
    private final long f69b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private long f70a = 60;

        /* renamed from: b, reason: collision with root package name */
        private long f71b = com.google.firebase.remoteconfig.internal.m.f14033j;

        public q c() {
            return new q(this);
        }

        public b d(long j6) {
            if (j6 < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j6)));
            }
            this.f70a = j6;
            return this;
        }

        public b e(long j6) {
            if (j6 >= 0) {
                this.f71b = j6;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j6 + " is an invalid argument");
        }
    }

    public long a() {
        return this.f68a;
    }

    public long b() {
        return this.f69b;
    }

    private q(b bVar) {
        this.f68a = bVar.f70a;
        this.f69b = bVar.f71b;
    }
}
