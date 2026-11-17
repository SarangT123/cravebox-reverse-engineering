package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class M4 extends AbstractC1170f2 {

    /* renamed from: c, reason: collision with root package name */
    private volatile E4 f12487c;

    /* renamed from: d, reason: collision with root package name */
    private volatile E4 f12488d;

    /* renamed from: e, reason: collision with root package name */
    protected E4 f12489e;

    /* renamed from: f, reason: collision with root package name */
    private final Map f12490f;

    /* renamed from: g, reason: collision with root package name */
    private com.google.android.gms.internal.measurement.J0 f12491g;

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f12492h;

    /* renamed from: i, reason: collision with root package name */
    private volatile E4 f12493i;

    /* renamed from: j, reason: collision with root package name */
    private E4 f12494j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f12495k;

    /* renamed from: l, reason: collision with root package name */
    private final Object f12496l;

    public M4(X2 x22) {
        super(x22);
        this.f12496l = new Object();
        this.f12490f = new ConcurrentHashMap();
    }

    private final void F(String str, E4 e42, boolean z6) {
        E4 e43;
        E4 e44 = this.f12487c == null ? this.f12488d : this.f12487c;
        if (e42.f12374b == null) {
            e43 = new E4(e42.f12373a, str != null ? r(str, "Activity") : null, e42.f12375c, e42.f12377e, e42.f12378f);
        } else {
            e43 = e42;
        }
        this.f12488d = this.f12487c;
        this.f12487c = e43;
        X2 x22 = this.f12243a;
        x22.b().t(new G4(this, e43, e44, x22.f().c(), z6));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void G(com.google.android.gms.measurement.internal.E4 r15, com.google.android.gms.measurement.internal.E4 r16, long r17, boolean r19, android.os.Bundle r20) {
        /*
            r14 = this;
            r0 = r15
            r1 = r16
            r2 = r17
            r4 = r20
            r14.h()
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L2a
            long r7 = r0.f12375c
            long r9 = r1.f12375c
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 != 0) goto L2a
            java.lang.String r7 = r1.f12374b
            java.lang.String r8 = r0.f12374b
            boolean r7 = java.util.Objects.equals(r7, r8)
            if (r7 == 0) goto L2a
            java.lang.String r7 = r1.f12373a
            java.lang.String r8 = r0.f12373a
            boolean r7 = java.util.Objects.equals(r7, r8)
            if (r7 != 0) goto L2c
        L2a:
            r7 = r6
            goto L2d
        L2c:
            r7 = r5
        L2d:
            if (r19 == 0) goto L34
            com.google.android.gms.measurement.internal.E4 r8 = r14.f12489e
            if (r8 == 0) goto L34
            r5 = r6
        L34:
            if (r7 == 0) goto Lbf
            if (r4 == 0) goto L3f
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>(r4)
        L3d:
            r13 = r7
            goto L45
        L3f:
            android.os.Bundle r7 = new android.os.Bundle
            r7.<init>()
            goto L3d
        L45:
            com.google.android.gms.measurement.internal.z6.k0(r15, r13, r6)
            if (r1 == 0) goto L63
            java.lang.String r4 = r1.f12373a
            if (r4 == 0) goto L53
            java.lang.String r7 = "_pn"
            r13.putString(r7, r4)
        L53:
            java.lang.String r4 = r1.f12374b
            if (r4 == 0) goto L5c
            java.lang.String r7 = "_pc"
            r13.putString(r7, r4)
        L5c:
            long r7 = r1.f12375c
            java.lang.String r1 = "_pi"
            r13.putLong(r1, r7)
        L63:
            r7 = 0
            if (r5 == 0) goto L82
            com.google.android.gms.measurement.internal.X2 r1 = r14.f12243a
            com.google.android.gms.measurement.internal.N5 r1 = r1.z()
            com.google.android.gms.measurement.internal.L5 r1 = r1.f12512f
            long r9 = r1.f12478b
            long r9 = r2 - r9
            r1.f12478b = r2
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 <= 0) goto L82
            com.google.android.gms.measurement.internal.X2 r1 = r14.f12243a
            com.google.android.gms.measurement.internal.z6 r1 = r1.C()
            r1.Z(r13, r9)
        L82:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f12243a
            com.google.android.gms.measurement.internal.m r4 = r1.w()
            boolean r4 = r4.N()
            if (r4 != 0) goto L95
            java.lang.String r4 = "_mst"
            r9 = 1
            r13.putLong(r4, r9)
        L95:
            boolean r4 = r0.f12377e
            if (r6 == r4) goto L9c
            java.lang.String r9 = "auto"
            goto L9e
        L9c:
            java.lang.String r9 = "app"
        L9e:
            com.google.android.gms.common.util.e r1 = r1.f()
            long r10 = r1.a()
            if (r4 == 0) goto Lb3
            r19 = r7
            long r7 = r0.f12378f
            int r1 = (r7 > r19 ? 1 : (r7 == r19 ? 0 : -1))
            if (r1 != 0) goto Lb1
            goto Lb3
        Lb1:
            r11 = r7
            goto Lb4
        Lb3:
            r11 = r10
        Lb4:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f12243a
            java.lang.String r10 = "_vs"
            com.google.android.gms.measurement.internal.x4 r8 = r1.B()
            r8.u(r9, r10, r11, r13)
        Lbf:
            if (r5 == 0) goto Lc6
            com.google.android.gms.measurement.internal.E4 r1 = r14.f12489e
            r14.o(r1, r6, r2)
        Lc6:
            r14.f12489e = r0
            boolean r1 = r0.f12377e
            if (r1 == 0) goto Lce
            r14.f12494j = r0
        Lce:
            com.google.android.gms.measurement.internal.X2 r1 = r14.f12243a
            com.google.android.gms.measurement.internal.w5 r1 = r1.J()
            r1.u(r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.M4.G(com.google.android.gms.measurement.internal.E4, com.google.android.gms.measurement.internal.E4, long, boolean, android.os.Bundle):void");
    }

    private final void o(E4 e42, boolean z6, long j6) {
        X2 x22 = this.f12243a;
        x22.M().k(x22.f().c());
        if (!x22.z().f12512f.d(e42 != null && e42.f12376d, z6, j6) || e42 == null) {
            return;
        }
        e42.f12376d = false;
    }

    private final E4 p(com.google.android.gms.internal.measurement.J0 j02) {
        AbstractC0733p.l(j02);
        Integer numValueOf = Integer.valueOf(j02.f11523m);
        Map map = this.f12490f;
        E4 e42 = (E4) map.get(numValueOf);
        if (e42 == null) {
            E4 e43 = new E4(null, r(j02.f11524n, "Activity"), this.f12243a.C().p0());
            map.put(numValueOf, e43);
            e42 = e43;
        }
        return this.f12493i != null ? this.f12493i : e42;
    }

    final /* synthetic */ void A(Bundle bundle, E4 e42, E4 e43, long j6) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        G(e42, e43, j6, true, this.f12243a.C().t(null, "screen_view", bundle, null, false));
    }

    final /* synthetic */ void B(E4 e42, E4 e43, long j6, boolean z6, Bundle bundle) {
        G(e42, e43, j6, z6, null);
    }

    final /* synthetic */ void C(E4 e42, boolean z6, long j6) {
        o(e42, false, j6);
    }

    final /* synthetic */ E4 D() {
        return this.f12494j;
    }

    final /* synthetic */ void E(E4 e42) {
        this.f12494j = null;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1170f2
    protected final boolean m() {
        return false;
    }

    public final E4 q(boolean z6) {
        j();
        h();
        if (!z6) {
            return this.f12489e;
        }
        E4 e42 = this.f12489e;
        return e42 != null ? e42 : this.f12494j;
    }

    final String r(String str, String str2) {
        if (str == null) {
            return "Activity";
        }
        String[] strArrSplit = str.split("\\.");
        int length = strArrSplit.length;
        String str3 = length > 0 ? strArrSplit[length - 1] : PointerEventHelper.POINTER_TYPE_UNKNOWN;
        X2 x22 = this.f12243a;
        return str3.length() > x22.w().x(null, false) ? str3.substring(0, x22.w().x(null, false)) : str3;
    }

    public final void s(Bundle bundle, long j6) {
        synchronized (this.f12496l) {
            try {
                if (!this.f12495k) {
                    this.f12243a.a().t().a("Cannot log screen view event when the app is in the background.");
                    return;
                }
                String string = bundle.getString("screen_name");
                if (string != null && (string.length() <= 0 || string.length() > this.f12243a.w().x(null, false))) {
                    this.f12243a.a().t().b("Invalid screen name length for screen view. Length", Integer.valueOf(string.length()));
                    return;
                }
                String string2 = bundle.getString("screen_class");
                if (string2 != null && (string2.length() <= 0 || string2.length() > this.f12243a.w().x(null, false))) {
                    this.f12243a.a().t().b("Invalid screen class length for screen view. Length", Integer.valueOf(string2.length()));
                    return;
                }
                if (string2 == null) {
                    com.google.android.gms.internal.measurement.J0 j02 = this.f12491g;
                    string2 = j02 != null ? r(j02.f11524n, "Activity") : "Activity";
                }
                E4 e42 = this.f12487c;
                if (this.f12492h && e42 != null) {
                    this.f12492h = false;
                    boolean zEquals = Objects.equals(e42.f12374b, string2);
                    boolean zEquals2 = Objects.equals(e42.f12373a, string);
                    if (zEquals && zEquals2) {
                        this.f12243a.a().t().a("Ignoring call to log screen view event with duplicate parameters.");
                        return;
                    }
                }
                X2 x22 = this.f12243a;
                x22.a().w().c("Logging screen view with name, class", string == null ? "null" : string, string2 == null ? "null" : string2);
                E4 e43 = this.f12487c == null ? this.f12488d : this.f12487c;
                E4 e44 = new E4(string, string2, x22.C().p0(), true, j6);
                this.f12487c = e44;
                this.f12488d = e43;
                this.f12493i = e44;
                x22.b().t(new F4(this, bundle, e44, e43, x22.f().c()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void t(com.google.android.gms.internal.measurement.J0 j02, String str, String str2) {
        X2 x22 = this.f12243a;
        if (!x22.w().N()) {
            x22.a().t().a("setCurrentScreen cannot be called while screen reporting is disabled.");
            return;
        }
        E4 e42 = this.f12487c;
        if (e42 == null) {
            x22.a().t().a("setCurrentScreen cannot be called while no activity active");
            return;
        }
        Map map = this.f12490f;
        Integer numValueOf = Integer.valueOf(j02.f11523m);
        if (map.get(numValueOf) == null) {
            x22.a().t().a("setCurrentScreen must be called with an activity in the activity lifecycle");
            return;
        }
        if (str2 == null) {
            str2 = r(j02.f11524n, "Activity");
        }
        String str3 = e42.f12374b;
        String str4 = e42.f12373a;
        boolean zEquals = Objects.equals(str3, str2);
        boolean zEquals2 = Objects.equals(str4, str);
        if (zEquals && zEquals2) {
            x22.a().t().a("setCurrentScreen cannot be called with the same class and name");
            return;
        }
        if (str != null && (str.length() <= 0 || str.length() > x22.w().x(null, false))) {
            x22.a().t().b("Invalid screen name length in setCurrentScreen. Length", Integer.valueOf(str.length()));
            return;
        }
        if (str2 != null && (str2.length() <= 0 || str2.length() > x22.w().x(null, false))) {
            x22.a().t().b("Invalid class name length in setCurrentScreen. Length", Integer.valueOf(str2.length()));
            return;
        }
        x22.a().w().c("Setting current screen to name, class", str == null ? "null" : str, str2);
        E4 e43 = new E4(str, str2, x22.C().p0());
        map.put(numValueOf, e43);
        F(j02.f11524n, e43, true);
    }

    public final E4 u() {
        return this.f12487c;
    }

    public final void v(com.google.android.gms.internal.measurement.J0 j02, Bundle bundle) {
        Bundle bundle2;
        if (!this.f12243a.w().N() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f12490f.put(Integer.valueOf(j02.f11523m), new E4(bundle2.getString(StackTraceHelper.NAME_KEY), bundle2.getString("referrer_name"), bundle2.getLong(StackTraceHelper.ID_KEY)));
    }

    public final void w(com.google.android.gms.internal.measurement.J0 j02) {
        Object obj = this.f12496l;
        synchronized (obj) {
            this.f12495k = true;
            if (!Objects.equals(j02, this.f12491g)) {
                synchronized (obj) {
                    this.f12491g = j02;
                    this.f12492h = false;
                    X2 x22 = this.f12243a;
                    if (x22.w().N()) {
                        this.f12493i = null;
                        x22.b().t(new L4(this));
                    }
                }
            }
        }
        X2 x23 = this.f12243a;
        if (!x23.w().N()) {
            this.f12487c = this.f12493i;
            x23.b().t(new H4(this));
            return;
        }
        F(j02.f11524n, p(j02), false);
        C0 c0M = this.f12243a.M();
        X2 x24 = c0M.f12243a;
        x24.b().t(new RunnableC1136b0(c0M, x24.f().c()));
    }

    public final void x(com.google.android.gms.internal.measurement.J0 j02) {
        synchronized (this.f12496l) {
            this.f12495k = false;
            this.f12492h = true;
        }
        X2 x22 = this.f12243a;
        long jC = x22.f().c();
        if (!x22.w().N()) {
            this.f12487c = null;
            x22.b().t(new I4(this, jC));
        } else {
            E4 e4P = p(j02);
            this.f12488d = this.f12487c;
            this.f12487c = null;
            x22.b().t(new J4(this, e4P, jC));
        }
    }

    public final void y(com.google.android.gms.internal.measurement.J0 j02, Bundle bundle) {
        E4 e42;
        if (!this.f12243a.w().N() || bundle == null || (e42 = (E4) this.f12490f.get(Integer.valueOf(j02.f11523m))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong(StackTraceHelper.ID_KEY, e42.f12375c);
        bundle2.putString(StackTraceHelper.NAME_KEY, e42.f12373a);
        bundle2.putString("referrer_name", e42.f12374b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void z(com.google.android.gms.internal.measurement.J0 j02) {
        synchronized (this.f12496l) {
            try {
                if (Objects.equals(this.f12491g, j02)) {
                    this.f12491g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f12243a.w().N()) {
            this.f12490f.remove(Integer.valueOf(j02.f11523m));
        }
    }
}
