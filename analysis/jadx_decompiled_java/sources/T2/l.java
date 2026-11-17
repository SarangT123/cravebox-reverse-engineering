package T2;

import Y2.p;
import r3.InterfaceC1867a;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1867a f4500a;

    public l(InterfaceC1867a interfaceC1867a) {
        this.f4500a = interfaceC1867a;
    }

    public static /* synthetic */ void a(e eVar, InterfaceC1868b interfaceC1868b) {
        ((C3.a) interfaceC1868b.get()).a("firebase", eVar);
        g.f().b("Registering RemoteConfig Rollouts subscriber");
    }

    public void b(p pVar) {
        if (pVar == null) {
            g.f().k("Didn't successfully register with UserMetadata for rollouts listener");
        } else {
            final e eVar = new e(pVar);
            this.f4500a.a(new InterfaceC1867a.InterfaceC0255a() { // from class: T2.k
                @Override // r3.InterfaceC1867a.InterfaceC0255a
                public final void a(InterfaceC1868b interfaceC1868b) {
                    l.a(eVar, interfaceC1868b);
                }
            });
        }
    }
}
