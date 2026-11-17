package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.h4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1188h4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C1304y f12974m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12975n;

    RunnableC1188h4(C1302x4 c1302x4, C1304y c1304y) {
        this.f12974m = c1304y;
        Objects.requireNonNull(c1302x4);
        this.f12975n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1302x4 c1302x4 = this.f12975n;
        X2 x22 = c1302x4.f12243a;
        E2 e2X = x22.x();
        X2 x23 = e2X.f12243a;
        e2X.h();
        C1304y c1304yU = e2X.u();
        C1304y c1304y = this.f12974m;
        if (!E3.u(c1304y.b(), c1304yU.b())) {
            x22.a().u().b("Lower precedence consent source ignored, proposed source", Integer.valueOf(c1304y.b()));
            return;
        }
        SharedPreferences.Editor editorEdit = e2X.p().edit();
        editorEdit.putString("dma_consent_settings", c1304y.e());
        editorEdit.apply();
        x22.a().w().b("Setting DMA consent(FE)", c1304y);
        X2 x24 = c1302x4.f12243a;
        if (x24.J().D()) {
            x24.J().a0();
        } else {
            x24.J().Y(false);
        }
    }
}
