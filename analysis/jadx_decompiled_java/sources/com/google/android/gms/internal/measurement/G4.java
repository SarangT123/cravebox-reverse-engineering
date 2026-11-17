package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class G4 implements InterfaceC0926b6 {

    /* renamed from: a, reason: collision with root package name */
    private final F4 f11501a;

    private G4(F4 f42) {
        byte[] bArr = AbstractC0934c5.f11869b;
        this.f11501a = f42;
        f42.f11487a = this;
    }

    public static G4 L(F4 f42) {
        G4 g42 = f42.f11487a;
        return g42 != null ? g42 : new G4(f42);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void A(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof W4)) {
            if (!z6) {
                while (i7 < list.size()) {
                    F4 f42 = this.f11501a;
                    int iIntValue = ((Integer) list.get(i7)).intValue();
                    f42.k(i6, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i7++;
                }
                return;
            }
            F4 f43 = this.f11501a;
            f43.i(i6, 2);
            int iE = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                int iIntValue2 = ((Integer) list.get(i8)).intValue();
                iE += F4.E((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            f43.x(iE);
            while (i7 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i7)).intValue();
                f43.x((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i7++;
            }
            return;
        }
        W4 w42 = (W4) list;
        if (!z6) {
            while (i7 < w42.size()) {
                F4 f44 = this.f11501a;
                int iE2 = w42.e(i7);
                f44.k(i6, (iE2 >> 31) ^ (iE2 + iE2));
                i7++;
            }
            return;
        }
        F4 f45 = this.f11501a;
        f45.i(i6, 2);
        int iE3 = 0;
        for (int i9 = 0; i9 < w42.size(); i9++) {
            int iE4 = w42.e(i9);
            iE3 += F4.E((iE4 >> 31) ^ (iE4 + iE4));
        }
        f45.x(iE3);
        while (i7 < w42.size()) {
            int iE5 = w42.e(i7);
            f45.x((iE5 >> 31) ^ (iE5 + iE5));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void B(int i6, int i7) {
        this.f11501a.j(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void C(int i6, int i7) {
        this.f11501a.k(i6, (i7 >> 31) ^ (i7 + i7));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void D(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f11501a.o(i6, ((Boolean) list.get(i7)).booleanValue());
                i7++;
            }
            return;
        }
        F4 f42 = this.f11501a;
        f42.i(i6, 2);
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            ((Boolean) list.get(i9)).getClass();
            i8++;
        }
        f42.x(i8);
        while (i7 < list.size()) {
            f42.v(((Boolean) list.get(i7)).booleanValue() ? (byte) 1 : (byte) 0);
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void E(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof W4)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.l(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Integer) list.get(i9)).getClass();
                i8 += 4;
            }
            f42.x(i8);
            while (i7 < list.size()) {
                f42.y(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        W4 w42 = (W4) list;
        if (!z6) {
            while (i7 < w42.size()) {
                this.f11501a.l(i6, w42.e(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < w42.size(); i11++) {
            w42.e(i11);
            i10 += 4;
        }
        f43.x(i10);
        while (i7 < w42.size()) {
            f43.y(w42.e(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void F(int i6, Object obj, E5 e52) {
        F4 f42 = this.f11501a;
        f42.i(i6, 3);
        e52.h((InterfaceC1077t5) obj, f42.f11487a);
        f42.i(i6, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void G(int i6, boolean z6) {
        this.f11501a.o(i6, z6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void H(int i6, long j6) {
        this.f11501a.n(i6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void I(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof W4)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.j(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int iA = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                iA += F4.a(((Integer) list.get(i8)).intValue());
            }
            f42.x(iA);
            while (i7 < list.size()) {
                f42.w(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        W4 w42 = (W4) list;
        if (!z6) {
            while (i7 < w42.size()) {
                this.f11501a.j(i6, w42.e(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int iA2 = 0;
        for (int i9 = 0; i9 < w42.size(); i9++) {
            iA2 += F4.a(w42.e(i9));
        }
        f43.x(iA2);
        while (i7 < w42.size()) {
            f43.w(w42.e(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void J(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof W4)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.j(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int iA = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                iA += F4.a(((Integer) list.get(i8)).intValue());
            }
            f42.x(iA);
            while (i7 < list.size()) {
                f42.w(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        W4 w42 = (W4) list;
        if (!z6) {
            while (i7 < w42.size()) {
                this.f11501a.j(i6, w42.e(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int iA2 = 0;
        for (int i9 = 0; i9 < w42.size(); i9++) {
            iA2 += F4.a(w42.e(i9));
        }
        f43.x(iA2);
        while (i7 < w42.size()) {
            f43.w(w42.e(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void K(int i6, float f6) {
        this.f11501a.l(i6, Float.floatToRawIntBits(f6));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void a(int i6, B4 b42) {
        this.f11501a.q(i6, b42);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void b(int i6, long j6) {
        this.f11501a.n(i6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void c(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof C0979h5)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.m(i6, ((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int iA = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                iA += F4.a(((Long) list.get(i8)).longValue());
            }
            f42.x(iA);
            while (i7 < list.size()) {
                f42.z(((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        C0979h5 c0979h5 = (C0979h5) list;
        if (!z6) {
            while (i7 < c0979h5.size()) {
                this.f11501a.m(i6, c0979h5.p(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int iA2 = 0;
        for (int i9 = 0; i9 < c0979h5.size(); i9++) {
            iA2 += F4.a(c0979h5.p(i9));
        }
        f43.x(iA2);
        while (i7 < c0979h5.size()) {
            f43.z(c0979h5.p(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void d(int i6, int i7) {
        this.f11501a.l(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void e(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof C0979h5)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.m(i6, ((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int iA = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                iA += F4.a(((Long) list.get(i8)).longValue());
            }
            f42.x(iA);
            while (i7 < list.size()) {
                f42.z(((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        C0979h5 c0979h5 = (C0979h5) list;
        if (!z6) {
            while (i7 < c0979h5.size()) {
                this.f11501a.m(i6, c0979h5.p(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int iA2 = 0;
        for (int i9 = 0; i9 < c0979h5.size(); i9++) {
            iA2 += F4.a(c0979h5.p(i9));
        }
        f43.x(iA2);
        while (i7 < c0979h5.size()) {
            f43.z(c0979h5.p(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void f(int i6, int i7) {
        this.f11501a.l(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void g(int i6, C1014l5 c1014l5, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            f42.x(C1022m5.c(c1014l5, entry.getKey(), entry.getValue()));
            C1022m5.b(f42, c1014l5, entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void h(int i6, Object obj, E5 e52) {
        this.f11501a.t(i6, (InterfaceC1077t5) obj, e52);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void i(int i6, long j6) {
        this.f11501a.m(i6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void j(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof W4)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.l(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Integer) list.get(i9)).getClass();
                i8 += 4;
            }
            f42.x(i8);
            while (i7 < list.size()) {
                f42.y(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        W4 w42 = (W4) list;
        if (!z6) {
            while (i7 < w42.size()) {
                this.f11501a.l(i6, w42.e(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < w42.size(); i11++) {
            w42.e(i11);
            i10 += 4;
        }
        f43.x(i10);
        while (i7 < w42.size()) {
            f43.y(w42.e(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void k(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof C0979h5)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.n(i6, ((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Long) list.get(i9)).getClass();
                i8 += 8;
            }
            f42.x(i8);
            while (i7 < list.size()) {
                f42.A(((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        C0979h5 c0979h5 = (C0979h5) list;
        if (!z6) {
            while (i7 < c0979h5.size()) {
                this.f11501a.n(i6, c0979h5.p(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < c0979h5.size(); i11++) {
            c0979h5.p(i11);
            i10 += 8;
        }
        f43.x(i10);
        while (i7 < c0979h5.size()) {
            f43.A(c0979h5.p(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void l(int i6, long j6) {
        this.f11501a.m(i6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void m(int i6, long j6) {
        this.f11501a.m(i6, (j6 >> 63) ^ (j6 + j6));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void n(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof C0979h5)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.n(i6, ((Long) list.get(i7)).longValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int i8 = 0;
            for (int i9 = 0; i9 < list.size(); i9++) {
                ((Long) list.get(i9)).getClass();
                i8 += 8;
            }
            f42.x(i8);
            while (i7 < list.size()) {
                f42.A(((Long) list.get(i7)).longValue());
                i7++;
            }
            return;
        }
        C0979h5 c0979h5 = (C0979h5) list;
        if (!z6) {
            while (i7 < c0979h5.size()) {
                this.f11501a.n(i6, c0979h5.p(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int i10 = 0;
        for (int i11 = 0; i11 < c0979h5.size(); i11++) {
            c0979h5.p(i11);
            i10 += 8;
        }
        f43.x(i10);
        while (i7 < c0979h5.size()) {
            f43.A(c0979h5.p(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void o(int i6) {
        this.f11501a.i(i6, 3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void p(int i6, int i7) {
        this.f11501a.j(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void q(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof W4)) {
            if (!z6) {
                while (i7 < list.size()) {
                    this.f11501a.k(i6, ((Integer) list.get(i7)).intValue());
                    i7++;
                }
                return;
            }
            F4 f42 = this.f11501a;
            f42.i(i6, 2);
            int iE = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                iE += F4.E(((Integer) list.get(i8)).intValue());
            }
            f42.x(iE);
            while (i7 < list.size()) {
                f42.x(((Integer) list.get(i7)).intValue());
                i7++;
            }
            return;
        }
        W4 w42 = (W4) list;
        if (!z6) {
            while (i7 < w42.size()) {
                this.f11501a.k(i6, w42.e(i7));
                i7++;
            }
            return;
        }
        F4 f43 = this.f11501a;
        f43.i(i6, 2);
        int iE2 = 0;
        for (int i9 = 0; i9 < w42.size(); i9++) {
            iE2 += F4.E(w42.e(i9));
        }
        f43.x(iE2);
        while (i7 < w42.size()) {
            f43.x(w42.e(i7));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void r(int i6) {
        this.f11501a.i(i6, 4);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void s(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f11501a.n(i6, Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
                i7++;
            }
            return;
        }
        F4 f42 = this.f11501a;
        f42.i(i6, 2);
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            ((Double) list.get(i9)).getClass();
            i8 += 8;
        }
        f42.x(i8);
        while (i7 < list.size()) {
            f42.A(Double.doubleToRawLongBits(((Double) list.get(i7)).doubleValue()));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void t(int i6, List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f11501a.q(i6, (B4) list.get(i7));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void u(int i6, String str) {
        this.f11501a.p(i6, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void v(int i6, double d6) {
        this.f11501a.n(i6, Double.doubleToRawLongBits(d6));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void w(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!(list instanceof C0979h5)) {
            if (!z6) {
                while (i7 < list.size()) {
                    F4 f42 = this.f11501a;
                    long jLongValue = ((Long) list.get(i7)).longValue();
                    f42.m(i6, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i7++;
                }
                return;
            }
            F4 f43 = this.f11501a;
            f43.i(i6, 2);
            int iA = 0;
            for (int i8 = 0; i8 < list.size(); i8++) {
                long jLongValue2 = ((Long) list.get(i8)).longValue();
                iA += F4.a((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            f43.x(iA);
            while (i7 < list.size()) {
                long jLongValue3 = ((Long) list.get(i7)).longValue();
                f43.z((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i7++;
            }
            return;
        }
        C0979h5 c0979h5 = (C0979h5) list;
        if (!z6) {
            while (i7 < c0979h5.size()) {
                F4 f44 = this.f11501a;
                long jP = c0979h5.p(i7);
                f44.m(i6, (jP >> 63) ^ (jP + jP));
                i7++;
            }
            return;
        }
        F4 f45 = this.f11501a;
        f45.i(i6, 2);
        int iA2 = 0;
        for (int i9 = 0; i9 < c0979h5.size(); i9++) {
            long jP2 = c0979h5.p(i9);
            iA2 += F4.a((jP2 >> 63) ^ (jP2 + jP2));
        }
        f45.x(iA2);
        while (i7 < c0979h5.size()) {
            long jP3 = c0979h5.p(i7);
            f45.z((jP3 >> 63) ^ (jP3 + jP3));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void x(int i6, List list, boolean z6) {
        int i7 = 0;
        if (!z6) {
            while (i7 < list.size()) {
                this.f11501a.l(i6, Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
                i7++;
            }
            return;
        }
        F4 f42 = this.f11501a;
        f42.i(i6, 2);
        int i8 = 0;
        for (int i9 = 0; i9 < list.size(); i9++) {
            ((Float) list.get(i9)).getClass();
            i8 += 4;
        }
        f42.x(i8);
        while (i7 < list.size()) {
            f42.y(Float.floatToRawIntBits(((Float) list.get(i7)).floatValue()));
            i7++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void y(int i6, int i7) {
        this.f11501a.k(i6, i7);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0926b6
    public final void z(int i6, List list) {
        for (int i7 = 0; i7 < list.size(); i7++) {
            this.f11501a.p(i6, (String) list.get(i7));
        }
    }
}
