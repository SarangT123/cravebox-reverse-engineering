package S4;

import S4.k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l {
    public static final Object a(Throwable exception) {
        kotlin.jvm.internal.m.f(exception, "exception");
        return new k.b(exception);
    }

    public static final void b(Object obj) {
        if (obj instanceof k.b) {
            throw ((k.b) obj).f4418m;
        }
    }
}
