package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.X;
import d.AbstractC1343a;
import d.AbstractC1345c;
import d.AbstractC1346d;
import d.AbstractC1347e;
import e.AbstractC1424a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0531k {

    /* renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f7692b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private static C0531k f7693c;

    /* renamed from: a, reason: collision with root package name */
    private X f7694a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.widget.k$a */
    class a implements X.c {

        /* renamed from: a, reason: collision with root package name */
        private final int[] f7695a = {AbstractC1347e.f14445R, AbstractC1347e.f14443P, AbstractC1347e.f14447a};

        /* renamed from: b, reason: collision with root package name */
        private final int[] f7696b = {AbstractC1347e.f14461o, AbstractC1347e.f14429B, AbstractC1347e.f14466t, AbstractC1347e.f14462p, AbstractC1347e.f14463q, AbstractC1347e.f14465s, AbstractC1347e.f14464r};

        /* renamed from: c, reason: collision with root package name */
        private final int[] f7697c = {AbstractC1347e.f14442O, AbstractC1347e.f14444Q, AbstractC1347e.f14457k, AbstractC1347e.f14438K, AbstractC1347e.f14439L, AbstractC1347e.f14440M, AbstractC1347e.f14441N};

        /* renamed from: d, reason: collision with root package name */
        private final int[] f7698d = {AbstractC1347e.f14469w, AbstractC1347e.f14455i, AbstractC1347e.f14468v};

        /* renamed from: e, reason: collision with root package name */
        private final int[] f7699e = {AbstractC1347e.f14437J, AbstractC1347e.f14446S};

        /* renamed from: f, reason: collision with root package name */
        private final int[] f7700f = {AbstractC1347e.f14449c, AbstractC1347e.f14453g, AbstractC1347e.f14450d, AbstractC1347e.f14454h};

        a() {
        }

        private boolean f(int[] iArr, int i6) {
            for (int i7 : iArr) {
                if (i7 == i6) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i6) {
            int iC = c0.c(context, AbstractC1343a.f14403t);
            return new ColorStateList(new int[][]{c0.f7635b, c0.f7638e, c0.f7636c, c0.f7642i}, new int[]{c0.b(context, AbstractC1343a.f14401r), androidx.core.graphics.a.d(iC, i6), androidx.core.graphics.a.d(iC, i6), i6});
        }

        private ColorStateList i(Context context) {
            return h(context, c0.c(context, AbstractC1343a.f14400q));
        }

        private ColorStateList j(Context context) {
            return h(context, c0.c(context, AbstractC1343a.f14401r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListE = c0.e(context, AbstractC1343a.f14405v);
            if (colorStateListE == null || !colorStateListE.isStateful()) {
                iArr[0] = c0.f7635b;
                iArr2[0] = c0.b(context, AbstractC1343a.f14405v);
                iArr[1] = c0.f7639f;
                iArr2[1] = c0.c(context, AbstractC1343a.f14402s);
                iArr[2] = c0.f7642i;
                iArr2[2] = c0.c(context, AbstractC1343a.f14405v);
            } else {
                int[] iArr3 = c0.f7635b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListE.getColorForState(iArr3, 0);
                iArr[1] = c0.f7639f;
                iArr2[1] = c0.c(context, AbstractC1343a.f14402s);
                iArr[2] = c0.f7642i;
                iArr2[2] = colorStateListE.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(X x6, Context context, int i6) throws Resources.NotFoundException {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
            Drawable drawableI = x6.i(context, AbstractC1347e.f14433F);
            Drawable drawableI2 = x6.i(context, AbstractC1347e.f14434G);
            if ((drawableI instanceof BitmapDrawable) && drawableI.getIntrinsicWidth() == dimensionPixelSize && drawableI.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableI;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableI.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableI2 instanceof BitmapDrawable) && drawableI2.getIntrinsicWidth() == dimensionPixelSize && drawableI2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableI2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableI2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableI2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i6, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C0531k.f7692b;
            }
            drawableMutate.setColorFilter(C0531k.e(i6, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[RETURN] */
        @Override // androidx.appcompat.widget.X.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a(android.content.Context r7, int r8, android.graphics.drawable.Drawable r9) {
            /*
                r6 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.C0531k.a()
                int[] r1 = r6.f7695a
                boolean r1 = r6.f(r1, r8)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r8 = d.AbstractC1343a.f14404u
            L11:
                r1 = r0
                r5 = r2
            L13:
                r0 = r4
                goto L4e
            L15:
                int[] r1 = r6.f7697c
                boolean r1 = r6.f(r1, r8)
                if (r1 == 0) goto L20
                int r8 = d.AbstractC1343a.f14402s
                goto L11
            L20:
                int[] r1 = r6.f7698d
                boolean r1 = r6.f(r1, r8)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r0 = r4
                r8 = r5
            L30:
                r5 = r2
                goto L4e
            L32:
                int r1 = d.AbstractC1347e.f14467u
                if (r8 != r1) goto L45
                r8 = 1109603123(0x42233333, float:40.8)
                int r8 = java.lang.Math.round(r8)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r5 = r0
                r0 = r8
                r8 = r1
                r1 = r5
                goto L30
            L45:
                int r1 = d.AbstractC1347e.f14458l
                if (r8 != r1) goto L4a
                goto L2d
            L4a:
                r1 = r0
                r8 = r3
                r5 = r8
                goto L13
            L4e:
                if (r5 == 0) goto L65
                android.graphics.drawable.Drawable r9 = r9.mutate()
                int r7 = androidx.appcompat.widget.c0.c(r7, r8)
                android.graphics.PorterDuffColorFilter r7 = androidx.appcompat.widget.C0531k.e(r7, r1)
                r9.setColorFilter(r7)
                if (r0 == r4) goto L64
                r9.setAlpha(r0)
            L64:
                return r2
            L65:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0531k.a.a(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.X.c
        public PorterDuff.Mode b(int i6) {
            if (i6 == AbstractC1347e.f14435H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.X.c
        public Drawable c(X x6, Context context, int i6) {
            if (i6 == AbstractC1347e.f14456j) {
                return new LayerDrawable(new Drawable[]{x6.i(context, AbstractC1347e.f14455i), x6.i(context, AbstractC1347e.f14457k)});
            }
            if (i6 == AbstractC1347e.f14471y) {
                return l(x6, context, AbstractC1346d.f14421c);
            }
            if (i6 == AbstractC1347e.f14470x) {
                return l(x6, context, AbstractC1346d.f14422d);
            }
            if (i6 == AbstractC1347e.f14472z) {
                return l(x6, context, AbstractC1346d.f14423e);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.X.c
        public ColorStateList d(Context context, int i6) {
            if (i6 == AbstractC1347e.f14459m) {
                return AbstractC1424a.a(context, AbstractC1345c.f14415e);
            }
            if (i6 == AbstractC1347e.f14436I) {
                return AbstractC1424a.a(context, AbstractC1345c.f14418h);
            }
            if (i6 == AbstractC1347e.f14435H) {
                return k(context);
            }
            if (i6 == AbstractC1347e.f14452f) {
                return j(context);
            }
            if (i6 == AbstractC1347e.f14448b) {
                return g(context);
            }
            if (i6 == AbstractC1347e.f14451e) {
                return i(context);
            }
            if (i6 == AbstractC1347e.f14431D || i6 == AbstractC1347e.f14432E) {
                return AbstractC1424a.a(context, AbstractC1345c.f14417g);
            }
            if (f(this.f7696b, i6)) {
                return c0.e(context, AbstractC1343a.f14404u);
            }
            if (f(this.f7699e, i6)) {
                return AbstractC1424a.a(context, AbstractC1345c.f14414d);
            }
            if (f(this.f7700f, i6)) {
                return AbstractC1424a.a(context, AbstractC1345c.f14413c);
            }
            if (i6 == AbstractC1347e.f14428A) {
                return AbstractC1424a.a(context, AbstractC1345c.f14416f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.X.c
        public boolean e(Context context, int i6, Drawable drawable) {
            if (i6 == AbstractC1347e.f14430C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), c0.c(context, AbstractC1343a.f14404u), C0531k.f7692b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, AbstractC1343a.f14404u), C0531k.f7692b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), c0.c(context, AbstractC1343a.f14402s), C0531k.f7692b);
                return true;
            }
            if (i6 != AbstractC1347e.f14471y && i6 != AbstractC1347e.f14470x && i6 != AbstractC1347e.f14472z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), c0.b(context, AbstractC1343a.f14404u), C0531k.f7692b);
            m(layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress), c0.c(context, AbstractC1343a.f14402s), C0531k.f7692b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), c0.c(context, AbstractC1343a.f14402s), C0531k.f7692b);
            return true;
        }
    }

    public static synchronized C0531k b() {
        try {
            if (f7693c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7693c;
    }

    public static synchronized PorterDuffColorFilter e(int i6, PorterDuff.Mode mode) {
        return X.k(i6, mode);
    }

    public static synchronized void h() {
        if (f7693c == null) {
            C0531k c0531k = new C0531k();
            f7693c = c0531k;
            c0531k.f7694a = X.g();
            f7693c.f7694a.t(new a());
        }
    }

    static void i(Drawable drawable, e0 e0Var, int[] iArr) {
        X.v(drawable, e0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i6) {
        return this.f7694a.i(context, i6);
    }

    synchronized Drawable d(Context context, int i6, boolean z6) {
        return this.f7694a.j(context, i6, z6);
    }

    synchronized ColorStateList f(Context context, int i6) {
        return this.f7694a.l(context, i6);
    }

    public synchronized void g(Context context) {
        this.f7694a.r(context);
    }
}
