package H0;

import Q0.b;
import Q0.e;
import Q0.i;
import Q0.j;
import Q0.n;
import com.facebook.drawee.drawable.F;
import e1.l;
import java.io.Closeable;
import x0.InterfaceC2037b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b extends Q0.a implements Closeable, F {

    /* renamed from: o, reason: collision with root package name */
    private final InterfaceC2037b f1818o;

    /* renamed from: p, reason: collision with root package name */
    private final j f1819p;

    /* renamed from: q, reason: collision with root package name */
    private final i f1820q;

    /* renamed from: r, reason: collision with root package name */
    private i f1821r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f1822s;

    public b(InterfaceC2037b interfaceC2037b, j jVar, i iVar) {
        this(interfaceC2037b, jVar, iVar, true);
    }

    private void F(j jVar, long j6) {
        jVar.R(false);
        jVar.L(j6);
        V(jVar, n.f3991r);
    }

    private void T(j jVar, e eVar) {
        jVar.H(eVar);
        this.f1820q.a(jVar, eVar);
        i iVar = this.f1821r;
        if (iVar != null) {
            iVar.a(jVar, eVar);
        }
    }

    private void V(j jVar, n nVar) {
        this.f1820q.b(jVar, nVar);
        i iVar = this.f1821r;
        if (iVar != null) {
            iVar.b(jVar, nVar);
        }
    }

    @Override // Q0.a, Q0.b
    /* renamed from: D, reason: merged with bridge method [inline-methods] */
    public void onIntermediateImageSet(String str, l lVar) {
        long jNow = this.f1818o.now();
        j jVar = this.f1819p;
        jVar.C(jNow);
        jVar.B(str);
        jVar.G(lVar);
        T(jVar, e.f3894r);
    }

    public void M(j jVar, long j6) {
        jVar.R(true);
        jVar.Q(j6);
        V(jVar, n.f3990q);
    }

    public void R() {
        this.f1819p.w();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        R();
    }

    @Override // com.facebook.drawee.drawable.F
    public void f(boolean z6) {
        if (z6) {
            M(this.f1819p, this.f1818o.now());
        } else {
            F(this.f1819p, this.f1818o.now());
        }
    }

    @Override // Q0.a, Q0.b
    public void i(String str, Throwable th, b.a aVar) {
        long jNow = this.f1818o.now();
        j jVar = this.f1819p;
        jVar.F(aVar);
        jVar.z(jNow);
        jVar.B(str);
        jVar.E(th);
        T(jVar, e.f3896t);
        F(jVar, jNow);
    }

    @Override // Q0.a, Q0.b
    public void k(String str, b.a aVar) {
        long jNow = this.f1818o.now();
        j jVar = this.f1819p;
        jVar.F(aVar);
        jVar.B(str);
        T(jVar, e.f3898v);
        if (this.f1822s) {
            F(jVar, jNow);
        }
    }

    @Override // Q0.a, Q0.b
    public void t(String str, Object obj, b.a aVar) {
        long jNow = this.f1818o.now();
        j jVar = this.f1819p;
        jVar.x();
        jVar.D(jNow);
        jVar.B(str);
        jVar.y(obj);
        jVar.F(aVar);
        T(jVar, e.f3893q);
        if (this.f1822s) {
            M(jVar, jNow);
        }
    }

    @Override // Q0.a, Q0.b
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public void h(String str, l lVar, b.a aVar) {
        long jNow = this.f1818o.now();
        j jVar = this.f1819p;
        jVar.F(aVar);
        jVar.A(jNow);
        jVar.J(jNow);
        jVar.B(str);
        jVar.G(lVar);
        T(jVar, e.f3895s);
    }

    public b(InterfaceC2037b interfaceC2037b, j jVar, i iVar, boolean z6) {
        this.f1821r = null;
        this.f1818o = interfaceC2037b;
        this.f1819p = jVar;
        this.f1820q = iVar;
        this.f1822s = z6;
    }

    @Override // com.facebook.drawee.drawable.F
    public void onDraw() {
    }
}
