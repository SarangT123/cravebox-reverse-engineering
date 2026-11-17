package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class N0 {

    /* renamed from: a, reason: collision with root package name */
    public static final N0 f16765a = new N0();

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f16766b = t5.K.a(new t5.C("ThreadLocalEventLoop"));

    private N0() {
    }

    public final AbstractC1758d0 a() {
        return (AbstractC1758d0) f16766b.get();
    }

    public final AbstractC1758d0 b() {
        ThreadLocal threadLocal = f16766b;
        AbstractC1758d0 abstractC1758d0 = (AbstractC1758d0) threadLocal.get();
        if (abstractC1758d0 != null) {
            return abstractC1758d0;
        }
        AbstractC1758d0 abstractC1758d0A = AbstractC1764g0.a();
        threadLocal.set(abstractC1758d0A);
        return abstractC1758d0A;
    }

    public final void c() {
        f16766b.set(null);
    }

    public final void d(AbstractC1758d0 abstractC1758d0) {
        f16766b.set(abstractC1758d0);
    }
}
