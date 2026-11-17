package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class E3 {

    /* renamed from: c, reason: collision with root package name */
    public static final E3 f12370c = new E3(null, null, 100);

    /* renamed from: a, reason: collision with root package name */
    private final EnumMap f12371a;

    /* renamed from: b, reason: collision with root package name */
    private final int f12372b;

    public E3(Boolean bool, Boolean bool2, int i6) {
        EnumMap enumMap = new EnumMap(u2.v.class);
        this.f12371a = enumMap;
        enumMap.put((EnumMap) u2.v.AD_STORAGE, (u2.v) h(null));
        enumMap.put((EnumMap) u2.v.ANALYTICS_STORAGE, (u2.v) h(null));
        this.f12372b = i6;
    }

    public static E3 a(u2.u uVar, u2.u uVar2, int i6) {
        EnumMap enumMap = new EnumMap(u2.v.class);
        enumMap.put((EnumMap) u2.v.AD_STORAGE, (u2.v) uVar);
        enumMap.put((EnumMap) u2.v.ANALYTICS_STORAGE, (u2.v) uVar2);
        return new E3(enumMap, -10);
    }

    static String d(int i6) {
        return i6 != -30 ? i6 != -20 ? i6 != -10 ? i6 != 0 ? i6 != 30 ? i6 != 90 ? i6 != 100 ? "OTHER" : "UNKNOWN" : "REMOTE_CONFIG" : "1P_INIT" : "1P_API" : "MANIFEST" : "API" : "TCF";
    }

    public static E3 e(Bundle bundle, int i6) {
        if (bundle == null) {
            return new E3(null, null, i6);
        }
        EnumMap enumMap = new EnumMap(u2.v.class);
        for (u2.v vVar : D3.STORAGE.i()) {
            enumMap.put((EnumMap) vVar, (u2.v) g(bundle.getString(vVar.f17469m)));
        }
        return new E3(enumMap, i6);
    }

    public static E3 f(String str, int i6) {
        EnumMap enumMap = new EnumMap(u2.v.class);
        u2.v[] vVarArrE = D3.STORAGE.e();
        for (int i7 = 0; i7 < vVarArrE.length; i7++) {
            String str2 = str == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : str;
            u2.v vVar = vVarArrE[i7];
            int i8 = i7 + 2;
            if (i8 < str2.length()) {
                enumMap.put((EnumMap) vVar, (u2.v) j(str2.charAt(i8)));
            } else {
                enumMap.put((EnumMap) vVar, (u2.v) u2.u.UNINITIALIZED);
            }
        }
        return new E3(enumMap, i6);
    }

    static u2.u g(String str) {
        return str == null ? u2.u.UNINITIALIZED : str.equals("granted") ? u2.u.GRANTED : str.equals("denied") ? u2.u.DENIED : u2.u.UNINITIALIZED;
    }

    static u2.u h(Boolean bool) {
        return bool == null ? u2.u.UNINITIALIZED : bool.booleanValue() ? u2.u.GRANTED : u2.u.DENIED;
    }

    static String i(u2.u uVar) {
        int iOrdinal = uVar.ordinal();
        if (iOrdinal == 2) {
            return "denied";
        }
        if (iOrdinal != 3) {
            return null;
        }
        return "granted";
    }

    static u2.u j(char c6) {
        return c6 != '+' ? c6 != '0' ? c6 != '1' ? u2.u.UNINITIALIZED : u2.u.GRANTED : u2.u.DENIED : u2.u.POLICY;
    }

    static char m(u2.u uVar) {
        if (uVar == null) {
            return '-';
        }
        int iOrdinal = uVar.ordinal();
        if (iOrdinal == 1) {
            return '+';
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? '-' : '1';
        }
        return '0';
    }

    public static boolean u(int i6, int i7) {
        int i8 = -30;
        if (i6 == -20) {
            if (i7 == -30) {
                return true;
            }
            i6 = -20;
        }
        if (i6 != -30) {
            i8 = i6;
        } else if (i7 == -20) {
            return true;
        }
        return i8 == i7 || i6 < i7;
    }

    public final int b() {
        return this.f12372b;
    }

    public final boolean c() {
        Iterator it = this.f12371a.values().iterator();
        while (it.hasNext()) {
            if (((u2.u) it.next()) != u2.u.UNINITIALIZED) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof E3)) {
            return false;
        }
        E3 e32 = (E3) obj;
        for (u2.v vVar : D3.STORAGE.i()) {
            if (this.f12371a.get(vVar) != e32.f12371a.get(vVar)) {
                return false;
            }
        }
        return this.f12372b == e32.f12372b;
    }

    public final int hashCode() {
        Iterator it = this.f12371a.values().iterator();
        int iHashCode = this.f12372b * 17;
        while (it.hasNext()) {
            iHashCode = (iHashCode * 31) + ((u2.u) it.next()).hashCode();
        }
        return iHashCode;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String k() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "G1"
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.D3 r1 = com.google.android.gms.measurement.internal.D3.STORAGE
            u2.v[] r1 = r1.e()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L3a
            r4 = r1[r3]
            java.util.EnumMap r5 = r7.f12371a
            java.lang.Object r4 = r5.get(r4)
            u2.u r4 = (u2.u) r4
            r5 = 45
            if (r4 == 0) goto L34
            int r4 = r4.ordinal()
            if (r4 == 0) goto L34
            r6 = 1
            if (r4 == r6) goto L32
            r6 = 2
            if (r4 == r6) goto L2f
            r6 = 3
            if (r4 == r6) goto L32
            goto L34
        L2f:
            r5 = 48
            goto L34
        L32:
            r5 = 49
        L34:
            r0.append(r5)
            int r3 = r3 + 1
            goto Lf
        L3a:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.E3.k():java.lang.String");
    }

    public final String l() {
        StringBuilder sb = new StringBuilder("G1");
        for (u2.v vVar : D3.STORAGE.e()) {
            sb.append(m((u2.u) this.f12371a.get(vVar)));
        }
        return sb.toString();
    }

    public final Bundle n() {
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this.f12371a.entrySet()) {
            String strI = i((u2.u) entry.getValue());
            if (strI != null) {
                bundle.putString(((u2.v) entry.getKey()).f17469m, strI);
            }
        }
        return bundle;
    }

    public final boolean o(u2.v vVar) {
        return ((u2.u) this.f12371a.get(vVar)) != u2.u.DENIED;
    }

    public final u2.u p() {
        u2.u uVar = (u2.u) this.f12371a.get(u2.v.AD_STORAGE);
        return uVar == null ? u2.u.UNINITIALIZED : uVar;
    }

    public final u2.u q() {
        u2.u uVar = (u2.u) this.f12371a.get(u2.v.ANALYTICS_STORAGE);
        return uVar == null ? u2.u.UNINITIALIZED : uVar;
    }

    public final boolean r(E3 e32) {
        EnumMap enumMap = this.f12371a;
        for (u2.v vVar : (u2.v[]) enumMap.keySet().toArray(new u2.v[0])) {
            u2.u uVar = (u2.u) enumMap.get(vVar);
            u2.u uVar2 = (u2.u) e32.f12371a.get(vVar);
            u2.u uVar3 = u2.u.DENIED;
            if (uVar == uVar3 && uVar2 != uVar3) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.E3 s(com.google.android.gms.measurement.internal.E3 r9) {
        /*
            r8 = this;
            java.util.EnumMap r0 = new java.util.EnumMap
            java.lang.Class<u2.v> r1 = u2.v.class
            r0.<init>(r1)
            com.google.android.gms.measurement.internal.D3 r1 = com.google.android.gms.measurement.internal.D3.STORAGE
            u2.v[] r1 = r1.i()
            int r2 = r1.length
            r3 = 0
        Lf:
            if (r3 >= r2) goto L4a
            r4 = r1[r3]
            java.util.EnumMap r5 = r8.f12371a
            java.lang.Object r5 = r5.get(r4)
            u2.u r5 = (u2.u) r5
            java.util.EnumMap r6 = r9.f12371a
            java.lang.Object r6 = r6.get(r4)
            u2.u r6 = (u2.u) r6
            if (r5 != 0) goto L26
            goto L33
        L26:
            if (r6 == 0) goto L42
            u2.u r7 = u2.u.UNINITIALIZED
            if (r5 != r7) goto L2d
            goto L33
        L2d:
            if (r6 == r7) goto L42
            u2.u r7 = u2.u.POLICY
            if (r5 != r7) goto L35
        L33:
            r5 = r6
            goto L42
        L35:
            if (r6 == r7) goto L42
            u2.u r7 = u2.u.DENIED
            if (r5 == r7) goto L41
            if (r6 != r7) goto L3e
            goto L41
        L3e:
            u2.u r5 = u2.u.GRANTED
            goto L42
        L41:
            r5 = r7
        L42:
            if (r5 == 0) goto L47
            r0.put(r4, r5)
        L47:
            int r3 = r3 + 1
            goto Lf
        L4a:
            com.google.android.gms.measurement.internal.E3 r9 = new com.google.android.gms.measurement.internal.E3
            r1 = 100
            r9.<init>(r0, r1)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.E3.s(com.google.android.gms.measurement.internal.E3):com.google.android.gms.measurement.internal.E3");
    }

    public final E3 t(E3 e32) {
        EnumMap enumMap = new EnumMap(u2.v.class);
        for (u2.v vVar : D3.STORAGE.i()) {
            u2.u uVar = (u2.u) this.f12371a.get(vVar);
            if (uVar == u2.u.UNINITIALIZED) {
                uVar = (u2.u) e32.f12371a.get(vVar);
            }
            if (uVar != null) {
                enumMap.put((EnumMap) vVar, (u2.v) uVar);
            }
        }
        return new E3(enumMap, this.f12372b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("source=");
        sb.append(d(this.f12372b));
        for (u2.v vVar : D3.STORAGE.i()) {
            sb.append(",");
            sb.append(vVar.f17469m);
            sb.append("=");
            u2.u uVar = (u2.u) this.f12371a.get(vVar);
            if (uVar == null) {
                uVar = u2.u.UNINITIALIZED;
            }
            sb.append(uVar);
        }
        return sb.toString();
    }

    private E3(EnumMap enumMap, int i6) {
        EnumMap enumMap2 = new EnumMap(u2.v.class);
        this.f12371a = enumMap2;
        enumMap2.putAll(enumMap);
        this.f12372b = i6;
    }
}
