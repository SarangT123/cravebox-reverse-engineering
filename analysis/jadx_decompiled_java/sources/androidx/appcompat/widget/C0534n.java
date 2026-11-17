package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0534n {

    /* renamed from: a, reason: collision with root package name */
    private final TextView f7727a;

    /* renamed from: b, reason: collision with root package name */
    private final E.f f7728b;

    C0534n(TextView textView) {
        this.f7727a = textView;
        this.f7728b = new E.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f7728b.a(inputFilterArr);
    }

    public boolean b() {
        return this.f7728b.b();
    }

    void c(AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes = this.f7727a.getContext().obtainStyledAttributes(attributeSet, d.j.f14676g0, i6, 0);
        try {
            boolean z6 = typedArrayObtainStyledAttributes.hasValue(d.j.f14746u0) ? typedArrayObtainStyledAttributes.getBoolean(d.j.f14746u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z6);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void d(boolean z6) {
        this.f7728b.c(z6);
    }

    void e(boolean z6) {
        this.f7728b.d(z6);
    }

    public TransformationMethod f(TransformationMethod transformationMethod) {
        return this.f7728b.e(transformationMethod);
    }
}
