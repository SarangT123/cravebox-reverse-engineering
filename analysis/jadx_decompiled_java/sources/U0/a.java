package U0;

import T4.AbstractC0384i;
import U0.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import z0.AbstractC2139b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements c.b {

    /* renamed from: c, reason: collision with root package name */
    private static final byte[] f4603c;

    /* renamed from: d, reason: collision with root package name */
    private static final int f4604d;

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f4605e;

    /* renamed from: f, reason: collision with root package name */
    private static final int f4606f;

    /* renamed from: i, reason: collision with root package name */
    private static final byte[] f4609i;

    /* renamed from: j, reason: collision with root package name */
    private static final int f4610j;

    /* renamed from: k, reason: collision with root package name */
    private static final byte[] f4611k;

    /* renamed from: l, reason: collision with root package name */
    private static final int f4612l;

    /* renamed from: m, reason: collision with root package name */
    private static final byte[] f4613m;

    /* renamed from: n, reason: collision with root package name */
    private static final byte[][] f4614n;

    /* renamed from: o, reason: collision with root package name */
    private static final byte[] f4615o;

    /* renamed from: p, reason: collision with root package name */
    private static final byte[] f4616p;

    /* renamed from: q, reason: collision with root package name */
    private static final int f4617q;

    /* renamed from: r, reason: collision with root package name */
    private static final byte[] f4618r;

    /* renamed from: s, reason: collision with root package name */
    private static final byte[] f4619s;

    /* renamed from: t, reason: collision with root package name */
    private static final byte[] f4620t;

    /* renamed from: a, reason: collision with root package name */
    private final int f4621a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0095a f4602b = new C0095a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final byte[] f4607g = f.a("GIF87a");

    /* renamed from: h, reason: collision with root package name */
    private static final byte[] f4608h = f.a("GIF89a");

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: U0.a$a, reason: collision with other inner class name */
    public static final class C0095a {
        public /* synthetic */ C0095a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final int k(byte[] bArr) {
            if (bArr.length < 4) {
                return -1;
            }
            return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final c l(byte[] bArr, int i6) {
            if (AbstractC2139b.h(bArr, 0, i6)) {
                return AbstractC2139b.g(bArr, 0) ? b.f4628g : AbstractC2139b.f(bArr, 0) ? b.f4629h : AbstractC2139b.c(bArr, 0, i6) ? AbstractC2139b.b(bArr, 0) ? b.f4632k : AbstractC2139b.d(bArr, 0) ? b.f4631j : b.f4630i : c.f4639d;
            }
            throw new IllegalStateException("Check failed.");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean m(byte[] bArr, int i6) {
            if (i6 >= 12 && k(bArr) >= 8 && f.b(bArr, a.f4619s, 4)) {
                return f.b(bArr, a.f4620t, 8);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean n(byte[] bArr, int i6) {
            return i6 >= 4 && f.c(bArr, a.f4618r);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean o(byte[] bArr, int i6) {
            if (i6 < a.f4609i.length) {
                return false;
            }
            return f.c(bArr, a.f4609i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean p(byte[] bArr, int i6) {
            if (i6 >= a.f4617q) {
                return f.c(bArr, a.f4615o) || f.c(bArr, a.f4616p);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean q(byte[] bArr, int i6) {
            if (i6 < 6) {
                return false;
            }
            return f.c(bArr, a.f4607g) || f.c(bArr, a.f4608h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean r(byte[] bArr, int i6) {
            if (i6 < 12 || bArr[3] < 8 || !f.b(bArr, a.f4613m, 4)) {
                return false;
            }
            for (byte[] bArr2 : a.f4614n) {
                if (f.b(bArr, bArr2, 8)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean s(byte[] bArr, int i6) {
            if (i6 < a.f4611k.length) {
                return false;
            }
            return f.c(bArr, a.f4611k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean t(byte[] bArr, int i6) {
            return i6 >= a.f4603c.length && f.c(bArr, a.f4603c);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean u(byte[] bArr, int i6) {
            return i6 >= a.f4605e.length && f.c(bArr, a.f4605e);
        }

        private C0095a() {
        }
    }

    static {
        byte[] bArr = {-1, -40, -1};
        f4603c = bArr;
        f4604d = bArr.length;
        byte[] bArr2 = {-119, 80, 78, 71, 13, 10, 26, 10};
        f4605e = bArr2;
        f4606f = bArr2.length;
        byte[] bArrA = f.a("BM");
        f4609i = bArrA;
        f4610j = bArrA.length;
        byte[] bArr3 = {0, 0, 1, 0};
        f4611k = bArr3;
        f4612l = bArr3.length;
        f4613m = f.a("ftyp");
        f4614n = new byte[][]{f.a("heic"), f.a("heix"), f.a("hevc"), f.a("hevx"), f.a("mif1"), f.a("msf1")};
        byte[] bArr4 = {73, 73, 42, 0};
        f4615o = bArr4;
        f4616p = new byte[]{77, 77, 0, 42};
        f4617q = bArr4.length;
        f4618r = new byte[]{3, 0, 8, 0};
        f4619s = f.a("ftyp");
        f4620t = f.a("avif");
    }

    public a() {
        Object objG = AbstractC0384i.G(new Integer[]{21, 20, Integer.valueOf(f4604d), Integer.valueOf(f4606f), 6, Integer.valueOf(f4610j), Integer.valueOf(f4612l), 12, 4, 12});
        if (objG == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f4621a = ((Number) objG).intValue();
    }

    @Override // U0.c.b
    public int a() {
        return this.f4621a;
    }

    @Override // U0.c.b
    public c b(byte[] headerBytes, int i6) {
        m.f(headerBytes, "headerBytes");
        if (AbstractC2139b.h(headerBytes, 0, i6)) {
            return f4602b.l(headerBytes, i6);
        }
        C0095a c0095a = f4602b;
        return c0095a.t(headerBytes, i6) ? b.f4623b : c0095a.u(headerBytes, i6) ? b.f4624c : c0095a.q(headerBytes, i6) ? b.f4625d : c0095a.o(headerBytes, i6) ? b.f4626e : c0095a.s(headerBytes, i6) ? b.f4627f : c0095a.m(headerBytes, i6) ? b.f4636o : c0095a.r(headerBytes, i6) ? b.f4633l : c0095a.n(headerBytes, i6) ? b.f4635n : c0095a.p(headerBytes, i6) ? b.f4634m : c.f4639d;
    }
}
