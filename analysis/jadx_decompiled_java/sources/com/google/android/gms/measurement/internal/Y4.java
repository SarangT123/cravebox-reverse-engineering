package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import c2.AbstractC0733p;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Y4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12697m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ boolean f12698n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ E f12699o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ Bundle f12700p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12701q;

    Y4(C1296w5 c1296w5, boolean z6, B6 b6, boolean z7, E e6, Bundle bundle) {
        this.f12697m = b6;
        this.f12698n = z7;
        this.f12699o = e6;
        this.f12700p = bundle;
        Objects.requireNonNull(c1296w5);
        this.f12701q = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12701q;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().o().a("Failed to send default event parameters to service");
            return;
        }
        if (c1296w5.f12243a.w().H(null, AbstractC1154d2.f12833c1)) {
            B6 b6 = this.f12697m;
            AbstractC0733p.l(b6);
            this.f12701q.b0(interfaceC1967dN, this.f12698n ? null : this.f12699o, b6);
            return;
        }
        try {
            B6 b62 = this.f12697m;
            AbstractC0733p.l(b62);
            interfaceC1967dN.Q(this.f12700p, b62);
            c1296w5.J();
        } catch (RemoteException e6) {
            this.f12701q.f12243a.a().o().b("Failed to send default event parameters to service", e6);
        }
    }
}
