package m4;

import d4.AbstractC1388G;
import d4.C1386E;
import java.util.concurrent.TimeUnit;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class r extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final C1694F f16472m;

    /* renamed from: n, reason: collision with root package name */
    final u4.l f16473n;

    /* renamed from: o, reason: collision with root package name */
    final u4.l f16474o;

    /* renamed from: p, reason: collision with root package name */
    private final w f16475p;

    /* renamed from: q, reason: collision with root package name */
    private final u4.r f16476q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC2053e {
        a() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Long l6) {
            return Boolean.valueOf(l6.longValue() == 0);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements InterfaceC2055g {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ w f16477m;

        b(w wVar) {
            this.f16477m = wVar;
        }

        @Override // x4.InterfaceC2055g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(Long l6) {
            return !this.f16477m.b();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements InterfaceC2053e {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ u4.l f16478m;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements InterfaceC2053e {
            a() {
            }

            @Override // x4.InterfaceC2053e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AbstractC1388G.a apply(Boolean bool) {
                return bool.booleanValue() ? AbstractC1388G.a.READY : AbstractC1388G.a.LOCATION_SERVICES_NOT_ENABLED;
            }
        }

        c(u4.l lVar) {
            this.f16478m = lVar;
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public u4.l apply(C1386E.b bVar) {
            return bVar != C1386E.b.f15095c ? u4.l.T(AbstractC1388G.a.BLUETOOTH_NOT_ENABLED) : this.f16478m.U(new a());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d implements InterfaceC2053e {
        d() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public u4.l apply(Boolean bool) {
            r rVar = r.this;
            u4.l lVarT = r.G0(rVar.f16472m, rVar.f16473n, rVar.f16474o).t();
            return bool.booleanValue() ? lVarT.i0(1L) : lVarT;
        }
    }

    protected r(C1694F c1694f, u4.l lVar, u4.l lVar2, w wVar, u4.r rVar) {
        this.f16472m = c1694f;
        this.f16473n = lVar;
        this.f16474o = lVar2;
        this.f16475p = wVar;
        this.f16476q = rVar;
    }

    static u4.l G0(C1694F c1694f, u4.l lVar, u4.l lVar2) {
        return lVar.j0(c1694f.c() ? C1386E.b.f15095c : C1386E.b.f15096d).q0(new c(lVar2));
    }

    private static u4.s H0(w wVar, u4.r rVar) {
        return u4.l.S(0L, 1L, TimeUnit.SECONDS, rVar).w0(new b(wVar)).m().v(new a());
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        if (this.f16472m.b()) {
            H0(this.f16475p, this.f16476q).s(new d()).a(qVar);
        } else {
            qVar.c(v4.d.b());
            qVar.b();
        }
    }
}
