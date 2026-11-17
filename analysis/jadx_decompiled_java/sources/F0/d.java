package F0;

import Z0.C0455t;
import Z0.C0456u;
import Z0.y;
import Z0.z;
import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import r0.AbstractC1855a;
import z1.AbstractC2140a;
import z1.C2142c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final Class f942a = d.class;

    /* renamed from: b, reason: collision with root package name */
    private static g f943b = null;

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f944c = false;

    public static C0455t a() {
        return b().j();
    }

    public static y b() {
        return y.l();
    }

    public static void c(Context context, C0456u c0456u, b bVar) {
        d(context, c0456u, bVar, true);
    }

    public static void d(Context context, C0456u c0456u, b bVar, boolean z6) {
        if (k1.b.d()) {
            k1.b.a("Fresco#initialize");
        }
        if (f944c) {
            AbstractC1855a.E(f942a, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
        } else {
            f944c = true;
        }
        z.b(z6);
        if (!AbstractC2140a.c()) {
            if (k1.b.d()) {
                k1.b.a("Fresco.initialize->SoLoader.init");
            }
            try {
                try {
                    try {
                        Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, context);
                    } catch (IllegalAccessException unused) {
                        AbstractC2140a.b(new C2142c());
                        if (k1.b.d()) {
                        }
                    } catch (InvocationTargetException unused2) {
                        AbstractC2140a.b(new C2142c());
                        if (k1.b.d()) {
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                    AbstractC2140a.b(new C2142c());
                    if (k1.b.d()) {
                    }
                } catch (NoSuchMethodException unused4) {
                    AbstractC2140a.b(new C2142c());
                    if (k1.b.d()) {
                    }
                }
                if (k1.b.d()) {
                    k1.b.b();
                }
            } catch (Throwable th) {
                if (k1.b.d()) {
                    k1.b.b();
                }
                throw th;
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (c0456u == null) {
            y.t(applicationContext);
        } else {
            y.s(c0456u);
        }
        e(applicationContext, bVar);
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    private static void e(Context context, b bVar) {
        if (k1.b.d()) {
            k1.b.a("Fresco.initializeDrawee");
        }
        g gVar = new g(context, bVar);
        f943b = gVar;
        com.facebook.drawee.view.e.c(gVar);
        if (k1.b.d()) {
            k1.b.b();
        }
    }

    public static f f() {
        return f943b.get();
    }
}
