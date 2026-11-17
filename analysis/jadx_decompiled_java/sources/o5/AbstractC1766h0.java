package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1766h0 {

    /* renamed from: a, reason: collision with root package name */
    private static final t5.C f16798a = new t5.C("REMOVED_TASK");

    /* renamed from: b, reason: collision with root package name */
    private static final t5.C f16799b = new t5.C("CLOSED_EMPTY");

    public static final long c(long j6) {
        if (j6 <= 0) {
            return 0L;
        }
        if (j6 >= 9223372036854L) {
            return Long.MAX_VALUE;
        }
        return j6 * 1000000;
    }
}
