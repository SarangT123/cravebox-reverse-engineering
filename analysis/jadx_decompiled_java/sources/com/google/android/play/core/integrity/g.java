package com.google.android.play.core.integrity;

import B2.x;
import B2.z;
import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class g extends x {

    /* renamed from: a, reason: collision with root package name */
    private final z f13473a = new z("OnRequestIntegrityTokenCallback");

    /* renamed from: b, reason: collision with root package name */
    private final C2125k f13474b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ h f13475c;

    g(h hVar, C2125k c2125k) {
        this.f13475c = hVar;
        this.f13474b = c2125k;
    }

    @Override // B2.y
    public final void C(Bundle bundle) {
        this.f13475c.f13481f.v(this.f13474b);
        this.f13473a.c("onRequestIntegrityToken", new Object[0]);
        ApiException apiExceptionA = this.f13475c.f13480e.a(bundle);
        if (apiExceptionA != null) {
            this.f13474b.d(apiExceptionA);
            return;
        }
        String string = bundle.getString("token");
        if (string == null) {
            this.f13474b.d(new IntegrityServiceException(-100, null));
            return;
        }
        f fVar = new f(this, this.f13475c.f13477b, bundle.getLong("request.token.sid"));
        C2125k c2125k = this.f13474b;
        b bVar = new b();
        bVar.b(string);
        bVar.a(fVar);
        c2125k.e(bVar.c());
    }
}
