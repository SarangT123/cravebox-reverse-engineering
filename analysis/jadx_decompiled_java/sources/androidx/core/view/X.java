package androidx.core.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.KeyEvent;
import android.view.OnReceiveContentListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.contentcapture.ContentCaptureSession;
import androidx.core.view.C0546a;
import androidx.core.view.C0569l0;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import t.AbstractC1924a;
import u.AbstractC1950a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class X {

    /* renamed from: a, reason: collision with root package name */
    private static WeakHashMap f8098a = null;

    /* renamed from: b, reason: collision with root package name */
    private static Field f8099b = null;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f8100c = false;

    /* renamed from: d, reason: collision with root package name */
    private static final int[] f8101d = {n.c.f16561b, n.c.f16562c, n.c.f16573n, n.c.f16584y, n.c.f16542B, n.c.f16543C, n.c.f16544D, n.c.f16545E, n.c.f16546F, n.c.f16547G, n.c.f16563d, n.c.f16564e, n.c.f16565f, n.c.f16566g, n.c.f16567h, n.c.f16568i, n.c.f16569j, n.c.f16570k, n.c.f16571l, n.c.f16572m, n.c.f16574o, n.c.f16575p, n.c.f16576q, n.c.f16577r, n.c.f16578s, n.c.f16579t, n.c.f16580u, n.c.f16581v, n.c.f16582w, n.c.f16583x, n.c.f16585z, n.c.f16541A};

    /* renamed from: e, reason: collision with root package name */
    private static final I f8102e = new I() { // from class: androidx.core.view.W
        @Override // androidx.core.view.I
        public final C0552d onReceiveContent(C0552d c0552d) {
            return X.a(c0552d);
        }
    };

    /* renamed from: f, reason: collision with root package name */
    private static final e f8103f = new e();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends f {
        a(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(j.d(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            j.j(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends f {
        b(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return j.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            j.h(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c extends f {
        c(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d extends f {
        d(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(j.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            j.g(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        private final int f8105a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f8106b;

        /* renamed from: c, reason: collision with root package name */
        private final int f8107c;

        /* renamed from: d, reason: collision with root package name */
        private final int f8108d;

        f(int i6, Class cls, int i7) {
            this(i6, cls, 0, i7);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f8107c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract Object c(View view);

        abstract void d(View view, Object obj);

        Object e(View view) {
            if (b()) {
                return c(view);
            }
            Object tag = view.getTag(this.f8105a);
            if (this.f8106b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void f(View view, Object obj) {
            if (b()) {
                d(view, obj);
            } else if (g(e(view), obj)) {
                X.h(view);
                view.setTag(this.f8105a, obj);
                X.I(view, this.f8108d);
            }
        }

        abstract boolean g(Object obj, Object obj2);

        f(int i6, Class cls, int i7, int i8) {
            this.f8105a = i6;
            this.f8106b = cls;
            this.f8108d = i7;
            this.f8107c = i8;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class h {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            C0569l0 f8109a = null;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f8110b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ G f8111c;

            a(View view, G g6) {
                this.f8110b = view;
                this.f8111c = g6;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C0569l0 c0569l0W = C0569l0.w(windowInsets, view);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 30) {
                    h.a(windowInsets, this.f8110b);
                    if (c0569l0W.equals(this.f8109a)) {
                        return this.f8111c.a(view, c0569l0W).u();
                    }
                }
                this.f8109a = c0569l0W;
                C0569l0 c0569l0A = this.f8111c.a(view, c0569l0W);
                if (i6 >= 30) {
                    return c0569l0A.u();
                }
                X.T(view);
                return c0569l0A.u();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(n.c.f16559S);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static C0569l0 b(View view, C0569l0 c0569l0, Rect rect) {
            WindowInsets windowInsetsU = c0569l0.u();
            if (windowInsetsU != null) {
                return C0569l0.w(view.computeSystemWindowInsets(windowInsetsU, rect), view);
            }
            rect.setEmpty();
            return c0569l0;
        }

        static boolean c(View view, float f6, float f7, boolean z6) {
            return view.dispatchNestedFling(f6, f7, z6);
        }

        static boolean d(View view, float f6, float f7) {
            return view.dispatchNestedPreFling(f6, f7);
        }

        static boolean e(View view, int i6, int i7, int[] iArr, int[] iArr2) {
            return view.dispatchNestedPreScroll(i6, i7, iArr, iArr2);
        }

        static boolean f(View view, int i6, int i7, int i8, int i9, int[] iArr) {
            return view.dispatchNestedScroll(i6, i7, i8, i9, iArr);
        }

        static ColorStateList g(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode h(View view) {
            return view.getBackgroundTintMode();
        }

        static float i(View view) {
            return view.getElevation();
        }

        public static C0569l0 j(View view) {
            return C0569l0.a.a(view);
        }

        static String k(View view) {
            return view.getTransitionName();
        }

        static float l(View view) {
            return view.getTranslationZ();
        }

        static float m(View view) {
            return view.getZ();
        }

        static boolean n(View view) {
            return view.hasNestedScrollingParent();
        }

        static boolean o(View view) {
            return view.isImportantForAccessibility();
        }

        static boolean p(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void q(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void r(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void s(View view, float f6) {
            view.setElevation(f6);
        }

        static void t(View view, boolean z6) {
            view.setNestedScrollingEnabled(z6);
        }

        static void u(View view, G g6) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(n.c.f16552L, g6);
            }
            if (g6 == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(n.c.f16559S));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, g6));
            }
        }

        static void v(View view, String str) {
            view.setTransitionName(str);
        }

        static void w(View view, float f6) {
            view.setTranslationZ(f6);
        }

        static void x(View view, float f6) {
            view.setZ(f6);
        }

        static boolean y(View view, int i6) {
            return view.startNestedScroll(i6);
        }

        static void z(View view) {
            view.stopNestedScroll();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class i {
        public static C0569l0 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C0569l0 c0569l0V = C0569l0.v(rootWindowInsets);
            c0569l0V.s(c0569l0V);
            c0569l0V.d(view.getRootView());
            return c0569l0V;
        }

        static int b(View view) {
            return view.getScrollIndicators();
        }

        static void c(View view, int i6) {
            view.setScrollIndicators(i6);
        }

        static void d(View view, int i6, int i7) {
            view.setScrollIndicators(i6, i7);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class j {
        static void a(View view, final o oVar) {
            m.g gVar = (m.g) view.getTag(n.c.f16558R);
            if (gVar == null) {
                gVar = new m.g();
                view.setTag(n.c.f16558R, gVar);
            }
            Objects.requireNonNull(oVar);
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener = new View.OnUnhandledKeyEventListener(oVar) { // from class: androidx.core.view.Y
                @Override // android.view.View.OnUnhandledKeyEventListener
                public final boolean onUnhandledKeyEvent(View view2, KeyEvent keyEvent) {
                    throw null;
                }
            };
            gVar.put(oVar, onUnhandledKeyEventListener);
            view.addOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static CharSequence b(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean c(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean d(View view) {
            return view.isScreenReaderFocusable();
        }

        static void e(View view, o oVar) {
            View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
            m.g gVar = (m.g) view.getTag(n.c.f16558R);
            if (gVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) gVar.get(oVar)) == null) {
                return;
            }
            view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
        }

        static <T> T f(View view, int i6) {
            return (T) view.requireViewById(i6);
        }

        static void g(View view, boolean z6) {
            view.setAccessibilityHeading(z6);
        }

        static void h(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        public static void i(View view, AbstractC1924a abstractC1924a) {
            view.setAutofillId(null);
        }

        static void j(View view, boolean z6) {
            view.setScreenReaderFocusable(z6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class k {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static ContentCaptureSession b(View view) {
            return view.getContentCaptureSession();
        }

        static List<Rect> c(View view) {
            return view.getSystemGestureExclusionRects();
        }

        static void d(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i6, i7);
        }

        static void e(View view, AbstractC1950a abstractC1950a) {
            view.setContentCaptureSession(null);
        }

        static void f(View view, List<Rect> list) {
            view.setSystemGestureExclusionRects(list);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class l {
        static int a(View view) {
            return view.getImportantForContentCapture();
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        static boolean c(View view) {
            return view.isImportantForContentCapture();
        }

        static void d(View view, int i6) {
            view.setImportantForContentCapture(i6);
        }

        static void e(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class m {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static C0552d b(View view, C0552d c0552d) {
            ContentInfo contentInfoF = c0552d.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoF ? c0552d : C0552d.g(contentInfoPerformReceiveContent);
        }

        public static void c(View view, String[] strArr, H h6) {
            if (h6 == null) {
                view.setOnReceiveContentListener(strArr, null);
            } else {
                view.setOnReceiveContentListener(strArr, new n(h6));
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class n implements OnReceiveContentListener {

        /* renamed from: a, reason: collision with root package name */
        private final H f8112a;

        n(H h6) {
            this.f8112a = h6;
        }

        public ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
            C0552d c0552dG = C0552d.g(contentInfo);
            C0552d c0552dA = this.f8112a.a(view, c0552dG);
            if (c0552dA == null) {
                return null;
            }
            return c0552dA == c0552dG ? contentInfo : c0552dA.f();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface o {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class p {

        /* renamed from: d, reason: collision with root package name */
        private static final ArrayList f8113d = new ArrayList();

        /* renamed from: a, reason: collision with root package name */
        private WeakHashMap f8114a = null;

        /* renamed from: b, reason: collision with root package name */
        private SparseArray f8115b = null;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference f8116c = null;

        p() {
        }

        static p a(View view) {
            p pVar = (p) view.getTag(n.c.f16557Q);
            if (pVar != null) {
                return pVar;
            }
            p pVar2 = new p();
            view.setTag(n.c.f16557Q, pVar2);
            return pVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f8114a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewC = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewC != null) {
                            return viewC;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray d() {
            if (this.f8115b == null) {
                this.f8115b = new SparseArray();
            }
            return this.f8115b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(n.c.f16558R);
            if (arrayList == null || arrayList.size() - 1 < 0) {
                return false;
            }
            androidx.appcompat.app.y.a(arrayList.get(size));
            throw null;
        }

        private void g() {
            WeakHashMap weakHashMap = this.f8114a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f8113d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f8114a == null) {
                        this.f8114a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f8113d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f8114a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f8114a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View viewC = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewC != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(viewC));
                }
            }
            return viewC != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int iIndexOfKey;
            WeakReference weakReference2 = this.f8116c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f8116c = new WeakReference(keyEvent);
            SparseArray sparseArrayD = d();
            if (keyEvent.getAction() != 1 || (iIndexOfKey = sparseArrayD.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) sparseArrayD.valueAt(iIndexOfKey);
                sparseArrayD.removeAt(iIndexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) sparseArrayD.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static String A(View view) {
        return h.k(view);
    }

    public static int B(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static boolean C(View view) {
        return j(view) != null;
    }

    public static boolean D(View view) {
        Boolean bool = (Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean E(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean F(View view) {
        return view.isLaidOut();
    }

    public static boolean G(View view) {
        return h.p(view);
    }

    public static boolean H(View view) {
        Boolean bool = (Boolean) V().e(view);
        return bool != null && bool.booleanValue();
    }

    static void I(View view, int i6) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z6 = l(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z6) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z6 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i6);
                if (z6) {
                    accessibilityEventObtain.getText().add(l(view));
                    f0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i6 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i6);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(l(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i6);
                } catch (AbstractMethodError e6) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e6);
                }
            }
        }
    }

    public static void J(View view, int i6) {
        view.offsetLeftAndRight(i6);
    }

    public static void K(View view, int i6) {
        view.offsetTopAndBottom(i6);
    }

    public static C0569l0 L(View view, C0569l0 c0569l0) {
        WindowInsets windowInsetsU = c0569l0.u();
        if (windowInsetsU != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsetsU);
            if (!windowInsetsB.equals(windowInsetsU)) {
                return C0569l0.w(windowInsetsB, view);
            }
        }
        return c0569l0;
    }

    public static void M(View view, s.w wVar) {
        view.onInitializeAccessibilityNodeInfo(wVar.Q0());
    }

    private static f N() {
        return new b(n.c.f16551K, CharSequence.class, 8, 28);
    }

    public static boolean O(View view, int i6, Bundle bundle) {
        return view.performAccessibilityAction(i6, bundle);
    }

    public static C0552d P(View view, C0552d c0552d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0552d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return m.b(view, c0552d);
        }
        H h6 = (H) view.getTag(n.c.f16553M);
        if (h6 == null) {
            return p(view).onReceiveContent(c0552d);
        }
        C0552d c0552dA = h6.a(view, c0552d);
        if (c0552dA == null) {
            return null;
        }
        return p(view).onReceiveContent(c0552dA);
    }

    public static void Q(View view) {
        view.postInvalidateOnAnimation();
    }

    public static void R(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static void S(View view, Runnable runnable, long j6) {
        view.postOnAnimationDelayed(runnable, j6);
    }

    public static void T(View view) {
        g.c(view);
    }

    public static void U(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
        if (Build.VERSION.SDK_INT >= 29) {
            k.d(view, context, iArr, attributeSet, typedArray, i6, i7);
        }
    }

    private static f V() {
        return new a(n.c.f16555O, Boolean.class, 28);
    }

    public static void W(View view, C0546a c0546a) {
        if (c0546a == null && (j(view) instanceof C0546a.C0160a)) {
            c0546a = new C0546a();
        }
        f0(view);
        view.setAccessibilityDelegate(c0546a == null ? null : c0546a.getBridge());
    }

    public static void X(View view, boolean z6) {
        b().f(view, Boolean.valueOf(z6));
    }

    public static void Y(View view, int i6) {
        view.setAccessibilityLiveRegion(i6);
    }

    public static void Z(View view, CharSequence charSequence) {
        N().f(view, charSequence);
        if (charSequence != null) {
            f8103f.a(view);
        } else {
            f8103f.d(view);
        }
    }

    public static void a0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    private static f b() {
        return new d(n.c.f16550J, Boolean.class, 28);
    }

    public static void b0(View view, ColorStateList colorStateList) {
        h.q(view, colorStateList);
    }

    public static C0559g0 c(View view) {
        if (f8098a == null) {
            f8098a = new WeakHashMap();
        }
        C0559g0 c0559g0 = (C0559g0) f8098a.get(view);
        if (c0559g0 != null) {
            return c0559g0;
        }
        C0559g0 c0559g02 = new C0559g0(view);
        f8098a.put(view, c0559g02);
        return c0559g02;
    }

    public static void c0(View view, PorterDuff.Mode mode) {
        h.r(view, mode);
    }

    public static C0569l0 d(View view, C0569l0 c0569l0, Rect rect) {
        return h.b(view, c0569l0, rect);
    }

    public static void d0(View view, float f6) {
        h.s(view, f6);
    }

    public static C0569l0 e(View view, C0569l0 c0569l0) {
        WindowInsets windowInsetsU = c0569l0.u();
        if (windowInsetsU != null) {
            WindowInsets windowInsetsA = g.a(view, windowInsetsU);
            if (!windowInsetsA.equals(windowInsetsU)) {
                return C0569l0.w(windowInsetsA, view);
            }
        }
        return c0569l0;
    }

    public static void e0(View view, int i6) {
        view.setImportantForAccessibility(i6);
    }

    static boolean f(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return p.a(view).b(view, keyEvent);
    }

    private static void f0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    static boolean g(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return p.a(view).f(keyEvent);
    }

    public static void g0(View view, boolean z6) {
        h.t(view, z6);
    }

    static void h(View view) {
        C0546a c0546aI = i(view);
        if (c0546aI == null) {
            c0546aI = new C0546a();
        }
        W(view, c0546aI);
    }

    public static void h0(View view, G g6) {
        h.u(view, g6);
    }

    public static C0546a i(View view) {
        View.AccessibilityDelegate accessibilityDelegateJ = j(view);
        if (accessibilityDelegateJ == null) {
            return null;
        }
        return accessibilityDelegateJ instanceof C0546a.C0160a ? ((C0546a.C0160a) accessibilityDelegateJ).f8118a : new C0546a(accessibilityDelegateJ);
    }

    public static void i0(View view, boolean z6) {
        V().f(view, Boolean.valueOf(z6));
    }

    private static View.AccessibilityDelegate j(View view) {
        return Build.VERSION.SDK_INT >= 29 ? k.a(view) : k(view);
    }

    public static void j0(View view, int i6, int i7) {
        i.d(view, i6, i7);
    }

    private static View.AccessibilityDelegate k(View view) {
        if (f8100c) {
            return null;
        }
        if (f8099b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f8099b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f8100c = true;
                return null;
            }
        }
        try {
            Object obj = f8099b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f8100c = true;
            return null;
        }
    }

    public static void k0(View view, CharSequence charSequence) {
        m0().f(view, charSequence);
    }

    public static CharSequence l(View view) {
        return (CharSequence) N().e(view);
    }

    public static void l0(View view, String str) {
        h.v(view, str);
    }

    public static ColorStateList m(View view) {
        return h.g(view);
    }

    private static f m0() {
        return new c(n.c.f16556P, CharSequence.class, 64, 30);
    }

    public static PorterDuff.Mode n(View view) {
        return h.h(view);
    }

    public static void n0(View view) {
        h.z(view);
    }

    public static float o(View view) {
        return h.i(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static I p(View view) {
        return view instanceof I ? (I) view : f8102e;
    }

    public static boolean q(View view) {
        return view.getFitsSystemWindows();
    }

    public static int r(View view) {
        return view.getImportantForAccessibility();
    }

    public static int s(View view) {
        return view.getLayoutDirection();
    }

    public static int t(View view) {
        return view.getMinimumHeight();
    }

    public static String[] u(View view) {
        return Build.VERSION.SDK_INT >= 31 ? m.a(view) : (String[]) view.getTag(n.c.f16554N);
    }

    public static int v(View view) {
        return view.getPaddingEnd();
    }

    public static int w(View view) {
        return view.getPaddingStart();
    }

    public static ViewParent x(View view) {
        return view.getParentForAccessibility();
    }

    public static C0569l0 y(View view) {
        return i.a(view);
    }

    public static CharSequence z(View view) {
        return (CharSequence) m0().e(view);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* renamed from: m, reason: collision with root package name */
        private final WeakHashMap f8104m = new WeakHashMap();

        e() {
        }

        private void b(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z6 = view.isShown() && view.getWindowVisibility() == 0;
            if (zBooleanValue != z6) {
                X.I(view, z6 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z6));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f8104m.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.f8104m.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it = this.f8104m.entrySet().iterator();
                while (it.hasNext()) {
                    b((Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ C0552d a(C0552d c0552d) {
        return c0552d;
    }
}
