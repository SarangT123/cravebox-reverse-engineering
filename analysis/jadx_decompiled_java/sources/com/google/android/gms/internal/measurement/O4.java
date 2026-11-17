package com.google.android.gms.internal.measurement;

import com.facebook.react.views.text.TextAttributeProps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class O4 {

    /* renamed from: d, reason: collision with root package name */
    private static final O4 f11652d = new O4(true);

    /* renamed from: a, reason: collision with root package name */
    final M5 f11653a = new I5();

    /* renamed from: b, reason: collision with root package name */
    private boolean f11654b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f11655c;

    private O4() {
    }

    static void c(F4 f42, Z5 z52, int i6, Object obj) {
        if (z52 == Z5.f11819x) {
            InterfaceC1077t5 interfaceC1077t5 = (InterfaceC1077t5) obj;
            AbstractC0934c5.d(interfaceC1077t5);
            f42.i(i6, 3);
            interfaceC1077t5.c(f42);
            f42.i(i6, 4);
            return;
        }
        f42.i(i6, z52.i());
        EnumC0917a6 enumC0917a6 = EnumC0917a6.INT;
        switch (z52.ordinal()) {
            case 0:
                f42.A(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                f42.y(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                f42.z(((Long) obj).longValue());
                break;
            case 3:
                f42.z(((Long) obj).longValue());
                break;
            case 4:
                f42.w(((Integer) obj).intValue());
                break;
            case 5:
                f42.A(((Long) obj).longValue());
                break;
            case 6:
                f42.y(((Integer) obj).intValue());
                break;
            case 7:
                f42.v(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof B4)) {
                    f42.C((String) obj);
                    break;
                } else {
                    f42.r((B4) obj);
                    break;
                }
            case 9:
                ((InterfaceC1077t5) obj).c(f42);
                break;
            case 10:
                f42.u((InterfaceC1077t5) obj);
                break;
            case 11:
                if (!(obj instanceof B4)) {
                    byte[] bArr = (byte[]) obj;
                    f42.s(bArr, 0, bArr.length);
                    break;
                } else {
                    f42.r((B4) obj);
                    break;
                }
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                f42.x(((Integer) obj).intValue());
                break;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                if (!(obj instanceof X4)) {
                    f42.w(((Integer) obj).intValue());
                    break;
                } else {
                    f42.w(((X4) obj).a());
                    break;
                }
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                f42.y(((Integer) obj).intValue());
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                f42.A(((Long) obj).longValue());
                break;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                f42.x((iIntValue >> 31) ^ (iIntValue + iIntValue));
                break;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                f42.z((jLongValue >> 63) ^ (jLongValue + jLongValue));
                break;
        }
    }

    static int d(Z5 z52, int i6, Object obj) {
        int iE = F4.E(i6 << 3);
        if (z52 == Z5.f11819x) {
            AbstractC0934c5.d((InterfaceC1077t5) obj);
            iE += iE;
        }
        return iE + e(z52, obj);
    }

    static int e(Z5 z52, Object obj) {
        int iE;
        int iE2;
        Z5 z53 = Z5.f11810o;
        EnumC0917a6 enumC0917a6 = EnumC0917a6.INT;
        switch (z52.ordinal()) {
            case 0:
                ((Double) obj).getClass();
                int i6 = F4.f11486d;
                return 8;
            case 1:
                ((Float) obj).getClass();
                int i7 = F4.f11486d;
                return 4;
            case 2:
                return F4.a(((Long) obj).longValue());
            case 3:
                return F4.a(((Long) obj).longValue());
            case 4:
                return F4.a(((Integer) obj).intValue());
            case 5:
                ((Long) obj).getClass();
                int i8 = F4.f11486d;
                return 8;
            case 6:
                ((Integer) obj).getClass();
                int i9 = F4.f11486d;
                return 4;
            case 7:
                ((Boolean) obj).getClass();
                int i10 = F4.f11486d;
                return 1;
            case 8:
                if (!(obj instanceof B4)) {
                    return F4.b((String) obj);
                }
                int i11 = F4.f11486d;
                iE = ((B4) obj).e();
                iE2 = F4.E(iE);
                break;
            case 9:
                return ((InterfaceC1077t5) obj).a();
            case 10:
                return F4.c((InterfaceC1077t5) obj);
            case 11:
                if (!(obj instanceof B4)) {
                    int i12 = F4.f11486d;
                    iE = ((byte[]) obj).length;
                    iE2 = F4.E(iE);
                    break;
                } else {
                    int i13 = F4.f11486d;
                    iE = ((B4) obj).e();
                    iE2 = F4.E(iE);
                    break;
                }
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                return F4.E(((Integer) obj).intValue());
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                return obj instanceof X4 ? F4.a(((X4) obj).a()) : F4.a(((Integer) obj).intValue());
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                ((Integer) obj).getClass();
                int i14 = F4.f11486d;
                return 4;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                ((Long) obj).getClass();
                int i15 = F4.f11486d;
                return 8;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                return F4.E((iIntValue >> 31) ^ (iIntValue + iIntValue));
            case 17:
                long jLongValue = ((Long) obj).longValue();
                return F4.a((jLongValue >> 63) ^ (jLongValue + jLongValue));
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
        return iE2 + iE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final void f(com.google.android.gms.internal.measurement.N4 r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.measurement.Z5 r0 = r2.b()
            byte[] r1 = com.google.android.gms.internal.measurement.AbstractC0934c5.f11869b
            r3.getClass()
            com.google.android.gms.internal.measurement.Z5 r1 = com.google.android.gms.internal.measurement.Z5.f11810o
            com.google.android.gms.internal.measurement.a6 r1 = com.google.android.gms.internal.measurement.EnumC0917a6.INT
            com.google.android.gms.internal.measurement.a6 r0 = r0.e()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L3f;
                case 1: goto L3c;
                case 2: goto L39;
                case 3: goto L36;
                case 4: goto L33;
                case 5: goto L30;
                case 6: goto L27;
                case 7: goto L1e;
                case 8: goto L19;
                default: goto L18;
            }
        L18:
            goto L44
        L19:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.InterfaceC1077t5
            if (r0 == 0) goto L44
            return
        L1e:
            boolean r0 = r3 instanceof java.lang.Integer
            if (r0 != 0) goto L26
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.X4
            if (r0 == 0) goto L44
        L26:
            return
        L27:
            boolean r0 = r3 instanceof com.google.android.gms.internal.measurement.B4
            if (r0 != 0) goto L2f
            boolean r0 = r3 instanceof byte[]
            if (r0 == 0) goto L44
        L2f:
            return
        L30:
            boolean r0 = r3 instanceof java.lang.String
            goto L41
        L33:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L41
        L36:
            boolean r0 = r3 instanceof java.lang.Double
            goto L41
        L39:
            boolean r0 = r3 instanceof java.lang.Float
            goto L41
        L3c:
            boolean r0 = r3 instanceof java.lang.Long
            goto L41
        L3f:
            boolean r0 = r3 instanceof java.lang.Integer
        L41:
            if (r0 == 0) goto L44
            return
        L44:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r2.a()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.measurement.Z5 r2 = r2.b()
            com.google.android.gms.internal.measurement.a6 r2 = r2.e()
            java.lang.Class r3 = r3.getClass()
            java.lang.String r3 = r3.getName()
            java.lang.Object[] r2 = new java.lang.Object[]{r1, r2, r3}
            java.lang.String r3 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r2 = java.lang.String.format(r3, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.O4.f(com.google.android.gms.internal.measurement.N4, java.lang.Object):void");
    }

    public final void a() {
        if (this.f11654b) {
            return;
        }
        M5 m52 = this.f11653a;
        int iC = m52.c();
        for (int i6 = 0; i6 < iC; i6++) {
            Object value = m52.d(i6).getValue();
            if (value instanceof V4) {
                ((V4) value).n();
            }
        }
        Iterator it = m52.e().iterator();
        while (it.hasNext()) {
            Object value2 = ((Map.Entry) it.next()).getValue();
            if (value2 instanceof V4) {
                ((V4) value2).n();
            }
        }
        m52.a();
        this.f11654b = true;
    }

    public final void b(N4 n42, Object obj) {
        if (!n42.d()) {
            f(n42, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            List list = (List) obj;
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i6 = 0; i6 < size; i6++) {
                Object obj2 = list.get(i6);
                f(n42, obj2);
                arrayList.add(obj2);
            }
            obj = arrayList;
        }
        this.f11653a.put(n42, obj);
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        O4 o42 = new O4();
        M5 m52 = this.f11653a;
        int iC = m52.c();
        for (int i6 = 0; i6 < iC; i6++) {
            Map.Entry entryD = m52.d(i6);
            androidx.appcompat.app.y.a(((J5) entryD).e());
            o42.b(null, entryD.getValue());
        }
        for (Map.Entry entry : m52.e()) {
            androidx.appcompat.app.y.a(entry.getKey());
            o42.b(null, entry.getValue());
        }
        o42.f11655c = this.f11655c;
        return o42;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof O4) {
            return this.f11653a.equals(((O4) obj).f11653a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f11653a.hashCode();
    }

    private O4(boolean z6) {
        a();
        a();
    }
}
