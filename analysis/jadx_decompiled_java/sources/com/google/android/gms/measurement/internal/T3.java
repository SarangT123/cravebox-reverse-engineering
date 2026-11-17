package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class T3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AtomicReference f12609m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12610n;

    T3(C1302x4 c1302x4, AtomicReference atomicReference) {
        this.f12609m = atomicReference;
        Objects.requireNonNull(c1302x4);
        this.f12610n = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference = this.f12609m;
        synchronized (atomicReference) {
            try {
                try {
                    C1302x4 c1302x4 = this.f12610n;
                    atomicReference.set(Boolean.valueOf(c1302x4.f12243a.w().H(c1302x4.f12243a.L().q(), AbstractC1154d2.f12829b0)));
                } finally {
                    this.f12609m.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
