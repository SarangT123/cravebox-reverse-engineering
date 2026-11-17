package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import c2.AbstractC0733p;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class X3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ Bundle f12677m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12678n;

    X3(C1302x4 c1302x4, Bundle bundle) {
        this.f12677m = bundle;
        Objects.requireNonNull(c1302x4);
        this.f12678n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1302x4 c1302x4 = this.f12678n;
        c1302x4.h();
        c1302x4.j();
        Bundle bundle = this.f12677m;
        AbstractC0733p.l(bundle);
        String strF = AbstractC0733p.f(bundle.getString(StackTraceHelper.NAME_KEY));
        if (!c1302x4.f12243a.g()) {
            c1302x4.f12243a.a().w().a("Conditional property not cleared since app measurement is disabled");
            return;
        }
        try {
            c1302x4.f12243a.J().d0(new C1191i(bundle.getString("app_id"), PointerEventHelper.POINTER_TYPE_UNKNOWN, new v6(strF, 0L, null, PointerEventHelper.POINTER_TYPE_UNKNOWN), bundle.getLong("creation_timestamp"), bundle.getBoolean(AppStateModule.APP_STATE_ACTIVE), bundle.getString("trigger_event_name"), null, bundle.getLong("trigger_timeout"), null, bundle.getLong("time_to_live"), c1302x4.f12243a.C().R(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), PointerEventHelper.POINTER_TYPE_UNKNOWN, bundle.getLong("creation_timestamp"), true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
