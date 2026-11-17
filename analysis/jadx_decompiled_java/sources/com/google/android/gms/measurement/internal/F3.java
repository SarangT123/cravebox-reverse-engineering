package com.google.android.gms.measurement.internal;

import android.util.Log;
import java.util.Objects;
import u2.InterfaceC1975l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class F3 implements InterfaceC1975l {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ X2 f12387a;

    F3(G3 g32, X2 x22) {
        this.f12387a = x22;
        Objects.requireNonNull(g32);
    }

    @Override // u2.InterfaceC1975l
    public final boolean a() {
        return Log.isLoggable(this.f12387a.a().z(), 3);
    }
}
