package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1024n implements InterfaceC1048q, InterfaceC1016m {

    /* renamed from: m, reason: collision with root package name */
    final Map f12107m = new HashMap();

    public final List a() {
        return new ArrayList(this.f12107m.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final String c() {
        return "[object Object]";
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
        if (obj instanceof C1024n) {
            return this.f12107m.equals(((C1024n) obj).f12107m);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Iterator f() {
        return InterfaceC1016m.q(this.f12107m);
    }

    public final int hashCode() {
        return this.f12107m.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final InterfaceC1048q l(String str) {
        Map map = this.f12107m;
        return map.containsKey(str) ? (InterfaceC1048q) map.get(str) : InterfaceC1048q.f12131b;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q m() {
        C1024n c1024n = new C1024n();
        for (Map.Entry entry : this.f12107m.entrySet()) {
            if (entry.getValue() instanceof InterfaceC1016m) {
                c1024n.f12107m.put((String) entry.getKey(), (InterfaceC1048q) entry.getValue());
            } else {
                c1024n.f12107m.put((String) entry.getKey(), ((InterfaceC1048q) entry.getValue()).m());
            }
        }
        return c1024n;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final void n(String str, InterfaceC1048q interfaceC1048q) {
        if (interfaceC1048q == null) {
            this.f12107m.remove(str);
        } else {
            this.f12107m.put(str, interfaceC1048q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public InterfaceC1048q o(String str, S1 s12, List list) {
        return "toString".equals(str) ? new C1079u(toString()) : InterfaceC1016m.i(this, new C1079u(str), s12, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final boolean r(String str) {
        return this.f12107m.containsKey(str);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        Map map = this.f12107m;
        if (!map.isEmpty()) {
            for (String str : map.keySet()) {
                sb.append(String.format("%s: %s,", str, map.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
