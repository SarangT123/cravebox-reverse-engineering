package n5;

import com.facebook.react.views.progressbar.ProgressBarContainerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1731a implements Comparable {

    /* renamed from: n, reason: collision with root package name */
    public static final C0249a f16709n = new C0249a(null);

    /* renamed from: o, reason: collision with root package name */
    private static final long f16710o = n(0);

    /* renamed from: p, reason: collision with root package name */
    private static final long f16711p = AbstractC1733c.e(4611686018427387903L);

    /* renamed from: q, reason: collision with root package name */
    private static final long f16712q = AbstractC1733c.e(-4611686018427387903L);

    /* renamed from: m, reason: collision with root package name */
    private final long f16713m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: n5.a$a, reason: collision with other inner class name */
    public static final class C0249a {
        public /* synthetic */ C0249a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0249a() {
        }
    }

    private /* synthetic */ C1731a(long j6) {
        this.f16713m = j6;
    }

    public static int A(long j6) {
        return Long.hashCode(j6);
    }

    public static final boolean B(long j6) {
        return !E(j6);
    }

    private static final boolean C(long j6) {
        return (((int) j6) & 1) == 1;
    }

    private static final boolean D(long j6) {
        return (((int) j6) & 1) == 0;
    }

    public static final boolean E(long j6) {
        return j6 == f16711p || j6 == f16712q;
    }

    public static final boolean F(long j6) {
        return j6 < 0;
    }

    public static final boolean G(long j6) {
        return j6 > 0;
    }

    public static final long H(long j6, EnumC1734d unit) {
        m.f(unit, "unit");
        if (j6 == f16711p) {
            return Long.MAX_VALUE;
        }
        if (j6 == f16712q) {
            return Long.MIN_VALUE;
        }
        return AbstractC1735e.a(z(j6), y(j6), unit);
    }

    public static String I(long j6) {
        if (j6 == 0) {
            return "0s";
        }
        if (j6 == f16711p) {
            return "Infinity";
        }
        if (j6 == f16712q) {
            return "-Infinity";
        }
        boolean zF = F(j6);
        StringBuilder sb = new StringBuilder();
        if (zF) {
            sb.append('-');
        }
        long jP = p(j6);
        long jR = r(jP);
        int iQ = q(jP);
        int iV = v(jP);
        int iX = x(jP);
        int iW = w(jP);
        int i6 = 0;
        boolean z6 = jR != 0;
        boolean z7 = iQ != 0;
        boolean z8 = iV != 0;
        boolean z9 = (iX == 0 && iW == 0) ? false : true;
        if (z6) {
            sb.append(jR);
            sb.append('d');
            i6 = 1;
        }
        if (z7 || (z6 && (z8 || z9))) {
            int i7 = i6 + 1;
            if (i6 > 0) {
                sb.append(' ');
            }
            sb.append(iQ);
            sb.append('h');
            i6 = i7;
        }
        if (z8 || (z9 && (z7 || z6))) {
            int i8 = i6 + 1;
            if (i6 > 0) {
                sb.append(' ');
            }
            sb.append(iV);
            sb.append('m');
            i6 = i8;
        }
        if (z9) {
            int i9 = i6 + 1;
            if (i6 > 0) {
                sb.append(' ');
            }
            if (iX != 0 || z6 || z7 || z8) {
                e(j6, sb, iX, iW, 9, "s", false);
            } else if (iW >= 1000000) {
                e(j6, sb, iW / 1000000, iW % 1000000, 6, "ms", false);
            } else if (iW >= 1000) {
                e(j6, sb, iW / ProgressBarContainerView.MAX_PROGRESS, iW % ProgressBarContainerView.MAX_PROGRESS, 3, "us", false);
            } else {
                sb.append(iW);
                sb.append("ns");
            }
            i6 = i9;
        }
        if (zF && i6 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long J(long j6) {
        return AbstractC1733c.d(-z(j6), ((int) j6) & 1);
    }

    private static final void e(long j6, StringBuilder sb, int i6, int i7, int i8, String str, boolean z6) {
        sb.append(i6);
        if (i7 != 0) {
            sb.append('.');
            String strI0 = AbstractC1715h.i0(String.valueOf(i7), i8, '0');
            int i9 = -1;
            int length = strI0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i10 = length - 1;
                    if (strI0.charAt(length) != '0') {
                        i9 = length;
                        break;
                    } else if (i10 < 0) {
                        break;
                    } else {
                        length = i10;
                    }
                }
            }
            int i11 = i9 + 1;
            if (z6 || i11 >= 3) {
                sb.append((CharSequence) strI0, 0, ((i9 + 3) / 3) * 3);
                m.e(sb, "append(...)");
            } else {
                sb.append((CharSequence) strI0, 0, i11);
                m.e(sb, "append(...)");
            }
        }
        sb.append(str);
    }

    public static final /* synthetic */ C1731a i(long j6) {
        return new C1731a(j6);
    }

    public static int m(long j6, long j7) {
        long j8 = j6 ^ j7;
        if (j8 < 0 || (((int) j8) & 1) == 0) {
            return m.h(j6, j7);
        }
        int i6 = (((int) j6) & 1) - (((int) j7) & 1);
        return F(j6) ? -i6 : i6;
    }

    public static long n(long j6) {
        if (!AbstractC1732b.a()) {
            return j6;
        }
        if (D(j6)) {
            long jZ = z(j6);
            if (-4611686018426999999L <= jZ && jZ < 4611686018427000000L) {
                return j6;
            }
            throw new AssertionError(z(j6) + " ns is out of nanoseconds range");
        }
        long jZ2 = z(j6);
        if (-4611686018427387903L > jZ2 || jZ2 >= 4611686018427387904L) {
            throw new AssertionError(z(j6) + " ms is out of milliseconds range");
        }
        long jZ3 = z(j6);
        if (-4611686018426L > jZ3 || jZ3 >= 4611686018427L) {
            return j6;
        }
        throw new AssertionError(z(j6) + " ms is denormalized");
    }

    public static boolean o(long j6, Object obj) {
        return (obj instanceof C1731a) && j6 == ((C1731a) obj).K();
    }

    public static final long p(long j6) {
        return F(j6) ? J(j6) : j6;
    }

    public static final int q(long j6) {
        if (E(j6)) {
            return 0;
        }
        return (int) (s(j6) % 24);
    }

    public static final long r(long j6) {
        return H(j6, EnumC1734d.f16722t);
    }

    public static final long s(long j6) {
        return H(j6, EnumC1734d.f16721s);
    }

    public static final long t(long j6) {
        return H(j6, EnumC1734d.f16720r);
    }

    public static final long u(long j6) {
        return H(j6, EnumC1734d.f16719q);
    }

    public static final int v(long j6) {
        if (E(j6)) {
            return 0;
        }
        return (int) (t(j6) % 60);
    }

    public static final int w(long j6) {
        if (E(j6)) {
            return 0;
        }
        return (int) (C(j6) ? AbstractC1733c.g(z(j6) % ProgressBarContainerView.MAX_PROGRESS) : z(j6) % 1000000000);
    }

    public static final int x(long j6) {
        if (E(j6)) {
            return 0;
        }
        return (int) (u(j6) % 60);
    }

    private static final EnumC1734d y(long j6) {
        return D(j6) ? EnumC1734d.f16716n : EnumC1734d.f16718p;
    }

    private static final long z(long j6) {
        return j6 >> 1;
    }

    public final /* synthetic */ long K() {
        return this.f16713m;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return j(((C1731a) obj).K());
    }

    public boolean equals(Object obj) {
        return o(this.f16713m, obj);
    }

    public int hashCode() {
        return A(this.f16713m);
    }

    public int j(long j6) {
        return m(this.f16713m, j6);
    }

    public String toString() {
        return I(this.f16713m);
    }
}
