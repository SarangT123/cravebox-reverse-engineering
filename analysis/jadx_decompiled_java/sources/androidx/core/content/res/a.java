package androidx.core.content.res;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final float f7946a;

    /* renamed from: b, reason: collision with root package name */
    private final float f7947b;

    /* renamed from: c, reason: collision with root package name */
    private final float f7948c;

    /* renamed from: d, reason: collision with root package name */
    private final float f7949d;

    /* renamed from: e, reason: collision with root package name */
    private final float f7950e;

    /* renamed from: f, reason: collision with root package name */
    private final float f7951f;

    /* renamed from: g, reason: collision with root package name */
    private final float f7952g;

    /* renamed from: h, reason: collision with root package name */
    private final float f7953h;

    /* renamed from: i, reason: collision with root package name */
    private final float f7954i;

    a(float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        this.f7946a = f6;
        this.f7947b = f7;
        this.f7948c = f8;
        this.f7949d = f9;
        this.f7950e = f10;
        this.f7951f = f11;
        this.f7952g = f12;
        this.f7953h = f13;
        this.f7954i = f14;
    }

    private static a b(float f6, float f7, float f8) {
        float f9 = 100.0f;
        float f10 = 1000.0f;
        float f11 = 0.0f;
        a aVar = null;
        float f12 = 1000.0f;
        while (Math.abs(f11 - f9) > 0.01f) {
            float f13 = ((f9 - f11) / 2.0f) + f11;
            int iP = e(f13, f7, f6).p();
            float fB = b.b(iP);
            float fAbs = Math.abs(f8 - fB);
            if (fAbs < 0.2f) {
                a aVarC = c(iP);
                float fA = aVarC.a(e(aVarC.k(), aVarC.i(), f6));
                if (fA <= 1.0f) {
                    aVar = aVarC;
                    f10 = fAbs;
                    f12 = fA;
                }
            }
            if (f10 == 0.0f && f12 == 0.0f) {
                return aVar;
            }
            if (fB < f8) {
                f11 = f13;
            } else {
                f9 = f13;
            }
        }
        return aVar;
    }

    static a c(int i6) {
        float[] fArr = new float[7];
        float[] fArr2 = new float[3];
        d(i6, i.f7986k, fArr, fArr2);
        return new a(fArr2[0], fArr2[1], fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6]);
    }

    static void d(int i6, i iVar, float[] fArr, float[] fArr2) {
        b.f(i6, fArr2);
        float[][] fArr3 = b.f7955a;
        float f6 = fArr2[0];
        float[] fArr4 = fArr3[0];
        float f7 = fArr4[0] * f6;
        float f8 = fArr2[1];
        float f9 = f7 + (fArr4[1] * f8);
        float f10 = fArr2[2];
        float f11 = f9 + (fArr4[2] * f10);
        float[] fArr5 = fArr3[1];
        float f12 = (fArr5[0] * f6) + (fArr5[1] * f8) + (fArr5[2] * f10);
        float[] fArr6 = fArr3[2];
        float f13 = (f6 * fArr6[0]) + (f8 * fArr6[1]) + (f10 * fArr6[2]);
        float f14 = iVar.i()[0] * f11;
        float f15 = iVar.i()[1] * f12;
        float f16 = iVar.i()[2] * f13;
        float fPow = (float) Math.pow((iVar.c() * Math.abs(f14)) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((iVar.c() * Math.abs(f15)) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((iVar.c() * Math.abs(f16)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f14) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f15) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f16) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d6 = fSignum3;
        float f17 = ((float) (((fSignum * 11.0d) + (fSignum2 * (-12.0d))) + d6)) / 11.0f;
        float f18 = ((float) ((fSignum + fSignum2) - (d6 * 2.0d))) / 9.0f;
        float f19 = fSignum2 * 20.0f;
        float f20 = (((fSignum * 20.0f) + f19) + (21.0f * fSignum3)) / 20.0f;
        float f21 = (((fSignum * 40.0f) + f19) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f18, f17)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f22 = (3.1415927f * fAtan2) / 180.0f;
        float fPow4 = ((float) Math.pow((f21 * iVar.f()) / iVar.a(), iVar.b() * iVar.j())) * 100.0f;
        float fB = (4.0f / iVar.b()) * ((float) Math.sqrt(fPow4 / 100.0f)) * (iVar.a() + 4.0f) * iVar.d();
        float fSqrt = ((float) Math.sqrt(fPow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, iVar.e()), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * iVar.g()) * iVar.h()) * ((float) Math.sqrt((f17 * f17) + (f18 * f18)))) / (f20 + 0.305f), 0.9d));
        float fD = iVar.d() * fSqrt;
        float fSqrt2 = ((float) Math.sqrt((r4 * iVar.b()) / (iVar.a() + 4.0f))) * 50.0f;
        float f23 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * fD) + 1.0f)) * 43.85965f;
        double d7 = f22;
        float fCos = ((float) Math.cos(d7)) * fLog;
        float fSin = fLog * ((float) Math.sin(d7));
        fArr2[0] = fAtan2;
        fArr2[1] = fSqrt;
        if (fArr != null) {
            fArr[0] = fPow4;
            fArr[1] = fB;
            fArr[2] = fD;
            fArr[3] = fSqrt2;
            fArr[4] = f23;
            fArr[5] = fCos;
            fArr[6] = fSin;
        }
    }

    private static a e(float f6, float f7, float f8) {
        return f(f6, f7, f8, i.f7986k);
    }

    private static a f(float f6, float f7, float f8, i iVar) {
        float fB = (4.0f / iVar.b()) * ((float) Math.sqrt(f6 / 100.0d)) * (iVar.a() + 4.0f) * iVar.d();
        float fD = iVar.d() * f7;
        float fSqrt = ((float) Math.sqrt(((f7 / ((float) Math.sqrt(r4))) * iVar.b()) / (iVar.a() + 4.0f))) * 50.0f;
        float f9 = (1.7f * f6) / ((0.007f * f6) + 1.0f);
        float fLog = ((float) Math.log((fD * 0.0228d) + 1.0d)) * 43.85965f;
        double d6 = (3.1415927f * f8) / 180.0f;
        return new a(f8, f7, f6, fB, fD, fSqrt, f9, ((float) Math.cos(d6)) * fLog, fLog * ((float) Math.sin(d6)));
    }

    public static int m(float f6, float f7, float f8) {
        return n(f6, f7, f8, i.f7986k);
    }

    static int n(float f6, float f7, float f8, i iVar) {
        if (f7 < 1.0d || Math.round(f8) <= 0.0d || Math.round(f8) >= 100.0d) {
            return b.a(f8);
        }
        float fMin = f6 < 0.0f ? 0.0f : Math.min(360.0f, f6);
        a aVar = null;
        boolean z6 = true;
        float f9 = 0.0f;
        float f10 = f7;
        while (Math.abs(f9 - f7) >= 0.4f) {
            a aVarB = b(fMin, f10, f8);
            if (!z6) {
                if (aVarB == null) {
                    f7 = f10;
                } else {
                    f9 = f10;
                    aVar = aVarB;
                }
                f10 = ((f7 - f9) / 2.0f) + f9;
            } else {
                if (aVarB != null) {
                    return aVarB.o(iVar);
                }
                f10 = ((f7 - f9) / 2.0f) + f9;
                z6 = false;
            }
        }
        return aVar == null ? b.a(f8) : aVar.o(iVar);
    }

    float a(a aVar) {
        float fL = l() - aVar.l();
        float fG = g() - aVar.g();
        float fH = h() - aVar.h();
        return (float) (Math.pow(Math.sqrt((fL * fL) + (fG * fG) + (fH * fH)), 0.63d) * 1.41d);
    }

    float g() {
        return this.f7953h;
    }

    float h() {
        return this.f7954i;
    }

    float i() {
        return this.f7947b;
    }

    float j() {
        return this.f7946a;
    }

    float k() {
        return this.f7948c;
    }

    float l() {
        return this.f7952g;
    }

    int o(i iVar) {
        float fPow = (float) Math.pow(((((double) i()) == 0.0d || ((double) k()) == 0.0d) ? 0.0f : i() / ((float) Math.sqrt(k() / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, iVar.e()), 0.73d), 1.1111111111111112d);
        double dJ = (j() * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + dJ) + 3.8d)) * 0.25f;
        float fA = iVar.a() * ((float) Math.pow(k() / 100.0d, (1.0d / iVar.b()) / iVar.j()));
        float fG = fCos * 3846.1538f * iVar.g() * iVar.h();
        float f6 = fA / iVar.f();
        float fSin = (float) Math.sin(dJ);
        float fCos2 = (float) Math.cos(dJ);
        float f7 = (((0.305f + f6) * 23.0f) * fPow) / (((fG * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f8 = fCos2 * f7;
        float f9 = f7 * fSin;
        float f10 = f6 * 460.0f;
        float f11 = (((451.0f * f8) + f10) + (288.0f * f9)) / 1403.0f;
        float f12 = ((f10 - (891.0f * f8)) - (261.0f * f9)) / 1403.0f;
        float fSignum = Math.signum(f11) * (100.0f / iVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f11) * 27.13d) / (400.0d - Math.abs(f11))), 2.380952380952381d));
        float fSignum2 = Math.signum(f12) * (100.0f / iVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f12) * 27.13d) / (400.0d - Math.abs(f12))), 2.380952380952381d));
        float fSignum3 = Math.signum(((f10 - (f8 * 220.0f)) - (f9 * 6300.0f)) / 1403.0f) * (100.0f / iVar.c()) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(r8) * 27.13d) / (400.0d - Math.abs(r8))), 2.380952380952381d));
        float f13 = fSignum / iVar.i()[0];
        float f14 = fSignum2 / iVar.i()[1];
        float f15 = fSignum3 / iVar.i()[2];
        float[][] fArr = b.f7956b;
        float[] fArr2 = fArr[0];
        float f16 = (fArr2[0] * f13) + (fArr2[1] * f14) + (fArr2[2] * f15);
        float[] fArr3 = fArr[1];
        float f17 = (fArr3[0] * f13) + (fArr3[1] * f14) + (fArr3[2] * f15);
        float[] fArr4 = fArr[2];
        return androidx.core.graphics.a.a(f16, f17, (f13 * fArr4[0]) + (f14 * fArr4[1]) + (f15 * fArr4[2]));
    }

    int p() {
        return o(i.f7986k);
    }
}
