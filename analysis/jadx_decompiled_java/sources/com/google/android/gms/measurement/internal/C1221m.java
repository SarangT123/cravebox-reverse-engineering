package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import i2.C1582e;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1221m extends A3 {

    /* renamed from: b, reason: collision with root package name */
    private Boolean f13051b;

    /* renamed from: c, reason: collision with root package name */
    private String f13052c;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC1214l f13053d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f13054e;

    C1221m(X2 x22) {
        super(x22);
        this.f13053d = C1207k.f13025a;
    }

    public static final long n() {
        return ((Long) AbstractC1154d2.f12837e.b(null)).longValue();
    }

    public static final int o() {
        return Math.max(0, ((Integer) AbstractC1154d2.f12852j.b(null)).intValue());
    }

    public static final long p() {
        return ((Integer) AbstractC1154d2.f12858l.b(null)).intValue();
    }

    public static final long q() {
        return ((Long) AbstractC1154d2.f12809S.b(null)).longValue();
    }

    public static final long r() {
        return ((Long) AbstractC1154d2.f12799N.b(null)).longValue();
    }

    private final String s(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, PointerEventHelper.POINTER_TYPE_UNKNOWN);
            AbstractC0733p.l(str3);
            return str3;
        } catch (ClassNotFoundException e6) {
            this.f12243a.a().o().b("Could not find SystemProperties class", e6);
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } catch (IllegalAccessException e7) {
            this.f12243a.a().o().b("Could not access SystemProperties.get()", e7);
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } catch (NoSuchMethodException e8) {
            this.f12243a.a().o().b("Could not find SystemProperties.get() method", e8);
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        } catch (InvocationTargetException e9) {
            this.f12243a.a().o().b("SystemProperties.get() threw an exception", e9);
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
    }

    public final long A() {
        this.f12243a.c();
        return 133005L;
    }

    public final boolean B() {
        if (this.f13054e == null) {
            synchronized (this) {
                try {
                    if (this.f13054e == null) {
                        X2 x22 = this.f12243a;
                        ApplicationInfo applicationInfo = x22.e().getApplicationInfo();
                        String strA = com.google.android.gms.common.util.o.a();
                        if (applicationInfo != null) {
                            String str = applicationInfo.processName;
                            boolean z6 = false;
                            if (str != null && str.equals(strA)) {
                                z6 = true;
                            }
                            this.f13054e = Boolean.valueOf(z6);
                        }
                        if (this.f13054e == null) {
                            this.f13054e = Boolean.TRUE;
                            x22.a().o().a("My process not in the list of running processes");
                        }
                    }
                } finally {
                }
            }
        }
        return this.f13054e.booleanValue();
    }

    public final String C(String str, C1146c2 c1146c2) {
        return TextUtils.isEmpty(str) ? (String) c1146c2.b(null) : (String) c1146c2.b(this.f13053d.d(str, c1146c2.a()));
    }

    public final long D(String str, C1146c2 c1146c2) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) c1146c2.b(null)).longValue();
        }
        String strD = this.f13053d.d(str, c1146c2.a());
        if (TextUtils.isEmpty(strD)) {
            return ((Long) c1146c2.b(null)).longValue();
        }
        try {
            return ((Long) c1146c2.b(Long.valueOf(Long.parseLong(strD)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) c1146c2.b(null)).longValue();
        }
    }

    public final int E(String str, C1146c2 c1146c2) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) c1146c2.b(null)).intValue();
        }
        String strD = this.f13053d.d(str, c1146c2.a());
        if (TextUtils.isEmpty(strD)) {
            return ((Integer) c1146c2.b(null)).intValue();
        }
        try {
            return ((Integer) c1146c2.b(Integer.valueOf(Integer.parseInt(strD)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) c1146c2.b(null)).intValue();
        }
    }

    public final int F(String str, C1146c2 c1146c2, int i6, int i7) {
        return Math.max(Math.min(E(str, c1146c2), i7), i6);
    }

    public final double G(String str, C1146c2 c1146c2) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) c1146c2.b(null)).doubleValue();
        }
        String strD = this.f13053d.d(str, c1146c2.a());
        if (TextUtils.isEmpty(strD)) {
            return ((Double) c1146c2.b(null)).doubleValue();
        }
        try {
            return ((Double) c1146c2.b(Double.valueOf(Double.parseDouble(strD)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) c1146c2.b(null)).doubleValue();
        }
    }

    public final boolean H(String str, C1146c2 c1146c2) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) c1146c2.b(null)).booleanValue();
        }
        String strD = this.f13053d.d(str, c1146c2.a());
        return TextUtils.isEmpty(strD) ? ((Boolean) c1146c2.b(null)).booleanValue() : ((Boolean) c1146c2.b(Boolean.valueOf("1".equals(strD)))).booleanValue();
    }

    final Bundle I() {
        try {
            X2 x22 = this.f12243a;
            if (x22.e().getPackageManager() == null) {
                x22.a().o().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoC = C1582e.a(x22.e()).c(x22.e().getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
            if (applicationInfoC != null) {
                return applicationInfoC.metaData;
            }
            x22.a().o().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e6) {
            this.f12243a.a().o().b("Failed to load metadata: Package name not found", e6);
            return null;
        }
    }

    final Boolean J(String str) {
        AbstractC0733p.f(str);
        Bundle bundleI = I();
        if (bundleI == null) {
            this.f12243a.a().o().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleI.containsKey(str)) {
            return Boolean.valueOf(bundleI.getBoolean(str));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.List K(java.lang.String r4) throws android.content.res.Resources.NotFoundException {
        /*
            r3 = this;
            java.lang.String r4 = "analytics.safelisted_events"
            c2.AbstractC0733p.f(r4)
            android.os.Bundle r0 = r3.I()
            r1 = 0
            if (r0 != 0) goto L1d
            com.google.android.gms.measurement.internal.X2 r4 = r3.f12243a
            com.google.android.gms.measurement.internal.q2 r4 = r4.a()
            com.google.android.gms.measurement.internal.o2 r4 = r4.o()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.a(r0)
        L1b:
            r4 = r1
            goto L2c
        L1d:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L24
            goto L1b
        L24:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L2c:
            if (r4 == 0) goto L58
            com.google.android.gms.measurement.internal.X2 r0 = r3.f12243a     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.Context r0 = r0.e()     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L48
            int r4 = r4.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L48
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            if (r4 != 0) goto L43
            return r1
        L43:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            return r4
        L48:
            r4 = move-exception
            com.google.android.gms.measurement.internal.X2 r0 = r3.f12243a
            com.google.android.gms.measurement.internal.q2 r0 = r0.a()
            com.google.android.gms.measurement.internal.o2 r0 = r0.o()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.b(r2, r4)
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.C1221m.K(java.lang.String):java.util.List");
    }

    public final boolean L() {
        this.f12243a.c();
        Boolean boolJ = J("firebase_analytics_collection_deactivated");
        return boolJ != null && boolJ.booleanValue();
    }

    public final boolean M() {
        Boolean boolJ = J("google_analytics_adid_collection_enabled");
        return boolJ == null || boolJ.booleanValue();
    }

    public final boolean N() {
        Boolean boolJ = J("google_analytics_automatic_screen_reporting_enabled");
        return boolJ == null || boolJ.booleanValue();
    }

    public final u2.u O(String str, boolean z6) {
        Object obj;
        AbstractC0733p.f(str);
        X2 x22 = this.f12243a;
        Bundle bundleI = I();
        if (bundleI == null) {
            x22.a().o().a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = bundleI.get(str);
        }
        if (obj == null) {
            return u2.u.UNINITIALIZED;
        }
        if (Boolean.TRUE.equals(obj)) {
            return u2.u.GRANTED;
        }
        if (Boolean.FALSE.equals(obj)) {
            return u2.u.DENIED;
        }
        if (z6 && "eu_consent_policy".equals(obj)) {
            return u2.u.POLICY;
        }
        x22.a().r().b("Invalid manifest metadata for", str);
        return u2.u.UNINITIALIZED;
    }

    public final boolean P() {
        Boolean boolJ = J("google_analytics_sgtm_upload_enabled");
        if (boolJ == null) {
            return false;
        }
        return boolJ.booleanValue();
    }

    public final void Q(String str) {
        this.f13052c = str;
    }

    public final String R() {
        return this.f13052c;
    }

    public final String i() {
        return s("debug.firebase.analytics.app", PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    public final String j() {
        return s("debug.deferred.deeplink", PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    public final boolean k(String str) {
        return "1".equals(this.f13053d.d(str, "gaia_collection_enabled"));
    }

    public final boolean l(String str) {
        return "1".equals(this.f13053d.d(str, "measurement.event_sampling_enabled"));
    }

    final boolean m() {
        if (this.f13051b == null) {
            Boolean boolJ = J("app_measurement_lite");
            this.f13051b = boolJ;
            if (boolJ == null) {
                this.f13051b = Boolean.FALSE;
            }
        }
        return this.f13051b.booleanValue() || !this.f12243a.G();
    }

    final void t(InterfaceC1214l interfaceC1214l) {
        this.f13053d = interfaceC1214l;
    }

    final String u() {
        this.f12243a.c();
        return "FA";
    }

    public final int v() {
        return this.f12243a.C().V(201500000, true) ? 100 : 25;
    }

    public final int w(String str) {
        return F(str, AbstractC1154d2.f12821Y, 25, 100);
    }

    final int x(String str, boolean z6) {
        if (z6) {
            return F(str, AbstractC1154d2.f12850i0, 100, 500);
        }
        return 500;
    }

    final int y(String str, boolean z6) {
        return Math.max(x(str, z6), IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
    }

    final int z(String str) {
        return F(str, AbstractC1154d2.f12819X, 500, 2000);
    }
}
