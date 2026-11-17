package o5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class z0 {

    /* renamed from: a, reason: collision with root package name */
    private static final t5.C f16840a = new t5.C("COMPLETING_ALREADY");

    /* renamed from: b, reason: collision with root package name */
    public static final t5.C f16841b = new t5.C("COMPLETING_WAITING_CHILDREN");

    /* renamed from: c, reason: collision with root package name */
    private static final t5.C f16842c = new t5.C("COMPLETING_RETRY");

    /* renamed from: d, reason: collision with root package name */
    private static final t5.C f16843d = new t5.C("TOO_LATE_TO_CANCEL");

    /* renamed from: e, reason: collision with root package name */
    private static final t5.C f16844e = new t5.C("SEALED");

    /* renamed from: f, reason: collision with root package name */
    private static final C1756c0 f16845f = new C1756c0(false);

    /* renamed from: g, reason: collision with root package name */
    private static final C1756c0 f16846g = new C1756c0(true);

    public static final Object g(Object obj) {
        return obj instanceof InterfaceC1782p0 ? new C1784q0((InterfaceC1782p0) obj) : obj;
    }

    public static final Object h(Object obj) {
        InterfaceC1782p0 interfaceC1782p0;
        C1784q0 c1784q0 = obj instanceof C1784q0 ? (C1784q0) obj : null;
        return (c1784q0 == null || (interfaceC1782p0 = c1784q0.f16814a) == null) ? obj : interfaceC1782p0;
    }
}
