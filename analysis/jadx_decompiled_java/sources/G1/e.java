package G1;

import G1.v;
import O1.C0357g;
import O1.C0358h;
import O1.C0359i;
import O1.C0360j;
import O1.InterfaceC0354d;
import O1.N;
import O1.X;
import android.content.Context;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class e {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b implements v.a {

        /* renamed from: a, reason: collision with root package name */
        private Context f1340a;

        private b() {
        }

        @Override // G1.v.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public b a(Context context) {
            this.f1340a = (Context) I1.d.b(context);
            return this;
        }

        @Override // G1.v.a
        public v build() {
            I1.d.a(this.f1340a, Context.class);
            return new c(this.f1340a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c extends v {

        /* renamed from: m, reason: collision with root package name */
        private final c f1341m;

        /* renamed from: n, reason: collision with root package name */
        private Provider f1342n;

        /* renamed from: o, reason: collision with root package name */
        private Provider f1343o;

        /* renamed from: p, reason: collision with root package name */
        private Provider f1344p;

        /* renamed from: q, reason: collision with root package name */
        private Provider f1345q;

        /* renamed from: r, reason: collision with root package name */
        private Provider f1346r;

        /* renamed from: s, reason: collision with root package name */
        private Provider f1347s;

        /* renamed from: t, reason: collision with root package name */
        private Provider f1348t;

        /* renamed from: u, reason: collision with root package name */
        private Provider f1349u;

        /* renamed from: v, reason: collision with root package name */
        private Provider f1350v;

        /* renamed from: w, reason: collision with root package name */
        private Provider f1351w;

        /* renamed from: x, reason: collision with root package name */
        private Provider f1352x;

        /* renamed from: y, reason: collision with root package name */
        private Provider f1353y;

        /* renamed from: z, reason: collision with root package name */
        private Provider f1354z;

        private void i(Context context) {
            this.f1342n = I1.a.a(k.a());
            I1.b bVarA = I1.c.a(context);
            this.f1343o = bVarA;
            H1.j jVarA = H1.j.a(bVarA, Q1.c.a(), Q1.d.a());
            this.f1344p = jVarA;
            this.f1345q = I1.a.a(H1.l.a(this.f1343o, jVarA));
            this.f1346r = X.a(this.f1343o, C0357g.a(), C0359i.a());
            this.f1347s = I1.a.a(C0358h.a(this.f1343o));
            this.f1348t = I1.a.a(N.a(Q1.c.a(), Q1.d.a(), C0360j.a(), this.f1346r, this.f1347s));
            M1.g gVarB = M1.g.b(Q1.c.a());
            this.f1349u = gVarB;
            M1.i iVarA = M1.i.a(this.f1343o, this.f1348t, gVarB, Q1.d.a());
            this.f1350v = iVarA;
            Provider provider = this.f1342n;
            Provider provider2 = this.f1345q;
            Provider provider3 = this.f1348t;
            this.f1351w = M1.d.a(provider, provider2, iVarA, provider3, provider3);
            Provider provider4 = this.f1343o;
            Provider provider5 = this.f1345q;
            Provider provider6 = this.f1348t;
            this.f1352x = N1.s.a(provider4, provider5, provider6, this.f1350v, this.f1342n, provider6, Q1.c.a(), Q1.d.a(), this.f1348t);
            Provider provider7 = this.f1342n;
            Provider provider8 = this.f1348t;
            this.f1353y = N1.w.a(provider7, provider8, this.f1350v, provider8);
            this.f1354z = I1.a.a(w.a(Q1.c.a(), Q1.d.a(), this.f1351w, this.f1352x, this.f1353y));
        }

        @Override // G1.v
        InterfaceC0354d f() {
            return (InterfaceC0354d) this.f1348t.get();
        }

        @Override // G1.v
        u h() {
            return (u) this.f1354z.get();
        }

        private c(Context context) {
            this.f1341m = this;
            i(context);
        }
    }

    public static v.a a() {
        return new b();
    }
}
