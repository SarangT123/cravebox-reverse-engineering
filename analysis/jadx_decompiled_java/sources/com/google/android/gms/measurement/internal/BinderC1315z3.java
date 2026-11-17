package com.google.android.gms.measurement.internal;

import Z1.AbstractC0471m;
import Z1.C0475q;
import android.content.ContentValues;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import c2.AbstractC0733p;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.internal.measurement.C0919b;
import com.google.android.gms.internal.measurement.C0947e0;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzmr;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import u2.AbstractBinderC1966c;
import u2.C1964a;
import u2.InterfaceC1970g;
import u2.InterfaceC1973j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.z3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC1315z3 extends AbstractBinderC1966c {

    /* renamed from: a, reason: collision with root package name */
    private final q6 f13440a;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f13441b;

    /* renamed from: c, reason: collision with root package name */
    private String f13442c;

    public BinderC1315z3(q6 q6Var, String str) {
        AbstractC0733p.l(q6Var);
        this.f13440a = q6Var;
        this.f13442c = null;
    }

    private final void k0(G g6, B6 b6) throws IOException {
        q6 q6Var = this.f13440a;
        q6Var.E();
        q6Var.k(g6, b6);
    }

    private final void l0(B6 b6, boolean z6) {
        AbstractC0733p.l(b6);
        String str = b6.f12290m;
        AbstractC0733p.f(str);
        m0(str, false);
        this.f13440a.N0().o(b6.f12291n);
    }

    private final void m0(String str, boolean z6) {
        if (TextUtils.isEmpty(str)) {
            this.f13440a.a().o().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z6) {
            try {
                if (this.f13441b == null) {
                    boolean z7 = true;
                    if (!"com.google.android.gms".equals(this.f13442c)) {
                        q6 q6Var = this.f13440a;
                        if (!com.google.android.gms.common.util.q.a(q6Var.e(), Binder.getCallingUid()) && !C0475q.a(q6Var.e()).c(Binder.getCallingUid())) {
                            z7 = false;
                        }
                    }
                    this.f13441b = Boolean.valueOf(z7);
                }
                if (this.f13441b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e6) {
                this.f13440a.a().o().b("Measurement Service called with invalid calling package. appId", C1252q2.x(str));
                throw e6;
            }
        }
        if (this.f13442c == null && AbstractC0471m.i(this.f13440a.e(), Binder.getCallingUid(), str)) {
            this.f13442c = str;
        }
        if (str.equals(this.f13442c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    @Override // u2.InterfaceC1967d
    public final void A(final B6 b6) {
        AbstractC0733p.f(b6.f12290m);
        AbstractC0733p.l(b6.f12277E);
        g(new Runnable() { // from class: com.google.android.gms.measurement.internal.y3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws IOException {
                this.f13421m.h(b6);
            }
        });
    }

    @Override // u2.InterfaceC1967d
    public final List B(B6 b6, Bundle bundle) {
        l0(b6, false);
        AbstractC0733p.l(b6.f12290m);
        q6 q6Var = this.f13440a;
        if (!q6Var.B0().H(null, AbstractC1154d2.f12824Z0)) {
            try {
                return (List) this.f13440a.b().r(new CallableC1259r3(this, b6, bundle)).get();
            } catch (InterruptedException | ExecutionException e6) {
                this.f13440a.a().o().c("Failed to get trigger URIs. appId", C1252q2.x(b6.f12290m), e6);
                return Collections.EMPTY_LIST;
            }
        }
        try {
            return (List) q6Var.b().s(new CallableC1253q3(this, b6, bundle)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e7) {
            this.f13440a.a().o().c("Failed to get trigger URIs. appId", C1252q2.x(b6.f12290m), e7);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // u2.InterfaceC1967d
    public final void D(G g6, B6 b6) {
        AbstractC0733p.l(g6);
        l0(b6, false);
        p0(new RunnableC1225m3(this, g6, b6));
    }

    @Override // u2.InterfaceC1967d
    public final void E(B6 b6) {
        l0(b6, false);
        p0(new RunnableC1195i3(this, b6));
    }

    @Override // u2.InterfaceC1967d
    public final void F(final B6 b6) {
        AbstractC0733p.f(b6.f12290m);
        AbstractC0733p.l(b6.f12277E);
        g(new Runnable() { // from class: com.google.android.gms.measurement.internal.s3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws IOException, NumberFormatException {
                this.f13217m.e0(b6);
            }
        });
    }

    @Override // u2.InterfaceC1967d
    public final void H(final B6 b6, final Bundle bundle, final InterfaceC1970g interfaceC1970g) {
        l0(b6, false);
        final String str = (String) AbstractC0733p.l(b6.f12290m);
        this.f13440a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.t3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws IOException {
                this.f13242m.f0(b6, bundle, interfaceC1970g, str);
            }
        });
    }

    @Override // u2.InterfaceC1967d
    public final void I(final B6 b6, final C1175g c1175g) {
        l0(b6, false);
        p0(new Runnable() { // from class: com.google.android.gms.measurement.internal.w3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws IOException {
                this.f13356m.h0(b6, c1175g);
            }
        });
    }

    @Override // u2.InterfaceC1967d
    public final byte[] J(G g6, String str) {
        AbstractC0733p.f(str);
        AbstractC0733p.l(g6);
        m0(str, true);
        q6 q6Var = this.f13440a;
        C1238o2 c1238o2V = q6Var.a().v();
        C1202j2 c1202j2M0 = q6Var.M0();
        String str2 = g6.f12396m;
        c1238o2V.b("Log and bundle. event", c1202j2M0.a(str2));
        long jB = q6Var.f().b() / 1000000;
        try {
            byte[] bArr = (byte[]) q6Var.b().s(new CallableC1239o3(this, g6, str)).get();
            if (bArr == null) {
                q6Var.a().o().b("Log and bundle returned null. appId", C1252q2.x(str));
                bArr = new byte[0];
            }
            q6Var.a().v().d("Log and bundle processed. event, size, time_ms", q6Var.M0().a(str2), Integer.valueOf(bArr.length), Long.valueOf((q6Var.f().b() / 1000000) - jB));
            return bArr;
        } catch (InterruptedException e6) {
            e = e6;
            q6 q6Var2 = this.f13440a;
            q6Var2.a().o().d("Failed to log and bundle. appId, event, error", C1252q2.x(str), q6Var2.M0().a(g6.f12396m), e);
            return null;
        } catch (ExecutionException e7) {
            e = e7;
            q6 q6Var22 = this.f13440a;
            q6Var22.a().o().d("Failed to log and bundle. appId, event, error", C1252q2.x(str), q6Var22.M0().a(g6.f12396m), e);
            return null;
        }
    }

    @Override // u2.InterfaceC1967d
    public final void K(C1191i c1191i) {
        AbstractC0733p.l(c1191i);
        AbstractC0733p.l(c1191i.f12985o);
        AbstractC0733p.f(c1191i.f12983m);
        m0(c1191i.f12983m, true);
        p0(new RunnableC1155d3(this, new C1191i(c1191i)));
    }

    @Override // u2.InterfaceC1967d
    public final void O(v6 v6Var, B6 b6) {
        AbstractC0733p.l(v6Var);
        l0(b6, false);
        p0(new RunnableC1246p3(this, v6Var, b6));
    }

    @Override // u2.InterfaceC1967d
    public final C1964a P(B6 b6) {
        l0(b6, false);
        AbstractC0733p.f(b6.f12290m);
        try {
            return (C1964a) this.f13440a.b().s(new CallableC1218l3(this, b6)).get(10000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e6) {
            this.f13440a.a().o().c("Failed to get consent. appId", C1252q2.x(b6.f12290m), e6);
            return new C1964a(null);
        }
    }

    @Override // u2.InterfaceC1967d
    public final void Q(final Bundle bundle, final B6 b6) {
        l0(b6, false);
        final String str = b6.f12290m;
        AbstractC0733p.l(str);
        p0(new Runnable() { // from class: com.google.android.gms.measurement.internal.x3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws SQLException {
                this.f13377m.i0(bundle, str, b6);
            }
        });
    }

    @Override // u2.InterfaceC1967d
    public final void S(B6 b6, final u2.J j6, final InterfaceC1973j interfaceC1973j) {
        l0(b6, false);
        final String str = (String) AbstractC0733p.l(b6.f12290m);
        this.f13440a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.u3
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws IOException {
                this.f13283m.g0(str, j6, interfaceC1973j);
            }
        });
    }

    @Override // u2.InterfaceC1967d
    public final void U(B6 b6) {
        l0(b6, false);
        p0(new Z2(this, b6));
    }

    @Override // u2.InterfaceC1967d
    public final void W(B6 b6) {
        l0(b6, false);
        p0(new RunnableC1131a3(this, b6));
    }

    @Override // u2.InterfaceC1967d
    public final List Z(String str, String str2, boolean z6, B6 b6) {
        l0(b6, false);
        String str3 = b6.f12290m;
        AbstractC0733p.l(str3);
        try {
            List<x6> list = (List) this.f13440a.b().r(new CallableC1163e3(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (x6 x6Var : list) {
                if (z6 || !z6.N(x6Var.f13407c)) {
                    arrayList.add(new v6(x6Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e6) {
            e = e6;
            this.f13440a.a().o().c("Failed to query user properties. appId", C1252q2.x(b6.f12290m), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e7) {
            e = e7;
            this.f13440a.a().o().c("Failed to query user properties. appId", C1252q2.x(b6.f12290m), e);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // u2.InterfaceC1967d
    public final String a0(B6 b6) {
        l0(b6, false);
        return this.f13440a.p0(b6);
    }

    @Override // u2.InterfaceC1967d
    public final List b0(String str, String str2, B6 b6) {
        l0(b6, false);
        String str3 = b6.f12290m;
        AbstractC0733p.l(str3);
        try {
            return (List) this.f13440a.b().r(new CallableC1179g3(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e6) {
            this.f13440a.a().o().b("Failed to get conditional user properties", e6);
            return Collections.EMPTY_LIST;
        }
    }

    @Override // u2.InterfaceC1967d
    public final void c0(B6 b6) {
        AbstractC0733p.f(b6.f12290m);
        AbstractC0733p.l(b6.f12277E);
        g(new RunnableC1211k3(this, b6));
    }

    @Override // u2.InterfaceC1967d
    public final List d0(B6 b6, boolean z6) {
        l0(b6, false);
        String str = b6.f12290m;
        AbstractC0733p.l(str);
        try {
            List<x6> list = (List) this.f13440a.b().r(new Y2(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (x6 x6Var : list) {
                if (z6 || !z6.N(x6Var.f13407c)) {
                    arrayList.add(new v6(x6Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e6) {
            e = e6;
            this.f13440a.a().o().c("Failed to get user properties. appId", C1252q2.x(b6.f12290m), e);
            return null;
        } catch (ExecutionException e7) {
            e = e7;
            this.f13440a.a().o().c("Failed to get user properties. appId", C1252q2.x(b6.f12290m), e);
            return null;
        }
    }

    final /* synthetic */ void e0(B6 b6) throws IOException, NumberFormatException {
        q6 q6Var = this.f13440a;
        q6Var.E();
        q6Var.Q0(b6);
    }

    final /* synthetic */ void f0(B6 b6, Bundle bundle, InterfaceC1970g interfaceC1970g, String str) throws IOException {
        q6 q6Var = this.f13440a;
        q6Var.E();
        try {
            interfaceC1970g.X(q6Var.q0(b6, bundle));
        } catch (RemoteException e6) {
            this.f13440a.a().o().c("Failed to return trigger URIs for app", str, e6);
        }
    }

    final void g(Runnable runnable) {
        AbstractC0733p.l(runnable);
        q6 q6Var = this.f13440a;
        if (q6Var.b().p()) {
            runnable.run();
        } else {
            q6Var.b().v(runnable);
        }
    }

    final /* synthetic */ void g0(String str, u2.J j6, InterfaceC1973j interfaceC1973j) throws IOException {
        q6 q6Var = this.f13440a;
        q6Var.E();
        q6Var.b().h();
        q6Var.O0();
        List<t6> listO = q6Var.F0().o(str, j6, ((Integer) AbstractC1154d2.f12775B.b(null)).intValue());
        ArrayList arrayList = new ArrayList();
        for (t6 t6Var : listO) {
            if (q6Var.t(str, t6Var.e())) {
                int i6 = t6Var.i();
                if (i6 > 0) {
                    if (i6 <= ((Integer) AbstractC1154d2.f12887z.b(null)).intValue()) {
                        if (q6Var.f().a() >= t6Var.h() + Math.min(((Long) AbstractC1154d2.f12883x.b(null)).longValue() * (1 << (i6 - 1)), ((Long) AbstractC1154d2.f12885y.b(null)).longValue())) {
                        }
                    }
                    q6Var.a().w().d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str, Long.valueOf(t6Var.c()), Long.valueOf(t6Var.h()));
                }
                X5 x5B = t6Var.b();
                try {
                    com.google.android.gms.internal.measurement.T2 t22 = (com.google.android.gms.internal.measurement.T2) u6.W(com.google.android.gms.internal.measurement.W2.M(), x5B.f12682n);
                    for (int i7 = 0; i7 < t22.u(); i7++) {
                        com.google.android.gms.internal.measurement.X2 x22 = (com.google.android.gms.internal.measurement.X2) t22.v(i7).p();
                        x22.g1(q6Var.f().a());
                        t22.w(i7, x22);
                    }
                    x5B.f12682n = ((com.google.android.gms.internal.measurement.W2) t22.p()).e();
                    if (Log.isLoggable(q6Var.a().z(), 2)) {
                        x5B.f12687s = q6Var.K0().K((com.google.android.gms.internal.measurement.W2) t22.p());
                    }
                    arrayList.add(x5B);
                } catch (zzmr unused) {
                    q6Var.a().r().b("Failed to parse queued batch. appId", str);
                }
            } else {
                q6Var.a().w().d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str, Long.valueOf(t6Var.c()), t6Var.e());
            }
        }
        Z5 z52 = new Z5(arrayList);
        try {
            interfaceC1973j.V(z52);
            this.f13440a.a().w().c("[sgtm] Sending queued upload batches to client. appId, count", str, Integer.valueOf(z52.f12716m.size()));
        } catch (RemoteException e6) {
            this.f13440a.a().o().c("[sgtm] Failed to return upload batches for app", str, e6);
        }
    }

    final /* synthetic */ void h(B6 b6) throws IOException {
        q6 q6Var = this.f13440a;
        q6Var.E();
        q6Var.P0(b6);
    }

    final /* synthetic */ void h0(B6 b6, C1175g c1175g) throws IOException {
        q6 q6Var = this.f13440a;
        q6Var.E();
        q6Var.r0((String) AbstractC0733p.l(b6.f12290m), c1175g);
    }

    final /* synthetic */ void i0(Bundle bundle, String str, B6 b6) throws SQLException {
        q6 q6Var = this.f13440a;
        boolean zH = q6Var.B0().H(null, AbstractC1154d2.f12818W0);
        if (bundle.isEmpty() && zH) {
            C1276u c1276uF0 = this.f13440a.F0();
            c1276uF0.h();
            c1276uF0.j();
            try {
                c1276uF0.u0().execSQL("delete from default_event_params where app_id=?", new String[]{str});
                return;
            } catch (SQLiteException e6) {
                c1276uF0.f12243a.a().o().b("Error clearing default event params", e6);
                return;
            }
        }
        C1276u c1276uF02 = q6Var.F0();
        c1276uF02.h();
        c1276uF02.j();
        byte[] bArrE = c1276uF02.f12642b.K0().J(new B(c1276uF02.f12243a, PointerEventHelper.POINTER_TYPE_UNKNOWN, str, "dep", 0L, 0L, bundle)).e();
        X2 x22 = c1276uF02.f12243a;
        x22.a().w().c("Saving default event parameters, appId, data size", str, Integer.valueOf(bArrE.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrE);
        try {
            if (c1276uF02.u0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                x22.a().o().b("Failed to insert default event parameters (got -1). appId", C1252q2.x(str));
            }
        } catch (SQLiteException e7) {
            c1276uF02.f12243a.a().o().c("Error storing default event parameters. appId", C1252q2.x(str), e7);
        }
        q6 q6Var2 = this.f13440a;
        C1276u c1276uF03 = q6Var2.F0();
        long j6 = b6.f12288P;
        if (c1276uF03.H(str, j6)) {
            q6Var2.F0().I(str, Long.valueOf(j6), null, bundle);
        }
    }

    @Override // u2.InterfaceC1967d
    public final List j(String str, String str2, String str3, boolean z6) {
        m0(str, true);
        try {
            List<x6> list = (List) this.f13440a.b().r(new CallableC1171f3(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (x6 x6Var : list) {
                if (z6 || !z6.N(x6Var.f13407c)) {
                    arrayList.add(new v6(x6Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e6) {
            e = e6;
            this.f13440a.a().o().c("Failed to get user properties as. appId", C1252q2.x(str), e);
            return Collections.EMPTY_LIST;
        } catch (ExecutionException e7) {
            e = e7;
            this.f13440a.a().o().c("Failed to get user properties as. appId", C1252q2.x(str), e);
            return Collections.EMPTY_LIST;
        }
    }

    final /* synthetic */ q6 j0() {
        return this.f13440a;
    }

    @Override // u2.InterfaceC1967d
    public final void l(C1191i c1191i, B6 b6) {
        AbstractC0733p.l(c1191i);
        AbstractC0733p.l(c1191i.f12985o);
        l0(b6, false);
        C1191i c1191i2 = new C1191i(c1191i);
        c1191i2.f12983m = b6.f12290m;
        p0(new RunnableC1147c3(this, c1191i2, b6));
    }

    final void n0(G g6, B6 b6) throws IOException {
        q6 q6Var = this.f13440a;
        P2 p2D0 = q6Var.D0();
        String str = b6.f12290m;
        C0947e0 c0947e0 = TextUtils.isEmpty(str) ? null : (C0947e0) p2D0.f12535j.c(str);
        if (c0947e0 == null) {
            this.f13440a.a().w().b("EES not loaded for", b6.f12290m);
            k0(g6, b6);
            return;
        }
        try {
            Map mapZ = q6Var.K0().Z(g6.f12397n.m(), true);
            String str2 = g6.f12396m;
            String strA = u2.w.a(str2);
            if (strA != null) {
                str2 = strA;
            }
            if (c0947e0.b(new C0919b(str2, g6.f12399p, mapZ))) {
                if (c0947e0.c()) {
                    q6 q6Var2 = this.f13440a;
                    q6Var2.a().w().b("EES edited event", g6.f12396m);
                    k0(q6Var2.K0().m(c0947e0.e().c()), b6);
                } else {
                    k0(g6, b6);
                }
                if (c0947e0.d()) {
                    for (C0919b c0919b : c0947e0.e().f()) {
                        q6 q6Var3 = this.f13440a;
                        q6Var3.a().w().b("EES logging created event", c0919b.b());
                        k0(q6Var3.K0().m(c0919b), b6);
                    }
                    return;
                }
                return;
            }
        } catch (zzd unused) {
            this.f13440a.a().o().c("EES error. appId, eventName", b6.f12291n, g6.f12396m);
        }
        this.f13440a.a().w().b("EES was not applied to event", g6.f12396m);
        k0(g6, b6);
    }

    final G o0(G g6, B6 b6) {
        E e6;
        if ("_cmp".equals(g6.f12396m) && (e6 = g6.f12397n) != null && e6.l() != 0) {
            String strI = e6.i("_cis");
            if ("referrer broadcast".equals(strI) || "referrer API".equals(strI)) {
                this.f13440a.a().u().b("Event has been filtered ", g6.toString());
                return new G("_cmpx", e6, g6.f12398o, g6.f12399p);
            }
        }
        return g6;
    }

    @Override // u2.InterfaceC1967d
    public final void p(G g6, String str, String str2) {
        AbstractC0733p.l(g6);
        AbstractC0733p.f(str);
        m0(str, true);
        p0(new RunnableC1232n3(this, g6, str));
    }

    final void p0(Runnable runnable) {
        AbstractC0733p.l(runnable);
        q6 q6Var = this.f13440a;
        if (q6Var.b().p()) {
            runnable.run();
        } else {
            q6Var.b().t(runnable);
        }
    }

    @Override // u2.InterfaceC1967d
    public final void r(long j6, String str, String str2, String str3) {
        p0(new RunnableC1139b3(this, str2, str3, str, j6));
    }

    @Override // u2.InterfaceC1967d
    public final void t(B6 b6) {
        String str = b6.f12290m;
        AbstractC0733p.f(str);
        m0(str, false);
        p0(new RunnableC1203j3(this, b6));
    }

    @Override // u2.InterfaceC1967d
    public final List w(String str, String str2, String str3) {
        m0(str, true);
        try {
            return (List) this.f13440a.b().r(new CallableC1187h3(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e6) {
            this.f13440a.a().o().b("Failed to get conditional user properties as", e6);
            return Collections.EMPTY_LIST;
        }
    }
}
