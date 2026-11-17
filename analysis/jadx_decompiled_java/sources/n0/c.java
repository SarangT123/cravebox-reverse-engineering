package n0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c implements b {

    /* renamed from: a, reason: collision with root package name */
    private static c f16614a;

    private c() {
    }

    public static synchronized c b() {
        try {
            if (f16614a == null) {
                f16614a = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16614a;
    }

    @Override // n0.b
    public void a(InterfaceC1720a interfaceC1720a) {
    }
}
