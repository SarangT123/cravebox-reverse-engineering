package M0;

import M0.e;
import android.content.res.Resources;
import android.graphics.PointF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import com.facebook.drawee.drawable.InterfaceC0774c;
import com.facebook.drawee.drawable.g;
import com.facebook.drawee.drawable.i;
import com.facebook.drawee.drawable.j;
import com.facebook.drawee.drawable.k;
import com.facebook.drawee.drawable.l;
import com.facebook.drawee.drawable.n;
import com.facebook.drawee.drawable.o;
import com.facebook.drawee.drawable.q;
import q0.AbstractC1825k;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    private static final Drawable f3198a = new ColorDrawable(0);

    private static Drawable a(Drawable drawable, e eVar, Resources resources) {
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            j jVar = new j(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint(), eVar.i());
            b(jVar, eVar);
            return jVar;
        }
        if (drawable instanceof NinePatchDrawable) {
            n nVar = new n((NinePatchDrawable) drawable);
            b(nVar, eVar);
            return nVar;
        }
        if (!(drawable instanceof ColorDrawable)) {
            AbstractC1855a.K("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
            return drawable;
        }
        k kVarG = k.g((ColorDrawable) drawable);
        b(kVarG, eVar);
        return kVarG;
    }

    static void b(i iVar, e eVar) {
        iVar.b(eVar.j());
        iVar.h(eVar.d());
        iVar.setBorder(eVar.b(), eVar.c());
        iVar.e(eVar.g());
        iVar.d(eVar.l());
        iVar.c(eVar.h());
        iVar.a(eVar.i());
    }

    static InterfaceC0774c c(InterfaceC0774c interfaceC0774c) {
        while (true) {
            Object drawable = interfaceC0774c.getDrawable();
            if (drawable == interfaceC0774c || !(drawable instanceof InterfaceC0774c)) {
                break;
            }
            interfaceC0774c = (InterfaceC0774c) drawable;
        }
        return interfaceC0774c;
    }

    static Drawable d(Drawable drawable, e eVar, Resources resources) {
        try {
            if (k1.b.d()) {
                k1.b.a("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && eVar != null && eVar.k() == e.a.BITMAP_ONLY) {
                if (drawable instanceof g) {
                    InterfaceC0774c interfaceC0774cC = c((g) drawable);
                    interfaceC0774cC.setDrawable(a(interfaceC0774cC.setDrawable(f3198a), eVar, resources));
                    return drawable;
                }
                Drawable drawableA = a(drawable, eVar, resources);
                if (k1.b.d()) {
                    k1.b.b();
                }
                return drawableA;
            }
            if (k1.b.d()) {
                k1.b.b();
            }
            return drawable;
        } finally {
            if (k1.b.d()) {
                k1.b.b();
            }
        }
    }

    static Drawable e(Drawable drawable, e eVar) {
        try {
            if (k1.b.d()) {
                k1.b.a("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable != null && eVar != null && eVar.k() == e.a.OVERLAY_COLOR) {
                l lVar = new l(drawable);
                b(lVar, eVar);
                lVar.j(eVar.f());
                return lVar;
            }
            if (k1.b.d()) {
                k1.b.b();
            }
            return drawable;
        } finally {
            if (k1.b.d()) {
                k1.b.b();
            }
        }
    }

    static Drawable f(Drawable drawable, q qVar) {
        return g(drawable, qVar, null);
    }

    static Drawable g(Drawable drawable, q qVar, PointF pointF) {
        if (k1.b.d()) {
            k1.b.a("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || qVar == null) {
            if (k1.b.d()) {
                k1.b.b();
            }
            return drawable;
        }
        o oVar = new o(drawable, qVar);
        if (pointF != null) {
            oVar.m(pointF);
        }
        if (k1.b.d()) {
            k1.b.b();
        }
        return oVar;
    }

    static void h(i iVar) {
        iVar.b(false);
        iVar.f(0.0f);
        iVar.setBorder(0, 0.0f);
        iVar.e(0.0f);
        iVar.d(false);
        iVar.c(false);
        iVar.a(j.n());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void i(InterfaceC0774c interfaceC0774c, e eVar, Resources resources) {
        InterfaceC0774c interfaceC0774cC = c(interfaceC0774c);
        Drawable drawable = interfaceC0774cC.getDrawable();
        if (eVar == null || eVar.k() != e.a.BITMAP_ONLY) {
            if (drawable instanceof i) {
                h((i) drawable);
            }
        } else if (drawable instanceof i) {
            b((i) drawable, eVar);
        } else if (drawable != 0) {
            interfaceC0774cC.setDrawable(f3198a);
            interfaceC0774cC.setDrawable(a(drawable, eVar, resources));
        }
    }

    static void j(InterfaceC0774c interfaceC0774c, e eVar) {
        Drawable drawable = interfaceC0774c.getDrawable();
        if (eVar == null || eVar.k() != e.a.OVERLAY_COLOR) {
            if (drawable instanceof l) {
                Drawable drawable2 = f3198a;
                interfaceC0774c.setDrawable(((l) drawable).setCurrent(drawable2));
                drawable2.setCallback(null);
                return;
            }
            return;
        }
        if (!(drawable instanceof l)) {
            interfaceC0774c.setDrawable(e(interfaceC0774c.setDrawable(f3198a), eVar));
            return;
        }
        l lVar = (l) drawable;
        b(lVar, eVar);
        lVar.j(eVar.f());
    }

    static o k(InterfaceC0774c interfaceC0774c, q qVar) {
        Drawable drawableF = f(interfaceC0774c.setDrawable(f3198a), qVar);
        interfaceC0774c.setDrawable(drawableF);
        AbstractC1825k.h(drawableF, "Parent has no child drawable!");
        return (o) drawableF;
    }
}
