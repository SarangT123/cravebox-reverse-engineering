package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class F {

    /* renamed from: a, reason: collision with root package name */
    private int f8073a;

    /* renamed from: b, reason: collision with root package name */
    private int f8074b;

    public F(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f8073a | this.f8074b;
    }

    public void b(View view, View view2, int i6) {
        c(view, view2, i6, 0);
    }

    public void c(View view, View view2, int i6, int i7) {
        if (i7 == 1) {
            this.f8074b = i6;
        } else {
            this.f8073a = i6;
        }
    }

    public void d(View view) {
        e(view, 0);
    }

    public void e(View view, int i6) {
        if (i6 == 1) {
            this.f8074b = 0;
        } else {
            this.f8073a = 0;
        }
    }
}
