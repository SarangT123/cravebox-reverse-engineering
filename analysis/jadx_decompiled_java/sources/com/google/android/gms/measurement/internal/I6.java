package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.C0932c3;
import com.google.android.gms.internal.measurement.C0941d3;
import com.google.android.gms.internal.measurement.C0950e3;
import com.google.android.gms.internal.measurement.C0959f3;
import com.google.android.gms.internal.measurement.C1122z2;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class I6 {

    /* renamed from: a, reason: collision with root package name */
    private String f12436a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f12437b;

    /* renamed from: c, reason: collision with root package name */
    private C0941d3 f12438c;

    /* renamed from: d, reason: collision with root package name */
    private BitSet f12439d;

    /* renamed from: e, reason: collision with root package name */
    private BitSet f12440e;

    /* renamed from: f, reason: collision with root package name */
    private Map f12441f;

    /* renamed from: g, reason: collision with root package name */
    private Map f12442g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ C1159e f12443h;

    /* synthetic */ I6(C1159e c1159e, String str, C0941d3 c0941d3, BitSet bitSet, BitSet bitSet2, Map map, Map map2, byte[] bArr) {
        Objects.requireNonNull(c1159e);
        this.f12443h = c1159e;
        this.f12436a = str;
        this.f12439d = bitSet;
        this.f12440e = bitSet2;
        this.f12441f = map;
        this.f12442g = new C1679a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.f12442g.put(num, arrayList);
        }
        this.f12437b = false;
        this.f12438c = c0941d3;
    }

    final void a(AbstractC1143c abstractC1143c) {
        int iA = abstractC1143c.a();
        if (abstractC1143c.f12745c != null) {
            this.f12440e.set(iA, true);
        }
        Boolean bool = abstractC1143c.f12746d;
        if (bool != null) {
            this.f12439d.set(iA, bool.booleanValue());
        }
        if (abstractC1143c.f12747e != null) {
            Map map = this.f12441f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l6 = (Long) map.get(numValueOf);
            long jLongValue = abstractC1143c.f12747e.longValue() / 1000;
            if (l6 == null || jLongValue > l6.longValue()) {
                this.f12441f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (abstractC1143c.f12748f != null) {
            Map map2 = this.f12442g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f12442g.put(numValueOf2, arrayList);
            }
            if (abstractC1143c.b()) {
                arrayList.clear();
            }
            com.google.android.gms.internal.measurement.B6.a();
            X2 x22 = this.f12443h.f12243a;
            C1221m c1221mW = x22.w();
            String str = this.f12436a;
            C1146c2 c1146c2 = AbstractC1154d2.f12786G0;
            if (c1221mW.H(str, c1146c2) && abstractC1143c.c()) {
                arrayList.clear();
            }
            com.google.android.gms.internal.measurement.B6.a();
            if (!x22.w().H(this.f12436a, c1146c2)) {
                arrayList.add(Long.valueOf(abstractC1143c.f12748f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(abstractC1143c.f12748f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    final com.google.android.gms.internal.measurement.A2 b(int i6) {
        ArrayList arrayList;
        List list;
        C1122z2 c1122z2M = com.google.android.gms.internal.measurement.A2.M();
        c1122z2M.s(i6);
        c1122z2M.w(this.f12437b);
        C0941d3 c0941d3 = this.f12438c;
        if (c0941d3 != null) {
            c1122z2M.v(c0941d3);
        }
        C0932c3 c0932c3N = C0941d3.N();
        c0932c3N.v(u6.Q(this.f12439d));
        c0932c3N.s(u6.Q(this.f12440e));
        Map map = this.f12441f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f12441f.keySet()) {
                int iIntValue = num.intValue();
                Long l6 = (Long) this.f12441f.get(num);
                if (l6 != null) {
                    com.google.android.gms.internal.measurement.J2 j2J = com.google.android.gms.internal.measurement.K2.J();
                    j2J.s(iIntValue);
                    j2J.u(l6.longValue());
                    arrayList2.add((com.google.android.gms.internal.measurement.K2) j2J.p());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            c0932c3N.z(arrayList);
        }
        Map map2 = this.f12442g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f12442g.keySet()) {
                C0950e3 c0950e3K = C0959f3.K();
                c0950e3K.s(num2.intValue());
                List list2 = (List) this.f12442g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    c0950e3K.u(list2);
                }
                arrayList3.add((C0959f3) c0950e3K.p());
            }
            list = arrayList3;
        }
        c0932c3N.B(list);
        c1122z2M.u(c0932c3N);
        return (com.google.android.gms.internal.measurement.A2) c1122z2M.p();
    }

    final /* synthetic */ BitSet c() {
        return this.f12439d;
    }

    /* synthetic */ I6(C1159e c1159e, String str, byte[] bArr) {
        Objects.requireNonNull(c1159e);
        this.f12443h = c1159e;
        this.f12436a = str;
        this.f12437b = true;
        this.f12439d = new BitSet();
        this.f12440e = new BitSet();
        this.f12441f = new C1679a();
        this.f12442g = new C1679a();
    }
}
