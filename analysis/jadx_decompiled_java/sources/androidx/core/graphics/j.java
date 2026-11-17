package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.content.res.d;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import q.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class j {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap f8034a = new ConcurrentHashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements b {
        a() {
        }

        @Override // androidx.core.graphics.j.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(g.b bVar) {
            return bVar.e();
        }

        @Override // androidx.core.graphics.j.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(g.b bVar) {
            return bVar.f();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private interface b {
        int a(Object obj);

        boolean b(Object obj);
    }

    j() {
    }

    private static Object e(Object[] objArr, int i6, b bVar) {
        return f(objArr, (i6 & 1) == 0 ? ReactFontManager.TypefaceStyle.NORMAL : ReactFontManager.TypefaceStyle.BOLD, (i6 & 2) != 0, bVar);
    }

    private static Object f(Object[] objArr, int i6, boolean z6, b bVar) {
        Object obj = null;
        int i7 = ViewDefaults.NUMBER_OF_LINES;
        for (Object obj2 : objArr) {
            int iAbs = (Math.abs(bVar.a(obj2) - i6) * 2) + (bVar.b(obj2) == z6 ? 0 : 1);
            if (obj == null || i7 > iAbs) {
                obj = obj2;
                i7 = iAbs;
            }
        }
        return obj;
    }

    public abstract Typeface a(Context context, d.c cVar, Resources resources, int i6);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, g.b[] bVarArr, int i6);

    protected Typeface c(Context context, InputStream inputStream) {
        File fileE = k.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (k.d(fileE, inputStream)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i6, String str, int i7) {
        File fileE = k.e(context);
        if (fileE == null) {
            return null;
        }
        try {
            if (k.c(fileE, resources, i6)) {
                return Typeface.createFromFile(fileE.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileE.delete();
        }
    }

    protected g.b g(g.b[] bVarArr, int i6) {
        return (g.b) e(bVarArr, i6, new a());
    }
}
