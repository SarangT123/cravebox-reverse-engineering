package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.g6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1182g6 implements InterfaceC1265s2 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f12964a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ t6 f12965b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ q6 f12966c;

    C1182g6(q6 q6Var, String str, t6 t6Var) {
        this.f12964a = str;
        this.f12965b = t6Var;
        Objects.requireNonNull(q6Var);
        this.f12966c = q6Var;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1265s2
    public final void a(String str, int i6, Throwable th, byte[] bArr, Map map) {
        this.f12966c.v(this.f12964a, i6, th, bArr, this.f12965b);
    }
}
