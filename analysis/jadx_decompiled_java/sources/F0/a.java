package F0;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d1.InterfaceC1374a;
import e1.InterfaceC1429d;
import e1.InterfaceC1430e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a implements InterfaceC1374a {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f933a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1374a f934b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1374a f935c;

    public a(Resources resources, InterfaceC1374a interfaceC1374a, InterfaceC1374a interfaceC1374a2) {
        this.f933a = resources;
        this.f934b = interfaceC1374a;
        this.f935c = interfaceC1374a2;
    }

    private static boolean c(InterfaceC1430e interfaceC1430e) {
        return (interfaceC1430e.v0() == 1 || interfaceC1430e.v0() == 0) ? false : true;
    }

    private static boolean d(InterfaceC1430e interfaceC1430e) {
        return (interfaceC1430e.q() == 0 || interfaceC1430e.q() == -1) ? false : true;
    }

    @Override // d1.InterfaceC1374a
    public Drawable a(InterfaceC1429d interfaceC1429d) {
        try {
            if (k1.b.d()) {
                k1.b.a("DefaultDrawableFactory#createDrawable");
            }
            if (interfaceC1429d instanceof InterfaceC1430e) {
                InterfaceC1430e interfaceC1430e = (InterfaceC1430e) interfaceC1429d;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.f933a, interfaceC1430e.S());
                if (!d(interfaceC1430e) && !c(interfaceC1430e)) {
                    if (k1.b.d()) {
                        k1.b.b();
                    }
                    return bitmapDrawable;
                }
                com.facebook.drawee.drawable.h hVar = new com.facebook.drawee.drawable.h(bitmapDrawable, interfaceC1430e.q(), interfaceC1430e.v0());
                if (k1.b.d()) {
                    k1.b.b();
                }
                return hVar;
            }
            InterfaceC1374a interfaceC1374a = this.f934b;
            if (interfaceC1374a != null && interfaceC1374a.b(interfaceC1429d)) {
                Drawable drawableA = this.f934b.a(interfaceC1429d);
                if (k1.b.d()) {
                    k1.b.b();
                }
                return drawableA;
            }
            InterfaceC1374a interfaceC1374a2 = this.f935c;
            if (interfaceC1374a2 == null || !interfaceC1374a2.b(interfaceC1429d)) {
                if (k1.b.d()) {
                    k1.b.b();
                }
                return null;
            }
            Drawable drawableA2 = this.f935c.a(interfaceC1429d);
            if (k1.b.d()) {
                k1.b.b();
            }
            return drawableA2;
        } catch (Throwable th) {
            if (k1.b.d()) {
                k1.b.b();
            }
            throw th;
        }
    }

    @Override // d1.InterfaceC1374a
    public boolean b(InterfaceC1429d interfaceC1429d) {
        return true;
    }
}
