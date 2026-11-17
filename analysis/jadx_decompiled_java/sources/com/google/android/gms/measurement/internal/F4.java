package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class F4 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ Bundle f12388m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ E4 f12389n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ E4 f12390o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ long f12391p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ M4 f12392q;

    F4(M4 m42, Bundle bundle, E4 e42, E4 e43, long j6) {
        this.f12388m = bundle;
        this.f12389n = e42;
        this.f12390o = e43;
        this.f12391p = j6;
        Objects.requireNonNull(m42);
        this.f12392q = m42;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12392q.A(this.f12388m, this.f12389n, this.f12390o, this.f12391p);
    }
}
