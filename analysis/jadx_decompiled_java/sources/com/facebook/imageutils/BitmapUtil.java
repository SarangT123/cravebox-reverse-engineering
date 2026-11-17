package com.facebook.imageutils;

import S4.f;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.util.Pair;
import com.facebook.imageutils.BitmapUtil;
import g5.InterfaceC1490a;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.jvm.internal.m;
import r.e;
import t0.b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BitmapUtil {
    public static final int ALPHA_8_BYTES_PER_PIXEL = 1;
    public static final int ARGB_4444_BYTES_PER_PIXEL = 2;
    public static final int ARGB_8888_BYTES_PER_PIXEL = 4;
    public static final float MAX_BITMAP_DIMENSION = 2048.0f;
    public static final int RGBA_1010102_BYTES_PER_PIXEL = 4;
    public static final int RGBA_F16_BYTES_PER_PIXEL = 8;
    public static final int RGB_565_BYTES_PER_PIXEL = 2;

    /* renamed from: b, reason: collision with root package name */
    private static boolean f10641b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f10642c;
    public static final BitmapUtil INSTANCE = new BitmapUtil();

    /* renamed from: a, reason: collision with root package name */
    private static final Lazy f10640a = f.b(new InterfaceC1490a() { // from class: o1.b
        @Override // g5.InterfaceC1490a
        public final Object invoke() {
            return BitmapUtil.b();
        }
    });

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Bitmap.Config.RGB_565.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Bitmap.Config.RGBA_F16.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Bitmap.Config.RGBA_1010102.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Bitmap.Config.HARDWARE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private BitmapUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e b() {
        return new e(12);
    }

    private final ByteBuffer c() {
        return f10641b ? b.f17320a.acquire() : (ByteBuffer) d().acquire();
    }

    private final e d() {
        return (e) f10640a.getValue();
    }

    public static final Pair<Integer, Integer> decodeDimensions(byte[] bArr) {
        return decodeDimensions(new ByteArrayInputStream(bArr));
    }

    public static final ImageMetaData decodeDimensionsAndColorSpace(InputStream inputStream) {
        if (inputStream == null) {
            throw new IllegalStateException("Required value was null.");
        }
        BitmapUtil bitmapUtil = INSTANCE;
        ByteBuffer byteBufferE = bitmapUtil.e();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            options.inTempStorage = byteBufferE.array();
            bitmapUtil.decodeStreamInternal(inputStream, null, options);
            ImageMetaData imageMetaData = new ImageMetaData(options.outWidth, options.outHeight, Build.VERSION.SDK_INT >= 26 ? options.outColorSpace : null);
            bitmapUtil.f(byteBufferE);
            return imageMetaData;
        } catch (Throwable th) {
            INSTANCE.f(byteBufferE);
            throw th;
        }
    }

    private final ByteBuffer e() {
        ByteBuffer byteBufferC = c();
        if (byteBufferC != null) {
            return byteBufferC;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(b.c());
        m.e(byteBufferAllocate, "allocate(...)");
        return byteBufferAllocate;
    }

    private final void f(ByteBuffer byteBuffer) {
        if (f10641b) {
            return;
        }
        d().release(byteBuffer);
    }

    @SuppressLint({"NewApi"})
    public static final int getPixelSizeForBitmapConfig(Bitmap.Config config) {
        switch (config == null ? -1 : WhenMappings.$EnumSwitchMapping$0[config.ordinal()]) {
            case 1:
                return 4;
            case 2:
                return 1;
            case 3:
            case 4:
                return 2;
            case 5:
                return 8;
            case 6:
            case 7:
                return 4;
            default:
                throw new UnsupportedOperationException("The provided Bitmap.Config is not supported");
        }
    }

    public static final int getSizeInByteForBitmap(int i6, int i7, Bitmap.Config config) {
        if (i6 <= 0) {
            throw new IllegalArgumentException(("width must be > 0, width is: " + i6).toString());
        }
        if (i7 <= 0) {
            throw new IllegalArgumentException(("height must be > 0, height is: " + i7).toString());
        }
        int pixelSizeForBitmapConfig = getPixelSizeForBitmapConfig(config);
        int i8 = i6 * i7 * pixelSizeForBitmapConfig;
        if (i8 > 0) {
            return i8;
        }
        throw new IllegalStateException(("size must be > 0: size: " + i8 + ", width: " + i6 + ", height: " + i7 + ", pixelSize: " + pixelSizeForBitmapConfig).toString());
    }

    @SuppressLint({"NewApi"})
    public static final int getSizeInBytes(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        try {
            return bitmap.getAllocationByteCount();
        } catch (NullPointerException unused) {
            return bitmap.getByteCount();
        }
    }

    public static final void setFixDecodeDrmImageCrash(boolean z6) {
        f10642c = z6;
    }

    public static final void setUseDecodeBufferHelper(boolean z6) {
        f10641b = z6;
    }

    public final Bitmap decodeStreamInternal(InputStream inputStream, Rect rect, BitmapFactory.Options options) {
        if (!f10642c) {
            return BitmapFactory.decodeStream(inputStream, rect, options);
        }
        try {
            return BitmapFactory.decodeStream(inputStream, rect, options);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static final Pair<Integer, Integer> decodeDimensions(Uri uri) {
        m.f(uri, "uri");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(uri.getPath(), options);
        if (options.outWidth == -1 || options.outHeight == -1) {
            return null;
        }
        return new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    public static final Pair<Integer, Integer> decodeDimensions(InputStream inputStream) {
        if (inputStream != null) {
            BitmapUtil bitmapUtil = INSTANCE;
            ByteBuffer byteBufferE = bitmapUtil.e();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                options.inTempStorage = byteBufferE.array();
                Pair<Integer, Integer> pair = null;
                bitmapUtil.decodeStreamInternal(inputStream, null, options);
                if (options.outWidth != -1 && options.outHeight != -1) {
                    pair = new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
                }
                bitmapUtil.f(byteBufferE);
                return pair;
            } catch (Throwable th) {
                INSTANCE.f(byteBufferE);
                throw th;
            }
        }
        throw new IllegalStateException("Required value was null.");
    }
}
