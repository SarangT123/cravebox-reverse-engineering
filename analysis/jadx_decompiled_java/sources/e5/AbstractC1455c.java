package e5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1455c {
    public static final void a(AutoCloseable autoCloseable, Throwable th) throws Exception {
        if (autoCloseable != null) {
            if (th == null) {
                AbstractC1453a.a(autoCloseable);
                return;
            }
            try {
                AbstractC1453a.a(autoCloseable);
            } catch (Throwable th2) {
                S4.a.a(th, th2);
            }
        }
    }
}
