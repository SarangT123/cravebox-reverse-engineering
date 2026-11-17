package k0;

import k0.InterfaceC1619a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g implements InterfaceC1619a {

    /* renamed from: a, reason: collision with root package name */
    private static g f16029a;

    private g() {
    }

    public static synchronized g b() {
        try {
            if (f16029a == null) {
                f16029a = new g();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f16029a;
    }

    @Override // k0.InterfaceC1619a
    public void a(InterfaceC1619a.EnumC0239a enumC0239a, Class cls, String str, Throwable th) {
    }
}
