package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import u2.InterfaceC1958A;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class BinderC0993j1 extends D0 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1958A f11971a;

    BinderC0993j1(InterfaceC1958A interfaceC1958A) {
        this.f11971a = interfaceC1958A;
    }

    @Override // com.google.android.gms.internal.measurement.E0
    public final int f() {
        return System.identityHashCode(this.f11971a);
    }

    @Override // com.google.android.gms.internal.measurement.E0
    public final void k(String str, String str2, Bundle bundle, long j6) {
        this.f11971a.a(str, str2, bundle, j6);
    }
}
