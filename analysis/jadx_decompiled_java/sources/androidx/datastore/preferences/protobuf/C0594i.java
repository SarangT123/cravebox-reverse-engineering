package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.h0;
import androidx.datastore.preferences.protobuf.i0;
import com.facebook.react.views.text.TextAttributeProps;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0594i implements i0 {

    /* renamed from: a, reason: collision with root package name */
    private final CodedOutputStream f8502a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.i$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8503a;

        static {
            int[] iArr = new int[h0.b.values().length];
            f8503a = iArr;
            try {
                iArr[h0.b.f8484v.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8503a[h0.b.f8483u.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8503a[h0.b.f8481s.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8503a[h0.b.f8472C.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8503a[h0.b.f8474E.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8503a[h0.b.f8470A.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8503a[h0.b.f8482t.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8503a[h0.b.f8479q.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8503a[h0.b.f8473D.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8503a[h0.b.f8475F.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8503a[h0.b.f8480r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8503a[h0.b.f8485w.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private C0594i(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) AbstractC0604t.b(codedOutputStream, "output");
        this.f8502a = codedOutputStream2;
        codedOutputStream2.f8316a = this;
    }

    public static C0594i P(CodedOutputStream codedOutputStream) {
        C0594i c0594i = codedOutputStream.f8316a;
        return c0594i != null ? c0594i : new C0594i(codedOutputStream);
    }

    private void Q(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.a0(i6, ((Boolean) list.get(i7)).booleanValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iD = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iD += CodedOutputStream.d(((Boolean) list.get(i8)).booleanValue());
        }
        this.f8502a.O0(iD);
        while (i7 < list.size()) {
            this.f8502a.b0(((Boolean) list.get(i7)).booleanValue());
            i7++;
        }
    }

    private void R(int i6, boolean z6, Object obj, A.a aVar) {
        this.f8502a.M0(i6, 2);
        this.f8502a.O0(A.b(aVar, Boolean.valueOf(z6), obj));
        A.e(this.f8502a, aVar, Boolean.valueOf(z6), obj);
    }

    private void S(int i6, A.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            iArr[i7] = ((Integer) it.next()).intValue();
            i7++;
        }
        Arrays.sort(iArr);
        for (int i8 = 0; i8 < size; i8++) {
            int i9 = iArr[i8];
            Object obj = map.get(Integer.valueOf(i9));
            this.f8502a.M0(i6, 2);
            this.f8502a.O0(A.b(aVar, Integer.valueOf(i9), obj));
            A.e(this.f8502a, aVar, Integer.valueOf(i9), obj);
        }
    }

    private void T(int i6, A.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            jArr[i7] = ((Long) it.next()).longValue();
            i7++;
        }
        Arrays.sort(jArr);
        for (int i8 = 0; i8 < size; i8++) {
            long j6 = jArr[i8];
            Object obj = map.get(Long.valueOf(j6));
            this.f8502a.M0(i6, 2);
            this.f8502a.O0(A.b(aVar, Long.valueOf(j6), obj));
            A.e(this.f8502a, aVar, Long.valueOf(j6), obj);
        }
    }

    private void U(int i6, A.a aVar, Map map) {
        switch (a.f8503a[aVar.f8308a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    R(i6, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    R(i6, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                S(i6, aVar, map);
                return;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                T(i6, aVar, map);
                return;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                V(i6, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f8308a);
        }
    }

    private void V(int i6, A.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i7 = 0;
        while (it.hasNext()) {
            strArr[i7] = (String) it.next();
            i7++;
        }
        Arrays.sort(strArr);
        for (int i8 = 0; i8 < size; i8++) {
            String str = strArr[i8];
            Object obj = map.get(str);
            this.f8502a.M0(i6, 2);
            this.f8502a.O0(A.b(aVar, str, obj));
            A.e(this.f8502a, aVar, str, obj);
        }
    }

    private void W(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.g0(i6, ((Double) list.get(i7)).doubleValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            i8 += CodedOutputStream.i(((Double) list.get(i9)).doubleValue());
        }
        this.f8502a.O0(i8);
        while (i7 < list.size()) {
            this.f8502a.h0(((Double) list.get(i7)).doubleValue());
            i7++;
        }
    }

    private void X(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.i0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iK = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iK += CodedOutputStream.k(((Integer) list.get(i8)).intValue());
        }
        this.f8502a.O0(iK);
        while (i7 < list.size()) {
            this.f8502a.j0(((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    private void Y(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.k0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iM = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iM += CodedOutputStream.m(((Integer) list.get(i8)).intValue());
        }
        this.f8502a.O0(iM);
        while (i7 < list.size()) {
            this.f8502a.l0(((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    private void Z(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.m0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iO = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iO += CodedOutputStream.o(((Long) list.get(i8)).longValue());
        }
        this.f8502a.O0(iO);
        while (i7 < list.size()) {
            this.f8502a.n0(((Long) list.get(i7)).longValue());
            i7++;
        }
    }

    private void a0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.o0(i6, ((Float) list.get(i7)).floatValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iQ = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iQ += CodedOutputStream.q(((Float) list.get(i8)).floatValue());
        }
        this.f8502a.O0(iQ);
        while (i7 < list.size()) {
            this.f8502a.p0(((Float) list.get(i7)).floatValue());
            i7++;
        }
    }

    private void b0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.u0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iV = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iV += CodedOutputStream.v(((Integer) list.get(i8)).intValue());
        }
        this.f8502a.O0(iV);
        while (i7 < list.size()) {
            this.f8502a.v0(((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    private void c0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.w0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iX = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iX += CodedOutputStream.x(((Long) list.get(i8)).longValue());
        }
        this.f8502a.O0(iX);
        while (i7 < list.size()) {
            this.f8502a.x0(((Long) list.get(i7)).longValue());
            i7++;
        }
    }

    private void d0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.C0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iF = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iF += CodedOutputStream.F(((Integer) list.get(i8)).intValue());
        }
        this.f8502a.O0(iF);
        while (i7 < list.size()) {
            this.f8502a.D0(((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    private void e0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.E0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iH = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iH += CodedOutputStream.H(((Long) list.get(i8)).longValue());
        }
        this.f8502a.O0(iH);
        while (i7 < list.size()) {
            this.f8502a.F0(((Long) list.get(i7)).longValue());
            i7++;
        }
    }

    private void g0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.I0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iL = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iL += CodedOutputStream.L(((Long) list.get(i8)).longValue());
        }
        this.f8502a.O0(iL);
        while (i7 < list.size()) {
            this.f8502a.J0(((Long) list.get(i7)).longValue());
            i7++;
        }
    }

    private void i0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.P0(i6, ((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iS = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iS += CodedOutputStream.S(((Long) list.get(i8)).longValue());
        }
        this.f8502a.O0(iS);
        while (i7 < list.size()) {
            this.f8502a.Q0(((Long) list.get(i7)).longValue());
            i7++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void A(int i6, List list, boolean z6) {
        Q(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void B(int i6, List list, boolean z6) {
        h0(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void C(int i6, List list, boolean z6) {
        g0(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void D(int i6, long j6) {
        this.f8502a.I0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void E(int i6, float f6) {
        this.f8502a.o0(i6, f6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void F(int i6) {
        this.f8502a.M0(i6, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void G(int i6, List list, boolean z6) {
        f0(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void H(int i6, int i7) {
        this.f8502a.i0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void I(int i6, List list, boolean z6) {
        c0(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void J(int i6, List list, boolean z6) {
        X(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void K(int i6, List list, boolean z6) {
        W(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void L(int i6, A.a aVar, Map map) {
        if (this.f8502a.X()) {
            U(i6, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f8502a.M0(i6, 2);
            this.f8502a.O0(A.b(aVar, entry.getKey(), entry.getValue()));
            A.e(this.f8502a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void M(int i6, int i7) {
        this.f8502a.G0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void N(int i6, List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f8502a.e0(i6, (AbstractC0591f) list.get(i7));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void O(int i6, Object obj, W w6) {
        this.f8502a.r0(i6, (H) obj, w6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void a(int i6, List list, boolean z6) {
        a0(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void b(int i6, int i7) {
        this.f8502a.N0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public final void c(int i6, Object obj) {
        if (obj instanceof AbstractC0591f) {
            this.f8502a.B0(i6, (AbstractC0591f) obj);
        } else {
            this.f8502a.A0(i6, (H) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void d(int i6, int i7) {
        this.f8502a.k0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void e(int i6, double d6) {
        this.f8502a.g0(i6, d6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void f(int i6, List list, boolean z6) {
        e0(i6, list, z6);
    }

    public void f0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.G0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iJ = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iJ += CodedOutputStream.J(((Integer) list.get(i8)).intValue());
        }
        this.f8502a.O0(iJ);
        while (i7 < list.size()) {
            this.f8502a.H0(((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void g(int i6, List list, boolean z6) {
        i0(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void h(int i6, long j6) {
        this.f8502a.m0(i6, j6);
    }

    public void h0(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f8502a.N0(i6, ((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        this.f8502a.M0(i6, 2);
        int iQ = 0;
        for (int i8 = 0; i8 < list.size(); i8++) {
            iQ += CodedOutputStream.Q(((Integer) list.get(i8)).intValue());
        }
        this.f8502a.O0(iQ);
        while (i7 < list.size()) {
            this.f8502a.O0(((Integer) list.get(i7)).intValue());
            i7++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public i0.a i() {
        return i0.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void j(int i6, List list, W w6) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            z(i6, list.get(i7), w6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void k(int i6, List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f8502a.K0(i6, (String) list.get(i7));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void l(int i6, List list, W w6) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            O(i6, list.get(i7), w6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void m(int i6, String str) {
        this.f8502a.K0(i6, str);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void n(int i6, long j6) {
        this.f8502a.P0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void o(int i6, List list, boolean z6) {
        b0(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void p(int i6, long j6) {
        this.f8502a.w0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void q(int i6, boolean z6) {
        this.f8502a.a0(i6, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void r(int i6, int i7) {
        this.f8502a.C0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void s(int i6) {
        this.f8502a.M0(i6, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void t(int i6, int i7) {
        this.f8502a.u0(i6, i7);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void u(int i6, List list, boolean z6) {
        Z(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void v(int i6, List list, boolean z6) {
        d0(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void w(int i6, AbstractC0591f abstractC0591f) {
        this.f8502a.e0(i6, abstractC0591f);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void x(int i6, long j6) {
        this.f8502a.E0(i6, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void y(int i6, List list, boolean z6) {
        Y(i6, list, z6);
    }

    @Override // androidx.datastore.preferences.protobuf.i0
    public void z(int i6, Object obj, W w6) {
        this.f8502a.y0(i6, (H) obj, w6);
    }
}
