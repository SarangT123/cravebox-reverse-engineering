package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.f6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1174f6 implements InterfaceC1265s2 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f12930a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f12931b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ q6 f12932c;

    C1174f6(q6 q6Var, String str, List list) {
        this.f12930a = str;
        this.f12931b = list;
        Objects.requireNonNull(q6Var);
        this.f12932c = q6Var;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC1265s2
    public final void a(String str, int i6, Throwable th, byte[] bArr, Map map) {
        this.f12932c.A(true, i6, th, bArr, this.f12930a, this.f12931b);
    }
}
