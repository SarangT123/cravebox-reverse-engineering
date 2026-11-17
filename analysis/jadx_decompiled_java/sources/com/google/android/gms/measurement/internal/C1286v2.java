package com.google.android.gms.measurement.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import c2.AbstractC0733p;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.v2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1286v2 extends AbstractC1142b6 {
    public C1286v2(q6 q6Var) {
        super(q6Var);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1142b6
    protected final boolean l() {
        return false;
    }

    public final boolean m() {
        j();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f12243a.e().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void n(String str, C1150c6 c1150c6, com.google.android.gms.internal.measurement.W2 w22, InterfaceC1265s2 interfaceC1265s2) {
        C1286v2 c1286v2;
        String str2;
        URL url;
        byte[] bArrE;
        h();
        j();
        try {
            url = new URI(c1150c6.a()).toURL();
            this.f12642b.K0();
            bArrE = w22.e();
            c1286v2 = this;
            str2 = str;
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            c1286v2 = this;
            str2 = str;
        }
        try {
            this.f12243a.b().w(new RunnableC1279u2(c1286v2, str2, url, bArrE, c1150c6.b(), interfaceC1265s2));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            c1286v2.f12243a.a().o().c("Failed to parse URL. Not uploading MeasurementBatch. appId", C1252q2.x(str2), c1150c6.a());
        }
    }

    public final void o(C1293w2 c1293w2, Map map, InterfaceC1265s2 interfaceC1265s2) {
        C1286v2 c1286v2;
        URL url;
        h();
        j();
        AbstractC0733p.l(c1293w2);
        AbstractC0733p.l(interfaceC1265s2);
        C1158d6 c1158d6C0 = this.f12642b.C0();
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) AbstractC1154d2.f12840f.b(null)).encodedAuthority((String) AbstractC1154d2.f12843g.b(null)).path("config/app/".concat(String.valueOf(c1293w2.r0()))).appendQueryParameter("platform", "android");
        c1158d6C0.f12243a.w().A();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(133005L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            url = new URI(string).toURL();
            c1286v2 = this;
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
            c1286v2 = this;
        }
        try {
            this.f12243a.b().w(new RunnableC1279u2(c1286v2, c1293w2.o0(), url, null, map, interfaceC1265s2));
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            c1286v2.f12243a.a().o().c("Failed to parse config URL. Not fetching. appId", C1252q2.x(c1293w2.o0()), string);
        }
    }
}
