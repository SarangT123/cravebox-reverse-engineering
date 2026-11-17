package com.google.android.gms.measurement.internal;

import c2.AbstractC0733p;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class I2 extends m.e {

    /* renamed from: i, reason: collision with root package name */
    final /* synthetic */ P2 f12430i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    I2(P2 p22, int i6) {
        super(20);
        Objects.requireNonNull(p22);
        this.f12430i = p22;
    }

    @Override // m.e
    protected final /* bridge */ /* synthetic */ Object a(Object obj) {
        String str = (String) obj;
        AbstractC0733p.f(str);
        return this.f12430i.o(str);
    }
}
