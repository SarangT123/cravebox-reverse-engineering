package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class S3 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f12586m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f12587n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ Object f12588o;

    /* renamed from: p, reason: collision with root package name */
    final /* synthetic */ long f12589p;

    /* renamed from: q, reason: collision with root package name */
    final /* synthetic */ C1302x4 f12590q;

    S3(C1302x4 c1302x4, String str, String str2, Object obj, long j6) {
        this.f12586m = str;
        this.f12587n = str2;
        this.f12588o = obj;
        this.f12589p = j6;
        Objects.requireNonNull(c1302x4);
        this.f12590q = c1302x4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12590q.B(this.f12586m, this.f12587n, this.f12588o, this.f12589p);
    }
}
