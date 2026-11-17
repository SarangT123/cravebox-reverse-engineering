package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0604t;
import androidx.datastore.preferences.protobuf.h0;
import androidx.datastore.preferences.protobuf.i0;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.views.text.TextAttributeProps;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class K implements W {

    /* renamed from: r, reason: collision with root package name */
    private static final int[] f8328r = new int[0];

    /* renamed from: s, reason: collision with root package name */
    private static final Unsafe f8329s = f0.A();

    /* renamed from: a, reason: collision with root package name */
    private final int[] f8330a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f8331b;

    /* renamed from: c, reason: collision with root package name */
    private final int f8332c;

    /* renamed from: d, reason: collision with root package name */
    private final int f8333d;

    /* renamed from: e, reason: collision with root package name */
    private final H f8334e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f8335f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f8336g;

    /* renamed from: h, reason: collision with root package name */
    private final Q f8337h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f8338i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f8339j;

    /* renamed from: k, reason: collision with root package name */
    private final int f8340k;

    /* renamed from: l, reason: collision with root package name */
    private final int f8341l;

    /* renamed from: m, reason: collision with root package name */
    private final M f8342m;

    /* renamed from: n, reason: collision with root package name */
    private final InterfaceC0607w f8343n;

    /* renamed from: o, reason: collision with root package name */
    private final c0 f8344o;

    /* renamed from: p, reason: collision with root package name */
    private final AbstractC0598m f8345p;

    /* renamed from: q, reason: collision with root package name */
    private final C f8346q;

    private K(int[] iArr, Object[] objArr, int i6, int i7, H h6, Q q6, boolean z6, int[] iArr2, int i8, int i9, M m6, InterfaceC0607w interfaceC0607w, c0 c0Var, AbstractC0598m abstractC0598m, C c6) {
        this.f8330a = iArr;
        this.f8331b = objArr;
        this.f8332c = i6;
        this.f8333d = i7;
        this.f8336g = h6 instanceof AbstractC0603s;
        this.f8337h = q6;
        this.f8335f = abstractC0598m != null && abstractC0598m.e(h6);
        this.f8338i = z6;
        this.f8339j = iArr2;
        this.f8340k = i8;
        this.f8341l = i9;
        this.f8342m = m6;
        this.f8343n = interfaceC0607w;
        this.f8344o = c0Var;
        this.f8345p = abstractC0598m;
        this.f8334e = h6;
        this.f8346q = c6;
    }

    private boolean A(Object obj, int i6, int i7) {
        Map mapH = this.f8346q.h(f0.z(obj, R(i6)));
        if (mapH.isEmpty()) {
            return true;
        }
        if (this.f8346q.c(r(i7)).f8310c.e() != h0.c.MESSAGE) {
            return true;
        }
        W wC = null;
        for (Object obj2 : mapH.values()) {
            if (wC == null) {
                wC = S.a().c(obj2.getClass());
            }
            if (!wC.d(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean B(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC0603s) {
            return ((AbstractC0603s) obj).B();
        }
        return true;
    }

    private boolean C(Object obj, Object obj2, int i6) {
        long jY = Y(i6) & 1048575;
        return f0.w(obj, jY) == f0.w(obj2, jY);
    }

    private boolean D(Object obj, int i6, int i7) {
        return f0.w(obj, (long) (Y(i7) & 1048575)) == i6;
    }

    private static boolean E(int i6) {
        return (i6 & 268435456) != 0;
    }

    private static long F(Object obj, long j6) {
        return f0.x(obj, j6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:327:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a8, code lost:
    
        r0 = r10.f8340k;
        r4 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ad, code lost:
    
        if (r0 >= r10.f8341l) goto L325;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00af, code lost:
    
        r4 = r10.o(r2, r10.f8339j[r0], r4, r5, r20);
        r0 = r0 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c0, code lost:
    
        if (r4 == null) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c2, code lost:
    
        r5.o(r2, r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:229:0x06d2 A[Catch: all -> 0x06f3, TRY_LEAVE, TryCatch #9 {all -> 0x06f3, blocks: (B:227:0x06cc, B:229:0x06d2, B:240:0x06f7, B:241:0x06fc), top: B:274:0x06cc }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x072d A[LOOP:4: B:254:0x0729->B:256:0x072d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0740  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void G(androidx.datastore.preferences.protobuf.c0 r18, androidx.datastore.preferences.protobuf.AbstractC0598m r19, java.lang.Object r20, androidx.datastore.preferences.protobuf.V r21, androidx.datastore.preferences.protobuf.C0597l r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.K.G(androidx.datastore.preferences.protobuf.c0, androidx.datastore.preferences.protobuf.m, java.lang.Object, androidx.datastore.preferences.protobuf.V, androidx.datastore.preferences.protobuf.l):void");
    }

    private final void H(Object obj, int i6, Object obj2, C0597l c0597l, V v6) {
        long jR = R(k0(i6));
        Object objZ = f0.z(obj, jR);
        if (objZ == null) {
            objZ = this.f8346q.e(obj2);
            f0.O(obj, jR, objZ);
        } else if (this.f8346q.g(objZ)) {
            Object objE = this.f8346q.e(obj2);
            this.f8346q.a(objE, objZ);
            f0.O(obj, jR, objE);
            objZ = objE;
        }
        v6.q(this.f8346q.d(objZ), this.f8346q.c(obj2), c0597l);
    }

    private void I(Object obj, Object obj2, int i6) {
        if (w(obj2, i6)) {
            long jR = R(k0(i6));
            Unsafe unsafe = f8329s;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i6) + " is present but null: " + obj2);
            }
            W wS = s(i6);
            if (!w(obj, i6)) {
                if (B(object)) {
                    Object objH = wS.h();
                    wS.a(objH, object);
                    unsafe.putObject(obj, jR, objH);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                e0(obj, i6);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!B(object2)) {
                Object objH2 = wS.h();
                wS.a(objH2, object2);
                unsafe.putObject(obj, jR, objH2);
                object2 = objH2;
            }
            wS.a(object2, object);
        }
    }

    private void J(Object obj, Object obj2, int i6) {
        int iQ = Q(i6);
        if (D(obj2, iQ, i6)) {
            long jR = R(k0(i6));
            Unsafe unsafe = f8329s;
            Object object = unsafe.getObject(obj2, jR);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + Q(i6) + " is present but null: " + obj2);
            }
            W wS = s(i6);
            if (!D(obj, iQ, i6)) {
                if (B(object)) {
                    Object objH = wS.h();
                    wS.a(objH, object);
                    unsafe.putObject(obj, jR, objH);
                } else {
                    unsafe.putObject(obj, jR, object);
                }
                f0(obj, iQ, i6);
                return;
            }
            Object object2 = unsafe.getObject(obj, jR);
            if (!B(object2)) {
                Object objH2 = wS.h();
                wS.a(objH2, object2);
                unsafe.putObject(obj, jR, objH2);
                object2 = objH2;
            }
            wS.a(object2, object);
        }
    }

    private void K(Object obj, Object obj2, int i6) {
        int iK0 = k0(i6);
        long jR = R(iK0);
        int iQ = Q(i6);
        switch (j0(iK0)) {
            case 0:
                if (w(obj2, i6)) {
                    f0.K(obj, jR, f0.u(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 1:
                if (w(obj2, i6)) {
                    f0.L(obj, jR, f0.v(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 2:
                if (w(obj2, i6)) {
                    f0.N(obj, jR, f0.x(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 3:
                if (w(obj2, i6)) {
                    f0.N(obj, jR, f0.x(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 4:
                if (w(obj2, i6)) {
                    f0.M(obj, jR, f0.w(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 5:
                if (w(obj2, i6)) {
                    f0.N(obj, jR, f0.x(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 6:
                if (w(obj2, i6)) {
                    f0.M(obj, jR, f0.w(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 7:
                if (w(obj2, i6)) {
                    f0.E(obj, jR, f0.p(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 8:
                if (w(obj2, i6)) {
                    f0.O(obj, jR, f0.z(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 9:
                I(obj, obj2, i6);
                break;
            case 10:
                if (w(obj2, i6)) {
                    f0.O(obj, jR, f0.z(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 11:
                if (w(obj2, i6)) {
                    f0.M(obj, jR, f0.w(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                if (w(obj2, i6)) {
                    f0.M(obj, jR, f0.w(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                if (w(obj2, i6)) {
                    f0.M(obj, jR, f0.w(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                if (w(obj2, i6)) {
                    f0.N(obj, jR, f0.x(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                if (w(obj2, i6)) {
                    f0.M(obj, jR, f0.w(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 16:
                if (w(obj2, i6)) {
                    f0.N(obj, jR, f0.x(obj2, jR));
                    e0(obj, i6);
                    break;
                }
                break;
            case 17:
                I(obj, obj2, i6);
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
                this.f8343n.a(obj, obj2, jR);
                break;
            case 50:
                Y.E(this.f8346q, obj, obj2, jR);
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
                if (D(obj2, iQ, i6)) {
                    f0.O(obj, jR, f0.z(obj2, jR));
                    f0(obj, iQ, i6);
                    break;
                }
                break;
            case 60:
                J(obj, obj2, i6);
                break;
            case 61:
            case 62:
            case 63:
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
            case 65:
            case 66:
            case 67:
                if (D(obj2, iQ, i6)) {
                    f0.O(obj, jR, f0.z(obj2, jR));
                    f0(obj, iQ, i6);
                    break;
                }
                break;
            case 68:
                J(obj, obj2, i6);
                break;
        }
    }

    private Object L(Object obj, int i6) {
        W wS = s(i6);
        long jR = R(k0(i6));
        if (!w(obj, i6)) {
            return wS.h();
        }
        Object object = f8329s.getObject(obj, jR);
        if (B(object)) {
            return object;
        }
        Object objH = wS.h();
        if (object != null) {
            wS.a(objH, object);
        }
        return objH;
    }

    private Object M(Object obj, int i6, int i7) {
        W wS = s(i7);
        if (!D(obj, i6, i7)) {
            return wS.h();
        }
        Object object = f8329s.getObject(obj, R(k0(i7)));
        if (B(object)) {
            return object;
        }
        Object objH = wS.h();
        if (object != null) {
            wS.a(objH, object);
        }
        return objH;
    }

    static K N(Class cls, F f6, M m6, InterfaceC0607w interfaceC0607w, c0 c0Var, AbstractC0598m abstractC0598m, C c6) {
        if (f6 instanceof U) {
            return P((U) f6, m6, interfaceC0607w, c0Var, abstractC0598m, c6);
        }
        androidx.appcompat.app.y.a(f6);
        return O(null, m6, interfaceC0607w, c0Var, abstractC0598m, c6);
    }

    static K O(a0 a0Var, M m6, InterfaceC0607w interfaceC0607w, c0 c0Var, AbstractC0598m abstractC0598m, C c6) {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0375  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static androidx.datastore.preferences.protobuf.K P(androidx.datastore.preferences.protobuf.U r33, androidx.datastore.preferences.protobuf.M r34, androidx.datastore.preferences.protobuf.InterfaceC0607w r35, androidx.datastore.preferences.protobuf.c0 r36, androidx.datastore.preferences.protobuf.AbstractC0598m r37, androidx.datastore.preferences.protobuf.C r38) {
        /*
            Method dump skipped, instructions count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.K.P(androidx.datastore.preferences.protobuf.U, androidx.datastore.preferences.protobuf.M, androidx.datastore.preferences.protobuf.w, androidx.datastore.preferences.protobuf.c0, androidx.datastore.preferences.protobuf.m, androidx.datastore.preferences.protobuf.C):androidx.datastore.preferences.protobuf.K");
    }

    private int Q(int i6) {
        return this.f8330a[i6];
    }

    private static long R(int i6) {
        return i6 & 1048575;
    }

    private static boolean S(Object obj, long j6) {
        return ((Boolean) f0.z(obj, j6)).booleanValue();
    }

    private static double T(Object obj, long j6) {
        return ((Double) f0.z(obj, j6)).doubleValue();
    }

    private static float U(Object obj, long j6) {
        return ((Float) f0.z(obj, j6)).floatValue();
    }

    private static int V(Object obj, long j6) {
        return ((Integer) f0.z(obj, j6)).intValue();
    }

    private static long W(Object obj, long j6) {
        return ((Long) f0.z(obj, j6)).longValue();
    }

    private int X(int i6) {
        if (i6 < this.f8332c || i6 > this.f8333d) {
            return -1;
        }
        return g0(i6, 0);
    }

    private int Y(int i6) {
        return this.f8330a[i6 + 2];
    }

    private void Z(Object obj, long j6, V v6, W w6, C0597l c0597l) {
        v6.F(this.f8343n.c(obj, j6), w6, c0597l);
    }

    private void a0(Object obj, int i6, V v6, W w6, C0597l c0597l) {
        v6.K(this.f8343n.c(obj, R(i6)), w6, c0597l);
    }

    private void b0(Object obj, int i6, V v6) {
        if (v(i6)) {
            f0.O(obj, R(i6), v6.M());
        } else if (this.f8336g) {
            f0.O(obj, R(i6), v6.y());
        } else {
            f0.O(obj, R(i6), v6.C());
        }
    }

    private void c0(Object obj, int i6, V v6) {
        if (v(i6)) {
            v6.B(this.f8343n.c(obj, R(i6)));
        } else {
            v6.A(this.f8343n.c(obj, R(i6)));
        }
    }

    private static Field d0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void e0(Object obj, int i6) {
        int iY = Y(i6);
        long j6 = 1048575 & iY;
        if (j6 == 1048575) {
            return;
        }
        f0.M(obj, j6, (1 << (iY >>> 20)) | f0.w(obj, j6));
    }

    private void f0(Object obj, int i6, int i7) {
        f0.M(obj, Y(i7) & 1048575, i6);
    }

    private int g0(int i6, int i7) {
        int length = (this.f8330a.length / 3) - 1;
        while (i7 <= length) {
            int i8 = (length + i7) >>> 1;
            int i9 = i8 * 3;
            int iQ = Q(i9);
            if (i6 == iQ) {
                return i9;
            }
            if (i6 < iQ) {
                length = i8 - 1;
            } else {
                i7 = i8 + 1;
            }
        }
        return -1;
    }

    private void h0(Object obj, int i6, Object obj2) {
        f8329s.putObject(obj, R(k0(i6)), obj2);
        e0(obj, i6);
    }

    private void i0(Object obj, int i6, int i7, Object obj2) {
        f8329s.putObject(obj, R(k0(i7)), obj2);
        f0(obj, i6, i7);
    }

    private boolean j(Object obj, Object obj2, int i6) {
        return w(obj, i6) == w(obj2, i6);
    }

    private static int j0(int i6) {
        return (i6 & 267386880) >>> 20;
    }

    private static boolean k(Object obj, long j6) {
        return f0.p(obj, j6);
    }

    private int k0(int i6) {
        return this.f8330a[i6 + 1];
    }

    private static void l(Object obj) {
        if (B(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void l0(java.lang.Object r19, androidx.datastore.preferences.protobuf.i0 r20) {
        /*
            Method dump skipped, instructions count: 1424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.K.l0(java.lang.Object, androidx.datastore.preferences.protobuf.i0):void");
    }

    private static double m(Object obj, long j6) {
        return f0.u(obj, j6);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m0(java.lang.Object r11, androidx.datastore.preferences.protobuf.i0 r12) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.K.m0(java.lang.Object, androidx.datastore.preferences.protobuf.i0):void");
    }

    private boolean n(Object obj, Object obj2, int i6) {
        int iK0 = k0(i6);
        long jR = R(iK0);
        switch (j0(iK0)) {
            case 0:
                if (!j(obj, obj2, i6) || Double.doubleToLongBits(f0.u(obj, jR)) != Double.doubleToLongBits(f0.u(obj2, jR))) {
                }
                break;
            case 1:
                if (!j(obj, obj2, i6) || Float.floatToIntBits(f0.v(obj, jR)) != Float.floatToIntBits(f0.v(obj2, jR))) {
                }
                break;
            case 2:
                if (!j(obj, obj2, i6) || f0.x(obj, jR) != f0.x(obj2, jR)) {
                }
                break;
            case 3:
                if (!j(obj, obj2, i6) || f0.x(obj, jR) != f0.x(obj2, jR)) {
                }
                break;
            case 4:
                if (!j(obj, obj2, i6) || f0.w(obj, jR) != f0.w(obj2, jR)) {
                }
                break;
            case 5:
                if (!j(obj, obj2, i6) || f0.x(obj, jR) != f0.x(obj2, jR)) {
                }
                break;
            case 6:
                if (!j(obj, obj2, i6) || f0.w(obj, jR) != f0.w(obj2, jR)) {
                }
                break;
            case 7:
                if (!j(obj, obj2, i6) || f0.p(obj, jR) != f0.p(obj2, jR)) {
                }
                break;
            case 8:
                if (!j(obj, obj2, i6) || !Y.H(f0.z(obj, jR), f0.z(obj2, jR))) {
                }
                break;
            case 9:
                if (!j(obj, obj2, i6) || !Y.H(f0.z(obj, jR), f0.z(obj2, jR))) {
                }
                break;
            case 10:
                if (!j(obj, obj2, i6) || !Y.H(f0.z(obj, jR), f0.z(obj2, jR))) {
                }
                break;
            case 11:
                if (!j(obj, obj2, i6) || f0.w(obj, jR) != f0.w(obj2, jR)) {
                }
                break;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                if (!j(obj, obj2, i6) || f0.w(obj, jR) != f0.w(obj2, jR)) {
                }
                break;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                if (!j(obj, obj2, i6) || f0.w(obj, jR) != f0.w(obj2, jR)) {
                }
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                if (!j(obj, obj2, i6) || f0.x(obj, jR) != f0.x(obj2, jR)) {
                }
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                if (!j(obj, obj2, i6) || f0.w(obj, jR) != f0.w(obj2, jR)) {
                }
                break;
            case 16:
                if (!j(obj, obj2, i6) || f0.x(obj, jR) != f0.x(obj2, jR)) {
                }
                break;
            case 17:
                if (!j(obj, obj2, i6) || !Y.H(f0.z(obj, jR), f0.z(obj2, jR))) {
                }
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
                if (!C(obj, obj2, i6) || !Y.H(f0.z(obj, jR), f0.z(obj2, jR))) {
                }
                break;
        }
        return true;
    }

    private void n0(i0 i0Var, int i6, Object obj, int i7) {
        if (obj != null) {
            i0Var.L(i6, this.f8346q.c(r(i7)), this.f8346q.h(obj));
        }
    }

    private Object o(Object obj, int i6, Object obj2, c0 c0Var, Object obj3) {
        Q(i6);
        if (f0.z(obj, R(k0(i6))) == null) {
            return obj2;
        }
        q(i6);
        return obj2;
    }

    private void o0(int i6, Object obj, i0 i0Var) {
        if (obj instanceof String) {
            i0Var.m(i6, (String) obj);
        } else {
            i0Var.w(i6, (AbstractC0591f) obj);
        }
    }

    private static float p(Object obj, long j6) {
        return f0.v(obj, j6);
    }

    private void p0(c0 c0Var, Object obj, i0 i0Var) {
        c0Var.t(c0Var.g(obj), i0Var);
    }

    private AbstractC0604t.a q(int i6) {
        androidx.appcompat.app.y.a(this.f8331b[((i6 / 3) * 2) + 1]);
        return null;
    }

    private Object r(int i6) {
        return this.f8331b[(i6 / 3) * 2];
    }

    private W s(int i6) {
        int i7 = (i6 / 3) * 2;
        W w6 = (W) this.f8331b[i7];
        if (w6 != null) {
            return w6;
        }
        W wC = S.a().c((Class) this.f8331b[i7 + 1]);
        this.f8331b[i7] = wC;
        return wC;
    }

    private int t(c0 c0Var, Object obj) {
        return c0Var.h(c0Var.g(obj));
    }

    private static int u(Object obj, long j6) {
        return f0.w(obj, j6);
    }

    private static boolean v(int i6) {
        return (i6 & 536870912) != 0;
    }

    private boolean w(Object obj, int i6) {
        boolean zEquals;
        int iY = Y(i6);
        long j6 = 1048575 & iY;
        if (j6 != 1048575) {
            return (f0.w(obj, j6) & (1 << (iY >>> 20))) != 0;
        }
        int iK0 = k0(i6);
        long jR = R(iK0);
        switch (j0(iK0)) {
            case 0:
                return Double.doubleToRawLongBits(f0.u(obj, jR)) != 0;
            case 1:
                return Float.floatToRawIntBits(f0.v(obj, jR)) != 0;
            case 2:
                return f0.x(obj, jR) != 0;
            case 3:
                return f0.x(obj, jR) != 0;
            case 4:
                return f0.w(obj, jR) != 0;
            case 5:
                return f0.x(obj, jR) != 0;
            case 6:
                return f0.w(obj, jR) != 0;
            case 7:
                return f0.p(obj, jR);
            case 8:
                Object objZ = f0.z(obj, jR);
                if (objZ instanceof String) {
                    zEquals = ((String) objZ).isEmpty();
                    break;
                } else {
                    if (!(objZ instanceof AbstractC0591f)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = AbstractC0591f.f8403n.equals(objZ);
                    break;
                }
            case 9:
                return f0.z(obj, jR) != null;
            case 10:
                zEquals = AbstractC0591f.f8403n.equals(f0.z(obj, jR));
                break;
            case 11:
                return f0.w(obj, jR) != 0;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                return f0.w(obj, jR) != 0;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                return f0.w(obj, jR) != 0;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                return f0.x(obj, jR) != 0;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                return f0.w(obj, jR) != 0;
            case 16:
                return f0.x(obj, jR) != 0;
            case 17:
                return f0.z(obj, jR) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    private boolean x(Object obj, int i6, int i7, int i8, int i9) {
        return i7 == 1048575 ? w(obj, i6) : (i8 & i9) != 0;
    }

    private static boolean y(Object obj, int i6, W w6) {
        return w6.d(f0.z(obj, R(i6)));
    }

    private boolean z(Object obj, int i6, int i7) {
        List list = (List) f0.z(obj, R(i6));
        if (list.isEmpty()) {
            return true;
        }
        W wS = s(i7);
        for (int i8 = 0; i8 < list.size(); i8++) {
            if (!wS.d(list.get(i8))) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public void a(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        for (int i6 = 0; i6 < this.f8330a.length; i6 += 3) {
            K(obj, obj2, i6);
        }
        Y.F(this.f8344o, obj, obj2);
        if (this.f8335f) {
            Y.D(this.f8345p, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public void b(Object obj, V v6, C0597l c0597l) throws Throwable {
        c0597l.getClass();
        l(obj);
        G(this.f8344o, this.f8345p, obj, v6, c0597l);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a  */
    @Override // androidx.datastore.preferences.protobuf.W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = B(r8)
            if (r0 != 0) goto L8
            goto L8e
        L8:
            boolean r0 = r8 instanceof androidx.datastore.preferences.protobuf.AbstractC0603s
            if (r0 == 0) goto L18
            r0 = r8
            androidx.datastore.preferences.protobuf.s r0 = (androidx.datastore.preferences.protobuf.AbstractC0603s) r0
            r0.l()
            r0.k()
            r0.E()
        L18:
            int[] r0 = r7.f8330a
            int r0 = r0.length
            r1 = 0
        L1c:
            if (r1 >= r0) goto L80
            int r2 = r7.k0(r1)
            long r3 = R(r2)
            int r2 = j0(r2)
            r5 = 9
            if (r2 == r5) goto L6a
            r5 = 60
            if (r2 == r5) goto L52
            r5 = 68
            if (r2 == r5) goto L52
            switch(r2) {
                case 17: goto L6a;
                case 18: goto L4c;
                case 19: goto L4c;
                case 20: goto L4c;
                case 21: goto L4c;
                case 22: goto L4c;
                case 23: goto L4c;
                case 24: goto L4c;
                case 25: goto L4c;
                case 26: goto L4c;
                case 27: goto L4c;
                case 28: goto L4c;
                case 29: goto L4c;
                case 30: goto L4c;
                case 31: goto L4c;
                case 32: goto L4c;
                case 33: goto L4c;
                case 34: goto L4c;
                case 35: goto L4c;
                case 36: goto L4c;
                case 37: goto L4c;
                case 38: goto L4c;
                case 39: goto L4c;
                case 40: goto L4c;
                case 41: goto L4c;
                case 42: goto L4c;
                case 43: goto L4c;
                case 44: goto L4c;
                case 45: goto L4c;
                case 46: goto L4c;
                case 47: goto L4c;
                case 48: goto L4c;
                case 49: goto L4c;
                case 50: goto L3a;
                default: goto L39;
            }
        L39:
            goto L7d
        L3a:
            sun.misc.Unsafe r2 = androidx.datastore.preferences.protobuf.K.f8329s
            java.lang.Object r5 = r2.getObject(r8, r3)
            if (r5 == 0) goto L7d
            androidx.datastore.preferences.protobuf.C r6 = r7.f8346q
            java.lang.Object r5 = r6.b(r5)
            r2.putObject(r8, r3, r5)
            goto L7d
        L4c:
            androidx.datastore.preferences.protobuf.w r2 = r7.f8343n
            r2.b(r8, r3)
            goto L7d
        L52:
            int r2 = r7.Q(r1)
            boolean r2 = r7.D(r8, r2, r1)
            if (r2 == 0) goto L7d
            androidx.datastore.preferences.protobuf.W r2 = r7.s(r1)
            sun.misc.Unsafe r5 = androidx.datastore.preferences.protobuf.K.f8329s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.c(r3)
            goto L7d
        L6a:
            boolean r2 = r7.w(r8, r1)
            if (r2 == 0) goto L7d
            androidx.datastore.preferences.protobuf.W r2 = r7.s(r1)
            sun.misc.Unsafe r5 = androidx.datastore.preferences.protobuf.K.f8329s
            java.lang.Object r3 = r5.getObject(r8, r3)
            r2.c(r3)
        L7d:
            int r1 = r1 + 3
            goto L1c
        L80:
            androidx.datastore.preferences.protobuf.c0 r0 = r7.f8344o
            r0.j(r8)
            boolean r0 = r7.f8335f
            if (r0 == 0) goto L8e
            androidx.datastore.preferences.protobuf.m r0 = r7.f8345p
            r0.f(r8)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.K.c(java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    @Override // androidx.datastore.preferences.protobuf.W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(java.lang.Object r15) {
        /*
            r14 = this;
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r1 = 0
            r3 = r0
            r2 = r1
            r4 = r2
        L7:
            int r5 = r14.f8340k
            r6 = 1
            if (r2 >= r5) goto L9b
            int[] r5 = r14.f8339j
            r9 = r5[r2]
            int r5 = r14.Q(r9)
            int r13 = r14.k0(r9)
            int[] r7 = r14.f8330a
            int r8 = r9 + 2
            r7 = r7[r8]
            r8 = r7 & r0
            int r7 = r7 >>> 20
            int r12 = r6 << r7
            if (r8 == r3) goto L32
            if (r8 == r0) goto L2f
            sun.misc.Unsafe r3 = androidx.datastore.preferences.protobuf.K.f8329s
            long r6 = (long) r8
            int r4 = r3.getInt(r15, r6)
        L2f:
            r11 = r4
            r10 = r8
            goto L34
        L32:
            r10 = r3
            r11 = r4
        L34:
            boolean r3 = E(r13)
            r7 = r14
            r8 = r15
            if (r3 == 0) goto L43
            boolean r15 = r7.x(r8, r9, r10, r11, r12)
            if (r15 != 0) goto L43
            return r1
        L43:
            int r15 = j0(r13)
            r3 = 9
            if (r15 == r3) goto L83
            r3 = 17
            if (r15 == r3) goto L83
            r3 = 27
            if (r15 == r3) goto L7c
            r3 = 60
            if (r15 == r3) goto L6b
            r3 = 68
            if (r15 == r3) goto L6b
            r3 = 49
            if (r15 == r3) goto L7c
            r3 = 50
            if (r15 == r3) goto L64
            goto L94
        L64:
            boolean r15 = r14.A(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L6b:
            boolean r15 = r14.D(r8, r5, r9)
            if (r15 == 0) goto L94
            androidx.datastore.preferences.protobuf.W r15 = r14.s(r9)
            boolean r15 = y(r8, r13, r15)
            if (r15 != 0) goto L94
            return r1
        L7c:
            boolean r15 = r14.z(r8, r13, r9)
            if (r15 != 0) goto L94
            return r1
        L83:
            boolean r15 = r7.x(r8, r9, r10, r11, r12)
            if (r15 == 0) goto L94
            androidx.datastore.preferences.protobuf.W r15 = r14.s(r9)
            boolean r15 = y(r8, r13, r15)
            if (r15 != 0) goto L94
            return r1
        L94:
            int r2 = r2 + 1
            r15 = r8
            r3 = r10
            r4 = r11
            goto L7
        L9b:
            r7 = r14
            r8 = r15
            boolean r15 = r7.f8335f
            if (r15 == 0) goto Lae
            androidx.datastore.preferences.protobuf.m r15 = r7.f8345p
            androidx.datastore.preferences.protobuf.p r15 = r15.c(r8)
            boolean r15 = r15.k()
            if (r15 != 0) goto Lae
            return r1
        Lae:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.K.d(java.lang.Object):boolean");
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public void e(Object obj, i0 i0Var) {
        if (i0Var.i() == i0.a.DESCENDING) {
            m0(obj, i0Var);
        } else {
            l0(obj, i0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public boolean f(Object obj, Object obj2) {
        int length = this.f8330a.length;
        for (int i6 = 0; i6 < length; i6 += 3) {
            if (!n(obj, obj2, i6)) {
                return false;
            }
        }
        if (!this.f8344o.g(obj).equals(this.f8344o.g(obj2))) {
            return false;
        }
        if (this.f8335f) {
            return this.f8345p.c(obj).equals(this.f8345p.c(obj2));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.W
    public int g(Object obj) {
        int i6;
        int iH;
        int iP;
        int iW;
        int i7;
        int iO;
        int iQ;
        K k6 = this;
        Object obj2 = obj;
        Unsafe unsafe = f8329s;
        int i8 = 1048575;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 1048575;
        while (i9 < k6.f8330a.length) {
            int iK0 = k6.k0(i9);
            int iJ0 = j0(iK0);
            int iQ2 = k6.Q(i9);
            int i13 = k6.f8330a[i9 + 2];
            int i14 = i13 & i8;
            if (iJ0 <= 17) {
                if (i14 != i12) {
                    i10 = i14 == i8 ? 0 : unsafe.getInt(obj2, i14);
                    i12 = i14;
                }
                i6 = 1 << (i13 >>> 20);
            } else {
                i6 = 0;
            }
            int i15 = i11;
            long jR = R(iK0);
            if (iJ0 < EnumC0602q.f8547a0.e() || iJ0 > EnumC0602q.f8560n0.e()) {
                i14 = 0;
            }
            switch (iJ0) {
                case 0:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iH = CodedOutputStream.h(iQ2, 0.0d);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 1:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iP = CodedOutputStream.p(iQ2, 0.0f);
                        i11 = i15 + iP;
                        k6 = this;
                        obj2 = obj;
                        break;
                    }
                    k6 = this;
                    obj2 = obj;
                    i11 = i15;
                    break;
                case 2:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iW = CodedOutputStream.w(iQ2, unsafe.getLong(obj2, jR));
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case 3:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iW = CodedOutputStream.R(iQ2, unsafe.getLong(obj2, jR));
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case 4:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iW = CodedOutputStream.u(iQ2, unsafe.getInt(obj2, jR));
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case 5:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iP = CodedOutputStream.n(iQ2, 0L);
                        i11 = i15 + iP;
                        k6 = this;
                        obj2 = obj;
                        break;
                    }
                    k6 = this;
                    obj2 = obj;
                    i11 = i15;
                    break;
                case 6:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iP = CodedOutputStream.l(iQ2, 0);
                        i11 = i15 + iP;
                        k6 = this;
                        obj2 = obj;
                        break;
                    }
                    k6 = this;
                    obj2 = obj;
                    i11 = i15;
                    break;
                case 7:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iP = CodedOutputStream.c(iQ2, true);
                        i11 = i15 + iP;
                        k6 = this;
                        obj2 = obj;
                        break;
                    }
                    k6 = this;
                    obj2 = obj;
                    i11 = i15;
                    break;
                case 8:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        Object object = unsafe.getObject(obj2, jR);
                        iW = object instanceof AbstractC0591f ? CodedOutputStream.f(iQ2, (AbstractC0591f) object) : CodedOutputStream.M(iQ2, (String) object);
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case 9:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iH = Y.o(iQ2, unsafe.getObject(obj2, jR), k6.s(i9));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 10:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iW = CodedOutputStream.f(iQ2, (AbstractC0591f) unsafe.getObject(obj2, jR));
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case 11:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iW = CodedOutputStream.P(iQ2, unsafe.getInt(obj2, jR));
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iW = CodedOutputStream.j(iQ2, unsafe.getInt(obj2, jR));
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iP = CodedOutputStream.E(iQ2, 0);
                        i11 = i15 + iP;
                        k6 = this;
                        obj2 = obj;
                        break;
                    }
                    k6 = this;
                    obj2 = obj;
                    i11 = i15;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iP = CodedOutputStream.G(iQ2, 0L);
                        i11 = i15 + iP;
                        k6 = this;
                        obj2 = obj;
                        break;
                    }
                    k6 = this;
                    obj2 = obj;
                    i11 = i15;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iW = CodedOutputStream.I(iQ2, unsafe.getInt(obj2, jR));
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case 16:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iW = CodedOutputStream.K(iQ2, unsafe.getLong(obj2, jR));
                        i11 = i15 + iW;
                        k6 = this;
                        break;
                    }
                    k6 = this;
                    i11 = i15;
                    break;
                case 17:
                    if (k6.x(obj2, i9, i12, i10, i6)) {
                        iH = CodedOutputStream.r(iQ2, (H) unsafe.getObject(obj2, jR), k6.s(i9));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                    iH = Y.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                    iH = Y.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                    iH = Y.m(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                    iH = Y.x(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                    iH = Y.k(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                    iH = Y.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                    iH = Y.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                    iH = Y.a(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                    iH = Y.u(iQ2, (List) unsafe.getObject(obj2, jR));
                    i11 = i15 + iH;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                    iH = Y.p(iQ2, (List) unsafe.getObject(obj2, jR), k6.s(i9));
                    i11 = i15 + iH;
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    iH = Y.c(iQ2, (List) unsafe.getObject(obj2, jR));
                    i11 = i15 + iH;
                    break;
                case 29:
                    iH = Y.v(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case 30:
                    iH = Y.d(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case 31:
                    iH = Y.f(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    iH = Y.h(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case 33:
                    iH = Y.q(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case 34:
                    iH = Y.s(iQ2, (List) unsafe.getObject(obj2, jR), false);
                    i11 = i15 + iH;
                    break;
                case 35:
                    i7 = Y.i((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 36:
                    i7 = Y.g((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 37:
                    i7 = Y.n((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 38:
                    i7 = Y.y((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 39:
                    i7 = Y.l((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 40:
                    i7 = Y.i((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 41:
                    i7 = Y.g((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 42:
                    i7 = Y.b((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 43:
                    i7 = Y.w((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 44:
                    i7 = Y.e((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 45:
                    i7 = Y.g((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 46:
                    i7 = Y.i((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 47:
                    i7 = Y.r((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 48:
                    i7 = Y.t((List) unsafe.getObject(obj2, jR));
                    if (i7 > 0) {
                        if (k6.f8338i) {
                            unsafe.putInt(obj2, i14, i7);
                        }
                        iO = CodedOutputStream.O(iQ2);
                        iQ = CodedOutputStream.Q(i7);
                        i11 = i15 + iO + iQ + i7;
                        break;
                    }
                    i11 = i15;
                    break;
                case 49:
                    iH = Y.j(iQ2, (List) unsafe.getObject(obj2, jR), k6.s(i9));
                    i11 = i15 + iH;
                    break;
                case 50:
                    iH = k6.f8346q.f(iQ2, unsafe.getObject(obj2, jR), k6.r(i9));
                    i11 = i15 + iH;
                    break;
                case 51:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.h(iQ2, 0.0d);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 52:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.p(iQ2, 0.0f);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 53:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.w(iQ2, W(obj2, jR));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 54:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.R(iQ2, W(obj2, jR));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 55:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.u(iQ2, V(obj2, jR));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 56:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.n(iQ2, 0L);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 57:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.l(iQ2, 0);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 58:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.c(iQ2, true);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 59:
                    if (k6.D(obj2, iQ2, i9)) {
                        Object object2 = unsafe.getObject(obj2, jR);
                        iH = object2 instanceof AbstractC0591f ? CodedOutputStream.f(iQ2, (AbstractC0591f) object2) : CodedOutputStream.M(iQ2, (String) object2);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 60:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = Y.o(iQ2, unsafe.getObject(obj2, jR), k6.s(i9));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 61:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.f(iQ2, (AbstractC0591f) unsafe.getObject(obj2, jR));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 62:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.P(iQ2, V(obj2, jR));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 63:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.j(iQ2, V(obj2, jR));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.E(iQ2, 0);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 65:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.G(iQ2, 0L);
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 66:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.I(iQ2, V(obj2, jR));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 67:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.K(iQ2, W(obj2, jR));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                case 68:
                    if (k6.D(obj2, iQ2, i9)) {
                        iH = CodedOutputStream.r(iQ2, (H) unsafe.getObject(obj2, jR), k6.s(i9));
                        i11 = i15 + iH;
                        break;
                    }
                    i11 = i15;
                    break;
                default:
                    i11 = i15;
                    break;
            }
            i9 += 3;
            i8 = 1048575;
        }
        int iT = i11 + k6.t(k6.f8344o, obj2);
        return k6.f8335f ? iT + k6.f8345p.c(obj2).h() : iT;
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public Object h() {
        return this.f8342m.a(this.f8334e);
    }

    @Override // androidx.datastore.preferences.protobuf.W
    public int i(Object obj) {
        int i6;
        int iF;
        int length = this.f8330a.length;
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8 += 3) {
            int iK0 = k0(i8);
            int iQ = Q(i8);
            long jR = R(iK0);
            int iHashCode = 37;
            switch (j0(iK0)) {
                case 0:
                    i6 = i7 * 53;
                    iF = AbstractC0604t.f(Double.doubleToLongBits(f0.u(obj, jR)));
                    i7 = i6 + iF;
                    break;
                case 1:
                    i6 = i7 * 53;
                    iF = Float.floatToIntBits(f0.v(obj, jR));
                    i7 = i6 + iF;
                    break;
                case 2:
                    i6 = i7 * 53;
                    iF = AbstractC0604t.f(f0.x(obj, jR));
                    i7 = i6 + iF;
                    break;
                case 3:
                    i6 = i7 * 53;
                    iF = AbstractC0604t.f(f0.x(obj, jR));
                    i7 = i6 + iF;
                    break;
                case 4:
                    i6 = i7 * 53;
                    iF = f0.w(obj, jR);
                    i7 = i6 + iF;
                    break;
                case 5:
                    i6 = i7 * 53;
                    iF = AbstractC0604t.f(f0.x(obj, jR));
                    i7 = i6 + iF;
                    break;
                case 6:
                    i6 = i7 * 53;
                    iF = f0.w(obj, jR);
                    i7 = i6 + iF;
                    break;
                case 7:
                    i6 = i7 * 53;
                    iF = AbstractC0604t.c(f0.p(obj, jR));
                    i7 = i6 + iF;
                    break;
                case 8:
                    i6 = i7 * 53;
                    iF = ((String) f0.z(obj, jR)).hashCode();
                    i7 = i6 + iF;
                    break;
                case 9:
                    Object objZ = f0.z(obj, jR);
                    if (objZ != null) {
                        iHashCode = objZ.hashCode();
                    }
                    i7 = (i7 * 53) + iHashCode;
                    break;
                case 10:
                    i6 = i7 * 53;
                    iF = f0.z(obj, jR).hashCode();
                    i7 = i6 + iF;
                    break;
                case 11:
                    i6 = i7 * 53;
                    iF = f0.w(obj, jR);
                    i7 = i6 + iF;
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    i6 = i7 * 53;
                    iF = f0.w(obj, jR);
                    i7 = i6 + iF;
                    break;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    i6 = i7 * 53;
                    iF = f0.w(obj, jR);
                    i7 = i6 + iF;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    i6 = i7 * 53;
                    iF = AbstractC0604t.f(f0.x(obj, jR));
                    i7 = i6 + iF;
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    i6 = i7 * 53;
                    iF = f0.w(obj, jR);
                    i7 = i6 + iF;
                    break;
                case 16:
                    i6 = i7 * 53;
                    iF = AbstractC0604t.f(f0.x(obj, jR));
                    i7 = i6 + iF;
                    break;
                case 17:
                    Object objZ2 = f0.z(obj, jR);
                    if (objZ2 != null) {
                        iHashCode = objZ2.hashCode();
                    }
                    i7 = (i7 * 53) + iHashCode;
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
                    i6 = i7 * 53;
                    iF = f0.z(obj, jR).hashCode();
                    i7 = i6 + iF;
                    break;
                case 50:
                    i6 = i7 * 53;
                    iF = f0.z(obj, jR).hashCode();
                    i7 = i6 + iF;
                    break;
                case 51:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = AbstractC0604t.f(Double.doubleToLongBits(T(obj, jR)));
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = Float.floatToIntBits(U(obj, jR));
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = AbstractC0604t.f(W(obj, jR));
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = AbstractC0604t.f(W(obj, jR));
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = V(obj, jR);
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = AbstractC0604t.f(W(obj, jR));
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = V(obj, jR);
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = AbstractC0604t.c(S(obj, jR));
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = ((String) f0.z(obj, jR)).hashCode();
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = f0.z(obj, jR).hashCode();
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = f0.z(obj, jR).hashCode();
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = V(obj, jR);
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = V(obj, jR);
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = V(obj, jR);
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = AbstractC0604t.f(W(obj, jR));
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = V(obj, jR);
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = AbstractC0604t.f(W(obj, jR));
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (D(obj, iQ, i8)) {
                        i6 = i7 * 53;
                        iF = f0.z(obj, jR).hashCode();
                        i7 = i6 + iF;
                        break;
                    } else {
                        break;
                    }
            }
        }
        int iHashCode2 = (i7 * 53) + this.f8344o.g(obj).hashCode();
        return this.f8335f ? (iHashCode2 * 53) + this.f8345p.c(obj).hashCode() : iHashCode2;
    }
}
