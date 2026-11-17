package G0;

import F0.e;
import H0.b;
import Q0.g;
import Q0.i;
import Q0.j;
import Q0.k;
import Q0.n;
import android.graphics.Rect;
import androidx.appcompat.app.y;
import g1.C1478c;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import x0.InterfaceC2037b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a implements i {

    /* renamed from: a, reason: collision with root package name */
    private final e f1274a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2037b f1275b;

    /* renamed from: c, reason: collision with root package name */
    private final j f1276c = new j(k.f3982o);

    /* renamed from: d, reason: collision with root package name */
    private H0.a f1277d;

    /* renamed from: e, reason: collision with root package name */
    private b f1278e;

    /* renamed from: f, reason: collision with root package name */
    private C1478c f1279f;

    /* renamed from: g, reason: collision with root package name */
    private List f1280g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1281h;

    public a(InterfaceC2037b interfaceC2037b, e eVar) {
        this.f1275b = interfaceC2037b;
        this.f1274a = eVar;
    }

    private void h() {
        if (this.f1278e == null) {
            this.f1278e = new b(this.f1275b, this.f1276c, this);
        }
        if (this.f1277d == null) {
            this.f1277d = new H0.a(this.f1275b, this.f1276c);
        }
        if (this.f1279f == null) {
            this.f1279f = new C1478c(this.f1277d);
        }
    }

    @Override // Q0.i
    public void a(j jVar, Q0.e eVar) {
        List list;
        jVar.H(eVar);
        if (!this.f1281h || (list = this.f1280g) == null || list.isEmpty()) {
            return;
        }
        if (eVar == Q0.e.f3895s) {
            d();
        }
        jVar.S();
        Iterator it = this.f1280g.iterator();
        if (it.hasNext()) {
            y.a(it.next());
            throw null;
        }
    }

    @Override // Q0.i
    public void b(j jVar, n nVar) {
        List list;
        if (!this.f1281h || (list = this.f1280g) == null || list.isEmpty()) {
            return;
        }
        jVar.S();
        Iterator it = this.f1280g.iterator();
        if (it.hasNext()) {
            y.a(it.next());
            throw null;
        }
    }

    public void c(g gVar) {
        if (gVar == null) {
            return;
        }
        if (this.f1280g == null) {
            this.f1280g = new CopyOnWriteArrayList();
        }
        this.f1280g.add(gVar);
    }

    public void d() {
        O0.b bVarC = this.f1274a.c();
        if (bVarC == null || bVarC.e() == null) {
            return;
        }
        Rect bounds = bVarC.e().getBounds();
        this.f1276c.N(bounds.width());
        this.f1276c.M(bounds.height());
    }

    public void e() {
        List list = this.f1280g;
        if (list != null) {
            list.clear();
        }
    }

    public void f() {
        e();
        g(false);
        this.f1276c.w();
    }

    public void g(boolean z6) {
        this.f1281h = z6;
        if (!z6) {
            b bVar = this.f1278e;
            if (bVar != null) {
                this.f1274a.T(bVar);
            }
            C1478c c1478c = this.f1279f;
            if (c1478c != null) {
                this.f1274a.z0(c1478c);
                return;
            }
            return;
        }
        h();
        b bVar2 = this.f1278e;
        if (bVar2 != null) {
            this.f1274a.l(bVar2);
        }
        C1478c c1478c2 = this.f1279f;
        if (c1478c2 != null) {
            this.f1274a.j0(c1478c2);
        }
    }
}
