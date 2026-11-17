package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.C0923b3;
import com.google.android.gms.internal.measurement.C1036o3;
import com.google.android.gms.internal.measurement.C1044p3;
import com.google.android.gms.internal.measurement.k7;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.o3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class CallableC1239o3 implements Callable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ G f13108m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f13109n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ BinderC1315z3 f13110o;

    CallableC1239o3(BinderC1315z3 binderC1315z3, G g6, String str) {
        this.f13108m = g6;
        this.f13109n = str;
        Objects.requireNonNull(binderC1315z3);
        this.f13110o = binderC1315z3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Throwable {
        C4 c42;
        byte[] bArr;
        q6 q6Var;
        x6 x6Var;
        q6 q6Var2;
        C1293w2 c1293w2;
        X2 x22;
        com.google.android.gms.internal.measurement.X2 x23;
        Bundle bundle;
        String str;
        boolean z6;
        Object obj;
        com.google.android.gms.internal.measurement.T2 t22;
        C cA;
        long j6;
        byte[] bArr2;
        BinderC1315z3 binderC1315z3 = this.f13110o;
        binderC1315z3.j0().E();
        C4 c4J0 = binderC1315z3.j0().J0();
        c4J0.h();
        X2 x24 = c4J0.f12243a;
        X2.q();
        G g6 = this.f13108m;
        AbstractC0733p.l(g6);
        String str2 = this.f13109n;
        AbstractC0733p.f(str2);
        String str3 = g6.f12396m;
        if (!"_iap".equals(str3) && !"_iapx".equals(str3)) {
            c4J0.f12243a.a().v().c("Generating a payload for this event is not available. package_name, event_name", str2, str3);
            return null;
        }
        q6 q6Var3 = c4J0.f12642b;
        com.google.android.gms.internal.measurement.T2 t2M = com.google.android.gms.internal.measurement.W2.M();
        q6Var3.F0().r0();
        try {
            C1293w2 c1293w2J0 = q6Var3.F0().J0(str2);
            if (c1293w2J0 == null) {
                c4J0.f12243a.a().v().b("Log and bundle not available. package_name", str2);
                bArr2 = new byte[0];
            } else {
                if (c1293w2J0.d()) {
                    com.google.android.gms.internal.measurement.X2 x2K0 = com.google.android.gms.internal.measurement.Y2.k0();
                    x2K0.X(1);
                    x2K0.v("android");
                    if (!TextUtils.isEmpty(c1293w2J0.o0())) {
                        x2K0.I(c1293w2J0.o0());
                    }
                    if (!TextUtils.isEmpty(c1293w2J0.H0())) {
                        x2K0.G((String) AbstractC0733p.l(c1293w2J0.H0()));
                    }
                    if (!TextUtils.isEmpty(c1293w2J0.D0())) {
                        x2K0.J((String) AbstractC0733p.l(c1293w2J0.D0()));
                    }
                    if (c1293w2J0.F0() != -2147483648L) {
                        x2K0.y0((int) c1293w2J0.F0());
                    }
                    x2K0.K(c1293w2J0.J0());
                    x2K0.G0(c1293w2J0.b());
                    String strR0 = c1293w2J0.r0();
                    if (!TextUtils.isEmpty(strR0)) {
                        x2K0.s0(strR0);
                    }
                    x2K0.N0(c1293w2J0.X());
                    E3 e3G = c4J0.f12642b.g(str2);
                    x2K0.V(c1293w2J0.L0());
                    if (x24.g() && c4J0.f12243a.w().k(x2K0.H()) && e3G.o(u2.v.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        x2K0.B0(null);
                    }
                    x2K0.I0(e3G.k());
                    if (e3G.o(u2.v.AD_STORAGE) && c1293w2J0.P()) {
                        Pair pairM = q6Var3.L0().m(c1293w2J0.o0(), e3G);
                        if (c1293w2J0.P() && !TextUtils.isEmpty((CharSequence) pairM.first)) {
                            try {
                                x2K0.N(C4.m((String) pairM.first, Long.toString(g6.f12399p)));
                                Object obj2 = pairM.second;
                                if (obj2 != null) {
                                    x2K0.Q(((Boolean) obj2).booleanValue());
                                }
                            } catch (SecurityException e6) {
                                c4J0.f12243a.a().v().b("Resettable device id encryption failed", e6.getMessage());
                                bArr = new byte[0];
                                q6Var = c4J0.f12642b;
                                q6Var.F0().t0();
                                return bArr;
                            }
                        }
                    }
                    X2 x25 = c4J0.f12243a;
                    x25.K().l();
                    x2K0.A(Build.MODEL);
                    x25.K().l();
                    x2K0.z(Build.VERSION.RELEASE);
                    x2K0.E((int) x25.K().o());
                    x2K0.C(x25.K().p());
                    try {
                        if (e3G.o(u2.v.ANALYTICS_STORAGE) && c1293w2J0.p0() != null) {
                            x2K0.T(C4.m((String) AbstractC0733p.l(c1293w2J0.p0()), Long.toString(g6.f12399p)));
                        }
                        if (!TextUtils.isEmpty(c1293w2J0.x0())) {
                            x2K0.w0((String) AbstractC0733p.l(c1293w2J0.x0()));
                        }
                        String strO0 = c1293w2J0.o0();
                        q6 q6Var4 = c4J0.f12642b;
                        List listC0 = q6Var4.F0().C0(strO0);
                        Iterator it = listC0.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                x6Var = null;
                                break;
                            }
                            x6Var = (x6) it.next();
                            if ("_lte".equals(x6Var.f13407c)) {
                                break;
                            }
                        }
                        if (x6Var == null || x6Var.f13409e == null) {
                            x6 x6Var2 = new x6(strO0, "auto", "_lte", c4J0.f12243a.f().a(), 0L);
                            listC0.add(x6Var2);
                            q6Var4.F0().A0(x6Var2);
                        }
                        C1044p3[] c1044p3Arr = new C1044p3[listC0.size()];
                        for (int i6 = 0; i6 < listC0.size(); i6++) {
                            C1036o3 c1036o3Q = C1044p3.Q();
                            c1036o3Q.u(((x6) listC0.get(i6)).f13407c);
                            c1036o3Q.s(((x6) listC0.get(i6)).f13408d);
                            q6Var4.K0().G(c1036o3Q, ((x6) listC0.get(i6)).f13409e);
                            c1044p3Arr[i6] = (C1044p3) c1036o3Q.p();
                        }
                        x2K0.e1(Arrays.asList(c1044p3Arr));
                        q6 q6Var5 = c4J0.f12642b;
                        q6Var5.n(c1293w2J0, x2K0);
                        q6Var5.o(c1293w2J0, x2K0);
                        C1258r2 c1258r2A = C1258r2.a(g6);
                        X2 x26 = c4J0.f12243a;
                        z6 z6VarC = x26.C();
                        Bundle bundle2 = c1258r2A.f13205d;
                        z6VarC.w(bundle2, q6Var4.F0().G(str2));
                        x26.C().u(c1258r2A, x26.w().w(str2));
                        bundle2.putLong("_c", 1L);
                        x26.a().v().a("Marking in-app purchase as real-time");
                        bundle2.putLong("_r", 1L);
                        String str4 = g6.f12398o;
                        bundle2.putString("_o", str4);
                        if (x26.C().P(x2K0.H(), c1293w2J0.l0())) {
                            x26.C().A(bundle2, "_dbg", 1L);
                            x26.C().A(bundle2, "_r", 1L);
                        }
                        C1276u c1276uF0 = q6Var4.F0();
                        String str5 = g6.f12396m;
                        C cV0 = c1276uF0.v0(str2, str5);
                        if (cV0 == null) {
                            c1293w2 = c1293w2J0;
                            x22 = x26;
                            x23 = x2K0;
                            q6Var2 = q6Var5;
                            obj = null;
                            bundle = bundle2;
                            str = str4;
                            cA = new C(str2, str5, 0L, 0L, 0L, g6.f12399p, 0L, null, null, null, null);
                            z6 = true;
                            j6 = 0;
                            t22 = t2M;
                        } else {
                            q6Var2 = q6Var5;
                            c1293w2 = c1293w2J0;
                            x22 = x26;
                            x23 = x2K0;
                            bundle = bundle2;
                            str = str4;
                            z6 = true;
                            obj = null;
                            t22 = t2M;
                            long j7 = cV0.f12309f;
                            cA = cV0.a(g6.f12399p);
                            j6 = j7;
                        }
                        C c6 = cA;
                        q6Var4.F0().w0(c6);
                        X2 x27 = c4J0.f12243a;
                        long j8 = g6.f12399p;
                        boolean z7 = z6;
                        C1293w2 c1293w22 = c1293w2;
                        com.google.android.gms.internal.measurement.X2 x28 = x23;
                        q6 q6Var6 = q6Var2;
                        try {
                            B b6 = new B(x27, str, str2, str5, j8, j6, bundle);
                            com.google.android.gms.internal.measurement.L2 l2P = com.google.android.gms.internal.measurement.M2.P();
                            l2P.L(b6.f12260d);
                            l2P.I(b6.f12258b);
                            l2P.N(b6.f12261e);
                            E e7 = b6.f12262f;
                            D d6 = new D(e7);
                            while (d6.hasNext()) {
                                String next = d6.next();
                                com.google.android.gms.internal.measurement.P2 p2R = com.google.android.gms.internal.measurement.Q2.R();
                                p2R.u(next);
                                Object objD = e7.d(next);
                                if (objD != null) {
                                    q6Var4.K0().H(p2R, objD);
                                    l2P.B(p2R);
                                }
                            }
                            x28.U0(l2P);
                            com.google.android.gms.internal.measurement.Z2 z2E = C0923b3.E();
                            com.google.android.gms.internal.measurement.N2 n2E = com.google.android.gms.internal.measurement.O2.E();
                            n2E.u(c6.f12306c);
                            n2E.s(str5);
                            z2E.s(n2E);
                            x28.E0(z2E);
                            x28.u0(q6Var4.I0().m(c1293w22.o0(), Collections.EMPTY_LIST, x28.Y0(), Long.valueOf(l2P.K()), Long.valueOf(l2P.K()), false));
                            if (l2P.J()) {
                                x28.j1(l2P.K());
                                x28.l1(l2P.K());
                            }
                            long jB0 = c1293w22.B0();
                            if (jB0 != 0) {
                                x28.s(jB0);
                            }
                            long jZ0 = c1293w22.z0();
                            if (jZ0 != 0) {
                                x28.m1(jZ0);
                            } else if (jB0 != 0) {
                                x28.m1(jB0);
                            }
                            String strT0 = c1293w22.t0();
                            k7.a();
                            if (x22.w().H(str2, AbstractC1154d2.f12800N0) && strT0 != null) {
                                x28.J0(strT0);
                            }
                            c1293w22.l();
                            x28.W((int) c1293w22.g());
                            x22.w().A();
                            x28.L(133005L);
                            x28.g1(x22.f().a());
                            x28.t0(z7);
                            q6Var6.x(x28.H(), x28);
                            t22.z(x28);
                            c1293w22.A0(x28.i1());
                            c1293w22.C0(x28.k1());
                            q6Var4.F0().K0(c1293w22, false, false);
                            q6Var4.F0().s0();
                            q6Var4.F0().t0();
                            try {
                                return q6Var4.K0().V(((com.google.android.gms.internal.measurement.W2) t22.p()).e());
                            } catch (IOException e8) {
                                c4J0.f12243a.a().o().c("Data loss. Failed to bundle and serialize. appId", C1252q2.x(str2), e8);
                                return obj;
                            }
                        } catch (Throwable th) {
                            th = th;
                            c42 = c4J0;
                            c42.f12642b.F0().t0();
                            throw th;
                        }
                    } catch (SecurityException e9) {
                        c42 = c4J0;
                        try {
                            c42.f12243a.a().v().b("app instance id encryption failed", e9.getMessage());
                            bArr = new byte[0];
                            q6Var = c42.f12642b;
                            q6Var.F0().t0();
                            return bArr;
                        } catch (Throwable th2) {
                            th = th2;
                            c42.f12642b.F0().t0();
                            throw th;
                        }
                    }
                }
                c4J0.f12243a.a().v().b("Log and bundle disabled. package_name", str2);
                bArr2 = new byte[0];
            }
            q6Var3.F0().t0();
            return bArr2;
        } catch (Throwable th3) {
            th = th3;
            c42 = c4J0;
            c42.f12642b.F0().t0();
            throw th;
        }
    }
}
