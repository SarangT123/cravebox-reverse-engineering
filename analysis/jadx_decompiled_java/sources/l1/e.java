package l1;

import android.graphics.Matrix;
import e1.C1435j;
import kotlin.jvm.internal.m;
import q0.C1820f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f16280a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final C1820f f16281b;

    static {
        C1820f c1820fD = C1820f.d(2, 7, 4, 5);
        m.e(c1820fD, "of(...)");
        f16281b = c1820fD;
    }

    private e() {
    }

    public static final int a(int i6) {
        return Math.max(1, 8 / i6);
    }

    public static final float b(Y0.g gVar, int i6, int i7) {
        if (gVar == null) {
            return 1.0f;
        }
        float f6 = i6;
        float f7 = i7;
        float fMax = Math.max(gVar.f5521a / f6, gVar.f5522b / f7);
        float f8 = f6 * fMax;
        float f9 = gVar.f5523c;
        if (f8 > f9) {
            fMax = f9 / f6;
        }
        return f7 * fMax > f9 ? f9 / f7 : fMax;
    }

    private final int c(C1435j c1435j) {
        int iQ = c1435j.q();
        if (iQ == 90 || iQ == 180 || iQ == 270) {
            return c1435j.q();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int d(Y0.h rotationOptions, C1435j encodedImage) {
        m.f(rotationOptions, "rotationOptions");
        m.f(encodedImage, "encodedImage");
        int iV0 = encodedImage.v0();
        C1820f c1820f = f16281b;
        int iIndexOf = c1820f.indexOf(Integer.valueOf(iV0));
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("Only accepts inverted exif orientations");
        }
        E e6 = c1820f.get((iIndexOf + ((!rotationOptions.h() ? rotationOptions.f() : 0) / 90)) % c1820f.size());
        m.e(e6, "get(...)");
        return ((Number) e6).intValue();
    }

    public static final int e(Y0.h rotationOptions, C1435j encodedImage) {
        m.f(rotationOptions, "rotationOptions");
        m.f(encodedImage, "encodedImage");
        if (!rotationOptions.g()) {
            return 0;
        }
        int iC = f16280a.c(encodedImage);
        return rotationOptions.h() ? iC : (iC + rotationOptions.f()) % 360;
    }

    public static final int f(Y0.h rotationOptions, Y0.g gVar, C1435j encodedImage, boolean z6) {
        m.f(rotationOptions, "rotationOptions");
        m.f(encodedImage, "encodedImage");
        if (!z6 || gVar == null) {
            return 8;
        }
        int iE = e(rotationOptions, encodedImage);
        int iD = f16281b.contains(Integer.valueOf(encodedImage.v0())) ? d(rotationOptions, encodedImage) : 0;
        boolean z7 = iE == 90 || iE == 270 || iD == 5 || iD == 7;
        int iK = k(b(gVar, z7 ? encodedImage.b() : encodedImage.e(), z7 ? encodedImage.e() : encodedImage.b()), gVar.f5524d);
        if (iK > 8) {
            return 8;
        }
        if (iK < 1) {
            return 1;
        }
        return iK;
    }

    public static final Matrix g(C1435j encodedImage, Y0.h rotationOptions) {
        m.f(encodedImage, "encodedImage");
        m.f(rotationOptions, "rotationOptions");
        if (f16281b.contains(Integer.valueOf(encodedImage.v0()))) {
            return f16280a.h(d(rotationOptions, encodedImage));
        }
        int iE = e(rotationOptions, encodedImage);
        if (iE == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(iE);
        return matrix;
    }

    private final Matrix h(int i6) {
        Matrix matrix = new Matrix();
        if (i6 == 2) {
            matrix.setScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i6 == 7) {
            matrix.setRotate(-90.0f);
            matrix.postScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i6 == 4) {
            matrix.setRotate(180.0f);
            matrix.postScale(-1.0f, 1.0f);
            return matrix;
        }
        if (i6 != 5) {
            return null;
        }
        matrix.setRotate(90.0f);
        matrix.postScale(-1.0f, 1.0f);
        return matrix;
    }

    public static final boolean i(int i6) {
        switch (i6) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static final boolean j(int i6) {
        return i6 >= 0 && i6 <= 270 && i6 % 90 == 0;
    }

    public static final int k(float f6, float f7) {
        return (int) (f7 + (f6 * 8));
    }
}
