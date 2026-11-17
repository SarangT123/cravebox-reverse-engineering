package androidx.datastore.preferences.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0604t {

    /* renamed from: a, reason: collision with root package name */
    static final Charset f8600a = Charset.forName("US-ASCII");

    /* renamed from: b, reason: collision with root package name */
    static final Charset f8601b = Charset.forName("UTF-8");

    /* renamed from: c, reason: collision with root package name */
    static final Charset f8602c = Charset.forName("ISO-8859-1");

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f8603d;

    /* renamed from: e, reason: collision with root package name */
    public static final ByteBuffer f8604e;

    /* renamed from: f, reason: collision with root package name */
    public static final AbstractC0592g f8605f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.t$a */
    public interface a {
        boolean a(int i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.t$b */
    public interface b extends List, RandomAccess {
        void h();

        b k(int i6);

        boolean u();
    }

    static {
        byte[] bArr = new byte[0];
        f8603d = bArr;
        f8604e = ByteBuffer.wrap(bArr);
        f8605f = AbstractC0592g.i(bArr);
    }

    static Object a(Object obj) {
        obj.getClass();
        return obj;
    }

    static Object b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z6) {
        return z6 ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i6, int i7) {
        int iG = g(i7, bArr, i6, i7);
        if (iG == 0) {
            return 1;
        }
        return iG;
    }

    public static int f(long j6) {
        return (int) (j6 ^ (j6 >>> 32));
    }

    static int g(int i6, byte[] bArr, int i7, int i8) {
        for (int i9 = i7; i9 < i7 + i8; i9++) {
            i6 = (i6 * 31) + bArr[i9];
        }
        return i6;
    }
}
