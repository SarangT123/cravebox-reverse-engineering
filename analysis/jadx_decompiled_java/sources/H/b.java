package H;

import android.view.animation.Interpolator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class b implements Interpolator {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f1814a;

    /* renamed from: b, reason: collision with root package name */
    private final float f1815b;

    protected b(float[] fArr) {
        this.f1814a = fArr;
        this.f1815b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f6) {
        if (f6 >= 1.0f) {
            return 1.0f;
        }
        if (f6 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f1814a;
        int iMin = Math.min((int) ((fArr.length - 1) * f6), fArr.length - 2);
        float f7 = this.f1815b;
        float f8 = (f6 - (iMin * f7)) / f7;
        float[] fArr2 = this.f1814a;
        float f9 = fArr2[iMin];
        return f9 + (f8 * (fArr2[iMin + 1] - f9));
    }
}
