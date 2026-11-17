package com.facebook.imagepipeline.producers;

import android.net.Uri;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0791n f10290a;

    /* renamed from: b, reason: collision with root package name */
    private final d0 f10291b;

    /* renamed from: c, reason: collision with root package name */
    private long f10292c = 0;

    /* renamed from: d, reason: collision with root package name */
    private int f10293d;

    /* renamed from: e, reason: collision with root package name */
    private Y0.b f10294e;

    public B(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        this.f10290a = interfaceC0791n;
        this.f10291b = d0Var;
    }

    public InterfaceC0791n a() {
        return this.f10290a;
    }

    public d0 b() {
        return this.f10291b;
    }

    public long c() {
        return this.f10292c;
    }

    public f0 d() {
        return this.f10291b.V();
    }

    public int e() {
        return this.f10293d;
    }

    public Y0.b f() {
        return this.f10294e;
    }

    public Uri g() {
        return this.f10291b.i().getSourceUri();
    }

    public void h(long j6) {
        this.f10292c = j6;
    }

    public void i(int i6) {
        this.f10293d = i6;
    }

    public void j(Y0.b bVar) {
        this.f10294e = bVar;
    }
}
