package com.facebook.imagepipeline.nativecode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.common.TooManyBitmapsException;
import com.facebook.imageutils.BitmapUtil;
import e1.C1435j;
import h1.C1510g;
import h1.C1511h;
import java.util.Locale;
import q0.AbstractC1825k;
import q0.InterfaceC1818d;
import q0.p;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public abstract class DalvikPurgeableDecoder implements i1.f {

    /* renamed from: b, reason: collision with root package name */
    protected static final byte[] f10276b;

    /* renamed from: a, reason: collision with root package name */
    private final C1510g f10277a = C1511h.a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    @com.facebook.soloader.g
    private static class OreoUtils {
        private OreoUtils() {
        }

        static void a(BitmapFactory.Options options, ColorSpace colorSpace) {
            if (colorSpace == null) {
                colorSpace = ColorSpace.get(ColorSpace.Named.SRGB);
            }
            options.inPreferredColorSpace = colorSpace;
        }
    }

    static {
        d.a();
        f10276b = new byte[]{-1, -39};
    }

    protected DalvikPurgeableDecoder() {
    }

    public static boolean e(AbstractC1951a abstractC1951a, int i6) {
        PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) abstractC1951a.V();
        return i6 >= 2 && pooledByteBuffer.d(i6 + (-2)) == -1 && pooledByteBuffer.d(i6 - 1) == -39;
    }

    public static BitmapFactory.Options f(int i6, Bitmap.Config config) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDither = true;
        options.inPreferredConfig = config;
        options.inPurgeable = true;
        options.inInputShareable = true;
        options.inSampleSize = i6;
        options.inMutable = true;
        return options;
    }

    @InterfaceC1818d
    private static native void nativePinBitmap(Bitmap bitmap);

    @Override // i1.f
    public AbstractC1951a a(C1435j c1435j, Bitmap.Config config, Rect rect, int i6, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(c1435j.T(), config);
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(optionsF, colorSpace);
        }
        AbstractC1951a abstractC1951aT = c1435j.t();
        AbstractC1825k.g(abstractC1951aT);
        try {
            return g(d(abstractC1951aT, i6, optionsF));
        } finally {
            AbstractC1951a.T(abstractC1951aT);
        }
    }

    @Override // i1.f
    public AbstractC1951a b(C1435j c1435j, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsF = f(c1435j.T(), config);
        if (Build.VERSION.SDK_INT >= 26) {
            OreoUtils.a(optionsF, colorSpace);
        }
        AbstractC1951a abstractC1951aT = c1435j.t();
        AbstractC1825k.g(abstractC1951aT);
        try {
            return g(c(abstractC1951aT, optionsF));
        } finally {
            AbstractC1951a.T(abstractC1951aT);
        }
    }

    protected abstract Bitmap c(AbstractC1951a abstractC1951a, BitmapFactory.Options options);

    protected abstract Bitmap d(AbstractC1951a abstractC1951a, int i6, BitmapFactory.Options options);

    public AbstractC1951a g(Bitmap bitmap) {
        AbstractC1825k.g(bitmap);
        try {
            nativePinBitmap(bitmap);
            if (this.f10277a.g(bitmap)) {
                return AbstractC1951a.h0(bitmap, this.f10277a.e());
            }
            int sizeInBytes = BitmapUtil.getSizeInBytes(bitmap);
            bitmap.recycle();
            throw new TooManyBitmapsException(String.format(Locale.US, "Attempted to pin a bitmap of size %d bytes. The current pool count is %d, the current pool size is %d bytes. The current pool max count is %d, the current pool max size is %d bytes.", Integer.valueOf(sizeInBytes), Integer.valueOf(this.f10277a.b()), Long.valueOf(this.f10277a.f()), Integer.valueOf(this.f10277a.c()), Integer.valueOf(this.f10277a.d())));
        } catch (Exception e6) {
            bitmap.recycle();
            throw p.a(e6);
        }
    }
}
