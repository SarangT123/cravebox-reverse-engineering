package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0533m {

    /* renamed from: a, reason: collision with root package name */
    private final EditText f7724a;

    /* renamed from: b, reason: collision with root package name */
    private final E.a f7725b;

    C0533m(EditText editText) {
        this.f7724a = editText;
        this.f7725b = new E.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f7725b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    boolean c() {
        return this.f7725b.b();
    }

    void d(AttributeSet attributeSet, int i6) {
        TypedArray typedArrayObtainStyledAttributes = this.f7724a.getContext().obtainStyledAttributes(attributeSet, d.j.f14676g0, i6, 0);
        try {
            boolean z6 = typedArrayObtainStyledAttributes.hasValue(d.j.f14746u0) ? typedArrayObtainStyledAttributes.getBoolean(d.j.f14746u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            f(z6);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection e(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f7725b.c(inputConnection, editorInfo);
    }

    void f(boolean z6) {
        this.f7725b.d(z6);
    }
}
