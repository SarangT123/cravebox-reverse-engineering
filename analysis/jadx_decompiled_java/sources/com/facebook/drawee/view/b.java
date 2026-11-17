package com.facebook.drawee.view;

import I0.c;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.facebook.drawee.drawable.E;
import com.facebook.drawee.drawable.F;
import q0.AbstractC1823i;
import q0.AbstractC1825k;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b implements F {

    /* renamed from: p, reason: collision with root package name */
    private O0.b f10023p;

    /* renamed from: m, reason: collision with root package name */
    private boolean f10020m = false;

    /* renamed from: n, reason: collision with root package name */
    private boolean f10021n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f10022o = true;

    /* renamed from: q, reason: collision with root package name */
    private O0.a f10024q = null;

    /* renamed from: r, reason: collision with root package name */
    private final I0.c f10025r = I0.c.a();

    public b(O0.b bVar) {
        if (bVar != null) {
            q(bVar);
        }
    }

    private void a() {
        if (this.f10020m) {
            return;
        }
        this.f10025r.b(c.a.ON_ATTACH_CONTROLLER);
        this.f10020m = true;
        O0.a aVar = this.f10024q;
        if (aVar == null || aVar.c() == null) {
            return;
        }
        this.f10024q.f();
    }

    private void b() {
        if (this.f10021n && this.f10022o) {
            a();
        } else {
            d();
        }
    }

    public static b c(O0.b bVar, Context context) {
        b bVar2 = new b(bVar);
        bVar2.n(context);
        return bVar2;
    }

    private void d() {
        if (this.f10020m) {
            this.f10025r.b(c.a.ON_DETACH_CONTROLLER);
            this.f10020m = false;
            if (j()) {
                this.f10024q.b();
            }
        }
    }

    private void r(F f6) {
        Object objH = h();
        if (objH instanceof E) {
            ((E) objH).g(f6);
        }
    }

    public O0.a e() {
        return this.f10024q;
    }

    @Override // com.facebook.drawee.drawable.F
    public void f(boolean z6) {
        if (this.f10022o == z6) {
            return;
        }
        this.f10025r.b(z6 ? c.a.ON_DRAWABLE_SHOW : c.a.ON_DRAWABLE_HIDE);
        this.f10022o = z6;
        b();
    }

    public O0.b g() {
        return (O0.b) AbstractC1825k.g(this.f10023p);
    }

    public Drawable h() {
        O0.b bVar = this.f10023p;
        if (bVar == null) {
            return null;
        }
        return bVar.e();
    }

    public boolean i() {
        return this.f10023p != null;
    }

    public boolean j() {
        O0.a aVar = this.f10024q;
        return aVar != null && aVar.c() == this.f10023p;
    }

    public void k() {
        this.f10025r.b(c.a.ON_HOLDER_ATTACH);
        this.f10021n = true;
        b();
    }

    public void l() {
        this.f10025r.b(c.a.ON_HOLDER_DETACH);
        this.f10021n = false;
        b();
    }

    public boolean m(MotionEvent motionEvent) {
        if (j()) {
            return this.f10024q.d(motionEvent);
        }
        return false;
    }

    public void o() {
        p(null);
    }

    @Override // com.facebook.drawee.drawable.F
    public void onDraw() {
        if (this.f10020m) {
            return;
        }
        AbstractC1855a.G(I0.c.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f10024q)), toString());
        this.f10021n = true;
        this.f10022o = true;
        b();
    }

    public void p(O0.a aVar) {
        boolean z6 = this.f10020m;
        if (z6) {
            d();
        }
        if (j()) {
            this.f10025r.b(c.a.ON_CLEAR_OLD_CONTROLLER);
            this.f10024q.g(null);
        }
        this.f10024q = aVar;
        if (aVar != null) {
            this.f10025r.b(c.a.ON_SET_CONTROLLER);
            this.f10024q.g(this.f10023p);
        } else {
            this.f10025r.b(c.a.ON_CLEAR_CONTROLLER);
        }
        if (z6) {
            a();
        }
    }

    public void q(O0.b bVar) {
        this.f10025r.b(c.a.ON_SET_HIERARCHY);
        boolean zJ = j();
        r(null);
        O0.b bVar2 = (O0.b) AbstractC1825k.g(bVar);
        this.f10023p = bVar2;
        Drawable drawableE = bVar2.e();
        f(drawableE == null || drawableE.isVisible());
        r(this);
        if (zJ) {
            this.f10024q.g(bVar);
        }
    }

    public String toString() {
        return AbstractC1823i.b(this).c("controllerAttached", this.f10020m).c("holderAttached", this.f10021n).c("drawableVisible", this.f10022o).b("events", this.f10025r.toString()).toString();
    }

    public void n(Context context) {
    }
}
