package com.google.android.gms.measurement.internal;

import android.content.Intent;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.h6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1190h6 extends AbstractC1297x {

    /* renamed from: e, reason: collision with root package name */
    final /* synthetic */ q6 f12982e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C1190h6(q6 q6Var, C3 c32) {
        super(c32);
        Objects.requireNonNull(q6Var);
        this.f12982e = q6Var;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC1297x
    public final void a() {
        q6 q6Var = this.f12982e;
        q6Var.b().h();
        String str = (String) q6Var.y0().pollFirst();
        if (str != null) {
            q6Var.z0(q6Var.f().c());
            q6Var.a().w().b("Sending trigger URI notification to app", str);
            Intent intent = new Intent();
            intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intent.setPackage(str);
            q6.W(q6Var.e(), intent);
        }
        q6Var.v0();
    }
}
