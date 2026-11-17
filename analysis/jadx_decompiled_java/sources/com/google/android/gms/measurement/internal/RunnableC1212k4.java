package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.k4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1212k4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f13030m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ Uri f13031n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f13032o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ String f13033p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ C1219l4 f13034q;

    RunnableC1212k4(C1219l4 c1219l4, boolean z6, Uri uri, String str, String str2) {
        this.f13030m = z6;
        this.f13031n = uri;
        this.f13032o = str;
        this.f13033p = str2;
        Objects.requireNonNull(c1219l4);
        this.f13034q = c1219l4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleS0;
        Bundle bundleS02;
        C1219l4 c1219l4 = this.f13034q;
        C1302x4 c1302x4 = c1219l4.f13047m;
        c1302x4.h();
        String str = this.f13033p;
        Uri uri = this.f13031n;
        try {
            X2 x22 = c1302x4.f12243a;
            z6 z6VarC = x22.C();
            if (TextUtils.isEmpty(str)) {
                bundleS0 = null;
            } else if (str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id")) {
                bundleS0 = z6VarC.s0(Uri.parse("https://google.com/search?".concat(str)));
                if (bundleS0 != null) {
                    bundleS0.putString("_cis", "referrer");
                }
            } else {
                z6VarC.f12243a.a().v().a("Activity created with data 'referrer' without required params");
                bundleS0 = null;
            }
            String str2 = this.f13032o;
            if (this.f13030m && (bundleS02 = x22.C().s0(uri)) != null) {
                bundleS02.putString("_cis", "intent");
                if (!bundleS02.containsKey("gclid") && bundleS0 != null && bundleS0.containsKey("gclid")) {
                    bundleS02.putString("_cer", String.format("gclid=%s", bundleS0.getString("gclid")));
                }
                c1302x4.t(str2, "_cmp", bundleS02);
                c1302x4.f13396r.b(str2, bundleS02);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            x22.a().v().b("Activity created with referrer", str);
            if (x22.w().H(null, AbstractC1154d2.f12788H0)) {
                if (bundleS0 != null) {
                    c1302x4.t(str2, "_cmp", bundleS0);
                    c1302x4.f13396r.b(str2, bundleS0);
                } else {
                    x22.a().v().b("Referrer does not contain valid parameters", str);
                }
                c1302x4.y("auto", "_ldl", null, true);
                return;
            }
            if (!str.contains("gclid") || (!str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                x22.a().v().a("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                c1302x4.y("auto", "_ldl", str, true);
            }
        } catch (RuntimeException e6) {
            c1219l4.f13047m.f12243a.a().o().b("Throwable caught in handleReferrerForOnActivityCreated", e6);
        }
    }
}
