package i1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Rect;
import android.os.Build;
import com.facebook.imagepipeline.platform.PreverificationHelper;
import e1.C1435j;
import h1.InterfaceC1512i;
import h1.r;
import java.io.IOException;
import java.io.InputStream;
import q0.AbstractC1825k;
import u0.AbstractC1951a;
import w0.C2015a;
import w0.C2016b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1576c implements f {

    /* renamed from: f, reason: collision with root package name */
    private static final Class f15765f = AbstractC1576c.class;

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f15766g = {-1, -39};

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1512i f15767a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f15768b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f15769c;

    /* renamed from: d, reason: collision with root package name */
    private final PreverificationHelper f15770d;

    /* renamed from: e, reason: collision with root package name */
    final r.d f15771e;

    public AbstractC1576c(InterfaceC1512i interfaceC1512i, r.d dVar, h hVar) {
        this.f15770d = Build.VERSION.SDK_INT >= 26 ? new PreverificationHelper() : null;
        this.f15767a = interfaceC1512i;
        if (interfaceC1512i instanceof r) {
            this.f15768b = hVar.a();
            this.f15769c = hVar.b();
        }
        this.f15771e = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7 A[Catch: all -> 0x00a3, RuntimeException -> 0x00a6, IllegalArgumentException -> 0x00a8, TRY_LEAVE, TryCatch #8 {IllegalArgumentException -> 0x00a8, RuntimeException -> 0x00a6, blocks: (B:36:0x007d, B:39:0x0087, B:49:0x009f, B:68:0x00c7, B:64:0x00c0, B:65:0x00c3, B:62:0x00ba), top: B:98:0x007d, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f1  */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private u0.AbstractC1951a c(java.io.InputStream r9, android.graphics.BitmapFactory.Options r10, android.graphics.Rect r11, android.graphics.ColorSpace r12) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.AbstractC1576c.c(java.io.InputStream, android.graphics.BitmapFactory$Options, android.graphics.Rect, android.graphics.ColorSpace):u0.a");
    }

    private static BitmapFactory.Options e(C1435j c1435j, Bitmap.Config config, boolean z6) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = c1435j.T();
        options.inJustDecodeBounds = true;
        options.inDither = true;
        boolean z7 = Build.VERSION.SDK_INT >= 26 && config == Bitmap.Config.HARDWARE;
        if (!z7) {
            options.inPreferredConfig = config;
        }
        options.inMutable = true;
        if (!z6) {
            BitmapFactory.decodeStream(c1435j.M(), null, options);
            if (options.outWidth == -1 || options.outHeight == -1) {
                throw new IllegalArgumentException();
            }
        }
        if (z7) {
            options.inPreferredConfig = config;
        }
        options.inJustDecodeBounds = false;
        return options;
    }

    @Override // i1.f
    public AbstractC1951a a(C1435j c1435j, Bitmap.Config config, Rect rect, int i6, ColorSpace colorSpace) throws IOException {
        boolean zE0 = c1435j.e0(i6);
        BitmapFactory.Options optionsE = e(c1435j, config, this.f15768b);
        InputStream inputStreamM = c1435j.M();
        AbstractC1825k.g(inputStreamM);
        if (c1435j.V() > i6) {
            inputStreamM = new C2015a(inputStreamM, i6);
        }
        if (!zE0) {
            inputStreamM = new C2016b(inputStreamM, f15766g);
        }
        boolean z6 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            try {
                AbstractC1951a abstractC1951aC = c(inputStreamM, optionsE, rect, colorSpace);
                try {
                    inputStreamM.close();
                    return abstractC1951aC;
                } catch (IOException e6) {
                    e6.printStackTrace();
                    return abstractC1951aC;
                }
            } finally {
            }
        } catch (RuntimeException e7) {
            if (!z6) {
                throw e7;
            }
            AbstractC1951a abstractC1951aA = a(c1435j, Bitmap.Config.ARGB_8888, rect, i6, colorSpace);
            try {
                inputStreamM.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
            return abstractC1951aA;
        }
    }

    @Override // i1.f
    public AbstractC1951a b(C1435j c1435j, Bitmap.Config config, Rect rect, ColorSpace colorSpace) {
        BitmapFactory.Options optionsE = e(c1435j, config, this.f15768b);
        boolean z6 = optionsE.inPreferredConfig != Bitmap.Config.ARGB_8888;
        try {
            return c((InputStream) AbstractC1825k.g(c1435j.M()), optionsE, rect, colorSpace);
        } catch (RuntimeException e6) {
            if (z6) {
                return b(c1435j, Bitmap.Config.ARGB_8888, rect, colorSpace);
            }
            throw e6;
        }
    }

    public abstract int d(int i6, int i7, BitmapFactory.Options options);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: i1.c$a */
    private static final class a implements u0.g {

        /* renamed from: a, reason: collision with root package name */
        private static final a f15772a = new a();

        private a() {
        }

        @Override // u0.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void release(Bitmap bitmap) {
        }
    }
}
