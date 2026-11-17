package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.core.content.res.f;
import e.AbstractC1424a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7670a;

    /* renamed from: b, reason: collision with root package name */
    private final TypedArray f7671b;

    /* renamed from: c, reason: collision with root package name */
    private TypedValue f7672c;

    private g0(Context context, TypedArray typedArray) {
        this.f7670a = context;
        this.f7671b = typedArray;
    }

    public static g0 s(Context context, int i6, int[] iArr) {
        return new g0(context, context.obtainStyledAttributes(i6, iArr));
    }

    public static g0 t(Context context, AttributeSet attributeSet, int[] iArr) {
        return new g0(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static g0 u(Context context, AttributeSet attributeSet, int[] iArr, int i6, int i7) {
        return new g0(context, context.obtainStyledAttributes(attributeSet, iArr, i6, i7));
    }

    public boolean a(int i6, boolean z6) {
        return this.f7671b.getBoolean(i6, z6);
    }

    public int b(int i6, int i7) {
        return this.f7671b.getColor(i6, i7);
    }

    public ColorStateList c(int i6) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.f7671b.hasValue(i6) || (resourceId = this.f7671b.getResourceId(i6, 0)) == 0 || (colorStateListA = AbstractC1424a.a(this.f7670a, resourceId)) == null) ? this.f7671b.getColorStateList(i6) : colorStateListA;
    }

    public int d(int i6, int i7) {
        return this.f7671b.getDimensionPixelOffset(i6, i7);
    }

    public int e(int i6, int i7) {
        return this.f7671b.getDimensionPixelSize(i6, i7);
    }

    public Drawable f(int i6) {
        int resourceId;
        return (!this.f7671b.hasValue(i6) || (resourceId = this.f7671b.getResourceId(i6, 0)) == 0) ? this.f7671b.getDrawable(i6) : AbstractC1424a.b(this.f7670a, resourceId);
    }

    public Drawable g(int i6) {
        int resourceId;
        if (!this.f7671b.hasValue(i6) || (resourceId = this.f7671b.getResourceId(i6, 0)) == 0) {
            return null;
        }
        return C0531k.b().d(this.f7670a, resourceId, true);
    }

    public float h(int i6, float f6) {
        return this.f7671b.getFloat(i6, f6);
    }

    public Typeface i(int i6, int i7, f.e eVar) {
        int resourceId = this.f7671b.getResourceId(i6, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f7672c == null) {
            this.f7672c = new TypedValue();
        }
        return androidx.core.content.res.f.h(this.f7670a, resourceId, this.f7672c, i7, eVar);
    }

    public int j(int i6, int i7) {
        return this.f7671b.getInt(i6, i7);
    }

    public int k(int i6, int i7) {
        return this.f7671b.getInteger(i6, i7);
    }

    public int l(int i6, int i7) {
        return this.f7671b.getLayoutDimension(i6, i7);
    }

    public int m(int i6, int i7) {
        return this.f7671b.getResourceId(i6, i7);
    }

    public String n(int i6) {
        return this.f7671b.getString(i6);
    }

    public CharSequence o(int i6) {
        return this.f7671b.getText(i6);
    }

    public CharSequence[] p(int i6) {
        return this.f7671b.getTextArray(i6);
    }

    public TypedArray q() {
        return this.f7671b;
    }

    public boolean r(int i6) {
        return this.f7671b.hasValue(i6);
    }

    public TypedValue v(int i6) {
        return this.f7671b.peekValue(i6);
    }

    public void w() {
        this.f7671b.recycle();
    }
}
