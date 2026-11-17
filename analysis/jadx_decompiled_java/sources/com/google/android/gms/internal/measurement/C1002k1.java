package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.k1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1002k1 extends AbstractRunnableC0984i1 {

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ Bundle f11986q;

    /* renamed from: r, reason: collision with root package name */
    final /* synthetic */ Activity f11987r;

    /* renamed from: s, reason: collision with root package name */
    final /* synthetic */ C1065s1 f11988s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1002k1(C1065s1 c1065s1, Bundle bundle, Activity activity) {
        super(c1065s1.f12165m, true);
        this.f11986q = bundle;
        this.f11987r = activity;
        Objects.requireNonNull(c1065s1);
        this.f11988s = c1065s1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC0984i1
    final void a() {
        Bundle bundle;
        Bundle bundle2 = this.f11986q;
        if (bundle2 != null) {
            bundle = new Bundle();
            if (bundle2.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = bundle2.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        InterfaceC1088v0 interfaceC1088v0 = (InterfaceC1088v0) AbstractC0733p.l(this.f11988s.f12165m.k());
        Activity activity = this.f11987r;
        interfaceC1088v0.onActivityCreatedByScionActivityInfo(J0.d(activity), bundle, this.f11951n);
    }
}
