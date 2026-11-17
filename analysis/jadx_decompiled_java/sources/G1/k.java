package G1;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k implements I1.b {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final k f1357a = new k();
    }

    public static k a() {
        return a.f1357a;
    }

    public static Executor b() {
        return (Executor) I1.d.d(j.a());
    }

    @Override // javax.inject.Provider
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
