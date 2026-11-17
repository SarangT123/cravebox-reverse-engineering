package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.t2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class RunnableC1272t2 implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    private final InterfaceC1265s2 f13236m;

    /* renamed from: n, reason: collision with root package name */
    private final int f13237n;

    /* renamed from: o, reason: collision with root package name */
    private final Throwable f13238o;

    /* renamed from: p, reason: collision with root package name */
    private final byte[] f13239p;

    /* renamed from: q, reason: collision with root package name */
    private final String f13240q;

    /* renamed from: r, reason: collision with root package name */
    private final Map f13241r;

    /* synthetic */ RunnableC1272t2(String str, InterfaceC1265s2 interfaceC1265s2, int i6, Throwable th, byte[] bArr, Map map, byte[] bArr2) {
        AbstractC0733p.l(interfaceC1265s2);
        this.f13236m = interfaceC1265s2;
        this.f13237n = i6;
        this.f13238o = th;
        this.f13239p = bArr;
        this.f13240q = str;
        this.f13241r = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f13236m.a(this.f13240q, this.f13237n, this.f13238o, this.f13239p, this.f13241r);
    }
}
