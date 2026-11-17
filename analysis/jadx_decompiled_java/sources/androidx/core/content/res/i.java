package androidx.core.content.res;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i {

    /* renamed from: k, reason: collision with root package name */
    static final i f7986k = k(b.f7957c, (float) ((b.h(50.0f) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* renamed from: a, reason: collision with root package name */
    private final float f7987a;

    /* renamed from: b, reason: collision with root package name */
    private final float f7988b;

    /* renamed from: c, reason: collision with root package name */
    private final float f7989c;

    /* renamed from: d, reason: collision with root package name */
    private final float f7990d;

    /* renamed from: e, reason: collision with root package name */
    private final float f7991e;

    /* renamed from: f, reason: collision with root package name */
    private final float f7992f;

    /* renamed from: g, reason: collision with root package name */
    private final float[] f7993g;

    /* renamed from: h, reason: collision with root package name */
    private final float f7994h;

    /* renamed from: i, reason: collision with root package name */
    private final float f7995i;

    /* renamed from: j, reason: collision with root package name */
    private final float f7996j;

    private i(float f6, float f7, float f8, float f9, float f10, float f11, float[] fArr, float f12, float f13, float f14) {
        this.f7992f = f6;
        this.f7987a = f7;
        this.f7988b = f8;
        this.f7989c = f9;
        this.f7990d = f10;
        this.f7991e = f11;
        this.f7993g = fArr;
        this.f7994h = f12;
        this.f7995i = f13;
        this.f7996j = f14;
    }

    static i k(float[] fArr, float f6, float f7, float f8, boolean z6) {
        float[][] fArr2 = b.f7955a;
        float f9 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f10 = fArr3[0] * f9;
        float f11 = fArr[1];
        float f12 = f10 + (fArr3[1] * f11);
        float f13 = fArr[2];
        float f14 = f12 + (fArr3[2] * f13);
        float[] fArr4 = fArr2[1];
        float f15 = (fArr4[0] * f9) + (fArr4[1] * f11) + (fArr4[2] * f13);
        float[] fArr5 = fArr2[2];
        float f16 = (f9 * fArr5[0]) + (f11 * fArr5[1]) + (f13 * fArr5[2]);
        float f17 = (f8 / 10.0f) + 0.8f;
        float fD = ((double) f17) >= 0.9d ? b.d(0.59f, 0.69f, (f17 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f17 - 0.8f) * 10.0f);
        float fExp = z6 ? 1.0f : (1.0f - (((float) Math.exp(((-f6) - 42.0f) / 92.0f)) * 0.2777778f)) * f17;
        double d6 = fExp;
        if (d6 > 1.0d) {
            fExp = 1.0f;
        } else if (d6 < 0.0d) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f14) * fExp) + 1.0f) - fExp, (((100.0f / f15) * fExp) + 1.0f) - fExp, (((100.0f / f16) * fExp) + 1.0f) - fExp};
        float f18 = 1.0f / ((5.0f * f6) + 1.0f);
        float f19 = f18 * f18 * f18 * f18;
        float f20 = 1.0f - f19;
        float fCbrt = (f19 * f6) + (0.1f * f20 * f20 * ((float) Math.cbrt(f6 * 5.0d)));
        float fH = b.h(f7) / fArr[1];
        double d7 = fH;
        float fSqrt = ((float) Math.sqrt(d7)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d7, 0.2d));
        float[] fArr7 = {(float) Math.pow(((fArr6[0] * fCbrt) * f14) / 100.0d, 0.42d), (float) Math.pow(((fArr6[1] * fCbrt) * f15) / 100.0d, 0.42d), (float) Math.pow(((fArr6[2] * fCbrt) * f16) / 100.0d, 0.42d)};
        float f21 = fArr7[0];
        float f22 = (f21 * 400.0f) / (f21 + 27.13f);
        float f23 = fArr7[1];
        float f24 = (f23 * 400.0f) / (f23 + 27.13f);
        float f25 = fArr7[2];
        float[] fArr8 = {f22, f24, (400.0f * f25) / (f25 + 27.13f)};
        return new i(fH, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fD, f17, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    float a() {
        return this.f7987a;
    }

    float b() {
        return this.f7990d;
    }

    float c() {
        return this.f7994h;
    }

    float d() {
        return this.f7995i;
    }

    float e() {
        return this.f7992f;
    }

    float f() {
        return this.f7988b;
    }

    float g() {
        return this.f7991e;
    }

    float h() {
        return this.f7989c;
    }

    float[] i() {
        return this.f7993g;
    }

    float j() {
        return this.f7996j;
    }
}
