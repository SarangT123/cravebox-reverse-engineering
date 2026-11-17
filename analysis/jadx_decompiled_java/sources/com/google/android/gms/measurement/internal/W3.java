package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class W3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ Bundle f12639m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12640n;

    W3(C1302x4 c1302x4, Bundle bundle) {
        this.f12639m = bundle;
        Objects.requireNonNull(c1302x4);
        this.f12640n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1302x4 c1302x4 = this.f12640n;
        c1302x4.h();
        c1302x4.j();
        Bundle bundle = this.f12639m;
        AbstractC0733p.l(bundle);
        String string = bundle.getString(StackTraceHelper.NAME_KEY);
        String string2 = bundle.getString("origin");
        AbstractC0733p.f(string);
        AbstractC0733p.f(string2);
        AbstractC0733p.l(bundle.get("value"));
        if (!c1302x4.f12243a.g()) {
            c1302x4.f12243a.a().w().a("Conditional property not set since app measurement is disabled");
            return;
        }
        v6 v6Var = new v6(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            X2 x22 = c1302x4.f12243a;
            G gR = x22.C().R(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            c1302x4.f12243a.J().d0(new C1191i(bundle.getString("app_id"), string2, v6Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), x22.C().R(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), gR, bundle.getLong("time_to_live"), x22.C().R(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
