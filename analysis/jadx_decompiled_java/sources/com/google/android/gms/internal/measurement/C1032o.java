package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1032o implements InterfaceC1048q {
    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final String c() {
        return "null";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Double d() {
        return Double.valueOf(0.0d);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Boolean e() {
        return Boolean.FALSE;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof C1032o;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Iterator f() {
        return null;
    }

    public final int hashCode() {
        return 1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q m() {
        return InterfaceC1048q.f12132c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q o(String str, S1 s12, List list) {
        throw new IllegalStateException(String.format("null has no function %s", str));
    }
}
