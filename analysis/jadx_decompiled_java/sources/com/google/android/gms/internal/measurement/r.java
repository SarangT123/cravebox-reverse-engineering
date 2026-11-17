package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class r implements InterfaceC1048q {

    /* renamed from: m, reason: collision with root package name */
    private final String f12150m;

    /* renamed from: n, reason: collision with root package name */
    private final ArrayList f12151n;

    public r(String str, List list) {
        this.f12150m = str;
        ArrayList arrayList = new ArrayList();
        this.f12151n = arrayList;
        arrayList.addAll(list);
    }

    public final String a() {
        return this.f12150m;
    }

    public final ArrayList b() {
        return this.f12151n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final String c() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Double d() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Boolean e() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        String str = this.f12150m;
        if (str == null ? rVar.f12150m == null : str.equals(rVar.f12150m)) {
            return this.f12151n.equals(rVar.f12151n);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Iterator f() {
        return null;
    }

    public final int hashCode() {
        String str = this.f12150m;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f12151n.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q o(String str, S1 s12, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q m() {
        return this;
    }
}
