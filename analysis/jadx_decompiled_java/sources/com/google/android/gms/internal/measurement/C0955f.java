package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0955f implements Iterable, InterfaceC1048q, InterfaceC1016m {

    /* renamed from: m, reason: collision with root package name */
    final SortedMap f11902m;

    /* renamed from: n, reason: collision with root package name */
    final Map f11903n;

    public C0955f() {
        this.f11902m = new TreeMap();
        this.f11903n = new TreeMap();
    }

    public final boolean A(int i6) {
        if (i6 >= 0) {
            SortedMap sortedMap = this.f11902m;
            if (i6 <= ((Integer) sortedMap.lastKey()).intValue()) {
                return sortedMap.containsKey(Integer.valueOf(i6));
            }
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i6);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final void B() {
        this.f11902m.clear();
    }

    public final void C(int i6, InterfaceC1048q interfaceC1048q) {
        if (i6 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
            sb.append("Invalid value index: ");
            sb.append(i6);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i6 >= w()) {
            z(i6, interfaceC1048q);
            return;
        }
        SortedMap sortedMap = this.f11902m;
        for (int iIntValue = ((Integer) sortedMap.lastKey()).intValue(); iIntValue >= i6; iIntValue--) {
            Integer numValueOf = Integer.valueOf(iIntValue);
            InterfaceC1048q interfaceC1048q2 = (InterfaceC1048q) sortedMap.get(numValueOf);
            if (interfaceC1048q2 != null) {
                z(iIntValue + 1, interfaceC1048q2);
                sortedMap.remove(numValueOf);
            }
        }
        z(i6, interfaceC1048q);
    }

    public final void D(int i6) {
        SortedMap sortedMap = this.f11902m;
        int iIntValue = ((Integer) sortedMap.lastKey()).intValue();
        if (i6 > iIntValue || i6 < 0) {
            return;
        }
        sortedMap.remove(Integer.valueOf(i6));
        if (i6 == iIntValue) {
            int i7 = i6 - 1;
            Integer numValueOf = Integer.valueOf(i7);
            if (sortedMap.containsKey(numValueOf) || i7 < 0) {
                return;
            }
            sortedMap.put(numValueOf, InterfaceC1048q.f12131b);
            return;
        }
        while (true) {
            i6++;
            if (i6 > ((Integer) sortedMap.lastKey()).intValue()) {
                return;
            }
            Integer numValueOf2 = Integer.valueOf(i6);
            InterfaceC1048q interfaceC1048q = (InterfaceC1048q) sortedMap.get(numValueOf2);
            if (interfaceC1048q != null) {
                sortedMap.put(Integer.valueOf(i6 - 1), interfaceC1048q);
                sortedMap.remove(numValueOf2);
            }
        }
    }

    public final String E(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.f11902m.isEmpty()) {
            int i6 = 0;
            while (true) {
                str2 = str == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : str;
                if (i6 >= w()) {
                    break;
                }
                InterfaceC1048q interfaceC1048qY = y(i6);
                sb.append(str2);
                if (!(interfaceC1048qY instanceof C1087v) && !(interfaceC1048qY instanceof C1032o)) {
                    sb.append(interfaceC1048qY.c());
                }
                i6++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final String c() {
        return E(",");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Double d() {
        SortedMap sortedMap = this.f11902m;
        return sortedMap.size() == 1 ? y(0).d() : sortedMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Boolean e() {
        return Boolean.TRUE;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0955f)) {
            return false;
        }
        C0955f c0955f = (C0955f) obj;
        if (w() != c0955f.w()) {
            return false;
        }
        SortedMap sortedMap = this.f11902m;
        if (sortedMap.isEmpty()) {
            return c0955f.f11902m.isEmpty();
        }
        for (int iIntValue = ((Integer) sortedMap.firstKey()).intValue(); iIntValue <= ((Integer) sortedMap.lastKey()).intValue(); iIntValue++) {
            if (!y(iIntValue).equals(c0955f.y(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final Iterator f() {
        return new C0937d(this, this.f11902m.keySet().iterator(), this.f11903n.keySet().iterator());
    }

    public final int hashCode() {
        return this.f11902m.hashCode() * 31;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0946e(this);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final InterfaceC1048q l(String str) {
        InterfaceC1048q interfaceC1048q;
        return "length".equals(str) ? new C0991j(Double.valueOf(w())) : (!r(str) || (interfaceC1048q = (InterfaceC1048q) this.f11903n.get(str)) == null) ? InterfaceC1048q.f12131b : interfaceC1048q;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q m() {
        C0955f c0955f = new C0955f();
        for (Map.Entry entry : this.f11902m.entrySet()) {
            if (entry.getValue() instanceof InterfaceC1016m) {
                c0955f.f11902m.put((Integer) entry.getKey(), (InterfaceC1048q) entry.getValue());
            } else {
                c0955f.f11902m.put((Integer) entry.getKey(), ((InterfaceC1048q) entry.getValue()).m());
            }
        }
        return c0955f;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final void n(String str, InterfaceC1048q interfaceC1048q) {
        if (interfaceC1048q == null) {
            this.f11903n.remove(str);
        } else {
            this.f11903n.put(str, interfaceC1048q);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q o(String str, S1 s12, List list) {
        return ("concat".equals(str) || "every".equals(str) || ViewProps.FILTER.equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? D.a(str, this, s12, list) : InterfaceC1016m.i(this, new C1079u(str), s12, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1016m
    public final boolean r(String str) {
        return "length".equals(str) || this.f11903n.containsKey(str);
    }

    public final List t() {
        ArrayList arrayList = new ArrayList(w());
        for (int i6 = 0; i6 < w(); i6++) {
            arrayList.add(y(i6));
        }
        return arrayList;
    }

    public final String toString() {
        return E(",");
    }

    public final Iterator v() {
        return this.f11902m.keySet().iterator();
    }

    public final int w() {
        SortedMap sortedMap = this.f11902m;
        if (sortedMap.isEmpty()) {
            return 0;
        }
        return ((Integer) sortedMap.lastKey()).intValue() + 1;
    }

    public final int x() {
        return this.f11902m.size();
    }

    public final InterfaceC1048q y(int i6) {
        InterfaceC1048q interfaceC1048q;
        if (i6 < w()) {
            return (!A(i6) || (interfaceC1048q = (InterfaceC1048q) this.f11902m.get(Integer.valueOf(i6))) == null) ? InterfaceC1048q.f12131b : interfaceC1048q;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    public final void z(int i6, InterfaceC1048q interfaceC1048q) {
        if (i6 > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i6 < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 21);
            sb.append("Out of bounds index: ");
            sb.append(i6);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (interfaceC1048q == null) {
            this.f11902m.remove(Integer.valueOf(i6));
        } else {
            this.f11902m.put(Integer.valueOf(i6), interfaceC1048q);
        }
    }

    public C0955f(List list) {
        this();
        if (list != null) {
            for (int i6 = 0; i6 < list.size(); i6++) {
                z(i6, (InterfaceC1048q) list.get(i6));
            }
        }
    }
}
