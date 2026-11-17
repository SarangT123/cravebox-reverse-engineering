package N1;

import O1.InterfaceC0354d;
import P1.a;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f3423a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0354d f3424b;

    /* renamed from: c, reason: collision with root package name */
    private final x f3425c;

    /* renamed from: d, reason: collision with root package name */
    private final P1.a f3426d;

    v(Executor executor, InterfaceC0354d interfaceC0354d, x xVar, P1.a aVar) {
        this.f3423a = executor;
        this.f3424b = interfaceC0354d;
        this.f3425c = xVar;
        this.f3426d = aVar;
    }

    public static /* synthetic */ Object a(v vVar) {
        Iterator it = vVar.f3424b.s().iterator();
        while (it.hasNext()) {
            vVar.f3425c.a((G1.p) it.next(), 1);
        }
        return null;
    }

    public void c() {
        this.f3423a.execute(new Runnable() { // from class: N1.t
            @Override // java.lang.Runnable
            public final void run() {
                v vVar = this.f3421m;
                vVar.f3426d.f(new a.InterfaceC0075a() { // from class: N1.u
                    @Override // P1.a.InterfaceC0075a
                    public final Object execute() {
                        return v.a(vVar);
                    }
                });
            }
        });
    }
}
