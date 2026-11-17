package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Q4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12555m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ boolean f12556n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ v6 f12557o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12558p;

    Q4(C1296w5 c1296w5, B6 b6, boolean z6, v6 v6Var) {
        this.f12555m = b6;
        this.f12556n = z6;
        this.f12557o = v6Var;
        Objects.requireNonNull(c1296w5);
        this.f12558p = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12558p;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().o().a("Discarding data. Failed to set user property");
            return;
        }
        B6 b6 = this.f12555m;
        AbstractC0733p.l(b6);
        c1296w5.b0(interfaceC1967dN, this.f12556n ? null : this.f12557o, b6);
        c1296w5.J();
    }
}
