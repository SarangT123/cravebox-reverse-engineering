package L2;

import I2.e;
import M2.a;
import androidx.appcompat.app.y;
import c2.AbstractC0733p;
import com.google.firebase.FirebaseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import r3.InterfaceC1868b;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;
import y2.InterfaceC2117c;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h extends I2.e {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f2967a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1868b f2968b;

    /* renamed from: c, reason: collision with root package name */
    private final List f2969c;

    /* renamed from: d, reason: collision with root package name */
    private final List f2970d;

    /* renamed from: e, reason: collision with root package name */
    private final p f2971e;

    /* renamed from: f, reason: collision with root package name */
    private final q f2972f;

    /* renamed from: g, reason: collision with root package name */
    private final Executor f2973g;

    /* renamed from: h, reason: collision with root package name */
    private final Executor f2974h;

    /* renamed from: i, reason: collision with root package name */
    private final Executor f2975i;

    /* renamed from: j, reason: collision with root package name */
    private final AbstractC2124j f2976j;

    /* renamed from: k, reason: collision with root package name */
    private final M2.a f2977k;

    /* renamed from: l, reason: collision with root package name */
    private I2.b f2978l;

    /* renamed from: m, reason: collision with root package name */
    private I2.a f2979m;

    /* renamed from: n, reason: collision with root package name */
    private I2.c f2980n;

    /* renamed from: o, reason: collision with root package name */
    private AbstractC2124j f2981o;

    public h(com.google.firebase.f fVar, InterfaceC1868b interfaceC1868b, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService) {
        AbstractC0733p.l(fVar);
        AbstractC0733p.l(interfaceC1868b);
        this.f2967a = fVar;
        this.f2968b = interfaceC1868b;
        this.f2969c = new ArrayList();
        this.f2970d = new ArrayList();
        this.f2971e = new p(fVar.m(), fVar.s());
        this.f2972f = new q(fVar.m(), this, executor2, scheduledExecutorService);
        this.f2973g = executor;
        this.f2974h = executor2;
        this.f2975i = executor3;
        this.f2976j = q(executor3);
        this.f2977k = new a.C0067a();
    }

    public static /* synthetic */ AbstractC2124j j(h hVar, I2.c cVar) {
        hVar.s(cVar);
        Iterator it = hVar.f2970d.iterator();
        while (it.hasNext()) {
            ((e.a) it.next()).a(cVar);
        }
        c.a(cVar);
        Iterator it2 = hVar.f2969c.iterator();
        if (!it2.hasNext()) {
            return AbstractC2127m.e(cVar);
        }
        y.a(it2.next());
        throw null;
    }

    public static /* synthetic */ AbstractC2124j k(h hVar, boolean z6, AbstractC2124j abstractC2124j) {
        if (!z6 && hVar.o()) {
            return AbstractC2127m.e(hVar.f2980n);
        }
        if (hVar.f2979m == null) {
            return AbstractC2127m.d(new FirebaseException("No AppCheckProvider installed."));
        }
        AbstractC2124j abstractC2124j2 = hVar.f2981o;
        if (abstractC2124j2 == null || abstractC2124j2.m() || hVar.f2981o.l()) {
            hVar.f2981o = hVar.m();
        }
        return hVar.f2981o;
    }

    public static /* synthetic */ void l(h hVar, C2125k c2125k) {
        I2.c cVarC = hVar.f2971e.c();
        if (cVarC != null) {
            hVar.r(cVarC);
        }
        c2125k.c(null);
    }

    private boolean o() {
        I2.c cVar = this.f2980n;
        return cVar != null && cVar.a() - this.f2977k.a() > 300000;
    }

    private AbstractC2124j q(Executor executor) {
        final C2125k c2125k = new C2125k();
        executor.execute(new Runnable() { // from class: L2.d
            @Override // java.lang.Runnable
            public final void run() {
                h.l(this.f2960m, c2125k);
            }
        });
        return c2125k.a();
    }

    private void s(final I2.c cVar) {
        this.f2975i.execute(new Runnable() { // from class: L2.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f2965m.f2971e.d(cVar);
            }
        });
        r(cVar);
        this.f2972f.d(cVar);
    }

    @Override // I2.e
    public void a(e.a aVar) {
        AbstractC0733p.l(aVar);
        this.f2970d.add(aVar);
        this.f2972f.e(this.f2969c.size() + this.f2970d.size());
        if (o()) {
            aVar.a(this.f2980n);
        }
    }

    @Override // I2.e
    public AbstractC2124j b(final boolean z6) {
        return this.f2976j.h(this.f2974h, new InterfaceC2117c() { // from class: L2.e
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                return h.k(this.f2962a, z6, abstractC2124j);
            }
        });
    }

    @Override // I2.e
    public AbstractC2124j e() {
        I2.a aVar = this.f2979m;
        return aVar == null ? AbstractC2127m.d(new FirebaseException("No AppCheckProvider installed.")) : aVar.a();
    }

    @Override // I2.e
    public void f(I2.b bVar) {
        p(bVar, this.f2967a.x());
    }

    @Override // I2.e
    public void g(e.a aVar) {
        AbstractC0733p.l(aVar);
        this.f2970d.remove(aVar);
        this.f2972f.e(this.f2969c.size() + this.f2970d.size());
    }

    @Override // I2.e
    public void h(boolean z6) {
        this.f2972f.f(z6);
    }

    AbstractC2124j m() {
        return this.f2979m.a().o(this.f2973g, new InterfaceC2123i() { // from class: L2.f
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return h.j(this.f2964a, (I2.c) obj);
            }
        });
    }

    InterfaceC1868b n() {
        return this.f2968b;
    }

    public void p(I2.b bVar, boolean z6) {
        AbstractC0733p.l(bVar);
        this.f2978l = bVar;
        this.f2979m = bVar.a(this.f2967a);
        this.f2972f.f(z6);
    }

    void r(I2.c cVar) {
        this.f2980n = cVar;
    }
}
