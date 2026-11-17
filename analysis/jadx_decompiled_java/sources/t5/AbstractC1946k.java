package t5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1946k {
    public static final void a(int i6) {
        if (i6 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Expected positive parallelism level, but got " + i6).toString());
    }

    public static final o5.H b(o5.H h6, String str) {
        return str != null ? new u(h6, str) : h6;
    }
}
