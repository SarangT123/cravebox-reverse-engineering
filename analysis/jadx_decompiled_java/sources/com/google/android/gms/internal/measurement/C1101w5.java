package com.google.android.gms.internal.measurement;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.views.text.TextAttributeProps;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.w5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1101w5 implements E5 {

    /* renamed from: l, reason: collision with root package name */
    private static final int[] f12197l = new int[0];

    /* renamed from: m, reason: collision with root package name */
    private static final Unsafe f12198m = V5.v();

    /* renamed from: a, reason: collision with root package name */
    private final int[] f12199a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f12200b;

    /* renamed from: c, reason: collision with root package name */
    private final int f12201c;

    /* renamed from: d, reason: collision with root package name */
    private final int f12202d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1077t5 f12203e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f12204f = false;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f12205g;

    /* renamed from: h, reason: collision with root package name */
    private final int f12206h;

    /* renamed from: i, reason: collision with root package name */
    private final int f12207i;

    /* renamed from: j, reason: collision with root package name */
    private final O5 f12208j;

    /* renamed from: k, reason: collision with root package name */
    private final K4 f12209k;

    private C1101w5(int[] iArr, Object[] objArr, int i6, int i7, InterfaceC1077t5 interfaceC1077t5, boolean z6, int[] iArr2, int i8, int i9, C1117y5 c1117y5, C0952e5 c0952e5, O5 o52, K4 k42, C1038o5 c1038o5) {
        this.f12199a = iArr;
        this.f12200b = objArr;
        this.f12201c = i6;
        this.f12202d = i7;
        this.f12205g = iArr2;
        this.f12206h = i8;
        this.f12207i = i9;
        this.f12208j = o52;
        this.f12209k = k42;
        this.f12203e = interfaceC1077t5;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static com.google.android.gms.internal.measurement.C1101w5 B(java.lang.Class r32, com.google.android.gms.internal.measurement.InterfaceC1054q5 r33, com.google.android.gms.internal.measurement.C1117y5 r34, com.google.android.gms.internal.measurement.C0952e5 r35, com.google.android.gms.internal.measurement.O5 r36, com.google.android.gms.internal.measurement.K4 r37, com.google.android.gms.internal.measurement.C1038o5 r38) {
        /*
            Method dump skipped, instructions count: 1047
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C1101w5.B(java.lang.Class, com.google.android.gms.internal.measurement.q5, com.google.android.gms.internal.measurement.y5, com.google.android.gms.internal.measurement.e5, com.google.android.gms.internal.measurement.O5, com.google.android.gms.internal.measurement.K4, com.google.android.gms.internal.measurement.o5):com.google.android.gms.internal.measurement.w5");
    }

    private static Field C(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e6) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(string).length());
            sb.append("Field ");
            sb.append(str);
            sb.append(" for ");
            sb.append(name);
            sb.append(" not found. Known fields are ");
            sb.append(string);
            throw new RuntimeException(sb.toString(), e6);
        }
    }

    private final void D(Object obj, Object obj2, int i6) {
        if (s(obj2, i6)) {
            int iN = N(i6) & 1048575;
            Unsafe unsafe = f12198m;
            long j6 = iN;
            Object object = unsafe.getObject(obj2, j6);
            if (object == null) {
                int i7 = this.f12199a[i6];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i7);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            E5 e5F = F(i6);
            if (!s(obj, i6)) {
                if (j(object)) {
                    Object objA = e5F.a();
                    e5F.c(objA, object);
                    unsafe.putObject(obj, j6, objA);
                } else {
                    unsafe.putObject(obj, j6, object);
                }
                t(obj, i6);
                return;
            }
            Object object2 = unsafe.getObject(obj, j6);
            if (!j(object2)) {
                Object objA2 = e5F.a();
                e5F.c(objA2, object2);
                unsafe.putObject(obj, j6, objA2);
                object2 = objA2;
            }
            e5F.c(object2, object);
        }
    }

    private final void E(Object obj, Object obj2, int i6) {
        int[] iArr = this.f12199a;
        int i7 = iArr[i6];
        if (u(obj2, i7, i6)) {
            int iN = N(i6) & 1048575;
            Unsafe unsafe = f12198m;
            long j6 = iN;
            Object object = unsafe.getObject(obj2, j6);
            if (object == null) {
                int i8 = iArr[i6];
                String string = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 38 + string.length());
                sb.append("Source subfield ");
                sb.append(i8);
                sb.append(" is present but null: ");
                sb.append(string);
                throw new IllegalStateException(sb.toString());
            }
            E5 e5F = F(i6);
            if (!u(obj, i7, i6)) {
                if (j(object)) {
                    Object objA = e5F.a();
                    e5F.c(objA, object);
                    unsafe.putObject(obj, j6, objA);
                } else {
                    unsafe.putObject(obj, j6, object);
                }
                v(obj, i7, i6);
                return;
            }
            Object object2 = unsafe.getObject(obj, j6);
            if (!j(object2)) {
                Object objA2 = e5F.a();
                e5F.c(objA2, object2);
                unsafe.putObject(obj, j6, objA2);
                object2 = objA2;
            }
            e5F.c(object2, object);
        }
    }

    private final E5 F(int i6) {
        Object[] objArr = this.f12200b;
        int i7 = i6 / 3;
        int i8 = i7 + i7;
        E5 e52 = (E5) objArr[i8];
        if (e52 != null) {
            return e52;
        }
        E5 e5B = B5.a().b((Class) objArr[i8 + 1]);
        objArr[i8] = e5B;
        return e5B;
    }

    private final Object G(int i6) {
        int i7 = i6 / 3;
        return this.f12200b[i7 + i7];
    }

    private final Y4 H(int i6) {
        int i7 = i6 / 3;
        return (Y4) this.f12200b[i7 + i7 + 1];
    }

    private final Object I(Object obj, int i6) {
        E5 e5F = F(i6);
        int iN = N(i6) & 1048575;
        if (!s(obj, i6)) {
            return e5F.a();
        }
        Object object = f12198m.getObject(obj, iN);
        if (j(object)) {
            return object;
        }
        Object objA = e5F.a();
        if (object != null) {
            e5F.c(objA, object);
        }
        return objA;
    }

    private final void J(Object obj, int i6, Object obj2) {
        f12198m.putObject(obj, N(i6) & 1048575, obj2);
        t(obj, i6);
    }

    private final Object K(Object obj, int i6, int i7) {
        E5 e5F = F(i7);
        if (!u(obj, i6, i7)) {
            return e5F.a();
        }
        Object object = f12198m.getObject(obj, N(i7) & 1048575);
        if (j(object)) {
            return object;
        }
        Object objA = e5F.a();
        if (object != null) {
            e5F.c(objA, object);
        }
        return objA;
    }

    private final void L(Object obj, int i6, int i7, Object obj2) {
        f12198m.putObject(obj, N(i7) & 1048575, obj2);
        v(obj, i6, i7);
    }

    private static boolean M(Object obj, int i6, E5 e52) {
        return e52.e(V5.s(obj, i6 & 1048575));
    }

    private final int N(int i6) {
        return this.f12199a[i6 + 1];
    }

    private final int O(int i6) {
        return this.f12199a[i6 + 2];
    }

    private static int P(int i6) {
        return (i6 >>> 20) & 255;
    }

    private static boolean j(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof V4) {
            return ((V4) obj).j();
        }
        return true;
    }

    private static void k(Object obj) {
        if (!j(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private static double l(Object obj, long j6) {
        return ((Double) V5.s(obj, j6)).doubleValue();
    }

    private static float m(Object obj, long j6) {
        return ((Float) V5.s(obj, j6)).floatValue();
    }

    private static int n(Object obj, long j6) {
        return ((Integer) V5.s(obj, j6)).intValue();
    }

    private static long o(Object obj, long j6) {
        return ((Long) V5.s(obj, j6)).longValue();
    }

    private static boolean p(Object obj, long j6) {
        return ((Boolean) V5.s(obj, j6)).booleanValue();
    }

    private final boolean q(Object obj, Object obj2, int i6) {
        return s(obj, i6) == s(obj2, i6);
    }

    private final boolean r(Object obj, int i6, int i7, int i8, int i9) {
        return i7 == 1048575 ? s(obj, i6) : (i8 & i9) != 0;
    }

    private final boolean s(Object obj, int i6) {
        int iO = O(i6);
        long j6 = iO & 1048575;
        if (j6 != 1048575) {
            return (V5.i(obj, j6) & (1 << (iO >>> 20))) != 0;
        }
        int iN = N(i6);
        long j7 = iN & 1048575;
        switch (P(iN)) {
            case 0:
                return Double.doubleToRawLongBits(V5.q(obj, j7)) != 0;
            case 1:
                return Float.floatToRawIntBits(V5.o(obj, j7)) != 0;
            case 2:
                return V5.k(obj, j7) != 0;
            case 3:
                return V5.k(obj, j7) != 0;
            case 4:
                return V5.i(obj, j7) != 0;
            case 5:
                return V5.k(obj, j7) != 0;
            case 6:
                return V5.i(obj, j7) != 0;
            case 7:
                return V5.m(obj, j7);
            case 8:
                Object objS = V5.s(obj, j7);
                if (objS instanceof String) {
                    return !((String) objS).isEmpty();
                }
                if (objS instanceof B4) {
                    return !B4.f11440n.equals(objS);
                }
                throw new IllegalArgumentException();
            case 9:
                return V5.s(obj, j7) != null;
            case 10:
                return !B4.f11440n.equals(V5.s(obj, j7));
            case 11:
                return V5.i(obj, j7) != 0;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                return V5.i(obj, j7) != 0;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                return V5.i(obj, j7) != 0;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                return V5.k(obj, j7) != 0;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                return V5.i(obj, j7) != 0;
            case 16:
                return V5.k(obj, j7) != 0;
            case 17:
                return V5.s(obj, j7) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final void t(Object obj, int i6) {
        int iO = O(i6);
        long j6 = 1048575 & iO;
        if (j6 == 1048575) {
            return;
        }
        V5.j(obj, j6, (1 << (iO >>> 20)) | V5.i(obj, j6));
    }

    private final boolean u(Object obj, int i6, int i7) {
        return V5.i(obj, (long) (O(i7) & 1048575)) == i6;
    }

    private final void v(Object obj, int i6, int i7) {
        V5.j(obj, O(i7) & 1048575, i6);
    }

    private final int w(int i6, int i7) {
        int[] iArr = this.f12199a;
        int length = (iArr.length / 3) - 1;
        while (i7 <= length) {
            int i8 = (length + i7) >>> 1;
            int i9 = i8 * 3;
            int i10 = iArr[i9];
            if (i6 == i10) {
                return i9;
            }
            if (i6 < i10) {
                length = i8 - 1;
            } else {
                i7 = i8 + 1;
            }
        }
        return -1;
    }

    private static final int x(byte[] bArr, int i6, int i7, Z5 z52, Class cls, C1053q4 c1053q4) {
        Z5 z53 = Z5.f11810o;
        switch (z52.ordinal()) {
            case 0:
                int i8 = i6 + 8;
                c1053q4.f12145c = Double.valueOf(Double.longBitsToDouble(AbstractC1060r4.e(bArr, i6)));
                return i8;
            case 1:
                int i9 = i6 + 4;
                c1053q4.f12145c = Float.valueOf(Float.intBitsToFloat(AbstractC1060r4.d(bArr, i6)));
                return i9;
            case 2:
            case 3:
                int iC = AbstractC1060r4.c(bArr, i6, c1053q4);
                c1053q4.f12145c = Long.valueOf(c1053q4.f12144b);
                return iC;
            case 4:
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                int iA = AbstractC1060r4.a(bArr, i6, c1053q4);
                c1053q4.f12145c = Integer.valueOf(c1053q4.f12143a);
                return iA;
            case 5:
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                int i10 = i6 + 8;
                c1053q4.f12145c = Long.valueOf(AbstractC1060r4.e(bArr, i6));
                return i10;
            case 6:
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                int i11 = i6 + 4;
                c1053q4.f12145c = Integer.valueOf(AbstractC1060r4.d(bArr, i6));
                return i11;
            case 7:
                int iC2 = AbstractC1060r4.c(bArr, i6, c1053q4);
                c1053q4.f12145c = Boolean.valueOf(c1053q4.f12144b != 0);
                return iC2;
            case 8:
                return AbstractC1060r4.f(bArr, i6, c1053q4);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return AbstractC1060r4.h(B5.a().b(cls), bArr, i6, i7, c1053q4);
            case 11:
                return AbstractC1060r4.g(bArr, i6, c1053q4);
            case 16:
                int iA2 = AbstractC1060r4.a(bArr, i6, c1053q4);
                c1053q4.f12145c = Integer.valueOf(D4.a(c1053q4.f12143a));
                return iA2;
            case 17:
                int iC3 = AbstractC1060r4.c(bArr, i6, c1053q4);
                c1053q4.f12145c = Long.valueOf(D4.b(c1053q4.f12144b));
                return iC3;
        }
    }

    private static final void y(int i6, Object obj, InterfaceC0926b6 interfaceC0926b6) {
        if (obj instanceof String) {
            interfaceC0926b6.u(i6, (String) obj);
        } else {
            interfaceC0926b6.a(i6, (B4) obj);
        }
    }

    static P5 z(Object obj) {
        V4 v42 = (V4) obj;
        P5 p52 = v42.zzc;
        if (p52 != P5.a()) {
            return p52;
        }
        P5 p5B = P5.b();
        v42.zzc = p5B;
        return p5B;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    final int A(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.measurement.C1053q4 r41) {
        /*
            Method dump skipped, instructions count: 3962
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C1101w5.A(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.q4):int");
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final Object a() {
        return ((V4) this.f12203e).l();
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01df  */
    @Override // com.google.android.gms.internal.measurement.E5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int b(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 1900
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C1101w5.b(java.lang.Object):int");
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final void c(Object obj, Object obj2) {
        k(obj);
        obj2.getClass();
        int i6 = 0;
        while (true) {
            int[] iArr = this.f12199a;
            if (i6 >= iArr.length) {
                G5.d(this.f12208j, obj, obj2);
                if (this.f12204f) {
                    G5.c(this.f12209k, obj, obj2);
                    return;
                }
                return;
            }
            int iN = N(i6);
            int i7 = 1048575 & iN;
            int iP = P(iN);
            int i8 = iArr[i6];
            long j6 = i7;
            switch (iP) {
                case 0:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.r(obj, j6, V5.q(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 1:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.p(obj, j6, V5.o(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 2:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.l(obj, j6, V5.k(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 3:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.l(obj, j6, V5.k(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 4:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.j(obj, j6, V5.i(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 5:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.l(obj, j6, V5.k(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 6:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.j(obj, j6, V5.i(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 7:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.n(obj, j6, V5.m(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 8:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.t(obj, j6, V5.s(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 9:
                    D(obj, obj2, i6);
                    break;
                case 10:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.t(obj, j6, V5.s(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 11:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.j(obj, j6, V5.i(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.j(obj, j6, V5.i(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.j(obj, j6, V5.i(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.l(obj, j6, V5.k(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.j(obj, j6, V5.i(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 16:
                    if (!s(obj2, i6)) {
                        break;
                    } else {
                        V5.l(obj, j6, V5.k(obj2, j6));
                        t(obj, i6);
                        break;
                    }
                case 17:
                    D(obj, obj2, i6);
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                case 29:
                case 30:
                case 31:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    InterfaceC0925b5 interfaceC0925b5S = (InterfaceC0925b5) V5.s(obj, j6);
                    InterfaceC0925b5 interfaceC0925b5 = (InterfaceC0925b5) V5.s(obj2, j6);
                    int size = interfaceC0925b5S.size();
                    int size2 = interfaceC0925b5.size();
                    if (size > 0 && size2 > 0) {
                        if (!interfaceC0925b5S.a()) {
                            interfaceC0925b5S = interfaceC0925b5S.s(size2 + size);
                        }
                        interfaceC0925b5S.addAll(interfaceC0925b5);
                    }
                    if (size > 0) {
                        interfaceC0925b5 = interfaceC0925b5S;
                    }
                    V5.t(obj, j6, interfaceC0925b5);
                    break;
                case 50:
                    int i9 = G5.f11503b;
                    V5.t(obj, j6, C1038o5.a(V5.s(obj, j6), V5.s(obj2, j6)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (!u(obj2, i8, i6)) {
                        break;
                    } else {
                        V5.t(obj, j6, V5.s(obj2, j6));
                        v(obj, i8, i6);
                        break;
                    }
                case 60:
                    E(obj, obj2, i6);
                    break;
                case 61:
                case 62:
                case 63:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                case 65:
                case 66:
                case 67:
                    if (!u(obj2, i8, i6)) {
                        break;
                    } else {
                        V5.t(obj, j6, V5.s(obj2, j6));
                        v(obj, i8, i6);
                        break;
                    }
                case 68:
                    E(obj, obj2, i6);
                    break;
            }
            i6 += 3;
        }
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final int d(Object obj) {
        int i6;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i7;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            int[] iArr = this.f12199a;
            if (i8 >= iArr.length) {
                int iHashCode = (i9 * 53) + ((V4) obj).zzc.hashCode();
                if (!this.f12204f) {
                    return iHashCode;
                }
                androidx.appcompat.app.y.a(obj);
                throw null;
            }
            int iN = N(i8);
            int i10 = 1048575 & iN;
            int iP = P(iN);
            int i11 = iArr[i8];
            long j6 = i10;
            int iHashCode2 = 37;
            switch (iP) {
                case 0:
                    i6 = i9 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(V5.q(obj, j6));
                    byte[] bArr = AbstractC0934c5.f11869b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 1:
                    i6 = i9 * 53;
                    iFloatToIntBits = Float.floatToIntBits(V5.o(obj, j6));
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 2:
                    i6 = i9 * 53;
                    jDoubleToLongBits = V5.k(obj, j6);
                    byte[] bArr2 = AbstractC0934c5.f11869b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 3:
                    i6 = i9 * 53;
                    jDoubleToLongBits = V5.k(obj, j6);
                    byte[] bArr3 = AbstractC0934c5.f11869b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 4:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.i(obj, j6);
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 5:
                    i6 = i9 * 53;
                    jDoubleToLongBits = V5.k(obj, j6);
                    byte[] bArr4 = AbstractC0934c5.f11869b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 6:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.i(obj, j6);
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 7:
                    i6 = i9 * 53;
                    iFloatToIntBits = AbstractC0934c5.b(V5.m(obj, j6));
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 8:
                    i6 = i9 * 53;
                    iFloatToIntBits = ((String) V5.s(obj, j6)).hashCode();
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 9:
                    i7 = i9 * 53;
                    Object objS = V5.s(obj, j6);
                    if (objS != null) {
                        iHashCode2 = objS.hashCode();
                    }
                    i9 = i7 + iHashCode2;
                    break;
                case 10:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.s(obj, j6).hashCode();
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 11:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.i(obj, j6);
                    i9 = i6 + iFloatToIntBits;
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.i(obj, j6);
                    i9 = i6 + iFloatToIntBits;
                    break;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.i(obj, j6);
                    i9 = i6 + iFloatToIntBits;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    i6 = i9 * 53;
                    jDoubleToLongBits = V5.k(obj, j6);
                    byte[] bArr5 = AbstractC0934c5.f11869b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i6 + iFloatToIntBits;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.i(obj, j6);
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 16:
                    i6 = i9 * 53;
                    jDoubleToLongBits = V5.k(obj, j6);
                    byte[] bArr6 = AbstractC0934c5.f11869b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 17:
                    i7 = i9 * 53;
                    Object objS2 = V5.s(obj, j6);
                    if (objS2 != null) {
                        iHashCode2 = objS2.hashCode();
                    }
                    i9 = i7 + iHashCode2;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                case 29:
                case 30:
                case 31:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.s(obj, j6).hashCode();
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 50:
                    i6 = i9 * 53;
                    iFloatToIntBits = V5.s(obj, j6).hashCode();
                    i9 = i6 + iFloatToIntBits;
                    break;
                case 51:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(l(obj, j6));
                        byte[] bArr7 = AbstractC0934c5.f11869b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 52:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = Float.floatToIntBits(m(obj, j6));
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 53:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        jDoubleToLongBits = o(obj, j6);
                        byte[] bArr8 = AbstractC0934c5.f11869b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 54:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        jDoubleToLongBits = o(obj, j6);
                        byte[] bArr9 = AbstractC0934c5.f11869b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 55:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = n(obj, j6);
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 56:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        jDoubleToLongBits = o(obj, j6);
                        byte[] bArr10 = AbstractC0934c5.f11869b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 57:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = n(obj, j6);
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 58:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = AbstractC0934c5.b(p(obj, j6));
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 59:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = ((String) V5.s(obj, j6)).hashCode();
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 60:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = V5.s(obj, j6).hashCode();
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 61:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = V5.s(obj, j6).hashCode();
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 62:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = n(obj, j6);
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 63:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = n(obj, j6);
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = n(obj, j6);
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 65:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        jDoubleToLongBits = o(obj, j6);
                        byte[] bArr11 = AbstractC0934c5.f11869b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 66:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = n(obj, j6);
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 67:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        jDoubleToLongBits = o(obj, j6);
                        byte[] bArr12 = AbstractC0934c5.f11869b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
                case 68:
                    if (!u(obj, i11, i8)) {
                        break;
                    } else {
                        i6 = i9 * 53;
                        iFloatToIntBits = V5.s(obj, j6).hashCode();
                        i9 = i6 + iFloatToIntBits;
                        break;
                    }
            }
            i8 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c3  */
    @Override // com.google.android.gms.internal.measurement.E5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C1101w5.e(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.google.android.gms.internal.measurement.E5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = j(r8)
            if (r0 != 0) goto L8
            goto L93
        L8:
            boolean r0 = r8 instanceof com.google.android.gms.internal.measurement.V4
            r1 = 0
            if (r0 == 0) goto L1b
            r0 = r8
            com.google.android.gms.internal.measurement.V4 r0 = (com.google.android.gms.internal.measurement.V4) r0
            r2 = 2147483647(0x7fffffff, float:NaN)
            r0.q(r2)
            r0.zza = r1
            r0.k()
        L1b:
            int[] r0 = r7.f12199a
        L1d:
            int r2 = r0.length
            if (r1 >= r2) goto L85
            int r2 = r7.N(r1)
            r3 = 1048575(0xfffff, float:1.469367E-39)
            r3 = r3 & r2
            int r2 = P(r2)
            long r3 = (long) r3
            r5 = 9
            if (r2 == r5) goto L6f
            r5 = 60
            if (r2 == r5) goto L59
            r5 = 68
            if (r2 == r5) goto L59
            switch(r2) {
                case 17: goto L6f;
                case 18: goto L4f;
                case 19: goto L4f;
                case 20: goto L4f;
                case 21: goto L4f;
                case 22: goto L4f;
                case 23: goto L4f;
                case 24: goto L4f;
                case 25: goto L4f;
                case 26: goto L4f;
                case 27: goto L4f;
                case 28: goto L4f;
                case 29: goto L4f;
                case 30: goto L4f;
                case 31: goto L4f;
                case 32: goto L4f;
                case 33: goto L4f;
                case 34: goto L4f;
                case 35: goto L4f;
                case 36: goto L4f;
                case 37: goto L4f;
                case 38: goto L4f;
                case 39: goto L4f;
                case 40: goto L4f;
                case 41: goto L4f;
                case 42: goto L4f;
                case 43: goto L4f;
                case 44: goto L4f;
                case 45: goto L4f;
                case 46: goto L4f;
                case 47: goto L4f;
                case 48: goto L4f;
                case 49: goto L4f;
                case 50: goto L3d;
                default: goto L3c;
            }
        L3c:
            goto L82
        L3d:
            sun.misc.Unsafe r2 = com.google.android.gms.internal.measurement.C1101w5.f12198m
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L82
            r6 = r5
            com.google.android.gms.internal.measurement.n5 r6 = (com.google.android.gms.internal.measurement.C1030n5) r6
            r6.d()
            r2.putObject(r8, r3, r5)
            goto L82
        L4f:
            java.lang.Object r2 = com.google.android.gms.internal.measurement.V5.s(r8, r3)
            com.google.android.gms.internal.measurement.b5 r2 = (com.google.android.gms.internal.measurement.InterfaceC0925b5) r2
            r2.b()
            goto L82
        L59:
            r2 = r0[r1]
            boolean r2 = r7.u(r8, r2, r1)
            if (r2 == 0) goto L82
            com.google.android.gms.internal.measurement.E5 r2 = r7.F(r1)
            sun.misc.Unsafe r5 = com.google.android.gms.internal.measurement.C1101w5.f12198m
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.f(r3)
            goto L82
        L6f:
            boolean r2 = r7.s(r8, r1)
            if (r2 == 0) goto L82
            com.google.android.gms.internal.measurement.E5 r2 = r7.F(r1)
            sun.misc.Unsafe r5 = com.google.android.gms.internal.measurement.C1101w5.f12198m
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.f(r3)
        L82:
            int r1 = r1 + 3
            goto L1d
        L85:
            com.google.android.gms.internal.measurement.O5 r0 = r7.f12208j
            r0.b(r8)
            boolean r0 = r7.f12204f
            if (r0 == 0) goto L93
            com.google.android.gms.internal.measurement.K4 r0 = r7.f12209k
            r0.a(r8)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C1101w5.f(java.lang.Object):void");
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final void g(Object obj, byte[] bArr, int i6, int i7, C1053q4 c1053q4) {
        A(obj, bArr, i6, i7, 0, c1053q4);
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final void h(Object obj, InterfaceC0926b6 interfaceC0926b6) {
        int i6;
        C1101w5 c1101w5 = this;
        if (c1101w5.f12204f) {
            androidx.appcompat.app.y.a(obj);
            throw null;
        }
        int[] iArr = c1101w5.f12199a;
        Unsafe unsafe = f12198m;
        int i7 = 1048575;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        while (i9 < iArr.length) {
            int iN = c1101w5.N(i9);
            int iP = P(iN);
            int i11 = iArr[i9];
            if (iP <= 17) {
                int i12 = iArr[i9 + 2];
                int i13 = i12 & i7;
                if (i13 != i8) {
                    i10 = i13 == i7 ? 0 : unsafe.getInt(obj, i13);
                    i8 = i13;
                }
                i6 = 1 << (i12 >>> 20);
            } else {
                i6 = 0;
            }
            long j6 = iN & i7;
            switch (iP) {
                case 0:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.v(i11, V5.q(obj, j6));
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 1:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.K(i11, V5.o(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 2:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.i(i11, unsafe.getLong(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 3:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.l(i11, unsafe.getLong(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 4:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.p(i11, unsafe.getInt(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 5:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.b(i11, unsafe.getLong(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 6:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.f(i11, unsafe.getInt(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 7:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.G(i11, V5.m(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 8:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        y(i11, unsafe.getObject(obj, j6), interfaceC0926b6);
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 9:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.h(i11, unsafe.getObject(obj, j6), c1101w5.F(i9));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 10:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.a(i11, (B4) unsafe.getObject(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 11:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.y(i11, unsafe.getInt(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.B(i11, unsafe.getInt(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.d(i11, unsafe.getInt(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.H(i11, unsafe.getLong(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.C(i11, unsafe.getInt(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 16:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.m(i11, unsafe.getLong(obj, j6));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 17:
                    if (c1101w5.r(obj, i9, i8, i10, i6)) {
                        interfaceC0926b6.F(i11, unsafe.getObject(obj, j6), c1101w5.F(i9));
                    } else {
                        continue;
                    }
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                    G5.f(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                    G5.g(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                    G5.h(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                    G5.i(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                    G5.m(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                    G5.k(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                    G5.p(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                    G5.s(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                    int i14 = iArr[i9];
                    List list = (List) unsafe.getObject(obj, j6);
                    int i15 = G5.f11503b;
                    if (list != null && !list.isEmpty()) {
                        interfaceC0926b6.z(i14, list);
                        break;
                    }
                    break;
                case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                    int i16 = iArr[i9];
                    List list2 = (List) unsafe.getObject(obj, j6);
                    E5 e5F = c1101w5.F(i9);
                    int i17 = G5.f11503b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i18 = 0; i18 < list2.size(); i18++) {
                            ((G4) interfaceC0926b6).h(i16, list2.get(i18), e5F);
                        }
                        break;
                    }
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    int i19 = iArr[i9];
                    List list3 = (List) unsafe.getObject(obj, j6);
                    int i20 = G5.f11503b;
                    if (list3 != null && !list3.isEmpty()) {
                        interfaceC0926b6.t(i19, list3);
                        break;
                    }
                    break;
                case 29:
                    G5.n(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 30:
                    G5.r(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 31:
                    G5.q(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    G5.l(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 33:
                    G5.o(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 34:
                    G5.j(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, false);
                    continue;
                    i9 += 3;
                    i7 = 1048575;
                    c1101w5 = this;
                case 35:
                    G5.f(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 36:
                    G5.g(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 37:
                    G5.h(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 38:
                    G5.i(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 39:
                    G5.m(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 40:
                    G5.k(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 41:
                    G5.p(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 42:
                    G5.s(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 43:
                    G5.n(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 44:
                    G5.r(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 45:
                    G5.q(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 46:
                    G5.l(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 47:
                    G5.o(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 48:
                    G5.j(iArr[i9], (List) unsafe.getObject(obj, j6), interfaceC0926b6, true);
                    break;
                case 49:
                    int i21 = iArr[i9];
                    List list4 = (List) unsafe.getObject(obj, j6);
                    E5 e5F2 = c1101w5.F(i9);
                    int i22 = G5.f11503b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i23 = 0; i23 < list4.size(); i23++) {
                            ((G4) interfaceC0926b6).F(i21, list4.get(i23), e5F2);
                        }
                        break;
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j6);
                    if (object != null) {
                        interfaceC0926b6.g(i11, ((C1022m5) c1101w5.G(i9)).e(), (C1030n5) object);
                        break;
                    }
                    break;
                case 51:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.v(i11, l(obj, j6));
                        break;
                    }
                    break;
                case 52:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.K(i11, m(obj, j6));
                        break;
                    }
                    break;
                case 53:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.i(i11, o(obj, j6));
                        break;
                    }
                    break;
                case 54:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.l(i11, o(obj, j6));
                        break;
                    }
                    break;
                case 55:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.p(i11, n(obj, j6));
                        break;
                    }
                    break;
                case 56:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.b(i11, o(obj, j6));
                        break;
                    }
                    break;
                case 57:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.f(i11, n(obj, j6));
                        break;
                    }
                    break;
                case 58:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.G(i11, p(obj, j6));
                        break;
                    }
                    break;
                case 59:
                    if (c1101w5.u(obj, i11, i9)) {
                        y(i11, unsafe.getObject(obj, j6), interfaceC0926b6);
                        break;
                    }
                    break;
                case 60:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.h(i11, unsafe.getObject(obj, j6), c1101w5.F(i9));
                        break;
                    }
                    break;
                case 61:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.a(i11, (B4) unsafe.getObject(obj, j6));
                        break;
                    }
                    break;
                case 62:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.y(i11, n(obj, j6));
                        break;
                    }
                    break;
                case 63:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.B(i11, n(obj, j6));
                        break;
                    }
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.d(i11, n(obj, j6));
                        break;
                    }
                    break;
                case 65:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.H(i11, o(obj, j6));
                        break;
                    }
                    break;
                case 66:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.C(i11, n(obj, j6));
                        break;
                    }
                    break;
                case 67:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.m(i11, o(obj, j6));
                        break;
                    }
                    break;
                case 68:
                    if (c1101w5.u(obj, i11, i9)) {
                        interfaceC0926b6.F(i11, unsafe.getObject(obj, j6), c1101w5.F(i9));
                        break;
                    }
                    break;
            }
            i9 += 3;
            i7 = 1048575;
            c1101w5 = this;
        }
        ((V4) obj).zzc.f(interfaceC0926b6);
    }

    @Override // com.google.android.gms.internal.measurement.E5
    public final boolean i(Object obj, Object obj2) {
        boolean zB;
        for (int i6 = 0; i6 < this.f12199a.length; i6 += 3) {
            int iN = N(i6);
            long j6 = iN & 1048575;
            switch (P(iN)) {
                case 0:
                    if (!q(obj, obj2, i6) || Double.doubleToLongBits(V5.q(obj, j6)) != Double.doubleToLongBits(V5.q(obj2, j6))) {
                        return false;
                    }
                    continue;
                    break;
                case 1:
                    if (!q(obj, obj2, i6) || Float.floatToIntBits(V5.o(obj, j6)) != Float.floatToIntBits(V5.o(obj2, j6))) {
                        return false;
                    }
                    continue;
                    break;
                case 2:
                    if (!q(obj, obj2, i6) || V5.k(obj, j6) != V5.k(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case 3:
                    if (!q(obj, obj2, i6) || V5.k(obj, j6) != V5.k(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case 4:
                    if (!q(obj, obj2, i6) || V5.i(obj, j6) != V5.i(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case 5:
                    if (!q(obj, obj2, i6) || V5.k(obj, j6) != V5.k(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case 6:
                    if (!q(obj, obj2, i6) || V5.i(obj, j6) != V5.i(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case 7:
                    if (!q(obj, obj2, i6) || V5.m(obj, j6) != V5.m(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case 8:
                    if (!q(obj, obj2, i6) || !G5.b(V5.s(obj, j6), V5.s(obj2, j6))) {
                        return false;
                    }
                    continue;
                    break;
                case 9:
                    if (!q(obj, obj2, i6) || !G5.b(V5.s(obj, j6), V5.s(obj2, j6))) {
                        return false;
                    }
                    continue;
                    break;
                case 10:
                    if (!q(obj, obj2, i6) || !G5.b(V5.s(obj, j6), V5.s(obj2, j6))) {
                        return false;
                    }
                    continue;
                    break;
                case 11:
                    if (!q(obj, obj2, i6) || V5.i(obj, j6) != V5.i(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    if (!q(obj, obj2, i6) || V5.i(obj, j6) != V5.i(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    if (!q(obj, obj2, i6) || V5.i(obj, j6) != V5.i(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    if (!q(obj, obj2, i6) || V5.k(obj, j6) != V5.k(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    if (!q(obj, obj2, i6) || V5.i(obj, j6) != V5.i(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case 16:
                    if (!q(obj, obj2, i6) || V5.k(obj, j6) != V5.k(obj2, j6)) {
                        return false;
                    }
                    continue;
                    break;
                case 17:
                    if (!q(obj, obj2, i6) || !G5.b(V5.s(obj, j6), V5.s(obj2, j6))) {
                        return false;
                    }
                    continue;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                case 29:
                case 30:
                case 31:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zB = G5.b(V5.s(obj, j6), V5.s(obj2, j6));
                    break;
                case 50:
                    zB = G5.b(V5.s(obj, j6), V5.s(obj2, j6));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jO = O(i6) & 1048575;
                    if (V5.i(obj, jO) != V5.i(obj2, jO) || !G5.b(V5.s(obj, j6), V5.s(obj2, j6))) {
                        return false;
                    }
                    continue;
                    break;
                default:
            }
            if (!zB) {
                return false;
            }
        }
        if (!((V4) obj).zzc.equals(((V4) obj2).zzc)) {
            return false;
        }
        if (!this.f12204f) {
            return true;
        }
        androidx.appcompat.app.y.a(obj);
        throw null;
    }
}
