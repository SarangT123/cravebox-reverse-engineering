package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1000k implements InterfaceC1048q, InterfaceC1016m {

    /* renamed from: m, reason: collision with root package name */
    protected final String f11983m;

    /* renamed from: n, reason: collision with root package name */
    protected final Map f11984n = new HashMap();

    public AbstractC1000k(String str) {
        this.f11983m = str;
    }

    public abstract InterfaceC1048q a(S1 s12, List list);

    public final String b() {
        return this.f11983m;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final String c() {
        return this.f11983m;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Double d() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Boolean e() {
        return Boolean.TRUE;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC1000k)) {
            return false;
        }
        AbstractC1000k abstractC1000k = (AbstractC1000k) obj;
        String str = this.f11983m;
        if (str != null) {
            return str.equals(abstractC1000k.f11983m);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Iterator f() {
        return InterfaceC1016m.q(this.f11984n);
    }

    public final int hashCode() {
        String str = this.f11983m;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final InterfaceC1048q l(String str) {
        Map map = this.f11984n;
        return map.containsKey(str) ? (InterfaceC1048q) map.get(str) : InterfaceC1048q.f12131b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final void n(String str, InterfaceC1048q interfaceC1048q) {
        if (interfaceC1048q == null) {
            this.f11984n.remove(str);
        } else {
            this.f11984n.put(str, interfaceC1048q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q o(String str, S1 s12, List list) {
        return "toString".equals(str) ? new C1079u(this.f11983m) : InterfaceC1016m.i(this, new C1079u(str), s12, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final boolean r(String str) {
        return this.f11984n.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public InterfaceC1048q m() {
        return this;
    }
}
