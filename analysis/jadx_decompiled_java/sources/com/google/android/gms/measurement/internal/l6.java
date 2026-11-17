package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class l6 implements y6 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ q6 f13050a;

    l6(q6 q6Var) {
        Objects.requireNonNull(q6Var);
        this.f13050a = q6Var;
    }

    @Override // com.google.android.gms.measurement.internal.y6
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f13050a.b().t(new k6(this, str, str2, bundle));
            return;
        }
        q6 q6Var = this.f13050a;
        if (q6Var.x0() != null) {
            q6Var.x0().a().o().b("AppId not known when logging event", str2);
        }
    }
}
