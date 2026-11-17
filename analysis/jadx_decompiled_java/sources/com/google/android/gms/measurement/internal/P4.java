package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import u2.AbstractBinderC1972i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class P4 extends AbstractBinderC1972i {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f12542a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C1296w5 f12543b;

    P4(C1296w5 c1296w5, AtomicReference atomicReference) {
        this.f12542a = atomicReference;
        Objects.requireNonNull(c1296w5);
        this.f12543b = c1296w5;
    }

    @Override // u2.InterfaceC1973j
    public final void V(Z5 z52) {
        AtomicReference atomicReference = this.f12542a;
        synchronized (atomicReference) {
            this.f12543b.f12243a.a().w().b("[sgtm] Got upload batches from service. count", Integer.valueOf(z52.f12716m.size()));
            atomicReference.set(z52);
            atomicReference.notifyAll();
        }
    }
}
