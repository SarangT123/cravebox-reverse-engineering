package l1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.os.Build;
import e1.C1435j;
import java.io.OutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements InterfaceC1656c {

    /* renamed from: d, reason: collision with root package name */
    public static final a f16287d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final boolean f16288a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16289b;

    /* renamed from: c, reason: collision with root package name */
    private final String f16290c = "SimpleImageTranscoder";

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Bitmap.CompressFormat b(U0.c cVar) {
            return cVar == null ? Bitmap.CompressFormat.JPEG : cVar == U0.b.f4623b ? Bitmap.CompressFormat.JPEG : cVar == U0.b.f4624c ? Bitmap.CompressFormat.PNG : U0.b.a(cVar) ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG;
        }

        private a() {
        }
    }

    public g(boolean z6, int i6) {
        this.f16288a = z6;
        this.f16289b = i6;
    }

    private final int e(C1435j c1435j, Y0.h hVar, Y0.g gVar) {
        if (this.f16288a) {
            return C1654a.b(hVar, gVar, c1435j, this.f16289b);
        }
        return 1;
    }

    @Override // l1.InterfaceC1656c
    public String a() {
        return this.f16290c;
    }

    @Override // l1.InterfaceC1656c
    public C1655b b(C1435j encodedImage, OutputStream outputStream, Y0.h hVar, Y0.g gVar, U0.c cVar, Integer num, ColorSpace colorSpace) throws Throwable {
        Bitmap bitmapCreateBitmap;
        m.f(encodedImage, "encodedImage");
        m.f(outputStream, "outputStream");
        Integer num2 = num == null ? 85 : num;
        Y0.h hVarA = hVar == null ? Y0.h.f5525c.a() : hVar;
        int iE = e(encodedImage, hVarA, gVar);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = iE;
        if (colorSpace != null && Build.VERSION.SDK_INT >= 26) {
            options.inPreferredColorSpace = colorSpace;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(encodedImage.M(), null, options);
            if (bitmapDecodeStream == null) {
                AbstractC1855a.m("SimpleImageTranscoder", "Couldn't decode the EncodedImage InputStream ! ");
                return new C1655b(2);
            }
            Matrix matrixG = e.g(encodedImage, hVarA);
            if (matrixG != null) {
                try {
                    bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeStream, 0, 0, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight(), matrixG, false);
                } catch (OutOfMemoryError e6) {
                    e = e6;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    AbstractC1855a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    C1655b c1655b = new C1655b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return c1655b;
                } catch (Throwable th) {
                    th = th;
                    bitmapCreateBitmap = bitmapDecodeStream;
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    throw th;
                }
            } else {
                bitmapCreateBitmap = bitmapDecodeStream;
            }
            try {
                try {
                    bitmapCreateBitmap.compress(f16287d.b(cVar), num2.intValue(), outputStream);
                    C1655b c1655b2 = new C1655b(iE > 1 ? 0 : 1);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return c1655b2;
                } catch (OutOfMemoryError e7) {
                    e = e7;
                    AbstractC1855a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e);
                    C1655b c1655b3 = new C1655b(2);
                    bitmapCreateBitmap.recycle();
                    bitmapDecodeStream.recycle();
                    return c1655b3;
                }
            } catch (Throwable th2) {
                th = th2;
                bitmapCreateBitmap.recycle();
                bitmapDecodeStream.recycle();
                throw th;
            }
        } catch (OutOfMemoryError e8) {
            AbstractC1855a.n("SimpleImageTranscoder", "Out-Of-Memory during transcode", e8);
            return new C1655b(2);
        }
    }

    @Override // l1.InterfaceC1656c
    public boolean c(C1435j encodedImage, Y0.h hVar, Y0.g gVar) {
        m.f(encodedImage, "encodedImage");
        if (hVar == null) {
            hVar = Y0.h.f5525c.a();
        }
        return this.f16288a && C1654a.b(hVar, gVar, encodedImage, this.f16289b) > 1;
    }

    @Override // l1.InterfaceC1656c
    public boolean d(U0.c imageFormat) {
        m.f(imageFormat, "imageFormat");
        return imageFormat == U0.b.f4633l || imageFormat == U0.b.f4623b;
    }
}
