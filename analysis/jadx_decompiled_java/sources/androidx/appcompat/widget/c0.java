package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c0 {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadLocal f7634a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    static final int[] f7635b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    static final int[] f7636c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    static final int[] f7637d = {R.attr.state_activated};

    /* renamed from: e, reason: collision with root package name */
    static final int[] f7638e = {R.attr.state_pressed};

    /* renamed from: f, reason: collision with root package name */
    static final int[] f7639f = {R.attr.state_checked};

    /* renamed from: g, reason: collision with root package name */
    static final int[] f7640g = {R.attr.state_selected};

    /* renamed from: h, reason: collision with root package name */
    static final int[] f7641h = {-16842919, -16842908};

    /* renamed from: i, reason: collision with root package name */
    static final int[] f7642i = new int[0];

    /* renamed from: j, reason: collision with root package name */
    private static final int[] f7643j = new int[1];

    public static void a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(d.j.f14766y0);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(d.j.f14554D0)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i6) {
        ColorStateList colorStateListE = e(context, i6);
        if (colorStateListE != null && colorStateListE.isStateful()) {
            return colorStateListE.getColorForState(f7635b, colorStateListE.getDefaultColor());
        }
        TypedValue typedValueF = f();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueF, true);
        return d(context, i6, typedValueF.getFloat());
    }

    public static int c(Context context, int i6) {
        int[] iArr = f7643j;
        iArr[0] = i6;
        g0 g0VarT = g0.t(context, null, iArr);
        try {
            return g0VarT.b(0, 0);
        } finally {
            g0VarT.w();
        }
    }

    static int d(Context context, int i6, float f6) {
        return androidx.core.graphics.a.g(c(context, i6), Math.round(Color.alpha(r0) * f6));
    }

    public static ColorStateList e(Context context, int i6) {
        int[] iArr = f7643j;
        iArr[0] = i6;
        g0 g0VarT = g0.t(context, null, iArr);
        try {
            return g0VarT.c(0);
        } finally {
            g0VarT.w();
        }
    }

    private static TypedValue f() {
        ThreadLocal threadLocal = f7634a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }
}
