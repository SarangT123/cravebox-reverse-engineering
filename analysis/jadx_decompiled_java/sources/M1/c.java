package M1;

import E1.k;
import G1.p;
import G1.u;
import H1.m;
import N1.x;
import O1.InterfaceC0354d;
import P1.a;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c implements e {

    /* renamed from: f, reason: collision with root package name */
    private static final Logger f3206f = Logger.getLogger(u.class.getName());

    /* renamed from: a, reason: collision with root package name */
    private final x f3207a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f3208b;

    /* renamed from: c, reason: collision with root package name */
    private final H1.e f3209c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC0354d f3210d;

    /* renamed from: e, reason: collision with root package name */
    private final P1.a f3211e;

    public c(Executor executor, H1.e eVar, x xVar, InterfaceC0354d interfaceC0354d, P1.a aVar) {
        this.f3208b = executor;
        this.f3209c = eVar;
        this.f3207a = xVar;
        this.f3210d = interfaceC0354d;
        this.f3211e = aVar;
    }

    public static /* synthetic */ Object b(c cVar, p pVar, G1.i iVar) {
        cVar.f3210d.f0(pVar, iVar);
        cVar.f3207a.a(pVar, 1);
        return null;
    }

    public static /* synthetic */ void c(final c cVar, final p pVar, k kVar, G1.i iVar) {
        cVar.getClass();
        try {
            m mVarA = cVar.f3209c.a(pVar.b());
            if (mVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", pVar.b());
                f3206f.warning(str);
                kVar.a(new IllegalArgumentException(str));
            } else {
                final G1.i iVarB = mVarA.b(iVar);
                cVar.f3211e.f(new a.InterfaceC0075a() { // from class: M1.b
                    @Override // P1.a.InterfaceC0075a
                    public final Object execute() {
                        return c.b(this.f3203a, pVar, iVarB);
                    }
                });
                kVar.a(null);
            }
        } catch (Exception e6) {
            f3206f.warning("Error scheduling event " + e6.getMessage());
            kVar.a(e6);
        }
    }

    @Override // M1.e
    public void a(final p pVar, final G1.i iVar, final k kVar) {
        this.f3208b.execute(new Runnable() { // from class: M1.a
            @Override // java.lang.Runnable
            public final void run() {
                c.c(this.f3199m, pVar, kVar, iVar);
            }
        });
    }
}
