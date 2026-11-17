package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import g.AbstractC1474a;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class X {

    /* renamed from: i, reason: collision with root package name */
    private static X f7574i;

    /* renamed from: a, reason: collision with root package name */
    private WeakHashMap f7576a;

    /* renamed from: b, reason: collision with root package name */
    private m.g f7577b;

    /* renamed from: c, reason: collision with root package name */
    private m.h f7578c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakHashMap f7579d = new WeakHashMap(0);

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f7580e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f7581f;

    /* renamed from: g, reason: collision with root package name */
    private c f7582g;

    /* renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f7573h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    private static final a f7575j = new a(6);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a extends m.e {
        public a(int i6) {
            super(i6);
        }

        private static int j(int i6, PorterDuff.Mode mode) {
            return ((i6 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter k(int i6, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) c(Integer.valueOf(j(i6, mode)));
        }

        PorterDuffColorFilter l(int i6, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) d(Integer.valueOf(j(i6, mode)), porterDuffColorFilter);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private interface b {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface c {
        boolean a(Context context, int i6, Drawable drawable);

        PorterDuff.Mode b(int i6);

        Drawable c(X x6, Context context, int i6);

        ColorStateList d(Context context, int i6);

        boolean e(Context context, int i6, Drawable drawable);
    }

    private synchronized boolean a(Context context, long j6, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            m.d dVar = (m.d) this.f7579d.get(context);
            if (dVar == null) {
                dVar = new m.d();
                this.f7579d.put(context, dVar);
            }
            dVar.h(j6, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(Context context, int i6, ColorStateList colorStateList) {
        if (this.f7576a == null) {
            this.f7576a = new WeakHashMap();
        }
        m.h hVar = (m.h) this.f7576a.get(context);
        if (hVar == null) {
            hVar = new m.h();
            this.f7576a.put(context, hVar);
        }
        hVar.a(i6, colorStateList);
    }

    private void c(Context context) {
        if (this.f7581f) {
            return;
        }
        this.f7581f = true;
        Drawable drawableI = i(context, AbstractC1474a.f15413a);
        if (drawableI == null || !p(drawableI)) {
            this.f7581f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long d(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable e(Context context, int i6) throws Resources.NotFoundException {
        if (this.f7580e == null) {
            this.f7580e = new TypedValue();
        }
        TypedValue typedValue = this.f7580e;
        context.getResources().getValue(i6, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        c cVar = this.f7582g;
        Drawable drawableC = cVar == null ? null : cVar.c(this, context, i6);
        if (drawableC != null) {
            drawableC.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jD, drawableC);
        }
        return drawableC;
    }

    private static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return k(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized X g() {
        try {
            if (f7574i == null) {
                X x6 = new X();
                f7574i = x6;
                o(x6);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7574i;
    }

    private synchronized Drawable h(Context context, long j6) {
        m.d dVar = (m.d) this.f7579d.get(context);
        if (dVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) dVar.d(j6);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            dVar.j(j6);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter k(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterK;
        a aVar = f7575j;
        porterDuffColorFilterK = aVar.k(i6, mode);
        if (porterDuffColorFilterK == null) {
            porterDuffColorFilterK = new PorterDuffColorFilter(i6, mode);
            aVar.l(i6, mode, porterDuffColorFilterK);
        }
        return porterDuffColorFilterK;
    }

    private ColorStateList m(Context context, int i6) {
        m.h hVar;
        WeakHashMap weakHashMap = this.f7576a;
        if (weakHashMap == null || (hVar = (m.h) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) hVar.g(i6);
    }

    private static boolean p(Drawable drawable) {
        return (drawable instanceof T.b) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable q(Context context, int i6) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        m.g gVar = this.f7577b;
        if (gVar == null || gVar.isEmpty()) {
            return null;
        }
        m.h hVar = this.f7578c;
        if (hVar != null) {
            String str = (String) hVar.g(i6);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f7577b.get(str) == null)) {
                return null;
            }
        } else {
            this.f7578c = new m.h();
        }
        if (this.f7580e == null) {
            this.f7580e = new TypedValue();
        }
        TypedValue typedValue = this.f7580e;
        Resources resources = context.getResources();
        resources.getValue(i6, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i6);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f7578c.a(i6, name);
                b bVar = (b) this.f7577b.get(name);
                if (bVar != null) {
                    drawableH = bVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e6) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e6);
            }
        }
        if (drawableH == null) {
            this.f7578c.a(i6, "appcompat_skip_skip");
        }
        return drawableH;
    }

    private Drawable u(Context context, int i6, boolean z6, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i6);
        if (colorStateListL != null) {
            Drawable drawableJ = androidx.core.graphics.drawable.a.j(drawable.mutate());
            androidx.core.graphics.drawable.a.g(drawableJ, colorStateListL);
            PorterDuff.Mode modeN = n(i6);
            if (modeN != null) {
                androidx.core.graphics.drawable.a.h(drawableJ, modeN);
            }
            return drawableJ;
        }
        c cVar = this.f7582g;
        if ((cVar == null || !cVar.e(context, i6, drawable)) && !w(context, i6, drawable) && z6) {
            return null;
        }
        return drawable;
    }

    static void v(Drawable drawable, e0 e0Var, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z6 = e0Var.f7661d;
        if (z6 || e0Var.f7660c) {
            drawable.setColorFilter(f(z6 ? e0Var.f7658a : null, e0Var.f7660c ? e0Var.f7659b : f7573h, iArr));
        } else {
            drawable.clearColorFilter();
        }
    }

    public synchronized Drawable i(Context context, int i6) {
        return j(context, i6, false);
    }

    synchronized Drawable j(Context context, int i6, boolean z6) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i6);
            if (drawableQ == null) {
                drawableQ = e(context, i6);
            }
            if (drawableQ == null) {
                drawableQ = androidx.core.content.a.e(context, i6);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i6, z6, drawableQ);
            }
            if (drawableQ != null) {
                O.a(drawableQ);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableQ;
    }

    synchronized ColorStateList l(Context context, int i6) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i6);
        if (colorStateListM == null) {
            c cVar = this.f7582g;
            colorStateListM = cVar == null ? null : cVar.d(context, i6);
            if (colorStateListM != null) {
                b(context, i6, colorStateListM);
            }
        }
        return colorStateListM;
    }

    PorterDuff.Mode n(int i6) {
        c cVar = this.f7582g;
        if (cVar == null) {
            return null;
        }
        return cVar.b(i6);
    }

    public synchronized void r(Context context) {
        m.d dVar = (m.d) this.f7579d.get(context);
        if (dVar != null) {
            dVar.a();
        }
    }

    synchronized Drawable s(Context context, q0 q0Var, int i6) {
        try {
            Drawable drawableQ = q(context, i6);
            if (drawableQ == null) {
                drawableQ = q0Var.a(i6);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i6, false, drawableQ);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(c cVar) {
        this.f7582g = cVar;
    }

    boolean w(Context context, int i6, Drawable drawable) {
        c cVar = this.f7582g;
        return cVar != null && cVar.a(context, i6, drawable);
    }

    private static void o(X x6) {
    }
}
