package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.e5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1165e5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12910m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ boolean f12911n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ C1191i f12912o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12913p;

    RunnableC1165e5(C1296w5 c1296w5, boolean z6, B6 b6, boolean z7, C1191i c1191i, C1191i c1191i2) {
        this.f12910m = b6;
        this.f12911n = z7;
        this.f12912o = c1191i;
        Objects.requireNonNull(c1296w5);
        this.f12913p = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12913p;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().o().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        B6 b6 = this.f12910m;
        AbstractC0733p.l(b6);
        c1296w5.b0(interfaceC1967dN, this.f12911n ? null : this.f12912o, b6);
        c1296w5.J();
    }
}
