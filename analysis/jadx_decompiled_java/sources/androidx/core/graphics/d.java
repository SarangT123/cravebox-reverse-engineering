package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.content.res.d;
import androidx.core.content.res.f;
import q.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final j f8004a;

    /* renamed from: b, reason: collision with root package name */
    private static final m.e f8005b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a extends g.c {

        /* renamed from: a, reason: collision with root package name */
        private f.e f8006a;

        public a(f.e eVar) {
            this.f8006a = eVar;
        }

        @Override // q.g.c
        public void a(int i6) {
            f.e eVar = this.f8006a;
            if (eVar != null) {
                eVar.f(i6);
            }
        }

        @Override // q.g.c
        public void b(Typeface typeface) {
            f.e eVar = this.f8006a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            f8004a = new i();
        } else if (i6 >= 28) {
            f8004a = new h();
        } else if (i6 >= 26) {
            f8004a = new g();
        } else if (f.j()) {
            f8004a = new f();
        } else {
            f8004a = new e();
        }
        f8005b = new m.e(16);
    }

    public static Typeface a(Context context, Typeface typeface, int i6) {
        if (context != null) {
            return Typeface.create(typeface, i6);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, g.b[] bVarArr, int i6) {
        return f8004a.b(context, cancellationSignal, bVarArr, i6);
    }

    public static Typeface c(Context context, d.b bVar, Resources resources, int i6, String str, int i7, int i8, f.e eVar, Handler handler, boolean z6) {
        Typeface typefaceA;
        if (bVar instanceof d.e) {
            d.e eVar2 = (d.e) bVar;
            Typeface typefaceG = g(eVar2.c());
            if (typefaceG != null) {
                if (eVar != null) {
                    eVar.d(typefaceG, handler);
                }
                return typefaceG;
            }
            typefaceA = q.g.c(context, eVar2.b(), i8, !z6 ? eVar != null : eVar2.a() != 0, z6 ? eVar2.d() : -1, f.e.e(handler), new a(eVar));
        } else {
            typefaceA = f8004a.a(context, (d.c) bVar, resources, i8);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f8005b.d(e(resources, i6, str, i7, i8), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface d(Context context, Resources resources, int i6, String str, int i7, int i8) {
        Typeface typefaceD = f8004a.d(context, resources, i6, str, i8);
        if (typefaceD != null) {
            f8005b.d(e(resources, i6, str, i7, i8), typefaceD);
        }
        return typefaceD;
    }

    private static String e(Resources resources, int i6, String str, int i7, int i8) {
        return resources.getResourcePackageName(i6) + '-' + str + '-' + i7 + '-' + i6 + '-' + i8;
    }

    public static Typeface f(Resources resources, int i6, String str, int i7, int i8) {
        return (Typeface) f8005b.c(e(resources, i6, str, i7, i8));
    }

    private static Typeface g(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}
