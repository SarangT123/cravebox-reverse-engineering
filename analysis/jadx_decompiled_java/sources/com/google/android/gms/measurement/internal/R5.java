package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class R5 {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f12577a;

    /* renamed from: b, reason: collision with root package name */
    private long f12578b;

    public R5(com.google.android.gms.common.util.e eVar) {
        AbstractC0733p.l(eVar);
        this.f12577a = eVar;
    }

    public final void a() {
        this.f12578b = this.f12577a.c();
    }

    public final void b() {
        this.f12578b = 0L;
    }

    public final boolean c(long j6) {
        return this.f12578b == 0 || this.f12577a.c() - this.f12578b >= 3600000;
    }
}
