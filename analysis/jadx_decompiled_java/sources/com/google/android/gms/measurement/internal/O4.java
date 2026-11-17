package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import u2.AbstractBinderC1969f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class O4 extends AbstractBinderC1969f {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f12524a;

    O4(C1296w5 c1296w5, AtomicReference atomicReference) {
        this.f12524a = atomicReference;
        Objects.requireNonNull(c1296w5);
    }

    @Override // u2.InterfaceC1970g
    public final void X(List list) {
        AtomicReference atomicReference = this.f12524a;
        synchronized (atomicReference) {
            atomicReference.set(list);
            atomicReference.notifyAll();
        }
    }
}
