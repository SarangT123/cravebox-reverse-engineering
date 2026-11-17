package com.google.android.gms.internal.measurement;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.i1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractRunnableC0984i1 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final long f11950m;

    /* renamed from: n, reason: collision with root package name */
    final long f11951n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f11952o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ C1073t1 f11953p;

    AbstractRunnableC0984i1(C1073t1 c1073t1, boolean z6) {
        Objects.requireNonNull(c1073t1);
        this.f11953p = c1073t1;
        this.f11950m = c1073t1.f12174b.a();
        this.f11951n = c1073t1.f12174b.c();
        this.f11952o = z6;
    }

    abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f11953p.j()) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e6) {
            this.f11953p.h(e6, false, this.f11952o);
            b();
        }
    }

    protected void b() {
    }
}
