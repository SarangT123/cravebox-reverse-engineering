package com.google.android.gms.measurement.internal;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import i2.C1581d;
import i2.C1582e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class H2 {

    /* renamed from: a, reason: collision with root package name */
    final X2 f12420a;

    H2(q6 q6Var) {
        this.f12420a = q6Var.g0();
    }

    final boolean a() {
        try {
            X2 x22 = this.f12420a;
            C1581d c1581dA = C1582e.a(x22.e());
            if (c1581dA != null) {
                return c1581dA.e("com.android.vending", IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).versionCode >= 80837300;
            }
            x22.a().w().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e6) {
            this.f12420a.a().w().b("Failed to retrieve Play Store version for Install Referrer", e6);
            return false;
        }
    }
}
