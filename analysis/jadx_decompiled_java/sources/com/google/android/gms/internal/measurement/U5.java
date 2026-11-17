package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class U5 {

    /* renamed from: a, reason: collision with root package name */
    final Unsafe f11756a;

    U5(Unsafe unsafe) {
        this.f11756a = unsafe;
    }

    public abstract void a(Object obj, long j6, byte b6);

    public abstract boolean b(Object obj, long j6);

    public abstract void c(Object obj, long j6, boolean z6);

    public abstract float d(Object obj, long j6);

    public abstract void e(Object obj, long j6, float f6);

    public abstract double f(Object obj, long j6);

    public abstract void g(Object obj, long j6, double d6);
}
