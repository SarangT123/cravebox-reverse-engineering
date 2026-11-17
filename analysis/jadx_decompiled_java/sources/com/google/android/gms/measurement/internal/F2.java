package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import g2.C1482b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class F2 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.U f12384m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ ServiceConnection f12385n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ G2 f12386o;

    F2(G2 g22, com.google.android.gms.internal.measurement.U u6, ServiceConnection serviceConnection) {
        this.f12384m = u6;
        this.f12385n = serviceConnection;
        Objects.requireNonNull(g22);
        this.f12386o = g22;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleY;
        G2 g22 = this.f12386o;
        H2 h22 = g22.f12403b;
        X2 x22 = h22.f12420a;
        x22.b().h();
        Bundle bundle = new Bundle();
        String strA = g22.a();
        bundle.putString("package_name", strA);
        try {
            bundleY = this.f12384m.y(bundle);
        } catch (Exception e6) {
            h22.f12420a.a().o().b("Exception occurred while retrieving the Install Referrer", e6.getMessage());
        }
        if (bundleY == null) {
            x22.a().o().a("Install Referrer Service returned a null response");
            bundleY = null;
        }
        X2 x23 = h22.f12420a;
        x23.b().h();
        X2.q();
        if (bundleY != null) {
            long j6 = bundleY.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j6 == 0) {
                x23.a().r().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleY.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    x23.a().o().a("No referrer defined in Install Referrer response");
                } else {
                    x23.a().w().b("InstallReferrer API result", string);
                    Bundle bundleS0 = x23.C().s0(Uri.parse("?".concat(string)));
                    if (bundleS0 == null) {
                        x23.a().o().a("No campaign params defined in Install Referrer result");
                    } else {
                        List listAsList = Arrays.asList(((String) AbstractC1154d2.f12848h1.b(null)).split(","));
                        Iterator<String> it = bundleS0.keySet().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (listAsList.contains(it.next())) {
                                long j7 = bundleY.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                                if (j7 > 0) {
                                    bundleS0.putLong("click_timestamp", j7);
                                }
                            }
                        }
                        if (j6 == x23.x().f12350g.a()) {
                            x23.a().w().a("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (x23.g()) {
                            x23.x().f12350g.b(j6);
                            x23.a().w().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            bundleS0.putString("_cis", "referrer API v2");
                            x23.B().w("auto", "_cmp", bundleS0, strA);
                        }
                    }
                }
            }
        }
        C1482b.b().c(x23.e(), this.f12385n);
    }
}
