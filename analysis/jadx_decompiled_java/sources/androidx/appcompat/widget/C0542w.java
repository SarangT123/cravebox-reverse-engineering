package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.widget.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0542w extends RatingBar {

    /* renamed from: m, reason: collision with root package name */
    private final C0540u f7778m;

    public C0542w(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC1343a.f14378D);
    }

    @Override // android.widget.RatingBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        Bitmap bitmapB = this.f7778m.b();
        if (bitmapB != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmapB.getWidth() * getNumStars(), i6, 0), getMeasuredHeight());
        }
    }

    public C0542w(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        c0.a(this, getContext());
        C0540u c0540u = new C0540u(this);
        this.f7778m = c0540u;
        c0540u.c(attributeSet, i6);
    }
}
