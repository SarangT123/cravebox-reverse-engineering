package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.internal.measurement.AbstractBinderC1080u0;
import com.google.android.gms.internal.measurement.InterfaceC1112y0;
import j2.BinderC1597b;
import j2.InterfaceC1596a;
import java.net.MalformedURLException;
import java.util.Map;
import m.C1679a;
import u2.InterfaceC1958A;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@DynamiteApi
/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends AbstractBinderC1080u0 {

    /* renamed from: a, reason: collision with root package name */
    X2 f12255a = null;

    /* renamed from: b, reason: collision with root package name */
    private final Map f12256b = new C1679a();

    private final void g() {
        if (this.f12255a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    private final void h(InterfaceC1112y0 interfaceC1112y0, String str) {
        g();
        this.f12255a.C().a0(interfaceC1112y0, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void beginAdUnitExposure(String str, long j6) {
        g();
        this.f12255a.M().i(str, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        g();
        this.f12255a.B().O(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void clearMeasurementEnabled(long j6) {
        g();
        this.f12255a.B().n0(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void endAdUnitExposure(String str, long j6) {
        g();
        this.f12255a.M().j(str, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void generateEventId(InterfaceC1112y0 interfaceC1112y0) {
        g();
        long jP0 = this.f12255a.C().p0();
        g();
        this.f12255a.C().b0(interfaceC1112y0, jP0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getAppInstanceId(InterfaceC1112y0 interfaceC1112y0) {
        g();
        this.f12255a.b().t(new U2(this, interfaceC1112y0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getCachedAppInstanceId(InterfaceC1112y0 interfaceC1112y0) {
        g();
        h(interfaceC1112y0, this.f12255a.B().D());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getConditionalUserProperties(String str, String str2, InterfaceC1112y0 interfaceC1112y0) {
        g();
        this.f12255a.b().t(new K4(this, interfaceC1112y0, str, str2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getCurrentScreenClass(InterfaceC1112y0 interfaceC1112y0) {
        g();
        h(interfaceC1112y0, this.f12255a.B().R());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getCurrentScreenName(InterfaceC1112y0 interfaceC1112y0) {
        g();
        h(interfaceC1112y0, this.f12255a.B().Q());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getGmpAppId(InterfaceC1112y0 interfaceC1112y0) {
        g();
        h(interfaceC1112y0, this.f12255a.B().S());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getMaxUserProperties(String str, InterfaceC1112y0 interfaceC1112y0) {
        g();
        this.f12255a.B().L(str);
        g();
        this.f12255a.C().c0(interfaceC1112y0, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getSessionId(InterfaceC1112y0 interfaceC1112y0) {
        g();
        C1302x4 c1302x4B = this.f12255a.B();
        c1302x4B.f12243a.b().t(new RunnableC1132a4(c1302x4B, interfaceC1112y0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getTestFlag(InterfaceC1112y0 interfaceC1112y0, int i6) {
        g();
        if (i6 == 0) {
            this.f12255a.C().a0(interfaceC1112y0, this.f12255a.B().j0());
            return;
        }
        if (i6 == 1) {
            this.f12255a.C().b0(interfaceC1112y0, this.f12255a.B().k0().longValue());
            return;
        }
        if (i6 != 2) {
            if (i6 == 3) {
                this.f12255a.C().c0(interfaceC1112y0, this.f12255a.B().l0().intValue());
                return;
            } else {
                if (i6 != 4) {
                    return;
                }
                this.f12255a.C().e0(interfaceC1112y0, this.f12255a.B().i0().booleanValue());
                return;
            }
        }
        z6 z6VarC = this.f12255a.C();
        double dDoubleValue = this.f12255a.B().m0().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            interfaceC1112y0.R(bundle);
        } catch (RemoteException e6) {
            z6VarC.f12243a.a().r().b("Error returning double value to wrapper", e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void getUserProperties(String str, String str2, boolean z6, InterfaceC1112y0 interfaceC1112y0) {
        g();
        this.f12255a.b().t(new O3(this, interfaceC1112y0, str, str2, z6));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void initForTests(Map map) {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void initialize(InterfaceC1596a interfaceC1596a, com.google.android.gms.internal.measurement.H0 h02, long j6) {
        X2 x22 = this.f12255a;
        if (x22 == null) {
            this.f12255a = X2.O((Context) AbstractC0733p.l((Context) BinderC1597b.h(interfaceC1596a)), h02, Long.valueOf(j6));
        } else {
            x22.a().r().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void isDataCollectionEnabled(InterfaceC1112y0 interfaceC1112y0) {
        g();
        this.f12255a.b().t(new RunnableC1213k5(this, interfaceC1112y0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void logEvent(String str, String str2, Bundle bundle, boolean z6, boolean z7, long j6) {
        g();
        this.f12255a.B().q(str, str2, bundle, z6, z7, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC1112y0 interfaceC1112y0, long j6) {
        g();
        AbstractC0733p.f(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f12255a.b().t(new RunnableC1287v3(this, interfaceC1112y0, new G(str2, new E(bundle), "app", j6), str));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void logHealthData(int i6, String str, InterfaceC1596a interfaceC1596a, InterfaceC1596a interfaceC1596a2, InterfaceC1596a interfaceC1596a3) {
        g();
        this.f12255a.a().y(i6, true, false, str, interfaceC1596a == null ? null : BinderC1597b.h(interfaceC1596a), interfaceC1596a2 == null ? null : BinderC1597b.h(interfaceC1596a2), interfaceC1596a3 != null ? BinderC1597b.h(interfaceC1596a3) : null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityCreated(InterfaceC1596a interfaceC1596a, Bundle bundle, long j6) {
        g();
        onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.J0.d((Activity) AbstractC0733p.l((Activity) BinderC1597b.h(interfaceC1596a))), bundle, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityCreatedByScionActivityInfo(com.google.android.gms.internal.measurement.J0 j02, Bundle bundle, long j6) {
        g();
        C1219l4 c1219l4 = this.f12255a.B().f13381c;
        if (c1219l4 != null) {
            this.f12255a.B().h0();
            c1219l4.e(j02, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityDestroyed(InterfaceC1596a interfaceC1596a, long j6) {
        g();
        onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.J0.d((Activity) AbstractC0733p.l((Activity) BinderC1597b.h(interfaceC1596a))), j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityDestroyedByScionActivityInfo(com.google.android.gms.internal.measurement.J0 j02, long j6) {
        g();
        C1219l4 c1219l4 = this.f12255a.B().f13381c;
        if (c1219l4 != null) {
            this.f12255a.B().h0();
            c1219l4.b(j02);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityPaused(InterfaceC1596a interfaceC1596a, long j6) {
        g();
        onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.J0.d((Activity) AbstractC0733p.l((Activity) BinderC1597b.h(interfaceC1596a))), j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityPausedByScionActivityInfo(com.google.android.gms.internal.measurement.J0 j02, long j6) {
        g();
        C1219l4 c1219l4 = this.f12255a.B().f13381c;
        if (c1219l4 != null) {
            this.f12255a.B().h0();
            c1219l4.a(j02);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityResumed(InterfaceC1596a interfaceC1596a, long j6) {
        g();
        onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.J0.d((Activity) AbstractC0733p.l((Activity) BinderC1597b.h(interfaceC1596a))), j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityResumedByScionActivityInfo(com.google.android.gms.internal.measurement.J0 j02, long j6) {
        g();
        C1219l4 c1219l4 = this.f12255a.B().f13381c;
        if (c1219l4 != null) {
            this.f12255a.B().h0();
            c1219l4.d(j02);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivitySaveInstanceState(InterfaceC1596a interfaceC1596a, InterfaceC1112y0 interfaceC1112y0, long j6) {
        g();
        onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.J0.d((Activity) AbstractC0733p.l((Activity) BinderC1597b.h(interfaceC1596a))), interfaceC1112y0, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivitySaveInstanceStateByScionActivityInfo(com.google.android.gms.internal.measurement.J0 j02, InterfaceC1112y0 interfaceC1112y0, long j6) {
        g();
        C1219l4 c1219l4 = this.f12255a.B().f13381c;
        Bundle bundle = new Bundle();
        if (c1219l4 != null) {
            this.f12255a.B().h0();
            c1219l4.c(j02, bundle);
        }
        try {
            interfaceC1112y0.R(bundle);
        } catch (RemoteException e6) {
            this.f12255a.a().r().b("Error returning bundle value to wrapper", e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityStarted(InterfaceC1596a interfaceC1596a, long j6) {
        g();
        onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.J0.d((Activity) AbstractC0733p.l((Activity) BinderC1597b.h(interfaceC1596a))), j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityStartedByScionActivityInfo(com.google.android.gms.internal.measurement.J0 j02, long j6) {
        g();
        if (this.f12255a.B().f13381c != null) {
            this.f12255a.B().h0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityStopped(InterfaceC1596a interfaceC1596a, long j6) {
        g();
        onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.J0.d((Activity) AbstractC0733p.l((Activity) BinderC1597b.h(interfaceC1596a))), j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void onActivityStoppedByScionActivityInfo(com.google.android.gms.internal.measurement.J0 j02, long j6) {
        g();
        if (this.f12255a.B().f13381c != null) {
            this.f12255a.B().h0();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void performAction(Bundle bundle, InterfaceC1112y0 interfaceC1112y0, long j6) {
        g();
        interfaceC1112y0.R(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void registerOnMeasurementEventListener(com.google.android.gms.internal.measurement.E0 e02) {
        InterfaceC1958A a6;
        g();
        Map map = this.f12256b;
        synchronized (map) {
            try {
                a6 = (InterfaceC1958A) map.get(Integer.valueOf(e02.f()));
                if (a6 == null) {
                    a6 = new A6(this, e02);
                    map.put(Integer.valueOf(e02.f()), a6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12255a.B().J(a6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void resetAnalyticsData(long j6) {
        g();
        this.f12255a.B().G(j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void retrieveAndUploadBatches(final com.google.android.gms.internal.measurement.B0 b02) throws MalformedURLException {
        g();
        this.f12255a.B().r0(new Runnable() { // from class: com.google.android.gms.measurement.internal.K5
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    b02.e();
                } catch (RemoteException e6) {
                    ((X2) AbstractC0733p.l(this.f12468m.f12255a)).a().r().b("Failed to call IDynamiteUploadBatchesCallback", e6);
                }
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setConditionalUserProperty(Bundle bundle, long j6) {
        g();
        if (bundle == null) {
            this.f12255a.a().o().a("Conditional user property must not be null");
        } else {
            this.f12255a.B().N(bundle, j6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setConsentThirdParty(Bundle bundle, long j6) {
        g();
        this.f12255a.B().o0(bundle, -20, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setCurrentScreen(InterfaceC1596a interfaceC1596a, String str, String str2, long j6) {
        g();
        setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.J0.d((Activity) AbstractC0733p.l((Activity) BinderC1597b.h(interfaceC1596a))), str, str2, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.J0 j02, String str, String str2, long j6) {
        g();
        this.f12255a.I().t(j02, str, str2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setDataCollectionEnabled(boolean z6) {
        g();
        C1302x4 c1302x4B = this.f12255a.B();
        c1302x4B.j();
        c1302x4B.f12243a.b().t(new M3(c1302x4B, z6));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setDefaultEventParameters(Bundle bundle) {
        g();
        final C1302x4 c1302x4B = this.f12255a.B();
        final Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        c1302x4B.f12243a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.t4
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                c1302x4B.U(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setEventInterceptor(com.google.android.gms.internal.measurement.E0 e02) {
        g();
        C1206j6 c1206j6 = new C1206j6(this, e02);
        if (this.f12255a.b().p()) {
            this.f12255a.B().I(c1206j6);
        } else {
            this.f12255a.b().t(new RunnableC1233n4(this, c1206j6));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setInstanceIdProvider(com.google.android.gms.internal.measurement.G0 g02) {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setMeasurementEnabled(boolean z6, long j6) {
        g();
        this.f12255a.B().n0(Boolean.valueOf(z6));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setMinimumSessionDuration(long j6) {
        g();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setSessionTimeoutDuration(long j6) {
        g();
        C1302x4 c1302x4B = this.f12255a.B();
        c1302x4B.f12243a.b().t(new P3(c1302x4B, j6));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setSgtmDebugInfo(Intent intent) {
        g();
        C1302x4 c1302x4B = this.f12255a.B();
        Uri data = intent.getData();
        if (data == null) {
            c1302x4B.f12243a.a().u().a("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            X2 x22 = c1302x4B.f12243a;
            x22.a().u().a("[sgtm] Preview Mode was not enabled.");
            x22.w().Q(null);
        } else {
            String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
            if (TextUtils.isEmpty(queryParameter2)) {
                return;
            }
            X2 x23 = c1302x4B.f12243a;
            x23.a().u().b("[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ", queryParameter2);
            x23.w().Q(queryParameter2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setUserId(final String str, long j6) {
        g();
        final C1302x4 c1302x4B = this.f12255a.B();
        if (str != null && TextUtils.isEmpty(str)) {
            c1302x4B.f12243a.a().r().a("User ID must be non-empty or null");
        } else {
            c1302x4B.f12243a.b().t(new Runnable() { // from class: com.google.android.gms.measurement.internal.u4
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    X2 x22 = c1302x4B.f12243a;
                    if (x22.L().x(str)) {
                        x22.L().p();
                    }
                }
            });
            c1302x4B.z(null, "_id", str, true, j6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setUserProperty(String str, String str2, InterfaceC1596a interfaceC1596a, boolean z6, long j6) throws SecurityException {
        g();
        this.f12255a.B().z(str, str2, BinderC1597b.h(interfaceC1596a), z6, j6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void unregisterOnMeasurementEventListener(com.google.android.gms.internal.measurement.E0 e02) {
        InterfaceC1958A a6;
        g();
        Map map = this.f12256b;
        synchronized (map) {
            a6 = (InterfaceC1958A) map.remove(Integer.valueOf(e02.f()));
        }
        if (a6 == null) {
            a6 = new A6(this, e02);
        }
        this.f12255a.B().K(a6);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1088v0
    public void setConsent(Bundle bundle, long j6) {
    }
}
