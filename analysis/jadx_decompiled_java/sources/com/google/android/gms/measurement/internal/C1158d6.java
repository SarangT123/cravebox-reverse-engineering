package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.text.TextUtils;
import c2.AbstractC0733p;
import com.google.android.gms.internal.measurement.C0949e2;
import com.google.android.gms.internal.measurement.C0968g3;
import com.google.android.gms.internal.measurement.C1028n3;
import com.google.android.gms.internal.measurement.EnumC0986i3;
import java.util.Collections;
import java.util.HashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.d6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1158d6 extends W5 {
    C1158d6(q6 q6Var) {
        super(q6Var);
    }

    private final String k(String str) {
        String strX = this.f12642b.D0().x(str);
        if (TextUtils.isEmpty(strX)) {
            return (String) AbstractC1154d2.f12871r.b(null);
        }
        Uri uri = Uri.parse((String) AbstractC1154d2.f12871r.b(null));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        String authority = uri.getAuthority();
        StringBuilder sb = new StringBuilder(String.valueOf(strX).length() + 1 + String.valueOf(authority).length());
        sb.append(strX);
        sb.append(".");
        sb.append(authority);
        builderBuildUpon.authority(sb.toString());
        return builderBuildUpon.build().toString();
    }

    private static final boolean l(String str) {
        String str2 = (String) AbstractC1154d2.f12875t.b(null);
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        for (String str3 : str2.split(",")) {
            if (str.equalsIgnoreCase(str3.trim())) {
                return true;
            }
        }
        return false;
    }

    public final C1150c6 i(String str) {
        C1293w2 c1293w2J0;
        q6 q6Var = this.f12642b;
        C1293w2 c1293w2J02 = q6Var.F0().J0(str);
        C1150c6 c1150c6 = null;
        if (c1293w2J02 == null || !c1293w2J02.V()) {
            return new C1150c6(k(str), Collections.EMPTY_MAP, u2.G.GOOGLE_ANALYTICS, null);
        }
        C0968g3 c0968g3G = C1028n3.G();
        c0968g3G.u(2);
        c0968g3G.s((EnumC0986i3) AbstractC0733p.l(EnumC0986i3.e(c1293w2J02.M())));
        String strP0 = c1293w2J02.p0();
        C0949e2 c0949e2W = q6Var.D0().w(str);
        if (c0949e2W == null || (c1293w2J0 = q6Var.F0().J0(str)) == null || ((!c0949e2W.T() || c0949e2W.U().H() != 100) && !this.f12243a.C().P(str, c1293w2J0.l0()) && (TextUtils.isEmpty(strP0) || Math.abs(strP0.hashCode() % 100) >= c0949e2W.U().H()))) {
            c0968g3G.v(3);
            return new C1150c6(k(str), Collections.EMPTY_MAP, u2.G.GOOGLE_ANALYTICS, (C1028n3) c0968g3G.p());
        }
        String strO0 = c1293w2J02.o0();
        c0968g3G.u(2);
        C0949e2 c0949e2W2 = q6Var.D0().w(c1293w2J02.o0());
        if (c0949e2W2 == null || !c0949e2W2.T()) {
            this.f12243a.a().w().b("[sgtm] Missing sgtm_setting in remote config. appId", strO0);
            c0968g3G.v(4);
        } else {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(c1293w2J02.l0())) {
                map.put("x-gtm-server-preview", c1293w2J02.l0());
            }
            String strI = c0949e2W2.U().I();
            EnumC0986i3 enumC0986i3E = EnumC0986i3.e(c1293w2J02.M());
            if (enumC0986i3E != null && enumC0986i3E != EnumC0986i3.CLIENT_UPLOAD_ELIGIBLE) {
                c0968g3G.s(enumC0986i3E);
            } else if (l(c1293w2J02.o0())) {
                c0968g3G.s(EnumC0986i3.PINNED_TO_SERVICE_UPLOAD);
            } else if (TextUtils.isEmpty(strI)) {
                c0968g3G.s(EnumC0986i3.MISSING_SGTM_SERVER_URL);
            } else {
                this.f12243a.a().w().b("[sgtm] Eligible for client side upload. appId", strO0);
                c0968g3G.u(3);
                c0968g3G.s(EnumC0986i3.CLIENT_UPLOAD_ELIGIBLE);
                c1150c6 = new C1150c6(strI, map, u2.G.SGTM_CLIENT, (C1028n3) c0968g3G.p());
            }
            c0949e2W2.U().E();
            c0949e2W2.U().G();
            X2 x22 = this.f12243a;
            x22.c();
            if (TextUtils.isEmpty(strI)) {
                c0968g3G.v(6);
                x22.a().w().b("[sgtm] Local service, missing sgtm_server_url", c1293w2J02.o0());
            } else {
                x22.a().w().b("[sgtm] Eligible for local service direct upload. appId", strO0);
                c0968g3G.u(5);
                c0968g3G.v(2);
                c1150c6 = new C1150c6(strI, map, u2.G.SGTM, (C1028n3) c0968g3G.p());
            }
        }
        return c1150c6 != null ? c1150c6 : new C1150c6(k(str), Collections.EMPTY_MAP, u2.G.GOOGLE_ANALYTICS, (C1028n3) c0968g3G.p());
    }

    final boolean j(String str, EnumC0986i3 enumC0986i3) {
        C0949e2 c0949e2W;
        h();
        return (enumC0986i3 != EnumC0986i3.CLIENT_UPLOAD_ELIGIBLE || l(str) || (c0949e2W = this.f12642b.D0().w(str)) == null || !c0949e2W.T() || c0949e2W.U().I().isEmpty()) ? false : true;
    }
}
