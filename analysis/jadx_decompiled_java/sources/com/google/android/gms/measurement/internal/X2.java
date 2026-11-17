package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.internal.measurement.AbstractC0978h4;
import i2.C1582e;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class X2 implements C3 {

    /* renamed from: E, reason: collision with root package name */
    private static volatile X2 f12646E;

    /* renamed from: A, reason: collision with root package name */
    private int f12647A;

    /* renamed from: B, reason: collision with root package name */
    private int f12648B;

    /* renamed from: D, reason: collision with root package name */
    final long f12650D;

    /* renamed from: a, reason: collision with root package name */
    private final Context f12651a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f12652b;

    /* renamed from: c, reason: collision with root package name */
    private final C1167f f12653c;

    /* renamed from: d, reason: collision with root package name */
    private final C1221m f12654d;

    /* renamed from: e, reason: collision with root package name */
    private final E2 f12655e;

    /* renamed from: f, reason: collision with root package name */
    private final C1252q2 f12656f;

    /* renamed from: g, reason: collision with root package name */
    private final T2 f12657g;

    /* renamed from: h, reason: collision with root package name */
    private final N5 f12658h;

    /* renamed from: i, reason: collision with root package name */
    private final z6 f12659i;

    /* renamed from: j, reason: collision with root package name */
    private final C1202j2 f12660j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f12661k;

    /* renamed from: l, reason: collision with root package name */
    private final M4 f12662l;

    /* renamed from: m, reason: collision with root package name */
    private final C1302x4 f12663m;

    /* renamed from: n, reason: collision with root package name */
    private final C0 f12664n;

    /* renamed from: o, reason: collision with root package name */
    private final B4 f12665o;

    /* renamed from: p, reason: collision with root package name */
    private final String f12666p;

    /* renamed from: q, reason: collision with root package name */
    private C1194i2 f12667q;

    /* renamed from: r, reason: collision with root package name */
    private C1296w5 f12668r;

    /* renamed from: s, reason: collision with root package name */
    private A f12669s;

    /* renamed from: t, reason: collision with root package name */
    private C1178g2 f12670t;

    /* renamed from: u, reason: collision with root package name */
    private D4 f12671u;

    /* renamed from: w, reason: collision with root package name */
    private Boolean f12673w;

    /* renamed from: x, reason: collision with root package name */
    private long f12674x;

    /* renamed from: y, reason: collision with root package name */
    private volatile Boolean f12675y;

    /* renamed from: z, reason: collision with root package name */
    private volatile boolean f12676z;

    /* renamed from: v, reason: collision with root package name */
    private boolean f12672v = false;

    /* renamed from: C, reason: collision with root package name */
    private final AtomicInteger f12649C = new AtomicInteger(0);

    X2(G3 g32) {
        AbstractC0733p.l(g32);
        Context context = g32.f12404a;
        C1167f c1167f = new C1167f(context);
        this.f12653c = c1167f;
        W1.f12637a = c1167f;
        this.f12651a = context;
        this.f12652b = g32.f12408e;
        this.f12675y = g32.f12405b;
        this.f12666p = g32.f12410g;
        this.f12676z = true;
        AbstractC0978h4.b(context);
        com.google.android.gms.common.util.e eVarD = com.google.android.gms.common.util.h.d();
        this.f12661k = eVarD;
        Long l6 = g32.f12409f;
        this.f12650D = l6 != null ? l6.longValue() : eVarD.a();
        this.f12654d = new C1221m(this);
        E2 e22 = new E2(this);
        e22.m();
        this.f12655e = e22;
        C1252q2 c1252q2 = new C1252q2(this);
        c1252q2.m();
        this.f12656f = c1252q2;
        z6 z6Var = new z6(this);
        z6Var.m();
        this.f12659i = z6Var;
        this.f12660j = new C1202j2(new F3(g32, this));
        this.f12664n = new C0(this);
        M4 m42 = new M4(this);
        m42.k();
        this.f12662l = m42;
        C1302x4 c1302x4 = new C1302x4(this);
        c1302x4.k();
        this.f12663m = c1302x4;
        N5 n52 = new N5(this);
        n52.k();
        this.f12658h = n52;
        B4 b42 = new B4(this);
        b42.m();
        this.f12665o = b42;
        T2 t22 = new T2(this);
        t22.m();
        this.f12657g = t22;
        com.google.android.gms.internal.measurement.H0 h02 = g32.f12407d;
        boolean z6 = h02 == null || h02.f11508n == 0;
        if (context.getApplicationContext() instanceof Application) {
            t(c1302x4);
            if (c1302x4.f12243a.f12651a.getApplicationContext() instanceof Application) {
                Application application = (Application) c1302x4.f12243a.f12651a.getApplicationContext();
                if (c1302x4.f13381c == null) {
                    c1302x4.f13381c = new C1219l4(c1302x4);
                }
                if (z6) {
                    application.unregisterActivityLifecycleCallbacks(c1302x4.f13381c);
                    application.registerActivityLifecycleCallbacks(c1302x4.f13381c);
                    C1252q2 c1252q22 = c1302x4.f12243a.f12656f;
                    u(c1252q22);
                    c1252q22.w().a("Registered activity lifecycle callback");
                }
            }
        } else {
            u(c1252q2);
            c1252q2.r().a("Application context is not an Application");
        }
        t22.t(new V2(this, g32));
    }

    public static X2 O(Context context, com.google.android.gms.internal.measurement.H0 h02, Long l6) {
        Bundle bundle;
        if (h02 != null) {
            Bundle bundle2 = h02.f11510p;
            h02 = new com.google.android.gms.internal.measurement.H0(h02.f11507m, h02.f11508n, h02.f11509o, bundle2, null);
        }
        AbstractC0733p.l(context);
        AbstractC0733p.l(context.getApplicationContext());
        if (f12646E == null) {
            synchronized (X2.class) {
                try {
                    if (f12646E == null) {
                        f12646E = new X2(new G3(context, h02, l6));
                    }
                } finally {
                }
            }
        } else if (h02 != null && (bundle = h02.f11510p) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            AbstractC0733p.l(f12646E);
            f12646E.f12675y = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        AbstractC0733p.l(f12646E);
        return f12646E;
    }

    static final void q() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void r(E1 e12) {
        if (e12 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void s(A3 a32) {
        if (a32 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void t(AbstractC1170f2 abstractC1170f2) {
        if (abstractC1170f2 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC1170f2.i()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC1170f2.getClass())));
        }
    }

    private static final void u(B3 b32) {
        if (b32 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!b32.k()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(b32.getClass())));
        }
    }

    final T2 A() {
        return this.f12657g;
    }

    public final C1302x4 B() {
        C1302x4 c1302x4 = this.f12663m;
        t(c1302x4);
        return c1302x4;
    }

    public final z6 C() {
        z6 z6Var = this.f12659i;
        s(z6Var);
        return z6Var;
    }

    public final C1202j2 D() {
        return this.f12660j;
    }

    public final C1194i2 E() {
        t(this.f12667q);
        return this.f12667q;
    }

    public final B4 F() {
        B4 b42 = this.f12665o;
        u(b42);
        return b42;
    }

    public final boolean G() {
        return this.f12652b;
    }

    public final String H() {
        return this.f12666p;
    }

    public final M4 I() {
        M4 m42 = this.f12662l;
        t(m42);
        return m42;
    }

    public final C1296w5 J() {
        t(this.f12668r);
        return this.f12668r;
    }

    public final A K() {
        u(this.f12669s);
        return this.f12669s;
    }

    public final C1178g2 L() {
        t(this.f12670t);
        return this.f12670t;
    }

    public final C0 M() {
        C0 c02 = this.f12664n;
        r(c02);
        return c02;
    }

    public final D4 N() {
        r(this.f12671u);
        return this.f12671u;
    }

    final void P(boolean z6) {
        this.f12675y = Boolean.valueOf(z6);
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final C1252q2 a() {
        C1252q2 c1252q2 = this.f12656f;
        u(c1252q2);
        return c1252q2;
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final T2 b() {
        T2 t22 = this.f12657g;
        u(t22);
        return t22;
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final C1167f c() {
        return this.f12653c;
    }

    public final boolean d() {
        return this.f12675y != null && this.f12675y.booleanValue();
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final Context e() {
        return this.f12651a;
    }

    @Override // com.google.android.gms.measurement.internal.C3
    public final com.google.android.gms.common.util.e f() {
        return this.f12661k;
    }

    public final boolean g() {
        return h() == 0;
    }

    public final int h() {
        T2 t22 = this.f12657g;
        u(t22);
        t22.h();
        C1221m c1221m = this.f12654d;
        if (c1221m.L()) {
            return 1;
        }
        u(t22);
        t22.h();
        if (!this.f12676z) {
            return 8;
        }
        E2 e22 = this.f12655e;
        s(e22);
        Boolean boolT = e22.t();
        if (boolT != null) {
            return boolT.booleanValue() ? 0 : 3;
        }
        C1167f c1167f = c1221m.f12243a.f12653c;
        Boolean boolJ = c1221m.J("firebase_analytics_collection_enabled");
        return boolJ != null ? boolJ.booleanValue() ? 0 : 4 : (this.f12675y == null || this.f12675y.booleanValue()) ? 0 : 7;
    }

    public final void i(boolean z6) {
        T2 t22 = this.f12657g;
        u(t22);
        t22.h();
        this.f12676z = z6;
    }

    public final boolean j() {
        T2 t22 = this.f12657g;
        u(t22);
        t22.h();
        return this.f12676z;
    }

    final void k() {
        this.f12647A++;
    }

    final void l() {
        this.f12649C.incrementAndGet();
    }

    protected final boolean m() {
        if (!this.f12672v) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        T2 t22 = this.f12657g;
        u(t22);
        t22.h();
        Boolean bool = this.f12673w;
        if (bool == null || this.f12674x == 0 || (!bool.booleanValue() && Math.abs(this.f12661k.c() - this.f12674x) > 1000)) {
            this.f12674x = this.f12661k.c();
            z6 z6Var = this.f12659i;
            s(z6Var);
            boolean z6 = false;
            if (z6Var.M("android.permission.INTERNET")) {
                s(z6Var);
                if (z6Var.M("android.permission.ACCESS_NETWORK_STATE")) {
                    Context context = this.f12651a;
                    if (C1582e.a(context).f() || this.f12654d.m() || (z6.j0(context) && z6.E(context, false))) {
                        z6 = true;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z6);
            this.f12673w = boolValueOf;
            if (boolValueOf.booleanValue()) {
                s(z6Var);
                this.f12673w = Boolean.valueOf(z6Var.o(L().r()));
            }
        }
        return this.f12673w.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n() {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.X2.n():boolean");
    }

    final /* synthetic */ void o(String str, int i6, Throwable th, byte[] bArr, Map map) {
        int i7;
        if (i6 != 200 && i6 != 204) {
            i7 = 304;
            if (i6 != 304) {
                i7 = i6;
            }
            C1252q2 c1252q2 = this.f12656f;
            u(c1252q2);
            c1252q2.r().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i7), th);
        }
        i7 = i6;
        if (th == null) {
            E2 e22 = this.f12655e;
            s(e22);
            e22.f12364u.b(true);
            if (bArr == null || bArr.length == 0) {
                C1252q2 c1252q22 = this.f12656f;
                u(c1252q22);
                c1252q22.v().a("Deferred Deep Link response empty.");
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(new String(bArr));
                String strOptString = jSONObject.optString("deeplink", PointerEventHelper.POINTER_TYPE_UNKNOWN);
                if (TextUtils.isEmpty(strOptString)) {
                    C1252q2 c1252q23 = this.f12656f;
                    u(c1252q23);
                    c1252q23.v().a("Deferred Deep Link is empty.");
                    return;
                }
                String strOptString2 = jSONObject.optString("gclid", PointerEventHelper.POINTER_TYPE_UNKNOWN);
                String strOptString3 = jSONObject.optString("gbraid", PointerEventHelper.POINTER_TYPE_UNKNOWN);
                String strOptString4 = jSONObject.optString("gad_source", PointerEventHelper.POINTER_TYPE_UNKNOWN);
                double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                Bundle bundle = new Bundle();
                z6 z6Var = this.f12659i;
                s(z6Var);
                X2 x22 = z6Var.f12243a;
                if (!TextUtils.isEmpty(strOptString)) {
                    Context context = x22.f12651a;
                    List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0);
                    if (listQueryIntentActivities != null && !listQueryIntentActivities.isEmpty()) {
                        if (!TextUtils.isEmpty(strOptString3)) {
                            bundle.putString("gbraid", strOptString3);
                        }
                        if (!TextUtils.isEmpty(strOptString4)) {
                            bundle.putString("gad_source", strOptString4);
                        }
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f12663m.t("auto", "_cmp", bundle);
                        s(z6Var);
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = context.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                Intent intent = new Intent("android.google.analytics.action.DEEPLINK_ACTION");
                                Context context2 = z6Var.f12243a.f12651a;
                                if (Build.VERSION.SDK_INT < 34) {
                                    context2.sendBroadcast(intent);
                                    return;
                                } else {
                                    context2.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                                    return;
                                }
                            }
                            return;
                        } catch (RuntimeException e6) {
                            C1252q2 c1252q24 = z6Var.f12243a.f12656f;
                            u(c1252q24);
                            c1252q24.o().b("Failed to persist Deferred Deep Link. exception", e6);
                            return;
                        }
                    }
                }
                C1252q2 c1252q25 = this.f12656f;
                u(c1252q25);
                c1252q25.r().d("Deferred Deep Link validation failed. gclid, gbraid, deep link", strOptString2, strOptString3, strOptString);
                return;
            } catch (JSONException e7) {
                C1252q2 c1252q26 = this.f12656f;
                u(c1252q26);
                c1252q26.o().b("Failed to parse the Deferred Deep Link response. exception", e7);
                return;
            }
        }
        C1252q2 c1252q27 = this.f12656f;
        u(c1252q27);
        c1252q27.r().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i7), th);
    }

    final /* synthetic */ void p(G3 g32) {
        T2 t22 = this.f12657g;
        u(t22);
        t22.h();
        C1221m c1221m = this.f12654d;
        c1221m.u();
        A a6 = new A(this);
        a6.m();
        this.f12669s = a6;
        com.google.android.gms.internal.measurement.H0 h02 = g32.f12407d;
        C1178g2 c1178g2 = new C1178g2(this, g32.f12406c, h02 == null ? 0L : h02.f11507m);
        c1178g2.k();
        this.f12670t = c1178g2;
        C1194i2 c1194i2 = new C1194i2(this);
        c1194i2.k();
        this.f12667q = c1194i2;
        C1296w5 c1296w5 = new C1296w5(this);
        c1296w5.k();
        this.f12668r = c1296w5;
        z6 z6Var = this.f12659i;
        z6Var.n();
        this.f12655e.n();
        this.f12670t.l();
        D4 d42 = new D4(this);
        d42.k();
        this.f12671u = d42;
        d42.l();
        C1252q2 c1252q2 = this.f12656f;
        u(c1252q2);
        C1238o2 c1238o2U = c1252q2.u();
        c1221m.A();
        c1238o2U.b("App measurement initialized, version", 133005L);
        u(c1252q2);
        c1252q2.u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strQ = c1178g2.q();
        s(z6Var);
        if (z6Var.P(strQ, c1221m.R())) {
            u(c1252q2);
            c1252q2.u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            u(c1252q2);
            c1252q2.u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strQ)));
        }
        u(c1252q2);
        c1252q2.v().a("Debug-level message logging enabled");
        int i6 = this.f12647A;
        AtomicInteger atomicInteger = this.f12649C;
        if (i6 != atomicInteger.get()) {
            u(c1252q2);
            c1252q2.o().c("Not all components initialized", Integer.valueOf(this.f12647A), Integer.valueOf(atomicInteger.get()));
        }
        this.f12672v = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void v(com.google.android.gms.internal.measurement.H0 r14) throws java.lang.ClassNotFoundException {
        /*
            Method dump skipped, instructions count: 1043
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.X2.v(com.google.android.gms.internal.measurement.H0):void");
    }

    public final C1221m w() {
        return this.f12654d;
    }

    public final E2 x() {
        E2 e22 = this.f12655e;
        s(e22);
        return e22;
    }

    public final C1252q2 y() {
        C1252q2 c1252q2 = this.f12656f;
        if (c1252q2 == null || !c1252q2.k()) {
            return null;
        }
        return c1252q2;
    }

    public final N5 z() {
        N5 n52 = this.f12658h;
        t(n52);
        return n52;
    }
}
