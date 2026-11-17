package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.drawee.drawable.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class RunnableC0773b extends g implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    private int f9887m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f9888n;

    /* renamed from: o, reason: collision with root package name */
    float f9889o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f9890p;

    public RunnableC0773b(Drawable drawable, int i6) {
        this(drawable, i6, true);
    }

    private int i() {
        return (int) ((20.0f / this.f9887m) * 360.0f);
    }

    private void j() {
        if (this.f9890p) {
            return;
        }
        this.f9890p = true;
        scheduleSelf(this, SystemClock.uptimeMillis() + 20);
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iSave = canvas.save();
        Rect bounds = getBounds();
        int i6 = bounds.right - bounds.left;
        int i7 = bounds.bottom - bounds.top;
        float f6 = this.f9889o;
        if (!this.f9888n) {
            f6 = 360.0f - f6;
        }
        canvas.rotate(f6, r3 + (i6 / 2), r1 + (i7 / 2));
        super.draw(canvas);
        canvas.restoreToCount(iSave);
        j();
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f9890p = false;
        this.f9889o += i();
        invalidateSelf();
    }

    public RunnableC0773b(Drawable drawable, int i6, boolean z6) {
        super((Drawable) AbstractC1825k.g(drawable));
        this.f9889o = 0.0f;
        this.f9890p = false;
        this.f9887m = i6;
        this.f9888n = z6;
    }
}
