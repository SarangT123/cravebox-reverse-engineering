package com.facebook.imagepipeline.nativecode;

import Y0.h;
import android.graphics.ColorSpace;
import e1.C1435j;
import java.io.InputStream;
import java.io.OutputStream;
import l1.C1654a;
import l1.C1655b;
import l1.InterfaceC1656c;
import q0.AbstractC1816b;
import q0.AbstractC1825k;
import q0.InterfaceC1818d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class NativeJpegTranscoder implements InterfaceC1656c {

    /* renamed from: a, reason: collision with root package name */
    private boolean f10278a;

    /* renamed from: b, reason: collision with root package name */
    private int f10279b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f10280c;

    public NativeJpegTranscoder(boolean z6, int i6, boolean z7, boolean z8) {
        this.f10278a = z6;
        this.f10279b = i6;
        this.f10280c = z7;
        if (z8) {
            g.a();
        }
    }

    public static void e(InputStream inputStream, OutputStream outputStream, int i6, int i7, int i8) {
        g.a();
        AbstractC1825k.b(Boolean.valueOf(i7 >= 1));
        AbstractC1825k.b(Boolean.valueOf(i7 <= 16));
        AbstractC1825k.b(Boolean.valueOf(i8 >= 0));
        AbstractC1825k.b(Boolean.valueOf(i8 <= 100));
        AbstractC1825k.b(Boolean.valueOf(l1.e.j(i6)));
        AbstractC1825k.c((i7 == 8 && i6 == 0) ? false : true, "no transformation requested");
        nativeTranscodeJpeg((InputStream) AbstractC1825k.g(inputStream), (OutputStream) AbstractC1825k.g(outputStream), i6, i7, i8);
    }

    public static void f(InputStream inputStream, OutputStream outputStream, int i6, int i7, int i8) {
        g.a();
        AbstractC1825k.b(Boolean.valueOf(i7 >= 1));
        AbstractC1825k.b(Boolean.valueOf(i7 <= 16));
        AbstractC1825k.b(Boolean.valueOf(i8 >= 0));
        AbstractC1825k.b(Boolean.valueOf(i8 <= 100));
        AbstractC1825k.b(Boolean.valueOf(l1.e.i(i6)));
        AbstractC1825k.c((i7 == 8 && i6 == 1) ? false : true, "no transformation requested");
        nativeTranscodeJpegWithExifOrientation((InputStream) AbstractC1825k.g(inputStream), (OutputStream) AbstractC1825k.g(outputStream), i6, i7, i8);
    }

    @InterfaceC1818d
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i6, int i7, int i8);

    @InterfaceC1818d
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i6, int i7, int i8);

    @Override // l1.InterfaceC1656c
    public String a() {
        return "NativeJpegTranscoder";
    }

    @Override // l1.InterfaceC1656c
    public C1655b b(C1435j c1435j, OutputStream outputStream, h hVar, Y0.g gVar, U0.c cVar, Integer num, ColorSpace colorSpace) {
        if (num == null) {
            num = 85;
        }
        if (hVar == null) {
            hVar = h.c();
        }
        int iB = C1654a.b(hVar, gVar, c1435j, this.f10279b);
        try {
            int iF = l1.e.f(hVar, gVar, c1435j, this.f10278a);
            int iA = l1.e.a(iB);
            if (this.f10280c) {
                iF = iA;
            }
            InputStream inputStreamM = c1435j.M();
            if (l1.e.f16281b.contains(Integer.valueOf(c1435j.v0()))) {
                f((InputStream) AbstractC1825k.h(inputStreamM, "Cannot transcode from null input stream!"), outputStream, l1.e.d(hVar, c1435j), iF, num.intValue());
            } else {
                e((InputStream) AbstractC1825k.h(inputStreamM, "Cannot transcode from null input stream!"), outputStream, l1.e.e(hVar, c1435j), iF, num.intValue());
            }
            AbstractC1816b.b(inputStreamM);
            return new C1655b(iB != 1 ? 0 : 1);
        } catch (Throwable th) {
            AbstractC1816b.b(null);
            throw th;
        }
    }

    @Override // l1.InterfaceC1656c
    public boolean c(C1435j c1435j, h hVar, Y0.g gVar) {
        if (hVar == null) {
            hVar = h.c();
        }
        return l1.e.f(hVar, gVar, c1435j, this.f10278a) < 8;
    }

    @Override // l1.InterfaceC1656c
    public boolean d(U0.c cVar) {
        return cVar == U0.b.f4623b;
    }
}
