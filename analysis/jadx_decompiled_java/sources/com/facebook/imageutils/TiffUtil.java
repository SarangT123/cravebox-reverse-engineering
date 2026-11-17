package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TiffUtil {
    public static final int TIFF_BYTE_ORDER_BIG_END = 1296891946;
    public static final int TIFF_BYTE_ORDER_LITTLE_END = 1229531648;
    public static final int TIFF_TAG_ORIENTATION = 274;
    public static final int TIFF_TYPE_SHORT = 3;
    public static final TiffUtil INSTANCE = new TiffUtil();

    /* renamed from: a, reason: collision with root package name */
    private static final Class f10645a = TiffUtil.class;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f10646a;

        /* renamed from: b, reason: collision with root package name */
        private int f10647b;

        /* renamed from: c, reason: collision with root package name */
        private int f10648c;

        public final int a() {
            return this.f10647b;
        }

        public final int b() {
            return this.f10648c;
        }

        public final boolean c() {
            return this.f10646a;
        }

        public final void d(int i6) {
            this.f10647b = i6;
        }

        public final void e(int i6) {
            this.f10648c = i6;
        }

        public final void f(boolean z6) {
            this.f10646a = z6;
        }
    }

    private TiffUtil() {
    }

    private final int a(InputStream inputStream, int i6, boolean z6) {
        if (i6 >= 10 && StreamProcessor.readPackedInt(inputStream, 2, z6) == 3 && StreamProcessor.readPackedInt(inputStream, 4, z6) == 1) {
            return StreamProcessor.readPackedInt(inputStream, 2, z6);
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int b(java.io.InputStream r7, int r8, boolean r9, int r10) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 14
            r1 = 0
            if (r8 >= r0) goto L6
            return r1
        L6:
            r0 = 2
            int r2 = com.facebook.imageutils.StreamProcessor.readPackedInt(r7, r0, r9)
            int r8 = r8 + (-2)
        Ld:
            int r3 = r2 + (-1)
            if (r2 <= 0) goto L27
            r2 = 12
            if (r8 < r2) goto L27
            int r2 = com.facebook.imageutils.StreamProcessor.readPackedInt(r7, r0, r9)
            int r4 = r8 + (-2)
            if (r2 != r10) goto L1e
            return r4
        L1e:
            r4 = 10
            r7.skip(r4)
            int r8 = r8 + (-12)
            r2 = r3
            goto Ld
        L27:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imageutils.TiffUtil.b(java.io.InputStream, int, boolean, int):int");
    }

    private final int c(InputStream inputStream, int i6, a aVar) {
        if (i6 <= 8) {
            return 0;
        }
        aVar.d(StreamProcessor.readPackedInt(inputStream, 4, false));
        if (aVar.a() != 1229531648 && aVar.a() != 1296891946) {
            AbstractC1855a.i(f10645a, "Invalid TIFF header");
            return 0;
        }
        aVar.f(aVar.a() == 1229531648);
        aVar.e(StreamProcessor.readPackedInt(inputStream, 4, aVar.c()));
        int i7 = i6 - 8;
        if (aVar.b() >= 8 && aVar.b() - 8 <= i7) {
            return i7;
        }
        AbstractC1855a.i(f10645a, "Invalid offset");
        return 0;
    }

    public static final int getAutoRotateAngleFromOrientation(int i6) {
        if (i6 == 0 || i6 == 1) {
            return 0;
        }
        if (i6 == 3) {
            return 180;
        }
        if (i6 != 6) {
            return i6 != 8 ? 0 : 270;
        }
        return 90;
    }

    public static final int readOrientationFromTIFF(InputStream stream, int i6) throws IOException {
        m.f(stream, "stream");
        a aVar = new a();
        TiffUtil tiffUtil = INSTANCE;
        int iC = tiffUtil.c(stream, i6, aVar);
        int iB = aVar.b() - 8;
        if (iC == 0 || iB > iC) {
            return 0;
        }
        stream.skip(iB);
        return tiffUtil.a(stream, tiffUtil.b(stream, iC - iB, aVar.c(), TIFF_TAG_ORIENTATION), aVar.c());
    }
}
