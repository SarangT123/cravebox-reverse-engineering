package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.d4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1156d4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AtomicReference f12891m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12892n;

    RunnableC1156d4(C1302x4 c1302x4, AtomicReference atomicReference) {
        this.f12891m = atomicReference;
        Objects.requireNonNull(c1302x4);
        this.f12892n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f12891m;
        synchronized (atomicReference) {
            try {
                try {
                    C1302x4 c1302x4 = this.f12892n;
                    atomicReference.set(Long.valueOf(c1302x4.f12243a.w().D(c1302x4.f12243a.L().q(), AbstractC1154d2.f12835d0)));
                } finally {
                    this.f12891m.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
