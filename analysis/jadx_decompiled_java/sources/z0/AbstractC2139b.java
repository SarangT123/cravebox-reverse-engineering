package z0;

import androidx.appcompat.app.y;
import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: z0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2139b {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f18179a = true;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f18180b = e();

    /* renamed from: c, reason: collision with root package name */
    private static boolean f18181c = false;

    /* renamed from: d, reason: collision with root package name */
    private static final byte[] f18182d = a("RIFF");

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f18183e = a("WEBP");

    /* renamed from: f, reason: collision with root package name */
    private static final byte[] f18184f = a("VP8 ");

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f18185g = a("VP8L");

    /* renamed from: h, reason: collision with root package name */
    private static final byte[] f18186h = a("VP8X");

    private static byte[] a(String str) {
        try {
            return str.getBytes("ASCII");
        } catch (UnsupportedEncodingException e6) {
            throw new RuntimeException("ASCII not found!", e6);
        }
    }

    public static boolean b(byte[] bArr, int i6) {
        return j(bArr, i6 + 12, f18186h) && ((bArr[i6 + 20] & 2) == 2);
    }

    public static boolean c(byte[] bArr, int i6, int i7) {
        return i7 >= 21 && j(bArr, i6 + 12, f18186h);
    }

    public static boolean d(byte[] bArr, int i6) {
        return j(bArr, i6 + 12, f18186h) && ((bArr[i6 + 20] & 16) == 16);
    }

    private static boolean e() {
        return true;
    }

    public static boolean f(byte[] bArr, int i6) {
        return j(bArr, i6 + 12, f18185g);
    }

    public static boolean g(byte[] bArr, int i6) {
        return j(bArr, i6 + 12, f18184f);
    }

    public static boolean h(byte[] bArr, int i6, int i7) {
        return i7 >= 20 && j(bArr, i6, f18182d) && j(bArr, i6 + 8, f18183e);
    }

    public static InterfaceC2138a i() {
        if (f18181c) {
            return null;
        }
        try {
            y.a(Class.forName("com.facebook.webpsupport.WebpBitmapFactoryImpl").newInstance());
        } catch (Throwable unused) {
        }
        f18181c = true;
        return null;
    }

    private static boolean j(byte[] bArr, int i6, byte[] bArr2) {
        if (bArr2 == null || bArr == null || bArr2.length + i6 > bArr.length) {
            return false;
        }
        for (int i7 = 0; i7 < bArr2.length; i7++) {
            if (bArr[i7 + i6] != bArr2[i7]) {
                return false;
            }
        }
        return true;
    }
}
