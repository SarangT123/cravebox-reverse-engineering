package M0;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.C0777f;
import com.facebook.drawee.drawable.InterfaceC0774c;
import com.facebook.drawee.drawable.g;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;
import java.util.Iterator;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a implements O0.c {

    /* renamed from: a, reason: collision with root package name */
    private final Drawable f3156a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources f3157b;

    /* renamed from: c, reason: collision with root package name */
    private e f3158c;

    /* renamed from: d, reason: collision with root package name */
    private final d f3159d;

    /* renamed from: e, reason: collision with root package name */
    private final C0777f f3160e;

    /* renamed from: f, reason: collision with root package name */
    private final g f3161f;

    a(b bVar) {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.f3156a = colorDrawable;
        if (k1.b.d()) {
            k1.b.a("GenericDraweeHierarchy()");
        }
        this.f3157b = bVar.p();
        this.f3158c = bVar.s();
        g gVar = new g(colorDrawable);
        this.f3161f = gVar;
        int i6 = 1;
        int size = bVar.j() != null ? bVar.j().size() : 1;
        int i7 = (size == 0 ? 1 : size) + (bVar.m() != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i7 + 6];
        drawableArr[0] = h(bVar.e(), null);
        drawableArr[1] = h(bVar.k(), bVar.l());
        drawableArr[2] = g(gVar, bVar.d(), bVar.c(), bVar.b());
        drawableArr[3] = h(bVar.n(), bVar.o());
        drawableArr[4] = h(bVar.q(), bVar.r());
        drawableArr[5] = h(bVar.h(), bVar.i());
        if (i7 > 0) {
            if (bVar.j() != null) {
                Iterator it = bVar.j().iterator();
                i6 = 0;
                while (it.hasNext()) {
                    drawableArr[i6 + 6] = h((Drawable) it.next(), null);
                    i6++;
                }
            }
            if (bVar.m() != null) {
                drawableArr[i6 + 6] = h(bVar.m(), null);
            }
        }
        C0777f c0777f = new C0777f(drawableArr, false, 2);
        this.f3160e = c0777f;
        c0777f.r(bVar.g());
        d dVar = new d(f.e(c0777f, this.f3158c));
        this.f3159d = dVar;
        dVar.mutate();
        s();
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    private Drawable g(Drawable drawable, q qVar, PointF pointF, ColorFilter colorFilter) {
        drawable.setColorFilter(colorFilter);
        return f.g(drawable, qVar, pointF);
    }

    private Drawable h(Drawable drawable, q qVar) {
        return f.f(f.d(drawable, this.f3158c, this.f3157b), qVar);
    }

    private void i(int i6) {
        if (i6 >= 0) {
            this.f3160e.j(i6);
        }
    }

    private void j() {
        k(1);
        k(2);
        k(3);
        k(4);
        k(5);
    }

    private void k(int i6) {
        if (i6 >= 0) {
            this.f3160e.k(i6);
        }
    }

    private InterfaceC0774c n(int i6) {
        InterfaceC0774c interfaceC0774cC = this.f3160e.c(i6);
        interfaceC0774cC.getDrawable();
        return interfaceC0774cC.getDrawable() instanceof o ? (o) interfaceC0774cC.getDrawable() : interfaceC0774cC;
    }

    private o p(int i6) {
        InterfaceC0774c interfaceC0774cN = n(i6);
        return interfaceC0774cN instanceof o ? (o) interfaceC0774cN : f.k(interfaceC0774cN, q.f9998a);
    }

    private boolean q(int i6) {
        return n(i6) instanceof o;
    }

    private void r() {
        this.f3161f.setDrawable(this.f3156a);
    }

    private void s() {
        C0777f c0777f = this.f3160e;
        if (c0777f != null) {
            c0777f.f();
            this.f3160e.i();
            j();
            i(1);
            this.f3160e.l();
            this.f3160e.h();
        }
    }

    private void u(int i6, Drawable drawable) {
        if (drawable == null) {
            this.f3160e.e(i6, null);
        } else {
            n(i6).setDrawable(f.d(drawable, this.f3158c, this.f3157b));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void x(float f6) {
        Drawable drawableB = this.f3160e.b(3);
        if (drawableB == 0) {
            return;
        }
        if (f6 >= 0.999f) {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).stop();
            }
            k(3);
        } else {
            if (drawableB instanceof Animatable) {
                ((Animatable) drawableB).start();
            }
            i(3);
        }
        drawableB.setLevel(Math.round(f6 * 10000.0f));
    }

    @Override // O0.c
    public void a(Drawable drawable) {
        this.f3159d.i(drawable);
    }

    @Override // O0.c
    public void b(Throwable th) {
        this.f3160e.f();
        j();
        if (this.f3160e.b(4) != null) {
            i(4);
        } else {
            i(1);
        }
        this.f3160e.h();
    }

    @Override // O0.c
    public void c(Throwable th) {
        this.f3160e.f();
        j();
        if (this.f3160e.b(5) != null) {
            i(5);
        } else {
            i(1);
        }
        this.f3160e.h();
    }

    @Override // O0.c
    public void d(float f6, boolean z6) {
        if (this.f3160e.b(3) == null) {
            return;
        }
        this.f3160e.f();
        x(f6);
        if (z6) {
            this.f3160e.l();
        }
        this.f3160e.h();
    }

    @Override // O0.b
    public Drawable e() {
        return this.f3159d;
    }

    @Override // O0.c
    public void f(Drawable drawable, float f6, boolean z6) {
        Drawable drawableD = f.d(drawable, this.f3158c, this.f3157b);
        drawableD.mutate();
        this.f3161f.setDrawable(drawableD);
        this.f3160e.f();
        j();
        i(2);
        x(f6);
        if (z6) {
            this.f3160e.l();
        }
        this.f3160e.h();
    }

    @Override // O0.b
    public Rect getBounds() {
        return this.f3159d.getBounds();
    }

    public PointF l() {
        if (q(2)) {
            return p(2).k();
        }
        return null;
    }

    public q m() {
        if (q(2)) {
            return p(2).l();
        }
        return null;
    }

    public e o() {
        return this.f3158c;
    }

    @Override // O0.c
    public void reset() {
        r();
        s();
    }

    public void t(q qVar) {
        AbstractC1825k.g(qVar);
        p(2).n(qVar);
    }

    public void v(int i6) {
        this.f3160e.r(i6);
    }

    public void w(Drawable drawable, q qVar) {
        u(1, drawable);
        p(1).n(qVar);
    }

    public void y(Drawable drawable) {
        u(3, drawable);
    }

    public void z(e eVar) {
        this.f3158c = eVar;
        f.j(this.f3159d, eVar);
        for (int i6 = 0; i6 < this.f3160e.d(); i6++) {
            f.i(n(i6), this.f3158c, this.f3157b);
        }
    }
}
