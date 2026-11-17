package com.google.android.gms.measurement.internal;

import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class K2 implements com.google.android.gms.internal.measurement.H5 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f12460a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ P2 f12461b;

    K2(P2 p22, String str) {
        this.f12460a = str;
        Objects.requireNonNull(p22);
        this.f12461b = p22;
    }

    @Override // com.google.android.gms.internal.measurement.H5
    public final String a(String str) {
        Map map = (Map) this.f12461b.p().get(this.f12460a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
