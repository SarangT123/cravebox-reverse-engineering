package G1;

import G1.i;
import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class u implements t {

    /* renamed from: e, reason: collision with root package name */
    private static volatile v f1369e;

    /* renamed from: a, reason: collision with root package name */
    private final Q1.a f1370a;

    /* renamed from: b, reason: collision with root package name */
    private final Q1.a f1371b;

    /* renamed from: c, reason: collision with root package name */
    private final M1.e f1372c;

    /* renamed from: d, reason: collision with root package name */
    private final N1.r f1373d;

    u(Q1.a aVar, Q1.a aVar2, M1.e eVar, N1.r rVar, N1.v vVar) {
        this.f1370a = aVar;
        this.f1371b = aVar2;
        this.f1372c = eVar;
        this.f1373d = rVar;
        vVar.c();
    }

    private i b(o oVar) {
        i.a aVarG = i.a().i(this.f1370a.a()).o(this.f1371b.a()).n(oVar.g()).h(new h(oVar.b(), oVar.d())).g(oVar.c().a());
        if (oVar.c().e() != null && oVar.c().e().a() != null) {
            aVarG.l(oVar.c().e().a());
        }
        oVar.c().b();
        return aVarG.d();
    }

    public static u c() {
        v vVar = f1369e;
        if (vVar != null) {
            return vVar.h();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(f fVar) {
        return fVar instanceof g ? Collections.unmodifiableSet(((g) fVar).a()) : Collections.singleton(E1.c.b("proto"));
    }

    public static void f(Context context) {
        if (f1369e == null) {
            synchronized (u.class) {
                try {
                    if (f1369e == null) {
                        f1369e = e.a().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // G1.t
    public void a(o oVar, E1.k kVar) {
        this.f1372c.a(oVar.f().f(oVar.c().d()), b(oVar), kVar);
    }

    public N1.r e() {
        return this.f1373d;
    }

    public E1.j g(f fVar) {
        return new q(d(fVar), p.a().b(fVar.getName()).c(fVar.getExtras()).a(), this);
    }
}
