package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class J5 implements Map.Entry, Comparable {

    /* renamed from: m, reason: collision with root package name */
    private final Comparable f11530m;

    /* renamed from: n, reason: collision with root package name */
    private Object f11531n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ M5 f11532o;

    J5(M5 m52, Comparable comparable, Object obj) {
        Objects.requireNonNull(m52);
        this.f11532o = m52;
        this.f11530m = comparable;
        this.f11531n = obj;
    }

    private static final boolean i(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f11530m.compareTo(((J5) obj).f11530m);
    }

    public final Comparable e() {
        return this.f11530m;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return i(this.f11530m, entry.getKey()) && i(this.f11531n, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f11530m;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f11531n;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f11530m;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f11531n;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f11532o.h();
        Object obj2 = this.f11531n;
        this.f11531n = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f11530m);
        String strValueOf2 = String.valueOf(this.f11531n);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
