package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.util.Objects;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.d5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1157d5 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ B6 f12893m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ boolean f12894n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ G f12895o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12896p;

    RunnableC1157d5(C1296w5 c1296w5, boolean z6, B6 b6, boolean z7, G g6, String str) {
        this.f12893m = b6;
        this.f12894n = z7;
        this.f12895o = g6;
        Objects.requireNonNull(c1296w5);
        this.f12896p = c1296w5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1296w5 c1296w5 = this.f12896p;
        InterfaceC1967d interfaceC1967dN = c1296w5.N();
        if (interfaceC1967dN == null) {
            c1296w5.f12243a.a().o().a("Discarding data. Failed to send event to service");
            return;
        }
        B6 b6 = this.f12893m;
        AbstractC0733p.l(b6);
        c1296w5.b0(interfaceC1967dN, this.f12894n ? null : this.f12895o, b6);
        c1296w5.J();
    }
}
