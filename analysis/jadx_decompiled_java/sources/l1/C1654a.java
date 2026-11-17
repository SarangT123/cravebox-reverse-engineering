package l1;

import e1.C1435j;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1654a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1654a f16278a = new C1654a();

    private C1654a() {
    }

    public static final float a(Y0.h rotationOptions, Y0.g gVar, C1435j encodedImage) {
        m.f(rotationOptions, "rotationOptions");
        m.f(encodedImage, "encodedImage");
        if (!C1435j.g0(encodedImage)) {
            throw new IllegalStateException("Check failed.");
        }
        if (gVar == null || gVar.f5522b <= 0 || gVar.f5521a <= 0 || encodedImage.e() == 0 || encodedImage.b() == 0) {
            return 1.0f;
        }
        int iD = f16278a.d(rotationOptions, encodedImage);
        boolean z6 = iD == 90 || iD == 270;
        int iB = z6 ? encodedImage.b() : encodedImage.e();
        int iE = z6 ? encodedImage.e() : encodedImage.b();
        float f6 = gVar.f5521a / iB;
        float f7 = gVar.f5522b / iE;
        float fB = j5.d.b(f6, f7);
        AbstractC1855a.D("DownsampleUtil", "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f", Integer.valueOf(gVar.f5521a), Integer.valueOf(gVar.f5522b), Integer.valueOf(iB), Integer.valueOf(iE), Float.valueOf(f6), Float.valueOf(f7), Float.valueOf(fB));
        return fB;
    }

    public static final int b(Y0.h rotationOptions, Y0.g gVar, C1435j encodedImage, int i6) {
        m.f(rotationOptions, "rotationOptions");
        m.f(encodedImage, "encodedImage");
        if (!C1435j.g0(encodedImage)) {
            return 1;
        }
        float fA = a(rotationOptions, gVar, encodedImage);
        int iF = encodedImage.F() == U0.b.f4623b ? f(fA) : e(fA);
        int iMax = Math.max(encodedImage.b(), encodedImage.e());
        float f6 = gVar != null ? gVar.f5523c : i6;
        while (iMax / iF > f6) {
            iF = encodedImage.F() == U0.b.f4623b ? iF * 2 : iF + 1;
        }
        return iF;
    }

    public static final int c(C1435j encodedImage, int i6, int i7) {
        m.f(encodedImage, "encodedImage");
        int iT = encodedImage.T();
        while ((((encodedImage.e() * encodedImage.b()) * i6) / iT) / iT > i7) {
            iT *= 2;
        }
        return iT;
    }

    private final int d(Y0.h hVar, C1435j c1435j) {
        if (!hVar.h()) {
            return 0;
        }
        int iQ = c1435j.q();
        if (iQ == 0 || iQ == 90 || iQ == 180 || iQ == 270) {
            return iQ;
        }
        throw new IllegalStateException("Check failed.");
    }

    public static final int e(float f6) {
        if (f6 > 0.6666667f) {
            return 1;
        }
        int i6 = 2;
        while (true) {
            double d6 = i6;
            if ((1.0d / d6) + ((1.0d / (Math.pow(d6, 2.0d) - d6)) * 0.33333334f) <= f6) {
                return i6 - 1;
            }
            i6++;
        }
    }

    public static final int f(float f6) {
        if (f6 > 0.6666667f) {
            return 1;
        }
        int i6 = 2;
        while (true) {
            int i7 = i6 * 2;
            double d6 = 1.0d / i7;
            if (d6 + (0.33333334f * d6) <= f6) {
                return i6;
            }
            i6 = i7;
        }
    }
}
