package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1304y {

    /* renamed from: f, reason: collision with root package name */
    public static final C1304y f13410f = new C1304y((Boolean) null, 100, (Boolean) null, (String) null);

    /* renamed from: a, reason: collision with root package name */
    private final int f13411a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13412b;

    /* renamed from: c, reason: collision with root package name */
    private final Boolean f13413c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13414d;

    /* renamed from: e, reason: collision with root package name */
    private final EnumMap f13415e;

    C1304y(Boolean bool, int i6, Boolean bool2, String str) {
        EnumMap enumMap = new EnumMap(u2.v.class);
        this.f13415e = enumMap;
        enumMap.put((EnumMap) u2.v.AD_USER_DATA, (u2.v) E3.h(bool));
        this.f13411a = i6;
        this.f13412b = l();
        this.f13413c = bool2;
        this.f13414d = str;
    }

    static C1304y a(u2.u uVar, int i6) {
        EnumMap enumMap = new EnumMap(u2.v.class);
        enumMap.put((EnumMap) u2.v.AD_USER_DATA, (u2.v) uVar);
        return new C1304y(enumMap, -10, (Boolean) null, (String) null);
    }

    public static C1304y g(String str) throws NumberFormatException {
        if (str == null || str.length() <= 0) {
            return f13410f;
        }
        String[] strArrSplit = str.split(":");
        int i6 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(u2.v.class);
        u2.v[] vVarArrE = D3.DMA.e();
        int length = vVarArrE.length;
        int i7 = 1;
        int i8 = 0;
        while (i8 < length) {
            enumMap.put((EnumMap) vVarArrE[i8], (u2.v) E3.j(strArrSplit[i7].charAt(0)));
            i8++;
            i7++;
        }
        return new C1304y(enumMap, i6, (Boolean) null, (String) null);
    }

    public static C1304y h(Bundle bundle, int i6) {
        if (bundle == null) {
            return new C1304y((Boolean) null, i6, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(u2.v.class);
        for (u2.v vVar : D3.DMA.e()) {
            enumMap.put((EnumMap) vVar, (u2.v) E3.g(bundle.getString(vVar.f17469m)));
        }
        return new C1304y(enumMap, i6, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static Boolean i(Bundle bundle) {
        u2.u uVarG;
        if (bundle == null || (uVarG = E3.g(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int iOrdinal = uVarG.ordinal();
        if (iOrdinal == 2) {
            return Boolean.FALSE;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return Boolean.TRUE;
    }

    private final String l() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f13411a);
        for (u2.v vVar : D3.DMA.e()) {
            sb.append(":");
            sb.append(E3.m((u2.u) this.f13415e.get(vVar)));
        }
        return sb.toString();
    }

    public final int b() {
        return this.f13411a;
    }

    public final u2.u c() {
        u2.u uVar = (u2.u) this.f13415e.get(u2.v.AD_USER_DATA);
        return uVar == null ? u2.u.UNINITIALIZED : uVar;
    }

    public final boolean d() {
        Iterator it = this.f13415e.values().iterator();
        while (it.hasNext()) {
            if (((u2.u) it.next()) != u2.u.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final String e() {
        return this.f13412b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1304y)) {
            return false;
        }
        C1304y c1304y = (C1304y) obj;
        if (this.f13412b.equalsIgnoreCase(c1304y.f13412b) && Objects.equals(this.f13413c, c1304y.f13413c)) {
            return Objects.equals(this.f13414d, c1304y.f13414d);
        }
        return false;
    }

    public final Bundle f() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f13415e.entrySet()) {
            String strI = E3.i((u2.u) entry.getValue());
            if (strI != null) {
                bundle.putString(((u2.v) entry.getKey()).f17469m, strI);
            }
        }
        Boolean bool = this.f13413c;
        if (bool != null) {
            bundle.putString("is_dma_region", bool.toString());
        }
        String str = this.f13414d;
        if (str != null) {
            bundle.putString("cps_display_str", str);
        }
        return bundle;
    }

    public final int hashCode() {
        Boolean bool = this.f13413c;
        int i6 = bool == null ? 3 : true != bool.booleanValue() ? 13 : 7;
        String str = this.f13414d;
        return this.f13412b.hashCode() + (i6 * 29) + ((str == null ? 17 : str.hashCode()) * 137);
    }

    public final Boolean j() {
        return this.f13413c;
    }

    public final String k() {
        return this.f13414d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(E3.d(this.f13411a));
        for (u2.v vVar : D3.DMA.e()) {
            sb.append(",");
            sb.append(vVar.f17469m);
            sb.append("=");
            u2.u uVar = (u2.u) this.f13415e.get(vVar);
            if (uVar == null) {
                sb.append("uninitialized");
            } else {
                int iOrdinal = uVar.ordinal();
                if (iOrdinal == 0) {
                    sb.append("uninitialized");
                } else if (iOrdinal == 1) {
                    sb.append("eu_consent_policy");
                } else if (iOrdinal == 2) {
                    sb.append("denied");
                } else if (iOrdinal == 3) {
                    sb.append("granted");
                }
            }
        }
        Boolean bool = this.f13413c;
        if (bool != null) {
            sb.append(",isDmaRegion=");
            sb.append(bool);
        }
        String str = this.f13414d;
        if (str != null) {
            sb.append(",cpsDisplayStr=");
            sb.append(str);
        }
        return sb.toString();
    }

    private C1304y(EnumMap enumMap, int i6, Boolean bool, String str) {
        EnumMap enumMap2 = new EnumMap(u2.v.class);
        this.f13415e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f13411a = i6;
        this.f13412b = l();
        this.f13413c = bool;
        this.f13414d = str;
    }
}
