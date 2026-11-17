package u2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum G {
    GOOGLE_ANALYTICS(0),
    GOOGLE_SIGNAL(1),
    SGTM(2),
    SGTM_CLIENT(3),
    GOOGLE_SIGNAL_PENDING(4),
    UNKNOWN(99);


    /* renamed from: m, reason: collision with root package name */
    private final int f17451m;

    G(int i6) {
        this.f17451m = i6;
    }

    public static G e(int i6) {
        for (G g6 : values()) {
            if (g6.f17451m == i6) {
                return g6;
            }
        }
        return UNKNOWN;
    }

    public final int a() {
        return this.f17451m;
    }
}
