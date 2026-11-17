package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.widget.TextView;
import com.facebook.react.uimanager.ViewDefaults;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class E {

    /* renamed from: l, reason: collision with root package name */
    private static final RectF f7389l = new RectF();

    /* renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f7390m = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private int f7391a = 0;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7392b = false;

    /* renamed from: c, reason: collision with root package name */
    private float f7393c = -1.0f;

    /* renamed from: d, reason: collision with root package name */
    private float f7394d = -1.0f;

    /* renamed from: e, reason: collision with root package name */
    private float f7395e = -1.0f;

    /* renamed from: f, reason: collision with root package name */
    private int[] f7396f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    private boolean f7397g = false;

    /* renamed from: h, reason: collision with root package name */
    private TextPaint f7398h;

    /* renamed from: i, reason: collision with root package name */
    private final TextView f7399i;

    /* renamed from: j, reason: collision with root package name */
    private final Context f7400j;

    /* renamed from: k, reason: collision with root package name */
    private final d f7401k;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7, TextView textView, TextPaint textPaint, d dVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i6);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i7 == -1) {
                i7 = ViewDefaults.NUMBER_OF_LINES;
            }
            hyphenationFrequency.setMaxLines(i7);
            try {
                dVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b extends d {
        b() {
        }

        @Override // androidx.appcompat.widget.E.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) E.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c extends b {
        c() {
        }

        @Override // androidx.appcompat.widget.E.b, androidx.appcompat.widget.E.d
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.E.d
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d {
        d() {
        }

        abstract void a(StaticLayout.Builder builder, TextView textView);

        boolean b(TextView textView) {
            return ((Boolean) E.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    E(TextView textView) {
        this.f7399i = textView;
        this.f7400j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f7401k = new c();
        } else {
            this.f7401k = new b();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i6 : iArr) {
                if (i6 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i6)) < 0) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i7 = 0; i7 < size; i7++) {
                    iArr2[i7] = ((Integer) arrayList.get(i7)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f7391a = 0;
        this.f7394d = -1.0f;
        this.f7395e = -1.0f;
        this.f7393c = -1.0f;
        this.f7396f = new int[0];
        this.f7392b = false;
    }

    private int e(RectF rectF) {
        int length = this.f7396f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i6 = 1;
        int i7 = length - 1;
        int i8 = 0;
        while (i6 <= i7) {
            int i9 = (i6 + i7) / 2;
            if (x(this.f7396f[i9], rectF)) {
                int i10 = i9 + 1;
                i8 = i6;
                i6 = i10;
            } else {
                i8 = i9 - 1;
                i7 = i8;
            }
        }
        return this.f7396f[i8];
    }

    private static Method k(String str) throws SecurityException {
        try {
            Method declaredMethod = (Method) f7390m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, null)) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f7390m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e6);
            return null;
        }
    }

    static Object m(Object obj, String str, Object obj2) {
        try {
            return k(str).invoke(obj, null);
        } catch (Exception e6) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e6);
            return obj2;
        }
    }

    private void s(float f6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f6 != this.f7399i.getPaint().getTextSize()) {
            this.f7399i.getPaint().setTextSize(f6);
            boolean zIsInLayout = this.f7399i.isInLayout();
            if (this.f7399i.getLayout() != null) {
                this.f7392b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f7399i, null);
                    }
                } catch (Exception e6) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e6);
                }
                if (zIsInLayout) {
                    this.f7399i.forceLayout();
                } else {
                    this.f7399i.requestLayout();
                }
                this.f7399i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f7391a == 1) {
            if (!this.f7397g || this.f7396f.length == 0) {
                int iFloor = ((int) Math.floor((this.f7395e - this.f7394d) / this.f7393c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i6 = 0; i6 < iFloor; i6++) {
                    iArr[i6] = Math.round(this.f7394d + (i6 * this.f7393c));
                }
                this.f7396f = b(iArr);
            }
            this.f7392b = true;
        } else {
            this.f7392b = false;
        }
        return this.f7392b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i6 = 0; i6 < length; i6++) {
                iArr[i6] = typedArray.getDimensionPixelSize(i6, -1);
            }
            this.f7396f = b(iArr);
            w();
        }
    }

    private boolean w() {
        boolean z6 = this.f7396f.length > 0;
        this.f7397g = z6;
        if (z6) {
            this.f7391a = 1;
            this.f7394d = r0[0];
            this.f7395e = r0[r1 - 1];
            this.f7393c = -1.0f;
        }
        return z6;
    }

    private boolean x(int i6, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f7399i.getText();
        TransformationMethod transformationMethod = this.f7399i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f7399i)) != null) {
            text = transformation;
        }
        int maxLines = this.f7399i.getMaxLines();
        l(i6);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f7399i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutD.getLineCount() <= maxLines && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f7399i instanceof C0532l);
    }

    private void z(float f6, float f7, float f8) {
        if (f6 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f6 + "px) is less or equal to (0px)");
        }
        if (f7 <= f6) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f7 + "px) is less or equal to minimum auto-size text size (" + f6 + "px)");
        }
        if (f8 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f8 + "px) is less or equal to (0px)");
        }
        this.f7391a = 1;
        this.f7394d = f6;
        this.f7395e = f7;
        this.f7393c = f8;
        this.f7397g = false;
    }

    void a() {
        if (n()) {
            if (this.f7392b) {
                if (this.f7399i.getMeasuredHeight() <= 0 || this.f7399i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f7401k.b(this.f7399i) ? 1048576 : (this.f7399i.getMeasuredWidth() - this.f7399i.getTotalPaddingLeft()) - this.f7399i.getTotalPaddingRight();
                int height = (this.f7399i.getHeight() - this.f7399i.getCompoundPaddingBottom()) - this.f7399i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f7389l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f7399i.getTextSize()) {
                            t(0, fE);
                        }
                    } finally {
                    }
                }
            }
            this.f7392b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i6, int i7) {
        return a.a(charSequence, alignment, i6, i7, this.f7399i, this.f7398h, this.f7401k);
    }

    int f() {
        return Math.round(this.f7395e);
    }

    int g() {
        return Math.round(this.f7394d);
    }

    int h() {
        return Math.round(this.f7393c);
    }

    int[] i() {
        return this.f7396f;
    }

    int j() {
        return this.f7391a;
    }

    void l(int i6) {
        TextPaint textPaint = this.f7398h;
        if (textPaint == null) {
            this.f7398h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f7398h.set(this.f7399i.getPaint());
        this.f7398h.setTextSize(i6);
    }

    boolean n() {
        return y() && this.f7391a != 0;
    }

    void o(AttributeSet attributeSet, int i6) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f7400j.obtainStyledAttributes(attributeSet, d.j.f14676g0, i6, 0);
        TextView textView = this.f7399i;
        androidx.core.view.X.U(textView, textView.getContext(), d.j.f14676g0, attributeSet, typedArrayObtainStyledAttributes, i6, 0);
        if (typedArrayObtainStyledAttributes.hasValue(d.j.f14701l0)) {
            this.f7391a = typedArrayObtainStyledAttributes.getInt(d.j.f14701l0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(d.j.f14696k0) ? typedArrayObtainStyledAttributes.getDimension(d.j.f14696k0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(d.j.f14686i0) ? typedArrayObtainStyledAttributes.getDimension(d.j.f14686i0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(d.j.f14681h0) ? typedArrayObtainStyledAttributes.getDimension(d.j.f14681h0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(d.j.f14691j0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(d.j.f14691j0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f7391a = 0;
            return;
        }
        if (this.f7391a == 1) {
            if (!this.f7397g) {
                DisplayMetrics displayMetrics = this.f7400j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i6, int i7, int i8, int i9) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f7400j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i9, i6, displayMetrics), TypedValue.applyDimension(i9, i7, displayMetrics), TypedValue.applyDimension(i9, i8, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i6) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i6 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f7400j.getResources().getDisplayMetrics();
                    for (int i7 = 0; i7 < length; i7++) {
                        iArrCopyOf[i7] = Math.round(TypedValue.applyDimension(i6, iArr[i7], displayMetrics));
                    }
                }
                this.f7396f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f7397g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i6) {
        if (y()) {
            if (i6 == 0) {
                c();
                return;
            }
            if (i6 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i6);
            }
            DisplayMetrics displayMetrics = this.f7400j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i6, float f6) {
        Context context = this.f7400j;
        s(TypedValue.applyDimension(i6, f6, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
