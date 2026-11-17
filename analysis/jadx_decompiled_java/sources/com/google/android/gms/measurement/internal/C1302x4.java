package com.google.android.gms.measurement.internal;

import D2.j;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.internal.measurement.EnumC1005k4;
import com.google.android.gms.internal.measurement.EnumC1013l4;
import com.google.android.gms.internal.measurement.X6;
import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import m.C1679a;
import u2.AbstractC1961D;
import u2.EnumC1963F;
import u2.InterfaceC1958A;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.x4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1302x4 extends AbstractC1170f2 {

    /* renamed from: c, reason: collision with root package name */
    protected C1219l4 f13381c;

    /* renamed from: d, reason: collision with root package name */
    private u2.z f13382d;

    /* renamed from: e, reason: collision with root package name */
    private final Set f13383e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f13384f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicReference f13385g;

    /* renamed from: h, reason: collision with root package name */
    private final Object f13386h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13387i;

    /* renamed from: j, reason: collision with root package name */
    private int f13388j;

    /* renamed from: k, reason: collision with root package name */
    private AbstractC1297x f13389k;

    /* renamed from: l, reason: collision with root package name */
    private AbstractC1297x f13390l;

    /* renamed from: m, reason: collision with root package name */
    private PriorityQueue f13391m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f13392n;

    /* renamed from: o, reason: collision with root package name */
    private E3 f13393o;

    /* renamed from: p, reason: collision with root package name */
    private final AtomicLong f13394p;

    /* renamed from: q, reason: collision with root package name */
    private long f13395q;

    /* renamed from: r, reason: collision with root package name */
    final H6 f13396r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f13397s;

    /* renamed from: t, reason: collision with root package name */
    private AbstractC1297x f13398t;

    /* renamed from: u, reason: collision with root package name */
    private SharedPreferences.OnSharedPreferenceChangeListener f13399u;

    /* renamed from: v, reason: collision with root package name */
    private AbstractC1297x f13400v;

    /* renamed from: w, reason: collision with root package name */
    private final y6 f13401w;

    protected C1302x4(X2 x22) {
        super(x22);
        this.f13383e = new CopyOnWriteArraySet();
        this.f13386h = new Object();
        this.f13387i = false;
        this.f13388j = 1;
        this.f13397s = true;
        this.f13401w = new C1140b4(this);
        this.f13385g = new AtomicReference();
        this.f13393o = E3.f12370c;
        this.f13395q = -1L;
        this.f13394p = new AtomicLong(0L);
        this.f13396r = new H6(x22);
    }

    private final EnumC1963F e0(final X5 x52) throws MalformedURLException {
        try {
            URL url = new URI(x52.f12683o).toURL();
            final AtomicReference atomicReference = new AtomicReference();
            String strS = this.f12243a.L().s();
            X2 x22 = this.f12243a;
            C1238o2 c1238o2W = x22.a().w();
            Long lValueOf = Long.valueOf(x52.f12681m);
            c1238o2W.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, x52.f12683o, Integer.valueOf(x52.f12682n.length));
            if (!TextUtils.isEmpty(x52.f12687s)) {
                x22.a().w().c("[sgtm] Uploading data from app. row_id", lValueOf, x52.f12687s);
            }
            HashMap map = new HashMap();
            Bundle bundle = x52.f12684p;
            for (String str : bundle.keySet()) {
                String string = bundle.getString(str);
                if (!TextUtils.isEmpty(string)) {
                    map.put(str, string);
                }
            }
            B4 b4F = x22.F();
            byte[] bArr = x52.f12682n;
            InterfaceC1309y4 interfaceC1309y4 = new InterfaceC1309y4() { // from class: com.google.android.gms.measurement.internal.m4
                /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
                /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0067  */
                @Override // com.google.android.gms.measurement.internal.InterfaceC1309y4
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final /* synthetic */ void a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
                    /*
                        r6 = this;
                        com.google.android.gms.measurement.internal.x4 r7 = r6.f13064a
                        r7.h()
                        com.google.android.gms.measurement.internal.X5 r10 = r3
                        r11 = 200(0xc8, float:2.8E-43)
                        if (r8 == r11) goto L14
                        r11 = 204(0xcc, float:2.86E-43)
                        if (r8 == r11) goto L14
                        r11 = 304(0x130, float:4.26E-43)
                        if (r8 != r11) goto L2e
                        r8 = r11
                    L14:
                        if (r9 != 0) goto L2e
                        com.google.android.gms.measurement.internal.X2 r8 = r7.f12243a
                        com.google.android.gms.measurement.internal.q2 r8 = r8.a()
                        com.google.android.gms.measurement.internal.o2 r8 = r8.w()
                        long r0 = r10.f12681m
                        java.lang.Long r9 = java.lang.Long.valueOf(r0)
                        java.lang.String r11 = "[sgtm] Upload succeeded for row_id"
                        r8.b(r11, r9)
                        u2.F r8 = u2.EnumC1963F.SUCCESS
                        goto L69
                    L2e:
                        com.google.android.gms.measurement.internal.X2 r11 = r7.f12243a
                        com.google.android.gms.measurement.internal.q2 r11 = r11.a()
                        com.google.android.gms.measurement.internal.o2 r11 = r11.r()
                        long r0 = r10.f12681m
                        java.lang.Long r0 = java.lang.Long.valueOf(r0)
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r8)
                        java.lang.String r2 = "[sgtm] Upload failed for row_id. response, exception"
                        r11.d(r2, r0, r1, r9)
                        com.google.android.gms.measurement.internal.c2 r9 = com.google.android.gms.measurement.internal.AbstractC1154d2.f12877u
                        r11 = 0
                        java.lang.Object r9 = r9.b(r11)
                        java.lang.String r9 = (java.lang.String) r9
                        java.lang.String r11 = ","
                        java.lang.String[] r9 = r9.split(r11)
                        java.util.List r9 = java.util.Arrays.asList(r9)
                        java.lang.String r8 = java.lang.String.valueOf(r8)
                        boolean r8 = r9.contains(r8)
                        if (r8 == 0) goto L67
                        u2.F r8 = u2.EnumC1963F.BACKOFF
                        goto L69
                    L67:
                        u2.F r8 = u2.EnumC1963F.FAILURE
                    L69:
                        java.util.concurrent.atomic.AtomicReference r9 = r2
                        com.google.android.gms.measurement.internal.X2 r11 = r7.f12243a
                        com.google.android.gms.measurement.internal.w5 r11 = r11.J()
                        com.google.android.gms.measurement.internal.g r0 = new com.google.android.gms.measurement.internal.g
                        long r1 = r10.f12681m
                        int r3 = r8.a()
                        long r4 = r10.f12686r
                        r0.<init>(r1, r3, r4)
                        r11.k0(r0)
                        com.google.android.gms.measurement.internal.X2 r7 = r7.f12243a
                        com.google.android.gms.measurement.internal.q2 r7 = r7.a()
                        com.google.android.gms.measurement.internal.o2 r7 = r7.w()
                        java.lang.Long r10 = java.lang.Long.valueOf(r1)
                        java.lang.String r11 = "[sgtm] Updated status for row_id"
                        r7.c(r11, r10, r8)
                        monitor-enter(r9)
                        r9.set(r8)     // Catch: java.lang.Throwable -> L9d
                        r9.notifyAll()     // Catch: java.lang.Throwable -> L9d
                        monitor-exit(r9)     // Catch: java.lang.Throwable -> L9d
                        return
                    L9d:
                        r0 = move-exception
                        r7 = r0
                        monitor-exit(r9)     // Catch: java.lang.Throwable -> L9d
                        throw r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1226m4.a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
                }
            };
            b4F.l();
            AbstractC0733p.l(url);
            AbstractC0733p.l(bArr);
            AbstractC0733p.l(interfaceC1309y4);
            b4F.f12243a.b().w(new A4(b4F, strS, url, bArr, map, interfaceC1309y4));
            try {
                X2 x23 = x22.C().f12243a;
                long jA = x23.f().a() + 60000;
                synchronized (atomicReference) {
                    for (long jA2 = 60000; atomicReference.get() == null && jA2 > 0; jA2 = jA - x23.f().a()) {
                        try {
                            atomicReference.wait(jA2);
                        } finally {
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.f12243a.a().r().a("[sgtm] Interrupted waiting for uploading batch");
            }
            return atomicReference.get() == null ? EnumC1963F.UNKNOWN : (EnumC1963F) atomicReference.get();
        } catch (MalformedURLException | URISyntaxException e6) {
            this.f12243a.a().o().d("[sgtm] Bad upload url for row_id", x52.f12683o, Long.valueOf(x52.f12681m), e6);
            return EnumC1963F.FAILURE;
        }
    }

    private final void f0(Boolean bool, boolean z6) {
        h();
        j();
        X2 x22 = this.f12243a;
        x22.a().v().b("Setting app measurement enabled (FE)", bool);
        x22.x().s(bool);
        if (z6) {
            E2 e2X = x22.x();
            X2 x23 = e2X.f12243a;
            e2X.h();
            SharedPreferences.Editor editorEdit = e2X.p().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.f12243a.j() || !(bool == null || bool.booleanValue())) {
            Y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g0, reason: merged with bridge method [inline-methods] */
    public final void Y() {
        C1302x4 c1302x4;
        h();
        X2 x22 = this.f12243a;
        String strA = x22.x().f12357n.a();
        if (strA == null) {
            c1302x4 = this;
        } else if ("unset".equals(strA)) {
            c1302x4 = this;
            c1302x4.B("app", "_npa", null, x22.f().a());
        } else {
            B("app", "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), x22.f().a());
            c1302x4 = this;
        }
        if (!c1302x4.f12243a.g() || !c1302x4.f13397s) {
            x22.a().v().a("Updating Scion state (FE)");
            c1302x4.f12243a.J().X();
        } else {
            x22.a().v().a("Recording app launch after enabling measurement for the first time (FE)");
            H();
            c1302x4.f12243a.z().f12511e.a();
            x22.b().t(new N3(this));
        }
    }

    final void A(String str, String str2, long j6, Object obj) {
        this.f12243a.b().t(new S3(this, str, str2, obj, j6));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final void B(java.lang.String r10, java.lang.String r11, java.lang.Object r12, long r13) {
        /*
            r9 = this;
            c2.AbstractC0733p.f(r10)
            c2.AbstractC0733p.f(r11)
            r9.h()
            r9.j()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r11)
            if (r0 == 0) goto L74
            boolean r0 = r12 instanceof java.lang.String
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L53
            r0 = r12
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L53
            java.util.Locale r11 = java.util.Locale.ENGLISH
            java.lang.String r11 = r0.toLowerCase(r11)
            r12 = 1
            java.lang.String r0 = "false"
            boolean r11 = r0.equals(r11)
            r2 = 1
            if (r12 == r11) goto L37
            r11 = 0
            goto L38
        L37:
            r11 = r2
        L38:
            com.google.android.gms.measurement.internal.X2 r4 = r9.f12243a
            java.lang.Long r12 = java.lang.Long.valueOf(r11)
            com.google.android.gms.measurement.internal.E2 r11 = r4.x()
            com.google.android.gms.measurement.internal.D2 r11 = r11.f12357n
            long r4 = r12.longValue()
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L4e
            java.lang.String r0 = "true"
        L4e:
            r11.b(r0)
        L51:
            r11 = r1
            goto L63
        L53:
            if (r12 != 0) goto L63
            com.google.android.gms.measurement.internal.X2 r11 = r9.f12243a
            com.google.android.gms.measurement.internal.E2 r11 = r11.x()
            com.google.android.gms.measurement.internal.D2 r11 = r11.f12357n
            java.lang.String r0 = "unset"
            r11.b(r0)
            goto L51
        L63:
            com.google.android.gms.measurement.internal.X2 r0 = r9.f12243a
            com.google.android.gms.measurement.internal.q2 r0 = r0.a()
            com.google.android.gms.measurement.internal.o2 r0 = r0.w()
            java.lang.String r1 = "Setting user property(FE)"
            java.lang.String r2 = "non_personalized_ads(_npa)"
            r0.c(r1, r2, r12)
        L74:
            r4 = r11
            r7 = r12
            com.google.android.gms.measurement.internal.X2 r11 = r9.f12243a
            boolean r12 = r11.g()
            if (r12 != 0) goto L8e
            com.google.android.gms.measurement.internal.X2 r10 = r9.f12243a
            com.google.android.gms.measurement.internal.q2 r10 = r10.a()
            com.google.android.gms.measurement.internal.o2 r10 = r10.w()
            java.lang.String r11 = "User property not set since app measurement is disabled"
            r10.a(r11)
            return
        L8e:
            boolean r11 = r11.m()
            if (r11 != 0) goto L95
            return
        L95:
            com.google.android.gms.measurement.internal.X2 r11 = r9.f12243a
            com.google.android.gms.measurement.internal.v6 r3 = new com.google.android.gms.measurement.internal.v6
            r8 = r10
            r5 = r13
            r3.<init>(r4, r5, r7, r8)
            com.google.android.gms.measurement.internal.w5 r10 = r11.J()
            r10.o(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1302x4.B(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    public final Map C(String str, String str2, boolean z6) {
        X2 x22 = this.f12243a;
        if (x22.b().p()) {
            x22.a().o().a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        x22.c();
        if (C1167f.a()) {
            x22.a().o().a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f12243a.b().u(atomicReference, 5000L, "get user properties", new Z3(this, atomicReference, null, str, str2, z6));
        List<v6> list = (List) atomicReference.get();
        if (list == null) {
            x22.a().o().b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z6));
            return Collections.EMPTY_MAP;
        }
        C1679a c1679a = new C1679a(list.size());
        for (v6 v6Var : list) {
            Object objD = v6Var.d();
            if (objD != null) {
                c1679a.put(v6Var.f13301n, objD);
            }
        }
        return c1679a;
    }

    public final String D() {
        return (String) this.f13385g.get();
    }

    final void E(String str) {
        this.f13385g.set(str);
    }

    public final void F() {
        h();
        X2 x22 = this.f12243a;
        if (x22.x().f12364u.a()) {
            x22.a().v().a("Deferred Deep Link already retrieved. Not fetching again.");
            return;
        }
        long jA = x22.x().f12365v.a();
        x22.x().f12365v.b(1 + jA);
        x22.w();
        if (jA >= 5) {
            x22.a().r().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
            x22.x().f12364u.b(true);
        } else {
            if (this.f13398t == null) {
                this.f13398t = new U3(this, this.f12243a);
            }
            this.f13398t.b(0L);
        }
    }

    public final void G(long j6) {
        this.f13385g.set(null);
        this.f12243a.b().t(new V3(this, j6));
    }

    public final void H() {
        h();
        j();
        if (this.f12243a.m()) {
            X2 x22 = this.f12243a;
            C1221m c1221mW = x22.w();
            c1221mW.f12243a.c();
            Boolean boolJ = c1221mW.J("google_analytics_deferred_deep_link_enabled");
            if (boolJ != null && boolJ.booleanValue()) {
                x22.a().v().a("Deferred Deep Link feature enabled.");
                x22.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.v4
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f13298m.F();
                    }
                });
            }
            this.f12243a.J().s();
            this.f13397s = false;
            E2 e2X = x22.x();
            e2X.h();
            String string = e2X.p().getString("previous_os_version", null);
            e2X.f12243a.K().l();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = e2X.p().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            x22.K().l();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            t("auto", "_ou", bundle);
        }
    }

    public final void I(u2.z zVar) {
        u2.z zVar2;
        h();
        j();
        if (zVar != null && zVar != (zVar2 = this.f13382d)) {
            AbstractC0733p.p(zVar2 == null, "EventInterceptor already set.");
        }
        this.f13382d = zVar;
    }

    public final void J(InterfaceC1958A interfaceC1958A) {
        j();
        AbstractC0733p.l(interfaceC1958A);
        if (this.f13383e.add(interfaceC1958A)) {
            return;
        }
        this.f12243a.a().r().a("OnEventListener already registered");
    }

    public final void K(InterfaceC1958A interfaceC1958A) {
        j();
        AbstractC0733p.l(interfaceC1958A);
        if (this.f13383e.remove(interfaceC1958A)) {
            return;
        }
        this.f12243a.a().r().a("OnEventListener had not been registered");
    }

    public final int L(String str) {
        AbstractC0733p.f(str);
        this.f12243a.w();
        return 25;
    }

    public final void M(Bundle bundle) {
        N(bundle, this.f12243a.f().a());
    }

    public final void N(Bundle bundle, long j6) {
        AbstractC0733p.l(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.f12243a.a().r().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        AbstractC0733p.l(bundle2);
        u2.t.b(bundle2, "app_id", String.class, null);
        u2.t.b(bundle2, "origin", String.class, null);
        u2.t.b(bundle2, StackTraceHelper.NAME_KEY, String.class, null);
        u2.t.b(bundle2, "value", Object.class, null);
        u2.t.b(bundle2, "trigger_event_name", String.class, null);
        u2.t.b(bundle2, "trigger_timeout", Long.class, 0L);
        u2.t.b(bundle2, "timed_out_event_name", String.class, null);
        u2.t.b(bundle2, "timed_out_event_params", Bundle.class, null);
        u2.t.b(bundle2, "triggered_event_name", String.class, null);
        u2.t.b(bundle2, "triggered_event_params", Bundle.class, null);
        u2.t.b(bundle2, "time_to_live", Long.class, 0L);
        u2.t.b(bundle2, "expired_event_name", String.class, null);
        u2.t.b(bundle2, "expired_event_params", Bundle.class, null);
        AbstractC0733p.f(bundle2.getString(StackTraceHelper.NAME_KEY));
        AbstractC0733p.f(bundle2.getString("origin"));
        AbstractC0733p.l(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j6);
        String string = bundle2.getString(StackTraceHelper.NAME_KEY);
        Object obj = bundle2.get("value");
        X2 x22 = this.f12243a;
        if (x22.C().y0(string) != 0) {
            x22.a().o().b("Invalid conditional user property name", x22.D().c(string));
            return;
        }
        if (x22.C().y(string, obj) != 0) {
            x22.a().o().c("Invalid conditional user property value", x22.D().c(string), obj);
            return;
        }
        Object objZ = x22.C().z(string, obj);
        if (objZ == null) {
            x22.a().o().c("Unable to normalize conditional user property value", x22.D().c(string), obj);
            return;
        }
        u2.t.a(bundle2, objZ);
        long j7 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            x22.w();
            if (j7 > 15552000000L || j7 < 1) {
                x22.a().o().c("Invalid conditional user property timeout", x22.D().c(string), Long.valueOf(j7));
                return;
            }
        }
        long j8 = bundle2.getLong("time_to_live");
        x22.w();
        if (j8 > 15552000000L || j8 < 1) {
            x22.a().o().c("Invalid conditional user property time to live", x22.D().c(string), Long.valueOf(j8));
        } else {
            x22.b().t(new W3(this, bundle2));
        }
    }

    public final void O(String str, String str2, Bundle bundle) {
        X2 x22 = this.f12243a;
        long jA = x22.f().a();
        AbstractC0733p.f(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString(StackTraceHelper.NAME_KEY, str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        x22.b().t(new X3(this, bundle2));
    }

    public final ArrayList P(String str, String str2) {
        X2 x22 = this.f12243a;
        if (x22.b().p()) {
            x22.a().o().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        x22.c();
        if (C1167f.a()) {
            x22.a().o().a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.f12243a.b().u(atomicReference, 5000L, "get conditional user properties", new Y3(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return z6.h0(list);
        }
        x22.a().o().b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    public final String Q() {
        E4 e4U = this.f12243a.I().u();
        if (e4U != null) {
            return e4U.f12373a;
        }
        return null;
    }

    public final String R() {
        E4 e4U = this.f12243a.I().u();
        if (e4U != null) {
            return e4U.f12374b;
        }
        return null;
    }

    public final String S() {
        try {
            return u2.H.a(this.f12243a.e(), "google_app_id", this.f12243a.H());
        } catch (IllegalStateException e6) {
            this.f12243a.a().o().b("getGoogleAppId failed with exception", e6);
            return null;
        }
    }

    final /* synthetic */ void T(SharedPreferences sharedPreferences, String str) {
        X2 x22 = this.f12243a;
        if (!x22.w().H(null, AbstractC1154d2.f12827a1)) {
            if (Objects.equals(str, "IABTCF_TCString")) {
                x22.a().w().a("IABTCF_TCString change picked up in listener.");
                ((AbstractC1297x) AbstractC0733p.l(this.f13400v)).b(500L);
                return;
            }
            return;
        }
        if (Objects.equals(str, "IABTCF_TCString") || Objects.equals(str, "IABTCF_gdprApplies") || Objects.equals(str, "IABTCF_EnableAdvertiserConsentMode")) {
            x22.a().w().a("IABTCF_TCString change picked up in listener.");
            ((AbstractC1297x) AbstractC0733p.l(this.f13400v)).b(500L);
        }
    }

    final /* synthetic */ void U(Bundle bundle) {
        Bundle bundle2;
        int i6;
        if (bundle.isEmpty()) {
            bundle2 = bundle;
        } else {
            X2 x22 = this.f12243a;
            bundle2 = new Bundle(x22.x().f12369z.a());
            Iterator<String> it = bundle.keySet().iterator();
            while (true) {
                i6 = 0;
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                Object obj = bundle.get(next);
                if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                    if (x22.C().B0(obj)) {
                        x22.C().B(this.f13401w, null, 27, null, null, 0);
                    }
                    x22.a().t().c("Invalid default event parameter type. Name, value", next, obj);
                } else if (z6.N(next)) {
                    x22.a().t().b("Invalid default event parameter name. Name", next);
                } else if (obj == null) {
                    bundle2.remove(next);
                } else if (x22.C().C0("param", next, x22.w().x(null, false), obj)) {
                    x22.C().A(bundle2, next, obj);
                }
            }
            x22.C();
            int iV = x22.w().v();
            if (bundle2.size() > iV) {
                for (String str : new TreeSet(bundle2.keySet())) {
                    i6++;
                    if (i6 > iV) {
                        bundle2.remove(str);
                    }
                }
                x22.C().B(this.f13401w, null, 26, null, null, 0);
                x22.a().t().a("Too many default event parameters set. Discarding beyond event parameter limit");
            }
        }
        X2 x23 = this.f12243a;
        x23.x().f12369z.b(bundle2);
        if (!bundle.isEmpty() || x23.w().H(null, AbstractC1154d2.f12820X0)) {
            this.f12243a.J().v(bundle2);
        }
    }

    final /* synthetic */ void V(int i6) {
        if (this.f13389k == null) {
            this.f13389k = new L3(this, this.f12243a);
        }
        this.f13389k.b(i6 * 1000);
    }

    final /* synthetic */ void W(Boolean bool, boolean z6) {
        f0(bool, true);
    }

    final /* synthetic */ void X(E3 e32, long j6, boolean z6, boolean z7) {
        h();
        j();
        X2 x22 = this.f12243a;
        E3 e3W = x22.x().w();
        if (j6 <= this.f13395q && E3.u(e3W.b(), e32.b())) {
            x22.a().u().b("Dropped out-of-date consent setting, proposed settings", e32);
            return;
        }
        E2 e2X = x22.x();
        X2 x23 = e2X.f12243a;
        e2X.h();
        int iB = e32.b();
        if (!e2X.v(iB)) {
            x22.a().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(e32.b()));
            return;
        }
        X2 x24 = this.f12243a;
        SharedPreferences.Editor editorEdit = e2X.p().edit();
        editorEdit.putString("consent_settings", e32.l());
        editorEdit.putInt("consent_source", iB);
        editorEdit.apply();
        x22.a().w().b("Setting storage consent(FE)", e32);
        this.f13395q = j6;
        if (x24.J().D()) {
            x24.J().Z(z6);
        } else {
            x24.J().Y(z6);
        }
        if (z7) {
            x24.J().q(new AtomicReference());
        }
    }

    final /* synthetic */ void Z(boolean z6) {
        this.f13387i = false;
    }

    final /* synthetic */ int a0() {
        return this.f13388j;
    }

    final /* synthetic */ void b0(int i6) {
        this.f13388j = i6;
    }

    final /* synthetic */ AbstractC1297x c0() {
        return this.f13398t;
    }

    final /* synthetic */ int d0(Throwable th) {
        String message = th.getMessage();
        this.f13392n = false;
        if (message == null) {
            return 2;
        }
        if (!(th instanceof IllegalStateException) && !message.contains("garbage collected") && !th.getClass().getSimpleName().equals("ServiceUnavailableException")) {
            return (!(th instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) ? 2 : 3;
        }
        if (!message.contains("Background")) {
            return 1;
        }
        this.f13392n = true;
        return 1;
    }

    public final void h0() {
        X2 x22 = this.f12243a;
        if (!(x22.e().getApplicationContext() instanceof Application) || this.f13381c == null) {
            return;
        }
        ((Application) x22.e().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f13381c);
    }

    public final Boolean i0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.f12243a.b().u(atomicReference, 15000L, "boolean test flag value", new T3(this, atomicReference));
    }

    public final String j0() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.f12243a.b().u(atomicReference, 15000L, "String test flag value", new RunnableC1148c4(this, atomicReference));
    }

    public final Long k0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.f12243a.b().u(atomicReference, 15000L, "long test flag value", new RunnableC1156d4(this, atomicReference));
    }

    public final Integer l0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.f12243a.b().u(atomicReference, 15000L, "int test flag value", new RunnableC1164e4(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1170f2
    protected final boolean m() {
        return false;
    }

    public final Double m0() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.f12243a.b().u(atomicReference, 15000L, "double test flag value", new RunnableC1172f4(this, atomicReference));
    }

    public final void n0(Boolean bool) {
        j();
        this.f12243a.b().t(new RunnableC1180g4(this, bool));
    }

    final void o(E3 e32) {
        h();
        boolean z6 = (e32.o(u2.v.ANALYTICS_STORAGE) && e32.o(u2.v.AD_STORAGE)) || this.f12243a.J().C();
        X2 x22 = this.f12243a;
        if (z6 != x22.j()) {
            x22.i(z6);
            E2 e2X = this.f12243a.x();
            X2 x23 = e2X.f12243a;
            e2X.h();
            Boolean boolValueOf = e2X.p().contains("measurement_enabled_from_api") ? Boolean.valueOf(e2X.p().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z6 || boolValueOf == null || boolValueOf.booleanValue()) {
                f0(Boolean.valueOf(z6), false);
            }
        }
    }

    final void o0(Bundle bundle, int i6, long j6) {
        Object obj;
        String string;
        j();
        E3 e32 = E3.f12370c;
        u2.v[] vVarArrI = D3.STORAGE.i();
        int length = vVarArrI.length;
        int i7 = 0;
        while (true) {
            obj = null;
            if (i7 >= length) {
                break;
            }
            String str = vVarArrI[i7].f17469m;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i7++;
        }
        if (obj != null) {
            X2 x22 = this.f12243a;
            x22.a().t().b("Ignoring invalid consent setting", obj);
            x22.a().t().a("Valid consent values are 'granted', 'denied'");
        }
        boolean zP = this.f12243a.b().p();
        E3 e3E = E3.e(bundle, i6);
        if (e3E.c()) {
            q0(e3E, zP);
        }
        C1304y c1304yH = C1304y.h(bundle, i6);
        if (c1304yH.d()) {
            p0(c1304yH, zP);
        }
        Boolean boolI = C1304y.i(bundle);
        if (boolI != null) {
            String str2 = i6 == -30 ? "tcf" : "app";
            if (zP) {
                B(str2, "allow_personalized_ads", boolI.toString(), j6);
            } else {
                z(str2, "allow_personalized_ads", boolI.toString(), false, j6);
            }
        }
    }

    public final void p(String str, String str2, Bundle bundle) {
        q(str, str2, bundle, true, true, this.f12243a.f().a());
    }

    final void p0(C1304y c1304y, boolean z6) {
        RunnableC1188h4 runnableC1188h4 = new RunnableC1188h4(this, c1304y);
        if (!z6) {
            this.f12243a.b().t(runnableC1188h4);
        } else {
            h();
            runnableC1188h4.run();
        }
    }

    public final void q(String str, String str2, Bundle bundle, boolean z6, boolean z7, long j6) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        if (Objects.equals(str2, "screen_view")) {
            this.f12243a.I().s(bundle2, j6);
            return;
        }
        boolean z8 = true;
        if (z7 && this.f13382d != null && !z6.N(str2)) {
            z8 = false;
        }
        boolean z9 = z8;
        if (str == null) {
            str = "app";
        }
        x(str, str2, j6, bundle2, z7, z9, z6, null);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:56:0x00d0
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public final void q0(com.google.android.gms.measurement.internal.E3 r10, boolean r11) {
        /*
            r9 = this;
            r9.j()
            int r0 = r10.b()
            r1 = -10
            if (r0 == r1) goto L2a
            u2.u r2 = r10.p()
            u2.u r3 = u2.u.UNINITIALIZED
            if (r2 != r3) goto L2a
            u2.u r2 = r10.q()
            if (r2 == r3) goto L1a
            goto L2a
        L1a:
            com.google.android.gms.measurement.internal.X2 r10 = r9.f12243a
            com.google.android.gms.measurement.internal.q2 r10 = r10.a()
            com.google.android.gms.measurement.internal.o2 r10 = r10.t()
            java.lang.String r11 = "Ignoring empty consent settings"
            r10.a(r11)
            return
        L2a:
            java.lang.Object r2 = r9.f13386h
            monitor-enter(r2)
            com.google.android.gms.measurement.internal.E3 r3 = r9.f13393o     // Catch: java.lang.Throwable -> Lcb
            int r3 = r3.b()     // Catch: java.lang.Throwable -> Lcb
            boolean r3 = com.google.android.gms.measurement.internal.E3.u(r0, r3)     // Catch: java.lang.Throwable -> Lcb
            r4 = 0
            if (r3 == 0) goto L64
            com.google.android.gms.measurement.internal.E3 r3 = r9.f13393o     // Catch: java.lang.Throwable -> L53
            boolean r3 = r10.r(r3)     // Catch: java.lang.Throwable -> L53
            u2.v r5 = u2.v.ANALYTICS_STORAGE     // Catch: java.lang.Throwable -> L53
            boolean r6 = r10.o(r5)     // Catch: java.lang.Throwable -> L53
            r7 = 1
            if (r6 == 0) goto L58
            com.google.android.gms.measurement.internal.E3 r6 = r9.f13393o     // Catch: java.lang.Throwable -> L53
            boolean r5 = r6.o(r5)     // Catch: java.lang.Throwable -> L53
            if (r5 != 0) goto L58
            r4 = r7
            goto L58
        L53:
            r0 = move-exception
            r10 = r0
            r4 = r9
            goto Lce
        L58:
            com.google.android.gms.measurement.internal.E3 r5 = r9.f13393o     // Catch: java.lang.Throwable -> L53
            com.google.android.gms.measurement.internal.E3 r10 = r10.t(r5)     // Catch: java.lang.Throwable -> L53
            r9.f13393o = r10     // Catch: java.lang.Throwable -> L53
            r8 = r4
            r4 = r7
        L62:
            r5 = r10
            goto L67
        L64:
            r3 = r4
            r8 = r3
            goto L62
        L67:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Lcb
            if (r4 != 0) goto L7a
            com.google.android.gms.measurement.internal.X2 r10 = r9.f12243a
            com.google.android.gms.measurement.internal.q2 r10 = r10.a()
            com.google.android.gms.measurement.internal.o2 r10 = r10.u()
            java.lang.String r11 = "Ignoring lower-priority consent settings, proposed settings"
            r10.b(r11, r5)
            return
        L7a:
            java.util.concurrent.atomic.AtomicLong r10 = r9.f13394p
            long r6 = r10.getAndIncrement()
            if (r3 == 0) goto La1
            java.util.concurrent.atomic.AtomicReference r10 = r9.f13385g
            r0 = 0
            r10.set(r0)
            com.google.android.gms.measurement.internal.i4 r3 = new com.google.android.gms.measurement.internal.i4
            r4 = r9
            r3.<init>(r4, r5, r6, r8)
            if (r11 == 0) goto L97
            r9.h()
            r3.run()
            return
        L97:
            com.google.android.gms.measurement.internal.X2 r10 = r4.f12243a
            com.google.android.gms.measurement.internal.T2 r10 = r10.b()
            r10.v(r3)
            return
        La1:
            r4 = r9
            com.google.android.gms.measurement.internal.j4 r3 = new com.google.android.gms.measurement.internal.j4
            r3.<init>(r4, r5, r6, r8)
            if (r11 == 0) goto Lb0
            r9.h()
            r3.run()
            return
        Lb0:
            r10 = 30
            if (r0 == r10) goto Lc1
            if (r0 != r1) goto Lb7
            goto Lc1
        Lb7:
            com.google.android.gms.measurement.internal.X2 r10 = r4.f12243a
            com.google.android.gms.measurement.internal.T2 r10 = r10.b()
            r10.t(r3)
            return
        Lc1:
            com.google.android.gms.measurement.internal.X2 r10 = r4.f12243a
            com.google.android.gms.measurement.internal.T2 r10 = r10.b()
            r10.v(r3)
            return
        Lcb:
            r0 = move-exception
            r4 = r9
        Lcd:
            r10 = r0
        Lce:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Ld0
            throw r10
        Ld0:
            r0 = move-exception
            goto Lcd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1302x4.q0(com.google.android.gms.measurement.internal.E3, boolean):void");
    }

    public final void r() {
        X2 x22;
        O5 o52;
        O5 o53;
        EnumC1013l4 enumC1013l4;
        h();
        X2 x23 = this.f12243a;
        x23.a().v().a("Handle tcf update.");
        SharedPreferences sharedPreferencesQ = x23.x().q();
        HashMap map = new HashMap();
        C1146c2 c1146c2 = AbstractC1154d2.f12827a1;
        if (((Boolean) c1146c2.b(null)).booleanValue()) {
            D2.i iVar = Q5.f12559a;
            EnumC1005k4 enumC1005k4 = EnumC1005k4.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE;
            P5 p52 = P5.CONSENT;
            Map.Entry entryA = AbstractC1961D.a(enumC1005k4, p52);
            int i6 = 2;
            EnumC1005k4 enumC1005k42 = EnumC1005k4.IAB_TCF_PURPOSE_SELECT_BASIC_ADS;
            int i7 = 1;
            P5 p53 = P5.FLEXIBLE_LEGITIMATE_INTEREST;
            x22 = x23;
            D2.j jVarK = D2.j.k(entryA, AbstractC1961D.a(enumC1005k42, p53), AbstractC1961D.a(EnumC1005k4.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE, p52), AbstractC1961D.a(EnumC1005k4.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS, p52), AbstractC1961D.a(EnumC1005k4.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE, p53), AbstractC1961D.a(EnumC1005k4.IAB_TCF_PURPOSE_APPLY_MARKET_RESEARCH_TO_GENERATE_AUDIENCE_INSIGHTS, p53), AbstractC1961D.a(EnumC1005k4.IAB_TCF_PURPOSE_DEVELOP_AND_IMPROVE_PRODUCTS, p53));
            D2.k kVarT = D2.k.t("CH");
            char[] cArr = new char[5];
            boolean zContains = sharedPreferencesQ.contains("IABTCF_TCString");
            int iB = Q5.b(sharedPreferencesQ, "IABTCF_CmpSdkID");
            int iB2 = Q5.b(sharedPreferencesQ, "IABTCF_PolicyVersion");
            int iB3 = Q5.b(sharedPreferencesQ, "IABTCF_gdprApplies");
            int iB4 = Q5.b(sharedPreferencesQ, "IABTCF_PurposeOneTreatment");
            int iB5 = Q5.b(sharedPreferencesQ, "IABTCF_EnableAdvertiserConsentMode");
            String strA = Q5.a(sharedPreferencesQ, "IABTCF_PublisherCC");
            j.a aVarA = D2.j.a();
            D2.z it = jVarK.keySet().iterator();
            while (it.hasNext()) {
                EnumC1005k4 enumC1005k43 = (EnumC1005k4) it.next();
                int iA = enumC1005k43.a();
                StringBuilder sb = new StringBuilder(String.valueOf(iA).length() + 28);
                sb.append("IABTCF_PublisherRestrictions");
                sb.append(iA);
                String strA2 = Q5.a(sharedPreferencesQ, sb.toString());
                if (TextUtils.isEmpty(strA2) || strA2.length() < 755) {
                    enumC1013l4 = EnumC1013l4.PURPOSE_RESTRICTION_UNDEFINED;
                } else {
                    int iDigit = Character.digit(strA2.charAt(754), 10);
                    enumC1013l4 = (iDigit < 0 || iDigit > EnumC1013l4.values().length || iDigit == 0) ? EnumC1013l4.PURPOSE_RESTRICTION_NOT_ALLOWED : iDigit != i7 ? iDigit != i6 ? EnumC1013l4.PURPOSE_RESTRICTION_UNDEFINED : EnumC1013l4.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST : EnumC1013l4.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                }
                aVarA.f(enumC1005k43, enumC1013l4);
                i6 = 2;
                i7 = 1;
            }
            D2.j jVarC = aVarA.c();
            String strA3 = Q5.a(sharedPreferencesQ, "IABTCF_PurposeConsents");
            String strA4 = Q5.a(sharedPreferencesQ, "IABTCF_VendorConsents");
            boolean z6 = !TextUtils.isEmpty(strA4) && strA4.length() >= 755 && strA4.charAt(754) == '1';
            String strA5 = Q5.a(sharedPreferencesQ, "IABTCF_PurposeLegitimateInterests");
            String strA6 = Q5.a(sharedPreferencesQ, "IABTCF_VendorLegitimateInterests");
            boolean z7 = !TextUtils.isEmpty(strA6) && strA6.length() >= 755 && strA6.charAt(754) == '1';
            cArr[0] = '2';
            o52 = new O5(Q5.d(jVarK, jVarC, kVarT, cArr, iB, iB5, iB3, iB2, iB4, strA, strA3, strA5, z6, z7, zContains));
        } else {
            x22 = x23;
            String strA7 = Q5.a(sharedPreferencesQ, "IABTCF_VendorConsents");
            if (!PointerEventHelper.POINTER_TYPE_UNKNOWN.equals(strA7) && strA7.length() > 754) {
                map.put("GoogleConsent", String.valueOf(strA7.charAt(754)));
            }
            int iB6 = Q5.b(sharedPreferencesQ, "IABTCF_gdprApplies");
            if (iB6 != -1) {
                map.put("gdprApplies", String.valueOf(iB6));
            }
            int iB7 = Q5.b(sharedPreferencesQ, "IABTCF_EnableAdvertiserConsentMode");
            if (iB7 != -1) {
                map.put("EnableAdvertiserConsentMode", String.valueOf(iB7));
            }
            int iB8 = Q5.b(sharedPreferencesQ, "IABTCF_PolicyVersion");
            if (iB8 != -1) {
                map.put("PolicyVersion", String.valueOf(iB8));
            }
            String strA8 = Q5.a(sharedPreferencesQ, "IABTCF_PurposeConsents");
            if (!PointerEventHelper.POINTER_TYPE_UNKNOWN.equals(strA8)) {
                map.put("PurposeConsents", strA8);
            }
            int iB9 = Q5.b(sharedPreferencesQ, "IABTCF_CmpSdkID");
            if (iB9 != -1) {
                map.put("CmpSdkID", String.valueOf(iB9));
            }
            o52 = new O5(map);
        }
        x22.a().w().b("Tcf preferences read", o52);
        if (!x22.w().H(null, c1146c2)) {
            if (x22.x().x(o52)) {
                Bundle bundleB = o52.b();
                x22.a().w().b("Consent generated from Tcf", bundleB);
                if (bundleB != Bundle.EMPTY) {
                    o0(bundleB, -30, x22.f().a());
                }
                Bundle bundle = new Bundle();
                bundle.putString("_tcfd", o52.e());
                t("auto", "_tcf", bundle);
                return;
            }
            return;
        }
        E2 e2X = x22.x();
        e2X.h();
        String string = e2X.p().getString("stored_tcf_param", PointerEventHelper.POINTER_TYPE_UNKNOWN);
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(string)) {
            o53 = new O5(map2);
        } else {
            for (String str : string.split(";")) {
                String[] strArrSplit = str.split("=");
                if (strArrSplit.length >= 2 && Q5.f12559a.contains(strArrSplit[0])) {
                    map2.put(strArrSplit[0], strArrSplit[1]);
                }
            }
            o53 = new O5(map2);
        }
        if (x22.x().x(o52)) {
            Bundle bundleB2 = o52.b();
            x22.a().w().b("Consent generated from Tcf", bundleB2);
            if (bundleB2 != Bundle.EMPTY) {
                o0(bundleB2, -30, x22.f().a());
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_tcfm", o52.d(o53));
            bundle2.putString("_tcfd2", o52.c());
            bundle2.putString("_tcfd", o52.e());
            t("auto", "_tcf", bundle2);
        }
    }

    final void r0(Runnable runnable) throws MalformedURLException {
        j();
        X2 x22 = this.f12243a;
        if (x22.b().p()) {
            x22.a().o().a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        if (x22.b().q()) {
            x22.a().o().a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        x22.c();
        if (C1167f.a()) {
            x22.a().o().a("Cannot retrieve and upload batches from main thread");
            return;
        }
        x22.a().w().a("[sgtm] Started client-side batch upload work.");
        boolean z6 = false;
        int size = 0;
        int i6 = 0;
        while (!z6) {
            x22.a().w().a("[sgtm] Getting upload batches from service (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            x22.b().u(atomicReference, 10000L, "[sgtm] Getting upload batches", new Runnable() { // from class: com.google.android.gms.measurement.internal.w4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f13359m.f12243a.J().j0(atomicReference, u2.J.d(u2.G.SGTM_CLIENT));
                }
            });
            Z5 z52 = (Z5) atomicReference.get();
            if (z52 == null) {
                break;
            }
            List list = z52.f12716m;
            if (!list.isEmpty()) {
                x22.a().w().b("[sgtm] Retrieved upload batches. count", Integer.valueOf(list.size()));
                size += list.size();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z6 = false;
                        break;
                    }
                    EnumC1963F enumC1963FE0 = e0((X5) it.next());
                    if (enumC1963FE0 == EnumC1963F.SUCCESS) {
                        i6++;
                    } else if (enumC1963FE0 == EnumC1963F.BACKOFF) {
                        z6 = true;
                        break;
                    }
                }
            } else {
                break;
            }
        }
        x22.a().w().c("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(size), Integer.valueOf(i6));
        runnable.run();
    }

    public final void s() {
        h();
        X2 x22 = this.f12243a;
        x22.a().v().a("Register tcfPrefChangeListener.");
        if (this.f13399u == null) {
            this.f13400v = new Q3(this, this.f12243a);
            this.f13399u = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.measurement.internal.s4
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                    this.f13219a.T(sharedPreferences, str);
                }
            };
        }
        x22.x().q().registerOnSharedPreferenceChangeListener(this.f13399u);
    }

    final void s0(long j6) {
        h();
        if (this.f13390l == null) {
            this.f13390l = new I3(this, this.f12243a);
        }
        this.f13390l.b(j6);
    }

    final void t(String str, String str2, Bundle bundle) {
        h();
        u(str, str2, this.f12243a.f().a(), bundle);
    }

    final void t0() {
        h();
        AbstractC1297x abstractC1297x = this.f13390l;
        if (abstractC1297x != null) {
            abstractC1297x.d();
        }
    }

    final void u(String str, String str2, long j6, Bundle bundle) {
        h();
        boolean z6 = true;
        if (this.f13382d != null && !z6.N(str2)) {
            z6 = false;
        }
        v(str, str2, j6, bundle, true, z6, true, null);
    }

    final void u0() {
        X6.a();
        X2 x22 = this.f12243a;
        if (x22.w().H(null, AbstractC1154d2.f12808R0)) {
            if (x22.b().p()) {
                x22.a().o().a("Cannot get trigger URIs from analytics worker thread");
                return;
            }
            x22.c();
            if (C1167f.a()) {
                x22.a().o().a("Cannot get trigger URIs from main thread");
                return;
            }
            j();
            x22.a().w().a("Getting trigger URIs (FE)");
            final AtomicReference atomicReference = new AtomicReference();
            x22.b().u(atomicReference, 10000L, "get trigger URIs", new Runnable() { // from class: com.google.android.gms.measurement.internal.o4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    C1302x4 c1302x4 = this.f13111m;
                    c1302x4.f12243a.J().i0(atomicReference, c1302x4.f12243a.x().f12358o.a());
                }
            });
            final List list = (List) atomicReference.get();
            if (list == null) {
                x22.a().q().a("Timed out waiting for get trigger URIs");
            } else {
                x22.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.p4
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        C1302x4 c1302x4 = this.f13126m;
                        c1302x4.h();
                        if (Build.VERSION.SDK_INT < 30) {
                            return;
                        }
                        List<S5> list2 = list;
                        SparseArray sparseArrayR = c1302x4.f12243a.x().r();
                        for (S5 s52 : list2) {
                            int i6 = s52.f12596o;
                            if (!sparseArrayR.contains(i6) || ((Long) sparseArrayR.get(i6)).longValue() < s52.f12595n) {
                                c1302x4.w0().add(s52);
                            }
                        }
                        c1302x4.x0();
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    protected final void v(String str, String str2, long j6, Bundle bundle, boolean z6, boolean z7, boolean z8, String str3) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z9;
        boolean z10;
        X2 x22;
        long j7;
        long j8;
        String str4;
        long j9;
        Bundle[] bundleArr;
        String str5 = str;
        AbstractC0733p.f(str5);
        AbstractC0733p.l(bundle);
        h();
        j();
        X2 x23 = this.f12243a;
        if (!x23.g()) {
            this.f12243a.a().v().a("Event not sent since app measurement is disabled");
            return;
        }
        List listW = this.f12243a.L().w();
        if (listW != null && !listW.contains(str2)) {
            this.f12243a.a().v().c("Dropping non-safelisted event. event name, origin", str2, str5);
            return;
        }
        if (!this.f13384f) {
            this.f13384f = true;
            try {
                try {
                    (!x23.G() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.f12243a.e().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.f12243a.e());
                } catch (Exception e6) {
                    this.f12243a.a().r().b("Failed to invoke Tag Manager's initialize() method", e6);
                }
            } catch (ClassNotFoundException unused) {
                this.f12243a.a().u().a("Tag Manager is not found and thus will not be used");
            }
        }
        X2 x24 = this.f12243a;
        if (!x24.w().H(null, AbstractC1154d2.f12845g1) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            x24.c();
            B("auto", "_lgclid", bundle.getString("gclid"), x24.f().a());
        }
        C1302x4 c1302x4 = this;
        x24.c();
        if (z6 && z6.U(str2)) {
            x24.C().w(bundle, x24.x().f12369z.a());
        }
        if (!z8) {
            x24.c();
            if (!"_iap".equals(str2)) {
                X2 x25 = c1302x4.f12243a;
                z6 z6VarC = x25.C();
                int i6 = 2;
                if (z6VarC.t0("event", str2)) {
                    if (z6VarC.v0("event", u2.w.f17470a, u2.w.f17471b, str2)) {
                        z6VarC.f12243a.w();
                        if (z6VarC.w0("event", 40, str2)) {
                            i6 = 0;
                        }
                    } else {
                        i6 = 13;
                    }
                }
                if (i6 != 0) {
                    x24.a().q().b("Invalid public event name. Event will not be logged (FE)", x24.D().a(str2));
                    z6 z6VarC2 = x25.C();
                    x25.w();
                    x25.C().B(c1302x4.f13401w, null, i6, "_ev", z6VarC2.q(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        x24.c();
        X2 x26 = c1302x4.f12243a;
        E4 e4Q = x26.I().q(false);
        if (e4Q != null && !bundle.containsKey("_sc")) {
            e4Q.f12376d = true;
        }
        z6.k0(e4Q, bundle, z6 && !z8);
        boolean zEquals = "am".equals(str5);
        boolean zN = z6.N(str2);
        if (!z6 || c1302x4.f13382d == null || zN) {
            z9 = zEquals;
        } else {
            if (!zEquals) {
                x24.a().v().c("Passing event to registered event handler (FE)", x24.D().a(str2), x24.D().e(bundle));
                AbstractC0733p.l(c1302x4.f13382d);
                c1302x4.f13382d.a(str5, str2, bundle, j6);
                return;
            }
            z9 = true;
        }
        X2 x27 = c1302x4.f12243a;
        if (x27.m()) {
            int iX0 = x24.C().x0(str2);
            if (iX0 != 0) {
                x24.a().q().b("Invalid event name. Event will not be logged (FE)", x24.D().a(str2));
                z6 z6VarC3 = x24.C();
                x24.w();
                x27.C().B(c1302x4.f13401w, str3, iX0, "_ev", z6VarC3.q(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleT = x24.C().t(str3, str2, bundle, com.google.android.gms.common.util.f.b("_o", "_sn", "_sc", "_si"), z8);
            AbstractC0733p.l(bundleT);
            x24.c();
            if (x26.I().q(false) == null || !"_ae".equals(str2)) {
                z10 = 0;
                x22 = x26;
                j7 = 0;
            } else {
                L5 l52 = x26.z().f12512f;
                j7 = 0;
                long jC = l52.f12480d.f12243a.f().c();
                boolean z11 = false;
                x22 = x26;
                long j10 = jC - l52.f12478b;
                l52.f12478b = jC;
                z10 = z11;
                if (j10 > 0) {
                    x24.C().Z(bundleT, j10);
                    z10 = z11;
                }
            }
            if (!"auto".equals(str5) && "_ssr".equals(str2)) {
                z6 z6VarC4 = x24.C();
                String string = bundleT.getString("_ffr");
                if (com.google.android.gms.common.util.p.b(string)) {
                    string = null;
                } else if (string != null) {
                    string = string.trim();
                }
                X2 x28 = z6VarC4.f12243a;
                if (Objects.equals(string, x28.x().f12366w.a())) {
                    x28.a().v().a("Not logging duplicate session_start_with_rollout event");
                    return;
                }
                x28.x().f12366w.b(string);
            } else if ("_ae".equals(str2)) {
                String strA = x24.C().f12243a.x().f12366w.a();
                if (!TextUtils.isEmpty(strA)) {
                    bundleT.putString("_ffr", strA);
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleT);
            boolean zP = x24.w().H(null, AbstractC1154d2.f12816V0) ? x22.z().p() : x24.x().f12363t.a();
            if (x24.x().f12360q.a() > j7 && x24.x().A(j6) && zP) {
                x24.a().w().a("Current session is expired, remove the session number, ID, and engagement time");
                str4 = "_ae";
                j8 = j7;
                B("auto", "_sid", null, x24.f().a());
                B("auto", "_sno", null, x24.f().a());
                B("auto", "_se", null, x24.f().a());
                c1302x4 = this;
                x24.x().f12361r.b(j8);
            } else {
                j8 = j7;
                str4 = "_ae";
            }
            if (bundleT.getLong("extend_session", j8) == 1) {
                x24.a().w().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                j9 = j6;
                x27.z().f12511e.b(j9, true);
            } else {
                j9 = j6;
            }
            ArrayList arrayList2 = new ArrayList(bundleT.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i7 = z10; i7 < size; i7++) {
                String str6 = (String) arrayList2.get(i7);
                if (str6 != null) {
                    x24.C();
                    Object obj = bundleT.get(str6);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[1];
                        bundleArr[z10] = (Bundle) obj;
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleT.putParcelableArray(str6, bundleArr);
                    }
                }
            }
            int i8 = z10;
            while (i8 < arrayList.size()) {
                Bundle bundleQ = (Bundle) arrayList.get(i8);
                String str7 = i8 != 0 ? "_ep" : str2;
                bundleQ.putString("_o", str5);
                if (z7) {
                    bundleQ = x24.C().Q(bundleQ, null);
                }
                Bundle bundle2 = bundleQ;
                x22.J().c0(new G(str7, new E(bundle2), str5, j9), str3);
                if (!z9) {
                    Iterator it = c1302x4.f13383e.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1958A) it.next()).a(str, str2, new Bundle(bundle2), j6);
                    }
                }
                i8++;
                str5 = str;
                j9 = j6;
            }
            x24.c();
            if (x22.I().q(z10) == null || !str4.equals(str2)) {
                return;
            }
            x22.z().f12512f.d(true, true, x24.f().c());
        }
    }

    final boolean v0() {
        return this.f13392n;
    }

    public final void w(String str, String str2, Bundle bundle, String str3) {
        X2.q();
        x("auto", str2, this.f12243a.f().a(), bundle, false, true, true, str3);
    }

    final PriorityQueue w0() {
        if (this.f13391m == null) {
            this.f13391m = new PriorityQueue(Comparator.comparing(C1254q4.f13155a, C1260r4.f13209m));
        }
        return this.f13391m;
    }

    protected final void x(String str, String str2, long j6, Bundle bundle, boolean z6, boolean z7, boolean z8, String str3) {
        int i6 = z6.f13452k;
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i7 = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i7 < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i7];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i7] = new Bundle((Bundle) parcelable);
                        }
                        i7++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i7 < list.size()) {
                        Object obj2 = list.get(i7);
                        if (obj2 instanceof Bundle) {
                            list.set(i7, new Bundle((Bundle) obj2));
                        }
                        i7++;
                    }
                }
            }
        }
        this.f12243a.b().t(new R3(this, str, str2, j6, bundle2, z6, z7, z8, str3));
    }

    final void x0() {
        S5 s52;
        h();
        this.f13392n = false;
        if (w0().isEmpty() || this.f13387i || (s52 = (S5) w0().poll()) == null) {
            return;
        }
        X2 x22 = this.f12243a;
        O.a aVarH = x22.C().H();
        if (aVarH != null) {
            this.f13387i = true;
            C1238o2 c1238o2W = x22.a().w();
            String str = s52.f12594m;
            c1238o2W.b("Registering trigger URI", str);
            com.google.common.util.concurrent.d dVarC = aVarH.c(Uri.parse(str));
            if (dVarC != null) {
                com.google.common.util.concurrent.b.a(dVarC, new K3(this, s52), new J3(this));
            } else {
                this.f13387i = false;
                w0().add(s52);
            }
        }
    }

    public final void y(String str, String str2, Object obj, boolean z6) {
        z("auto", "_ldl", obj, true, this.f12243a.f().a());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void z(java.lang.String r17, java.lang.String r18, java.lang.Object r19, boolean r20, long r21) {
        /*
            r16 = this;
            r0 = r16
            r2 = r18
            r1 = r19
            r3 = 0
            r4 = 24
            if (r20 == 0) goto L17
            com.google.android.gms.measurement.internal.X2 r5 = r0.f12243a
            com.google.android.gms.measurement.internal.z6 r5 = r5.C()
            int r5 = r5.y0(r2)
        L15:
            r12 = r5
            goto L41
        L17:
            com.google.android.gms.measurement.internal.X2 r5 = r0.f12243a
            com.google.android.gms.measurement.internal.z6 r5 = r5.C()
            java.lang.String r6 = "user property"
            boolean r7 = r5.t0(r6, r2)
            r8 = 6
            if (r7 != 0) goto L28
        L26:
            r12 = r8
            goto L41
        L28:
            java.lang.String[] r7 = u2.y.f17478a
            r9 = 0
            boolean r7 = r5.v0(r6, r7, r9, r2)
            if (r7 != 0) goto L34
            r5 = 15
            goto L15
        L34:
            com.google.android.gms.measurement.internal.X2 r7 = r5.f12243a
            r7.w()
            boolean r5 = r5.w0(r6, r4, r2)
            if (r5 != 0) goto L40
            goto L26
        L40:
            r12 = r3
        L41:
            r5 = 1
            if (r12 == 0) goto L67
            com.google.android.gms.measurement.internal.X2 r1 = r0.f12243a
            com.google.android.gms.measurement.internal.z6 r6 = r1.C()
            r1.w()
            java.lang.String r14 = r6.q(r2, r4, r5)
            if (r2 == 0) goto L57
            int r3 = r2.length()
        L57:
            r15 = r3
            com.google.android.gms.measurement.internal.X2 r1 = r0.f12243a
            com.google.android.gms.measurement.internal.y6 r10 = r0.f13401w
            com.google.android.gms.measurement.internal.z6 r9 = r1.C()
            r11 = 0
            java.lang.String r13 = "_ev"
            r9.B(r10, r11, r12, r13, r14, r15)
            return
        L67:
            if (r17 != 0) goto L6c
            java.lang.String r6 = "app"
            goto L6e
        L6c:
            r6 = r17
        L6e:
            if (r1 == 0) goto Lbb
            com.google.android.gms.measurement.internal.X2 r7 = r0.f12243a
            com.google.android.gms.measurement.internal.z6 r8 = r7.C()
            int r12 = r8.y(r2, r1)
            if (r12 == 0) goto Laa
            com.google.android.gms.measurement.internal.z6 r6 = r7.C()
            r7.w()
            java.lang.String r14 = r6.q(r2, r4, r5)
            boolean r2 = r1 instanceof java.lang.String
            if (r2 != 0) goto L92
            boolean r2 = r1 instanceof java.lang.CharSequence
            if (r2 == 0) goto L90
            goto L92
        L90:
            r15 = r3
            goto L9b
        L92:
            java.lang.String r1 = r1.toString()
            int r3 = r1.length()
            goto L90
        L9b:
            com.google.android.gms.measurement.internal.X2 r1 = r0.f12243a
            com.google.android.gms.measurement.internal.y6 r10 = r0.f13401w
            com.google.android.gms.measurement.internal.z6 r9 = r1.C()
            r11 = 0
            java.lang.String r13 = "_ev"
            r9.B(r10, r11, r12, r13, r14, r15)
            return
        Laa:
            com.google.android.gms.measurement.internal.z6 r3 = r7.C()
            java.lang.Object r5 = r3.z(r2, r1)
            if (r5 == 0) goto Lba
            r3 = r21
            r1 = r6
            r0.A(r1, r2, r3, r5)
        Lba:
            return
        Lbb:
            r1 = r6
            r5 = 0
            r0 = r16
            r2 = r18
            r3 = r21
            r0.A(r1, r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1302x4.z(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }
}
