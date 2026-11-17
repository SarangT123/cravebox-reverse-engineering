package com.facebook.drawee.view;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.drawee.view.a$a, reason: collision with other inner class name */
    public static class C0198a {

        /* renamed from: a, reason: collision with root package name */
        public int f10018a;

        /* renamed from: b, reason: collision with root package name */
        public int f10019b;
    }

    private static boolean a(int i6) {
        return i6 == 0 || i6 == -2;
    }

    public static void b(C0198a c0198a, float f6, ViewGroup.LayoutParams layoutParams, int i6, int i7) {
        if (f6 <= 0.0f || layoutParams == null) {
            return;
        }
        if (a(layoutParams.height)) {
            c0198a.f10019b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0198a.f10018a) - i6) / f6) + i7), c0198a.f10019b), 1073741824);
        } else if (a(layoutParams.width)) {
            c0198a.f10018a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(c0198a.f10019b) - i7) * f6) + i6), c0198a.f10018a), 1073741824);
        }
    }
}
