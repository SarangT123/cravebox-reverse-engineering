package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0919b {

    /* renamed from: d, reason: collision with root package name */
    private static final D2.k f11848d = D2.k.v("_syn", "_err", "_el");

    /* renamed from: a, reason: collision with root package name */
    private String f11849a;

    /* renamed from: b, reason: collision with root package name */
    private final long f11850b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f11851c;

    public C0919b(String str, long j6, Map map) {
        this.f11849a = str;
        this.f11850b = j6;
        HashMap map2 = new HashMap();
        this.f11851c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public static Object h(String str, Object obj, Object obj2) {
        if (f11848d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    public final long a() {
        return this.f11850b;
    }

    public final String b() {
        return this.f11849a;
    }

    public final void c(String str) {
        this.f11849a = str;
    }

    public final void d(String str, Object obj) {
        if (obj == null) {
            this.f11851c.remove(str);
        } else {
            Map map = this.f11851c;
            map.put(str, h(str, map.get(str), obj));
        }
    }

    public final Object e(String str) {
        Map map = this.f11851c;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0919b)) {
            return false;
        }
        C0919b c0919b = (C0919b) obj;
        if (this.f11850b == c0919b.f11850b && this.f11849a.equals(c0919b.f11849a)) {
            return this.f11851c.equals(c0919b.f11851c);
        }
        return false;
    }

    public final Map f() {
        return this.f11851c;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final C0919b clone() {
        return new C0919b(this.f11849a, this.f11850b, new HashMap(this.f11851c));
    }

    public final int hashCode() {
        int iHashCode = this.f11849a.hashCode() * 31;
        long j6 = this.f11850b;
        return ((iHashCode + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.f11851c.hashCode();
    }

    public final String toString() {
        String str = this.f11849a;
        String string = this.f11851c.toString();
        int length = String.valueOf(str).length();
        long j6 = this.f11850b;
        StringBuilder sb = new StringBuilder(length + 25 + String.valueOf(j6).length() + 9 + string.length() + 1);
        sb.append("Event{name='");
        sb.append(str);
        sb.append("', timestamp=");
        sb.append(j6);
        sb.append(", params=");
        sb.append(string);
        sb.append("}");
        return sb.toString();
    }
}
