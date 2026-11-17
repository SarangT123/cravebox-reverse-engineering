package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.AbstractC0555e0;
import androidx.core.view.C0546a;
import androidx.core.view.X;
import androidx.customview.widget.b;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import java.util.List;
import m.h;
import s.AbstractC1881b;
import s.w;
import s.x;
import s.y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a extends C0546a {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(ViewDefaults.NUMBER_OF_LINES, ViewDefaults.NUMBER_OF_LINES, INVALID_ID, INVALID_ID);
    private static final b.a NODE_ADAPTER = new C0164a();
    private static final b.InterfaceC0165b SPARSE_VALUES_ADAPTER = new b();
    private final View mHost;
    private final AccessibilityManager mManager;
    private c mNodeProvider;
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = INVALID_ID;
    int mKeyboardFocusedVirtualViewId = INVALID_ID;
    private int mHoveredVirtualViewId = INVALID_ID;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.customview.widget.a$a, reason: collision with other inner class name */
    static class C0164a implements b.a {
        C0164a() {
        }

        @Override // androidx.customview.widget.b.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(w wVar, Rect rect) {
            wVar.m(rect);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b implements b.InterfaceC0165b {
        b() {
        }

        @Override // androidx.customview.widget.b.InterfaceC0165b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public w a(h hVar, int i6) {
            return (w) hVar.p(i6);
        }

        @Override // androidx.customview.widget.b.InterfaceC0165b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(h hVar) {
            return hVar.o();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class c extends x {
        c() {
        }

        @Override // s.x
        public w b(int i6) {
            return w.e0(a.this.obtainAccessibilityNodeInfo(i6));
        }

        @Override // s.x
        public w d(int i6) {
            int i7 = i6 == 2 ? a.this.mAccessibilityFocusedVirtualViewId : a.this.mKeyboardFocusedVirtualViewId;
            if (i7 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i7);
        }

        @Override // s.x
        public boolean f(int i6, int i7, Bundle bundle) {
            return a.this.performAction(i6, i7, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (X.r(view) == 0) {
            X.e0(view, 1);
        }
    }

    private boolean c(int i6) {
        if (this.mAccessibilityFocusedVirtualViewId != i6) {
            return false;
        }
        this.mAccessibilityFocusedVirtualViewId = INVALID_ID;
        this.mHost.invalidate();
        sendEventForVirtualView(i6, 65536);
        return true;
    }

    private boolean d() {
        int i6 = this.mKeyboardFocusedVirtualViewId;
        return i6 != Integer.MIN_VALUE && onPerformActionForVirtualView(i6, 16, null);
    }

    private AccessibilityEvent e(int i6, int i7) {
        return i6 != -1 ? f(i6, i7) : g(i7);
    }

    private AccessibilityEvent f(int i6, int i7) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i7);
        w wVarObtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i6);
        accessibilityEventObtain.getText().add(wVarObtainAccessibilityNodeInfo.E());
        accessibilityEventObtain.setContentDescription(wVarObtainAccessibilityNodeInfo.u());
        accessibilityEventObtain.setScrollable(wVarObtainAccessibilityNodeInfo.Y());
        accessibilityEventObtain.setPassword(wVarObtainAccessibilityNodeInfo.W());
        accessibilityEventObtain.setEnabled(wVarObtainAccessibilityNodeInfo.Q());
        accessibilityEventObtain.setChecked(wVarObtainAccessibilityNodeInfo.N());
        onPopulateEventForVirtualView(i6, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(wVarObtainAccessibilityNodeInfo.q());
        y.c(accessibilityEventObtain, this.mHost, i6);
        accessibilityEventObtain.setPackageName(this.mHost.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent g(int i6) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i6);
        this.mHost.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private w h(int i6) {
        w wVarC0 = w.c0();
        wVarC0.u0(true);
        wVarC0.v0(true);
        wVarC0.p0(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        wVarC0.l0(rect);
        wVarC0.m0(rect);
        wVarC0.C0(this.mHost);
        onPopulateNodeForVirtualView(i6, wVarC0);
        if (wVarC0.E() == null && wVarC0.u() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        wVarC0.m(this.mTempParentRect);
        if (this.mTempParentRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iK = wVarC0.k();
        if ((iK & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iK & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        wVarC0.A0(this.mHost.getContext().getPackageName());
        wVarC0.K0(this.mHost, i6);
        if (this.mAccessibilityFocusedVirtualViewId == i6) {
            wVarC0.j0(true);
            wVarC0.a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        } else {
            wVarC0.j0(false);
            wVarC0.a(64);
        }
        boolean z6 = this.mKeyboardFocusedVirtualViewId == i6;
        if (z6) {
            wVarC0.a(2);
        } else if (wVarC0.R()) {
            wVarC0.a(1);
        }
        wVarC0.w0(z6);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        wVarC0.n(this.mTempScreenRect);
        if (this.mTempScreenRect.equals(rect)) {
            wVarC0.m(this.mTempScreenRect);
            if (wVarC0.f17186b != -1) {
                w wVarC02 = w.c0();
                for (int i7 = wVarC0.f17186b; i7 != -1; i7 = wVarC02.f17186b) {
                    wVarC02.D0(this.mHost, -1);
                    wVarC02.l0(INVALID_PARENT_BOUNDS);
                    onPopulateNodeForVirtualView(i7, wVarC02);
                    wVarC02.m(this.mTempParentRect);
                    Rect rect2 = this.mTempScreenRect;
                    Rect rect3 = this.mTempParentRect;
                    rect2.offset(rect3.left, rect3.top);
                }
                wVarC02.g0();
            }
            this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                wVarC0.m0(this.mTempScreenRect);
                if (m(this.mTempScreenRect)) {
                    wVarC0.P0(true);
                }
            }
        }
        return wVarC0;
    }

    private w i() {
        w wVarD0 = w.d0(this.mHost);
        X.M(this.mHost, wVarD0);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (wVarD0.p() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            wVarD0.d(this.mHost, ((Integer) arrayList.get(i6)).intValue());
        }
        return wVarD0;
    }

    private h j() {
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        h hVar = new h();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            hVar.m(i6, h(i6));
        }
        return hVar;
    }

    private void k(int i6, Rect rect) {
        obtainAccessibilityNodeInfo(i6).m(rect);
    }

    private static Rect l(View view, int i6, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i6 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i6 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i6 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i6 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean m(Rect rect) {
        if (rect == null || rect.isEmpty() || this.mHost.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.mHost.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int n(int i6) {
        if (i6 == 19) {
            return 33;
        }
        if (i6 != 21) {
            return i6 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean o(int i6, Rect rect) {
        w wVar;
        h hVarJ = j();
        int i7 = this.mKeyboardFocusedVirtualViewId;
        int iL = INVALID_ID;
        w wVar2 = i7 == Integer.MIN_VALUE ? null : (w) hVarJ.g(i7);
        if (i6 == 1 || i6 == 2) {
            wVar = (w) androidx.customview.widget.b.d(hVarJ, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, wVar2, i6, X.s(this.mHost) == 1, false);
        } else {
            if (i6 != 17 && i6 != 33 && i6 != 66 && i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i8 = this.mKeyboardFocusedVirtualViewId;
            if (i8 != Integer.MIN_VALUE) {
                k(i8, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                l(this.mHost, i6, rect2);
            }
            wVar = (w) androidx.customview.widget.b.c(hVarJ, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, wVar2, rect2, i6);
        }
        if (wVar != null) {
            iL = hVarJ.l(hVarJ.k(wVar));
        }
        return requestKeyboardFocusForVirtualView(iL);
    }

    private boolean p(int i6, int i7, Bundle bundle) {
        return i7 != 1 ? i7 != 2 ? i7 != 64 ? i7 != 128 ? onPerformActionForVirtualView(i6, i7, bundle) : c(i6) : r(i6) : clearKeyboardFocusForVirtualView(i6) : requestKeyboardFocusForVirtualView(i6);
    }

    private boolean q(int i6, Bundle bundle) {
        return X.O(this.mHost, i6, bundle);
    }

    private boolean r(int i6) {
        int i7;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled() || (i7 = this.mAccessibilityFocusedVirtualViewId) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            c(i7);
        }
        this.mAccessibilityFocusedVirtualViewId = i6;
        this.mHost.invalidate();
        sendEventForVirtualView(i6, 32768);
        return true;
    }

    private void s(int i6) {
        int i7 = this.mHoveredVirtualViewId;
        if (i7 == i6) {
            return;
        }
        this.mHoveredVirtualViewId = i6;
        sendEventForVirtualView(i6, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sendEventForVirtualView(i7, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER);
    }

    public final boolean clearKeyboardFocusForVirtualView(int i6) {
        if (this.mKeyboardFocusedVirtualViewId != i6) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = INVALID_ID;
        onVirtualViewKeyboardFocusChanged(i6, false);
        sendEventForVirtualView(i6, 8);
        return true;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.mManager.isEnabled() && this.mManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.mHoveredVirtualViewId == Integer.MIN_VALUE) {
                    return false;
                }
                s(INVALID_ID);
                return true;
            }
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            s(virtualViewAt);
            if (virtualViewAt != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L5d
            int r0 = r7.getKeyCode()
            r3 = 61
            r4 = 0
            if (r0 == r3) goto L46
            r3 = 66
            if (r0 == r3) goto L36
            switch(r0) {
                case 19: goto L19;
                case 20: goto L19;
                case 21: goto L19;
                case 22: goto L19;
                case 23: goto L36;
                default: goto L18;
            }
        L18:
            goto L5d
        L19:
            boolean r3 = r7.hasNoModifiers()
            if (r3 == 0) goto L5d
            int r0 = n(r0)
            int r7 = r7.getRepeatCount()
            int r7 = r7 + r2
            r3 = r1
        L29:
            if (r1 >= r7) goto L35
            boolean r5 = r6.o(r0, r4)
            if (r5 == 0) goto L35
            int r1 = r1 + 1
            r3 = r2
            goto L29
        L35:
            return r3
        L36:
            boolean r0 = r7.hasNoModifiers()
            if (r0 == 0) goto L5d
            int r7 = r7.getRepeatCount()
            if (r7 != 0) goto L5d
            r6.d()
            return r2
        L46:
            boolean r0 = r7.hasNoModifiers()
            if (r0 == 0) goto L52
            r7 = 2
            boolean r7 = r6.o(r7, r4)
            return r7
        L52:
            boolean r7 = r7.hasModifiers(r2)
            if (r7 == 0) goto L5d
            boolean r7 = r6.o(r2, r4)
            return r7
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.a.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    @Override // androidx.core.view.C0546a
    public x getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new c();
        }
        return this.mNodeProvider;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    protected abstract int getVirtualViewAt(float f6, float f7);

    protected abstract void getVisibleVirtualViews(List list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i6) {
        invalidateVirtualView(i6, 0);
    }

    w obtainAccessibilityNodeInfo(int i6) {
        return i6 == -1 ? i() : h(i6);
    }

    public final void onFocusChanged(boolean z6, int i6, Rect rect) {
        int i7 = this.mKeyboardFocusedVirtualViewId;
        if (i7 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i7);
        }
        if (z6) {
            o(i6, rect);
        }
    }

    @Override // androidx.core.view.C0546a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // androidx.core.view.C0546a
    public void onInitializeAccessibilityNodeInfo(View view, w wVar) {
        super.onInitializeAccessibilityNodeInfo(view, wVar);
        onPopulateNodeForHost(wVar);
    }

    protected abstract boolean onPerformActionForVirtualView(int i6, int i7, Bundle bundle);

    protected abstract void onPopulateNodeForVirtualView(int i6, w wVar);

    boolean performAction(int i6, int i7, Bundle bundle) {
        return i6 != -1 ? p(i6, i7, bundle) : q(i7, bundle);
    }

    public final boolean requestKeyboardFocusForVirtualView(int i6) {
        int i7;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i7 = this.mKeyboardFocusedVirtualViewId) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i7);
        }
        this.mKeyboardFocusedVirtualViewId = i6;
        onVirtualViewKeyboardFocusChanged(i6, true);
        sendEventForVirtualView(i6, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return AbstractC0555e0.h(parent, this.mHost, e(i6, i7));
    }

    public final void invalidateVirtualView(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventE = e(i6, 2048);
        AbstractC1881b.a(accessibilityEventE, i7);
        AbstractC0555e0.h(parent, this.mHost, accessibilityEventE);
    }

    protected void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    protected void onPopulateNodeForHost(w wVar) {
    }

    protected void onPopulateEventForVirtualView(int i6, AccessibilityEvent accessibilityEvent) {
    }

    protected void onVirtualViewKeyboardFocusChanged(int i6, boolean z6) {
    }
}
