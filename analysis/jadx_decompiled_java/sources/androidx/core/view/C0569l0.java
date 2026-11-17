package androidx.core.view;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.core.view.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0569l0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C0569l0 f8147b;

    /* renamed from: a, reason: collision with root package name */
    private final l f8148a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static Field f8149a;

        /* renamed from: b, reason: collision with root package name */
        private static Field f8150b;

        /* renamed from: c, reason: collision with root package name */
        private static Field f8151c;

        /* renamed from: d, reason: collision with root package name */
        private static boolean f8152d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f8149a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f8150b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                f8151c = declaredField3;
                declaredField3.setAccessible(true);
                f8152d = true;
            } catch (ReflectiveOperationException e6) {
                Log.w("WindowInsetsCompat", "Failed to get visible insets from AttachInfo " + e6.getMessage(), e6);
            }
        }

        public static C0569l0 a(View view) throws IllegalAccessException, IllegalArgumentException {
            if (f8152d && view.isAttachedToWindow()) {
                try {
                    Object obj = f8149a.get(view.getRootView());
                    if (obj != null) {
                        Rect rect = (Rect) f8150b.get(obj);
                        Rect rect2 = (Rect) f8151c.get(obj);
                        if (rect != null && rect2 != null) {
                            C0569l0 c0569l0A = new b().b(androidx.core.graphics.b.c(rect)).c(androidx.core.graphics.b.c(rect2)).a();
                            c0569l0A.s(c0569l0A);
                            c0569l0A.d(view.getRootView());
                            return c0569l0A;
                        }
                    }
                } catch (IllegalAccessException e6) {
                    Log.w("WindowInsetsCompat", "Failed to get insets from AttachInfo. " + e6.getMessage(), e6);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$e */
    private static class e extends d {
        e() {
        }

        e(C0569l0 c0569l0) {
            super(c0569l0);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$f */
    private static class f {

        /* renamed from: a, reason: collision with root package name */
        private final C0569l0 f8161a;

        /* renamed from: b, reason: collision with root package name */
        androidx.core.graphics.b[] f8162b;

        f() {
            this(new C0569l0((C0569l0) null));
        }

        protected final void a() {
            androidx.core.graphics.b[] bVarArr = this.f8162b;
            if (bVarArr != null) {
                androidx.core.graphics.b bVarF = bVarArr[m.b(1)];
                androidx.core.graphics.b bVarF2 = this.f8162b[m.b(2)];
                if (bVarF2 == null) {
                    bVarF2 = this.f8161a.f(2);
                }
                if (bVarF == null) {
                    bVarF = this.f8161a.f(1);
                }
                f(androidx.core.graphics.b.a(bVarF, bVarF2));
                androidx.core.graphics.b bVar = this.f8162b[m.b(16)];
                if (bVar != null) {
                    e(bVar);
                }
                androidx.core.graphics.b bVar2 = this.f8162b[m.b(32)];
                if (bVar2 != null) {
                    c(bVar2);
                }
                androidx.core.graphics.b bVar3 = this.f8162b[m.b(64)];
                if (bVar3 != null) {
                    g(bVar3);
                }
            }
        }

        abstract C0569l0 b();

        abstract void d(androidx.core.graphics.b bVar);

        abstract void f(androidx.core.graphics.b bVar);

        f(C0569l0 c0569l0) {
            this.f8161a = c0569l0;
        }

        void c(androidx.core.graphics.b bVar) {
        }

        void e(androidx.core.graphics.b bVar) {
        }

        void g(androidx.core.graphics.b bVar) {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$i */
    private static class i extends h {
        i(C0569l0 c0569l0, WindowInsets windowInsets) {
            super(c0569l0, windowInsets);
        }

        @Override // androidx.core.view.C0569l0.l
        C0569l0 a() {
            return C0569l0.v(this.f8168c.consumeDisplayCutout());
        }

        @Override // androidx.core.view.C0569l0.g, androidx.core.view.C0569l0.l
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return Objects.equals(this.f8168c, iVar.f8168c) && Objects.equals(this.f8172g, iVar.f8172g);
        }

        @Override // androidx.core.view.C0569l0.l
        r f() {
            return r.e(this.f8168c.getDisplayCutout());
        }

        @Override // androidx.core.view.C0569l0.l
        public int hashCode() {
            return this.f8168c.hashCode();
        }

        i(C0569l0 c0569l0, i iVar) {
            super(c0569l0, iVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$k */
    private static class k extends j {

        /* renamed from: q, reason: collision with root package name */
        static final C0569l0 f8177q = C0569l0.v(WindowInsets.CONSUMED);

        k(C0569l0 c0569l0, WindowInsets windowInsets) {
            super(c0569l0, windowInsets);
        }

        @Override // androidx.core.view.C0569l0.g, androidx.core.view.C0569l0.l
        public androidx.core.graphics.b g(int i6) {
            return androidx.core.graphics.b.d(this.f8168c.getInsets(n.a(i6)));
        }

        @Override // androidx.core.view.C0569l0.g, androidx.core.view.C0569l0.l
        public boolean p(int i6) {
            return this.f8168c.isVisible(n.a(i6));
        }

        k(C0569l0 c0569l0, k kVar) {
            super(c0569l0, kVar);
        }

        @Override // androidx.core.view.C0569l0.g, androidx.core.view.C0569l0.l
        final void d(View view) {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$m */
    public static final class m {
        public static int a() {
            return IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT;
        }

        static int b(int i6) {
            if (i6 == 1) {
                return 0;
            }
            if (i6 == 2) {
                return 1;
            }
            if (i6 == 4) {
                return 2;
            }
            if (i6 == 8) {
                return 3;
            }
            if (i6 == 16) {
                return 4;
            }
            if (i6 == 32) {
                return 5;
            }
            if (i6 == 64) {
                return 6;
            }
            if (i6 == 128) {
                return 7;
            }
            if (i6 == 256) {
                return 8;
            }
            throw new IllegalArgumentException("type needs to be >= FIRST and <= LAST, type=" + i6);
        }

        public static int c() {
            return 2;
        }

        public static int d() {
            return 1;
        }

        public static int e() {
            return 7;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$n */
    private static final class n {
        static int a(int i6) {
            int iStatusBars;
            int i7 = 0;
            for (int i8 = 1; i8 <= 256; i8 <<= 1) {
                if ((i6 & i8) != 0) {
                    if (i8 == 1) {
                        iStatusBars = WindowInsets.Type.statusBars();
                    } else if (i8 == 2) {
                        iStatusBars = WindowInsets.Type.navigationBars();
                    } else if (i8 == 4) {
                        iStatusBars = WindowInsets.Type.captionBar();
                    } else if (i8 == 8) {
                        iStatusBars = WindowInsets.Type.ime();
                    } else if (i8 == 16) {
                        iStatusBars = WindowInsets.Type.systemGestures();
                    } else if (i8 == 32) {
                        iStatusBars = WindowInsets.Type.mandatorySystemGestures();
                    } else if (i8 == 64) {
                        iStatusBars = WindowInsets.Type.tappableElement();
                    } else if (i8 == 128) {
                        iStatusBars = WindowInsets.Type.displayCutout();
                    }
                    i7 |= iStatusBars;
                }
            }
            return i7;
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 30) {
            f8147b = k.f8177q;
        } else {
            f8147b = l.f8178b;
        }
    }

    private C0569l0(WindowInsets windowInsets) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            this.f8148a = new k(this, windowInsets);
            return;
        }
        if (i6 >= 29) {
            this.f8148a = new j(this, windowInsets);
        } else if (i6 >= 28) {
            this.f8148a = new i(this, windowInsets);
        } else {
            this.f8148a = new h(this, windowInsets);
        }
    }

    static androidx.core.graphics.b m(androidx.core.graphics.b bVar, int i6, int i7, int i8, int i9) {
        int iMax = Math.max(0, bVar.f7999a - i6);
        int iMax2 = Math.max(0, bVar.f8000b - i7);
        int iMax3 = Math.max(0, bVar.f8001c - i8);
        int iMax4 = Math.max(0, bVar.f8002d - i9);
        return (iMax == i6 && iMax2 == i7 && iMax3 == i8 && iMax4 == i9) ? bVar : androidx.core.graphics.b.b(iMax, iMax2, iMax3, iMax4);
    }

    public static C0569l0 v(WindowInsets windowInsets) {
        return w(windowInsets, null);
    }

    public static C0569l0 w(WindowInsets windowInsets, View view) {
        C0569l0 c0569l0 = new C0569l0((WindowInsets) r.f.f(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            c0569l0.s(X.y(view));
            c0569l0.d(view.getRootView());
        }
        return c0569l0;
    }

    public C0569l0 a() {
        return this.f8148a.a();
    }

    public C0569l0 b() {
        return this.f8148a.b();
    }

    public C0569l0 c() {
        return this.f8148a.c();
    }

    void d(View view) {
        this.f8148a.d(view);
    }

    public r e() {
        return this.f8148a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0569l0) {
            return r.b.a(this.f8148a, ((C0569l0) obj).f8148a);
        }
        return false;
    }

    public androidx.core.graphics.b f(int i6) {
        return this.f8148a.g(i6);
    }

    public androidx.core.graphics.b g() {
        return this.f8148a.i();
    }

    public int h() {
        return this.f8148a.k().f8002d;
    }

    public int hashCode() {
        l lVar = this.f8148a;
        if (lVar == null) {
            return 0;
        }
        return lVar.hashCode();
    }

    public int i() {
        return this.f8148a.k().f7999a;
    }

    public int j() {
        return this.f8148a.k().f8001c;
    }

    public int k() {
        return this.f8148a.k().f8000b;
    }

    public C0569l0 l(int i6, int i7, int i8, int i9) {
        return this.f8148a.m(i6, i7, i8, i9);
    }

    public boolean n() {
        return this.f8148a.n();
    }

    public boolean o(int i6) {
        return this.f8148a.p(i6);
    }

    public C0569l0 p(int i6, int i7, int i8, int i9) {
        return new b(this).c(androidx.core.graphics.b.b(i6, i7, i8, i9)).a();
    }

    void q(androidx.core.graphics.b[] bVarArr) {
        this.f8148a.q(bVarArr);
    }

    void r(androidx.core.graphics.b bVar) {
        this.f8148a.r(bVar);
    }

    void s(C0569l0 c0569l0) {
        this.f8148a.s(c0569l0);
    }

    void t(androidx.core.graphics.b bVar) {
        this.f8148a.t(bVar);
    }

    public WindowInsets u() {
        l lVar = this.f8148a;
        if (lVar instanceof g) {
            return ((g) lVar).f8168c;
        }
        return null;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$c */
    private static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private static Field f8154e = null;

        /* renamed from: f, reason: collision with root package name */
        private static boolean f8155f = false;

        /* renamed from: g, reason: collision with root package name */
        private static Constructor f8156g = null;

        /* renamed from: h, reason: collision with root package name */
        private static boolean f8157h = false;

        /* renamed from: c, reason: collision with root package name */
        private WindowInsets f8158c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.b f8159d;

        c() {
            this.f8158c = h();
        }

        private static WindowInsets h() {
            if (!f8155f) {
                try {
                    f8154e = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e6);
                }
                f8155f = true;
            }
            Field field = f8154e;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e7);
                }
            }
            if (!f8157h) {
                try {
                    f8156g = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e8);
                }
                f8157h = true;
            }
            Constructor constructor = f8156g;
            if (constructor != null) {
                try {
                    return (WindowInsets) constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e9) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e9);
                }
            }
            return null;
        }

        @Override // androidx.core.view.C0569l0.f
        C0569l0 b() {
            a();
            C0569l0 c0569l0V = C0569l0.v(this.f8158c);
            c0569l0V.q(this.f8162b);
            c0569l0V.t(this.f8159d);
            return c0569l0V;
        }

        @Override // androidx.core.view.C0569l0.f
        void d(androidx.core.graphics.b bVar) {
            this.f8159d = bVar;
        }

        @Override // androidx.core.view.C0569l0.f
        void f(androidx.core.graphics.b bVar) {
            WindowInsets windowInsets = this.f8158c;
            if (windowInsets != null) {
                this.f8158c = windowInsets.replaceSystemWindowInsets(bVar.f7999a, bVar.f8000b, bVar.f8001c, bVar.f8002d);
            }
        }

        c(C0569l0 c0569l0) {
            super(c0569l0);
            this.f8158c = c0569l0.u();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$d */
    private static class d extends f {

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets.Builder f8160c;

        d() {
            this.f8160c = t0.a();
        }

        @Override // androidx.core.view.C0569l0.f
        C0569l0 b() {
            a();
            C0569l0 c0569l0V = C0569l0.v(this.f8160c.build());
            c0569l0V.q(this.f8162b);
            return c0569l0V;
        }

        @Override // androidx.core.view.C0569l0.f
        void c(androidx.core.graphics.b bVar) {
            this.f8160c.setMandatorySystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.C0569l0.f
        void d(androidx.core.graphics.b bVar) {
            this.f8160c.setStableInsets(bVar.e());
        }

        @Override // androidx.core.view.C0569l0.f
        void e(androidx.core.graphics.b bVar) {
            this.f8160c.setSystemGestureInsets(bVar.e());
        }

        @Override // androidx.core.view.C0569l0.f
        void f(androidx.core.graphics.b bVar) {
            this.f8160c.setSystemWindowInsets(bVar.e());
        }

        @Override // androidx.core.view.C0569l0.f
        void g(androidx.core.graphics.b bVar) {
            this.f8160c.setTappableElementInsets(bVar.e());
        }

        d(C0569l0 c0569l0) {
            WindowInsets.Builder builderA;
            super(c0569l0);
            WindowInsets windowInsetsU = c0569l0.u();
            if (windowInsetsU != null) {
                builderA = s0.a(windowInsetsU);
            } else {
                builderA = t0.a();
            }
            this.f8160c = builderA;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$h */
    private static class h extends g {

        /* renamed from: m, reason: collision with root package name */
        private androidx.core.graphics.b f8173m;

        h(C0569l0 c0569l0, WindowInsets windowInsets) {
            super(c0569l0, windowInsets);
            this.f8173m = null;
        }

        @Override // androidx.core.view.C0569l0.l
        C0569l0 b() {
            return C0569l0.v(this.f8168c.consumeStableInsets());
        }

        @Override // androidx.core.view.C0569l0.l
        C0569l0 c() {
            return C0569l0.v(this.f8168c.consumeSystemWindowInsets());
        }

        @Override // androidx.core.view.C0569l0.l
        final androidx.core.graphics.b i() {
            if (this.f8173m == null) {
                this.f8173m = androidx.core.graphics.b.b(this.f8168c.getStableInsetLeft(), this.f8168c.getStableInsetTop(), this.f8168c.getStableInsetRight(), this.f8168c.getStableInsetBottom());
            }
            return this.f8173m;
        }

        @Override // androidx.core.view.C0569l0.l
        boolean n() {
            return this.f8168c.isConsumed();
        }

        @Override // androidx.core.view.C0569l0.l
        public void t(androidx.core.graphics.b bVar) {
            this.f8173m = bVar;
        }

        h(C0569l0 c0569l0, h hVar) {
            super(c0569l0, hVar);
            this.f8173m = null;
            this.f8173m = hVar.f8173m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$g */
    private static class g extends l {

        /* renamed from: h, reason: collision with root package name */
        private static boolean f8163h = false;

        /* renamed from: i, reason: collision with root package name */
        private static Method f8164i;

        /* renamed from: j, reason: collision with root package name */
        private static Class f8165j;

        /* renamed from: k, reason: collision with root package name */
        private static Field f8166k;

        /* renamed from: l, reason: collision with root package name */
        private static Field f8167l;

        /* renamed from: c, reason: collision with root package name */
        final WindowInsets f8168c;

        /* renamed from: d, reason: collision with root package name */
        private androidx.core.graphics.b[] f8169d;

        /* renamed from: e, reason: collision with root package name */
        private androidx.core.graphics.b f8170e;

        /* renamed from: f, reason: collision with root package name */
        private C0569l0 f8171f;

        /* renamed from: g, reason: collision with root package name */
        androidx.core.graphics.b f8172g;

        g(C0569l0 c0569l0, WindowInsets windowInsets) {
            super(c0569l0);
            this.f8170e = null;
            this.f8168c = windowInsets;
        }

        @SuppressLint({"WrongConstant"})
        private androidx.core.graphics.b u(int i6, boolean z6) {
            androidx.core.graphics.b bVarA = androidx.core.graphics.b.f7998e;
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    bVarA = androidx.core.graphics.b.a(bVarA, v(i7, z6));
                }
            }
            return bVarA;
        }

        private androidx.core.graphics.b w() {
            C0569l0 c0569l0 = this.f8171f;
            return c0569l0 != null ? c0569l0.g() : androidx.core.graphics.b.f7998e;
        }

        private androidx.core.graphics.b x(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!f8163h) {
                z();
            }
            Method method = f8164i;
            if (method != null && f8165j != null && f8166k != null) {
                try {
                    Object objInvoke = method.invoke(view, null);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f8166k.get(f8167l.get(objInvoke));
                    if (rect != null) {
                        return androidx.core.graphics.b.c(rect);
                    }
                    return null;
                } catch (ReflectiveOperationException e6) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void z() throws ClassNotFoundException, SecurityException {
            try {
                f8164i = View.class.getDeclaredMethod("getViewRootImpl", null);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f8165j = cls;
                f8166k = cls.getDeclaredField("mVisibleInsets");
                f8167l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
                f8166k.setAccessible(true);
                f8167l.setAccessible(true);
            } catch (ReflectiveOperationException e6) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e6.getMessage(), e6);
            }
            f8163h = true;
        }

        @Override // androidx.core.view.C0569l0.l
        void d(View view) throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException, InvocationTargetException {
            androidx.core.graphics.b bVarX = x(view);
            if (bVarX == null) {
                bVarX = androidx.core.graphics.b.f7998e;
            }
            r(bVarX);
        }

        @Override // androidx.core.view.C0569l0.l
        void e(C0569l0 c0569l0) {
            c0569l0.s(this.f8171f);
            c0569l0.r(this.f8172g);
        }

        @Override // androidx.core.view.C0569l0.l
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f8172g, ((g) obj).f8172g);
            }
            return false;
        }

        @Override // androidx.core.view.C0569l0.l
        public androidx.core.graphics.b g(int i6) {
            return u(i6, false);
        }

        @Override // androidx.core.view.C0569l0.l
        final androidx.core.graphics.b k() {
            if (this.f8170e == null) {
                this.f8170e = androidx.core.graphics.b.b(this.f8168c.getSystemWindowInsetLeft(), this.f8168c.getSystemWindowInsetTop(), this.f8168c.getSystemWindowInsetRight(), this.f8168c.getSystemWindowInsetBottom());
            }
            return this.f8170e;
        }

        @Override // androidx.core.view.C0569l0.l
        C0569l0 m(int i6, int i7, int i8, int i9) {
            b bVar = new b(C0569l0.v(this.f8168c));
            bVar.c(C0569l0.m(k(), i6, i7, i8, i9));
            bVar.b(C0569l0.m(i(), i6, i7, i8, i9));
            return bVar.a();
        }

        @Override // androidx.core.view.C0569l0.l
        boolean o() {
            return this.f8168c.isRound();
        }

        @Override // androidx.core.view.C0569l0.l
        @SuppressLint({"WrongConstant"})
        boolean p(int i6) {
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0 && !y(i7)) {
                    return false;
                }
            }
            return true;
        }

        @Override // androidx.core.view.C0569l0.l
        public void q(androidx.core.graphics.b[] bVarArr) {
            this.f8169d = bVarArr;
        }

        @Override // androidx.core.view.C0569l0.l
        void r(androidx.core.graphics.b bVar) {
            this.f8172g = bVar;
        }

        @Override // androidx.core.view.C0569l0.l
        void s(C0569l0 c0569l0) {
            this.f8171f = c0569l0;
        }

        protected androidx.core.graphics.b v(int i6, boolean z6) {
            androidx.core.graphics.b bVarG;
            int i7;
            if (i6 == 1) {
                return z6 ? androidx.core.graphics.b.b(0, Math.max(w().f8000b, k().f8000b), 0, 0) : androidx.core.graphics.b.b(0, k().f8000b, 0, 0);
            }
            if (i6 == 2) {
                if (z6) {
                    androidx.core.graphics.b bVarW = w();
                    androidx.core.graphics.b bVarI = i();
                    return androidx.core.graphics.b.b(Math.max(bVarW.f7999a, bVarI.f7999a), 0, Math.max(bVarW.f8001c, bVarI.f8001c), Math.max(bVarW.f8002d, bVarI.f8002d));
                }
                androidx.core.graphics.b bVarK = k();
                C0569l0 c0569l0 = this.f8171f;
                bVarG = c0569l0 != null ? c0569l0.g() : null;
                int iMin = bVarK.f8002d;
                if (bVarG != null) {
                    iMin = Math.min(iMin, bVarG.f8002d);
                }
                return androidx.core.graphics.b.b(bVarK.f7999a, 0, bVarK.f8001c, iMin);
            }
            if (i6 != 8) {
                if (i6 == 16) {
                    return j();
                }
                if (i6 == 32) {
                    return h();
                }
                if (i6 == 64) {
                    return l();
                }
                if (i6 != 128) {
                    return androidx.core.graphics.b.f7998e;
                }
                C0569l0 c0569l02 = this.f8171f;
                r rVarE = c0569l02 != null ? c0569l02.e() : f();
                return rVarE != null ? androidx.core.graphics.b.b(rVarE.b(), rVarE.d(), rVarE.c(), rVarE.a()) : androidx.core.graphics.b.f7998e;
            }
            androidx.core.graphics.b[] bVarArr = this.f8169d;
            bVarG = bVarArr != null ? bVarArr[m.b(8)] : null;
            if (bVarG != null) {
                return bVarG;
            }
            androidx.core.graphics.b bVarK2 = k();
            androidx.core.graphics.b bVarW2 = w();
            int i8 = bVarK2.f8002d;
            if (i8 > bVarW2.f8002d) {
                return androidx.core.graphics.b.b(0, 0, 0, i8);
            }
            androidx.core.graphics.b bVar = this.f8172g;
            return (bVar == null || bVar.equals(androidx.core.graphics.b.f7998e) || (i7 = this.f8172g.f8002d) <= bVarW2.f8002d) ? androidx.core.graphics.b.f7998e : androidx.core.graphics.b.b(0, 0, 0, i7);
        }

        protected boolean y(int i6) {
            if (i6 != 1 && i6 != 2) {
                if (i6 == 4) {
                    return false;
                }
                if (i6 != 8 && i6 != 128) {
                    return true;
                }
            }
            return !v(i6, false).equals(androidx.core.graphics.b.f7998e);
        }

        g(C0569l0 c0569l0, g gVar) {
            this(c0569l0, new WindowInsets(gVar.f8168c));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$j */
    private static class j extends i {

        /* renamed from: n, reason: collision with root package name */
        private androidx.core.graphics.b f8174n;

        /* renamed from: o, reason: collision with root package name */
        private androidx.core.graphics.b f8175o;

        /* renamed from: p, reason: collision with root package name */
        private androidx.core.graphics.b f8176p;

        j(C0569l0 c0569l0, WindowInsets windowInsets) {
            super(c0569l0, windowInsets);
            this.f8174n = null;
            this.f8175o = null;
            this.f8176p = null;
        }

        @Override // androidx.core.view.C0569l0.l
        androidx.core.graphics.b h() {
            if (this.f8175o == null) {
                this.f8175o = androidx.core.graphics.b.d(this.f8168c.getMandatorySystemGestureInsets());
            }
            return this.f8175o;
        }

        @Override // androidx.core.view.C0569l0.l
        androidx.core.graphics.b j() {
            if (this.f8174n == null) {
                this.f8174n = androidx.core.graphics.b.d(this.f8168c.getSystemGestureInsets());
            }
            return this.f8174n;
        }

        @Override // androidx.core.view.C0569l0.l
        androidx.core.graphics.b l() {
            if (this.f8176p == null) {
                this.f8176p = androidx.core.graphics.b.d(this.f8168c.getTappableElementInsets());
            }
            return this.f8176p;
        }

        @Override // androidx.core.view.C0569l0.g, androidx.core.view.C0569l0.l
        C0569l0 m(int i6, int i7, int i8, int i9) {
            return C0569l0.v(this.f8168c.inset(i6, i7, i8, i9));
        }

        j(C0569l0 c0569l0, j jVar) {
            super(c0569l0, jVar);
            this.f8174n = null;
            this.f8175o = null;
            this.f8176p = null;
        }

        @Override // androidx.core.view.C0569l0.h, androidx.core.view.C0569l0.l
        public void t(androidx.core.graphics.b bVar) {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final f f8153a;

        public b() {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                this.f8153a = new e();
            } else if (i6 >= 29) {
                this.f8153a = new d();
            } else {
                this.f8153a = new c();
            }
        }

        public C0569l0 a() {
            return this.f8153a.b();
        }

        public b b(androidx.core.graphics.b bVar) {
            this.f8153a.d(bVar);
            return this;
        }

        public b c(androidx.core.graphics.b bVar) {
            this.f8153a.f(bVar);
            return this;
        }

        public b(C0569l0 c0569l0) {
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30) {
                this.f8153a = new e(c0569l0);
            } else if (i6 >= 29) {
                this.f8153a = new d(c0569l0);
            } else {
                this.f8153a = new c(c0569l0);
            }
        }
    }

    public C0569l0(C0569l0 c0569l0) {
        if (c0569l0 != null) {
            l lVar = c0569l0.f8148a;
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 30 && (lVar instanceof k)) {
                this.f8148a = new k(this, (k) lVar);
            } else if (i6 >= 29 && (lVar instanceof j)) {
                this.f8148a = new j(this, (j) lVar);
            } else if (i6 >= 28 && (lVar instanceof i)) {
                this.f8148a = new i(this, (i) lVar);
            } else if (lVar instanceof h) {
                this.f8148a = new h(this, (h) lVar);
            } else if (lVar instanceof g) {
                this.f8148a = new g(this, (g) lVar);
            } else {
                this.f8148a = new l(this);
            }
            lVar.e(this);
            return;
        }
        this.f8148a = new l(this);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.l0$l */
    private static class l {

        /* renamed from: b, reason: collision with root package name */
        static final C0569l0 f8178b = new b().a().a().b().c();

        /* renamed from: a, reason: collision with root package name */
        final C0569l0 f8179a;

        l(C0569l0 c0569l0) {
            this.f8179a = c0569l0;
        }

        C0569l0 a() {
            return this.f8179a;
        }

        C0569l0 b() {
            return this.f8179a;
        }

        C0569l0 c() {
            return this.f8179a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return o() == lVar.o() && n() == lVar.n() && r.b.a(k(), lVar.k()) && r.b.a(i(), lVar.i()) && r.b.a(f(), lVar.f());
        }

        r f() {
            return null;
        }

        androidx.core.graphics.b g(int i6) {
            return androidx.core.graphics.b.f7998e;
        }

        androidx.core.graphics.b h() {
            return k();
        }

        public int hashCode() {
            return r.b.b(Boolean.valueOf(o()), Boolean.valueOf(n()), k(), i(), f());
        }

        androidx.core.graphics.b i() {
            return androidx.core.graphics.b.f7998e;
        }

        androidx.core.graphics.b j() {
            return k();
        }

        androidx.core.graphics.b k() {
            return androidx.core.graphics.b.f7998e;
        }

        androidx.core.graphics.b l() {
            return k();
        }

        C0569l0 m(int i6, int i7, int i8, int i9) {
            return f8178b;
        }

        boolean n() {
            return false;
        }

        boolean o() {
            return false;
        }

        boolean p(int i6) {
            return true;
        }

        void d(View view) {
        }

        void e(C0569l0 c0569l0) {
        }

        public void q(androidx.core.graphics.b[] bVarArr) {
        }

        void r(androidx.core.graphics.b bVar) {
        }

        void s(C0569l0 c0569l0) {
        }

        public void t(androidx.core.graphics.b bVar) {
        }
    }
}
