package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.i0;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d0 {

    /* renamed from: f, reason: collision with root package name */
    private static final d0 f8397f = new d0(0, new int[0], new Object[0], false);

    /* renamed from: a, reason: collision with root package name */
    private int f8398a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f8399b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f8400c;

    /* renamed from: d, reason: collision with root package name */
    private int f8401d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8402e;

    private d0() {
        this(0, new int[8], new Object[8], true);
    }

    private void b(int i6) {
        int[] iArr = this.f8399b;
        if (i6 > iArr.length) {
            int i7 = this.f8398a;
            int i8 = i7 + (i7 / 2);
            if (i8 >= i6) {
                i6 = i8;
            }
            if (i6 < 8) {
                i6 = 8;
            }
            this.f8399b = Arrays.copyOf(iArr, i6);
            this.f8400c = Arrays.copyOf(this.f8400c, i6);
        }
    }

    public static d0 c() {
        return f8397f;
    }

    private static int f(int[] iArr, int i6) {
        int i7 = 17;
        for (int i8 = 0; i8 < i6; i8++) {
            i7 = (i7 * 31) + iArr[i8];
        }
        return i7;
    }

    private static int g(Object[] objArr, int i6) {
        int iHashCode = 17;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return iHashCode;
    }

    static d0 j(d0 d0Var, d0 d0Var2) {
        int i6 = d0Var.f8398a + d0Var2.f8398a;
        int[] iArrCopyOf = Arrays.copyOf(d0Var.f8399b, i6);
        System.arraycopy(d0Var2.f8399b, 0, iArrCopyOf, d0Var.f8398a, d0Var2.f8398a);
        Object[] objArrCopyOf = Arrays.copyOf(d0Var.f8400c, i6);
        System.arraycopy(d0Var2.f8400c, 0, objArrCopyOf, d0Var.f8398a, d0Var2.f8398a);
        return new d0(i6, iArrCopyOf, objArrCopyOf, true);
    }

    static d0 k() {
        return new d0();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (!objArr[i7].equals(objArr2[i7])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            if (iArr[i7] != iArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i6, Object obj, i0 i0Var) {
        int iA = h0.a(i6);
        int iB = h0.b(i6);
        if (iB == 0) {
            i0Var.p(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 1) {
            i0Var.h(iA, ((Long) obj).longValue());
            return;
        }
        if (iB == 2) {
            i0Var.w(iA, (AbstractC0591f) obj);
            return;
        }
        if (iB != 3) {
            if (iB != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            i0Var.d(iA, ((Integer) obj).intValue());
        } else if (i0Var.i() == i0.a.ASCENDING) {
            i0Var.s(iA);
            ((d0) obj).r(i0Var);
            i0Var.F(iA);
        } else {
            i0Var.F(iA);
            ((d0) obj).r(i0Var);
            i0Var.s(iA);
        }
    }

    void a() {
        if (!this.f8402e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int iR;
        int i6 = this.f8401d;
        if (i6 != -1) {
            return i6;
        }
        int i7 = 0;
        for (int i8 = 0; i8 < this.f8398a; i8++) {
            int i9 = this.f8399b[i8];
            int iA = h0.a(i9);
            int iB = h0.b(i9);
            if (iB == 0) {
                iR = CodedOutputStream.R(iA, ((Long) this.f8400c[i8]).longValue());
            } else if (iB == 1) {
                iR = CodedOutputStream.n(iA, ((Long) this.f8400c[i8]).longValue());
            } else if (iB == 2) {
                iR = CodedOutputStream.f(iA, (AbstractC0591f) this.f8400c[i8]);
            } else if (iB == 3) {
                iR = (CodedOutputStream.O(iA) * 2) + ((d0) this.f8400c[i8]).d();
            } else {
                if (iB != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                iR = CodedOutputStream.l(iA, ((Integer) this.f8400c[i8]).intValue());
            }
            i7 += iR;
        }
        this.f8401d = i7;
        return i7;
    }

    public int e() {
        int i6 = this.f8401d;
        if (i6 != -1) {
            return i6;
        }
        int iD = 0;
        for (int i7 = 0; i7 < this.f8398a; i7++) {
            iD += CodedOutputStream.D(h0.a(this.f8399b[i7]), (AbstractC0591f) this.f8400c[i7]);
        }
        this.f8401d = iD;
        return iD;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        int i6 = this.f8398a;
        return i6 == d0Var.f8398a && o(this.f8399b, d0Var.f8399b, i6) && l(this.f8400c, d0Var.f8400c, this.f8398a);
    }

    public void h() {
        if (this.f8402e) {
            this.f8402e = false;
        }
    }

    public int hashCode() {
        int i6 = this.f8398a;
        return ((((527 + i6) * 31) + f(this.f8399b, i6)) * 31) + g(this.f8400c, this.f8398a);
    }

    d0 i(d0 d0Var) {
        if (d0Var.equals(c())) {
            return this;
        }
        a();
        int i6 = this.f8398a + d0Var.f8398a;
        b(i6);
        System.arraycopy(d0Var.f8399b, 0, this.f8399b, this.f8398a, d0Var.f8398a);
        System.arraycopy(d0Var.f8400c, 0, this.f8400c, this.f8398a, d0Var.f8398a);
        this.f8398a = i6;
        return this;
    }

    final void m(StringBuilder sb, int i6) {
        for (int i7 = 0; i7 < this.f8398a; i7++) {
            J.d(sb, i6, String.valueOf(h0.a(this.f8399b[i7])), this.f8400c[i7]);
        }
    }

    void n(int i6, Object obj) {
        a();
        b(this.f8398a + 1);
        int[] iArr = this.f8399b;
        int i7 = this.f8398a;
        iArr[i7] = i6;
        this.f8400c[i7] = obj;
        this.f8398a = i7 + 1;
    }

    void p(i0 i0Var) {
        if (i0Var.i() == i0.a.DESCENDING) {
            for (int i6 = this.f8398a - 1; i6 >= 0; i6--) {
                i0Var.c(h0.a(this.f8399b[i6]), this.f8400c[i6]);
            }
            return;
        }
        for (int i7 = 0; i7 < this.f8398a; i7++) {
            i0Var.c(h0.a(this.f8399b[i7]), this.f8400c[i7]);
        }
    }

    public void r(i0 i0Var) {
        if (this.f8398a == 0) {
            return;
        }
        if (i0Var.i() == i0.a.ASCENDING) {
            for (int i6 = 0; i6 < this.f8398a; i6++) {
                q(this.f8399b[i6], this.f8400c[i6], i0Var);
            }
            return;
        }
        for (int i7 = this.f8398a - 1; i7 >= 0; i7--) {
            q(this.f8399b[i7], this.f8400c[i7], i0Var);
        }
    }

    private d0(int i6, int[] iArr, Object[] objArr, boolean z6) {
        this.f8401d = -1;
        this.f8398a = i6;
        this.f8399b = iArr;
        this.f8400c = objArr;
        this.f8402e = z6;
    }
}
