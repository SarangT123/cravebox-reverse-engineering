package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.X;
import com.facebook.react.views.progressbar.ProgressBarContainerView;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c {

    /* renamed from: w, reason: collision with root package name */
    private static final Interpolator f8281w = new a();

    /* renamed from: a, reason: collision with root package name */
    private int f8282a;

    /* renamed from: b, reason: collision with root package name */
    private int f8283b;

    /* renamed from: d, reason: collision with root package name */
    private float[] f8285d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f8286e;

    /* renamed from: f, reason: collision with root package name */
    private float[] f8287f;

    /* renamed from: g, reason: collision with root package name */
    private float[] f8288g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f8289h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f8290i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f8291j;

    /* renamed from: k, reason: collision with root package name */
    private int f8292k;

    /* renamed from: l, reason: collision with root package name */
    private VelocityTracker f8293l;

    /* renamed from: m, reason: collision with root package name */
    private float f8294m;

    /* renamed from: n, reason: collision with root package name */
    private float f8295n;

    /* renamed from: o, reason: collision with root package name */
    private int f8296o;

    /* renamed from: p, reason: collision with root package name */
    private int f8297p;

    /* renamed from: q, reason: collision with root package name */
    private OverScroller f8298q;

    /* renamed from: r, reason: collision with root package name */
    private final AbstractC0166c f8299r;

    /* renamed from: s, reason: collision with root package name */
    private View f8300s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f8301t;

    /* renamed from: u, reason: collision with root package name */
    private final ViewGroup f8302u;

    /* renamed from: c, reason: collision with root package name */
    private int f8284c = -1;

    /* renamed from: v, reason: collision with root package name */
    private final Runnable f8303v = new b();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.J(0);
        }
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0166c abstractC0166c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0166c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f8302u = viewGroup;
        this.f8299r = abstractC0166c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f8296o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f8283b = viewConfiguration.getScaledTouchSlop();
        this.f8294m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f8295n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f8298q = new OverScroller(context, f8281w);
    }

    private boolean C(int i6) {
        if (B(i6)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i6 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void F() {
        this.f8293l.computeCurrentVelocity(ProgressBarContainerView.MAX_PROGRESS, this.f8294m);
        p(g(this.f8293l.getXVelocity(this.f8284c), this.f8295n, this.f8294m), g(this.f8293l.getYVelocity(this.f8284c), this.f8295n, this.f8294m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.c$c] */
    private void G(float f6, float f7, int i6) {
        boolean zC = c(f6, f7, i6, 1);
        boolean z6 = zC;
        if (c(f7, f6, i6, 4)) {
            z6 = (zC ? 1 : 0) | 4;
        }
        boolean z7 = z6;
        if (c(f6, f7, i6, 2)) {
            z7 = (z6 ? 1 : 0) | 2;
        }
        ?? r02 = z7;
        if (c(f7, f6, i6, 8)) {
            r02 = (z7 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f8290i;
            iArr[i6] = iArr[i6] | r02;
            this.f8299r.f(r02, i6);
        }
    }

    private void H(float f6, float f7, int i6) {
        s(i6);
        float[] fArr = this.f8285d;
        this.f8287f[i6] = f6;
        fArr[i6] = f6;
        float[] fArr2 = this.f8286e;
        this.f8288g[i6] = f7;
        fArr2[i6] = f7;
        this.f8289h[i6] = x((int) f6, (int) f7);
        this.f8292k |= 1 << i6;
    }

    private void I(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            if (C(pointerId)) {
                float x6 = motionEvent.getX(i6);
                float y6 = motionEvent.getY(i6);
                this.f8287f[pointerId] = x6;
                this.f8288g[pointerId] = y6;
            }
        }
    }

    private boolean c(float f6, float f7, int i6, int i7) {
        float fAbs = Math.abs(f6);
        float fAbs2 = Math.abs(f7);
        if ((this.f8289h[i6] & i7) == i7 && (this.f8297p & i7) != 0 && (this.f8291j[i6] & i7) != i7 && (this.f8290i[i6] & i7) != i7) {
            int i8 = this.f8283b;
            if (fAbs > i8 || fAbs2 > i8) {
                if (fAbs < fAbs2 * 0.5f && this.f8299r.g(i7)) {
                    int[] iArr = this.f8291j;
                    iArr[i6] = iArr[i6] | i7;
                    return false;
                }
                if ((this.f8290i[i6] & i7) == 0 && fAbs > this.f8283b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean f(View view, float f6, float f7) {
        if (view == null) {
            return false;
        }
        boolean z6 = this.f8299r.d(view) > 0;
        boolean z7 = this.f8299r.e(view) > 0;
        if (!z6 || !z7) {
            return z6 ? Math.abs(f6) > ((float) this.f8283b) : z7 && Math.abs(f7) > ((float) this.f8283b);
        }
        float f8 = (f6 * f6) + (f7 * f7);
        int i6 = this.f8283b;
        return f8 > ((float) (i6 * i6));
    }

    private float g(float f6, float f7, float f8) {
        float fAbs = Math.abs(f6);
        if (fAbs < f7) {
            return 0.0f;
        }
        return fAbs > f8 ? f6 > 0.0f ? f8 : -f8 : f6;
    }

    private int h(int i6, int i7, int i8) {
        int iAbs = Math.abs(i6);
        if (iAbs < i7) {
            return 0;
        }
        return iAbs > i8 ? i6 > 0 ? i8 : -i8 : i6;
    }

    private void i() {
        float[] fArr = this.f8285d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f8286e, 0.0f);
        Arrays.fill(this.f8287f, 0.0f);
        Arrays.fill(this.f8288g, 0.0f);
        Arrays.fill(this.f8289h, 0);
        Arrays.fill(this.f8290i, 0);
        Arrays.fill(this.f8291j, 0);
        this.f8292k = 0;
    }

    private void j(int i6) {
        if (this.f8285d == null || !B(i6)) {
            return;
        }
        this.f8285d[i6] = 0.0f;
        this.f8286e[i6] = 0.0f;
        this.f8287f[i6] = 0.0f;
        this.f8288g[i6] = 0.0f;
        this.f8289h[i6] = 0;
        this.f8290i[i6] = 0;
        this.f8291j[i6] = 0;
        this.f8292k = (~(1 << i6)) & this.f8292k;
    }

    private int k(int i6, int i7, int i8) {
        if (i6 == 0) {
            return 0;
        }
        int width = this.f8302u.getWidth();
        float f6 = width / 2;
        float fQ = f6 + (q(Math.min(1.0f, Math.abs(i6) / width)) * f6);
        int iAbs = Math.abs(i7);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fQ / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f), 600);
    }

    private int l(View view, int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int iH = h(i8, (int) this.f8295n, (int) this.f8294m);
        int iH2 = h(i9, (int) this.f8295n, (int) this.f8294m);
        int iAbs = Math.abs(i6);
        int iAbs2 = Math.abs(i7);
        int iAbs3 = Math.abs(iH);
        int iAbs4 = Math.abs(iH2);
        int i10 = iAbs3 + iAbs4;
        int i11 = iAbs + iAbs2;
        if (iH != 0) {
            f6 = iAbs3;
            f7 = i10;
        } else {
            f6 = iAbs;
            f7 = i11;
        }
        float f10 = f6 / f7;
        if (iH2 != 0) {
            f8 = iAbs4;
            f9 = i10;
        } else {
            f8 = iAbs2;
            f9 = i11;
        }
        return (int) ((k(i6, iH, this.f8299r.d(view)) * f10) + (k(i7, iH2, this.f8299r.e(view)) * (f8 / f9)));
    }

    public static c n(ViewGroup viewGroup, float f6, AbstractC0166c abstractC0166c) {
        c cVarO = o(viewGroup, abstractC0166c);
        cVarO.f8283b = (int) (cVarO.f8283b * (1.0f / f6));
        return cVarO;
    }

    public static c o(ViewGroup viewGroup, AbstractC0166c abstractC0166c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0166c);
    }

    private void p(float f6, float f7) {
        this.f8301t = true;
        this.f8299r.l(this.f8300s, f6, f7);
        this.f8301t = false;
        if (this.f8282a == 1) {
            J(0);
        }
    }

    private float q(float f6) {
        return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
    }

    private void r(int i6, int i7, int i8, int i9) {
        int left = this.f8300s.getLeft();
        int top = this.f8300s.getTop();
        if (i8 != 0) {
            i6 = this.f8299r.a(this.f8300s, i6, i8);
            X.J(this.f8300s, i6 - left);
        }
        int i10 = i6;
        if (i9 != 0) {
            i7 = this.f8299r.b(this.f8300s, i7, i9);
            X.K(this.f8300s, i7 - top);
        }
        int i11 = i7;
        if (i8 == 0 && i9 == 0) {
            return;
        }
        this.f8299r.k(this.f8300s, i10, i11, i10 - left, i11 - top);
    }

    private void s(int i6) {
        float[] fArr = this.f8285d;
        if (fArr == null || fArr.length <= i6) {
            int i7 = i6 + 1;
            float[] fArr2 = new float[i7];
            float[] fArr3 = new float[i7];
            float[] fArr4 = new float[i7];
            float[] fArr5 = new float[i7];
            int[] iArr = new int[i7];
            int[] iArr2 = new int[i7];
            int[] iArr3 = new int[i7];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f8286e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f8287f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f8288g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f8289h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f8290i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f8291j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f8285d = fArr2;
            this.f8286e = fArr3;
            this.f8287f = fArr4;
            this.f8288g = fArr5;
            this.f8289h = iArr;
            this.f8290i = iArr2;
            this.f8291j = iArr3;
        }
    }

    private boolean u(int i6, int i7, int i8, int i9) {
        int left = this.f8300s.getLeft();
        int top = this.f8300s.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        if (i10 == 0 && i11 == 0) {
            this.f8298q.abortAnimation();
            J(0);
            return false;
        }
        this.f8298q.startScroll(left, top, i10, i11, l(this.f8300s, i10, i11, i8, i9));
        J(2);
        return true;
    }

    private int x(int i6, int i7) {
        int i8 = i6 < this.f8302u.getLeft() + this.f8296o ? 1 : 0;
        if (i7 < this.f8302u.getTop() + this.f8296o) {
            i8 |= 4;
        }
        if (i6 > this.f8302u.getRight() - this.f8296o) {
            i8 |= 2;
        }
        return i7 > this.f8302u.getBottom() - this.f8296o ? i8 | 8 : i8;
    }

    public boolean A(int i6, int i7) {
        return D(this.f8300s, i6, i7);
    }

    public boolean B(int i6) {
        return ((1 << i6) & this.f8292k) != 0;
    }

    public boolean D(View view, int i6, int i7) {
        return view != null && i6 >= view.getLeft() && i6 < view.getRight() && i7 >= view.getTop() && i7 < view.getBottom();
    }

    public void E(MotionEvent motionEvent) {
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f8293l == null) {
            this.f8293l = VelocityTracker.obtain();
        }
        this.f8293l.addMovement(motionEvent);
        int i7 = 0;
        if (actionMasked == 0) {
            float x6 = motionEvent.getX();
            float y6 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewT = t((int) x6, (int) y6);
            H(x6, y6, pointerId);
            P(viewT, pointerId);
            int i8 = this.f8289h[pointerId];
            int i9 = this.f8297p;
            if ((i8 & i9) != 0) {
                this.f8299r.h(i8 & i9, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.f8282a == 1) {
                F();
            }
            a();
            return;
        }
        if (actionMasked == 2) {
            if (this.f8282a == 1) {
                if (C(this.f8284c)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f8284c);
                    float x7 = motionEvent.getX(iFindPointerIndex);
                    float y7 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.f8287f;
                    int i10 = this.f8284c;
                    int i11 = (int) (x7 - fArr[i10]);
                    int i12 = (int) (y7 - this.f8288g[i10]);
                    r(this.f8300s.getLeft() + i11, this.f8300s.getTop() + i12, i11, i12);
                    I(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i7 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i7);
                if (C(pointerId2)) {
                    float x8 = motionEvent.getX(i7);
                    float y8 = motionEvent.getY(i7);
                    float f6 = x8 - this.f8285d[pointerId2];
                    float f7 = y8 - this.f8286e[pointerId2];
                    G(f6, f7, pointerId2);
                    if (this.f8282a != 1) {
                        View viewT2 = t((int) x8, (int) y8);
                        if (f(viewT2, f6, f7) && P(viewT2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i7++;
            }
            I(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.f8282a == 1) {
                p(0.0f, 0.0f);
            }
            a();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x9 = motionEvent.getX(actionIndex);
            float y9 = motionEvent.getY(actionIndex);
            H(x9, y9, pointerId3);
            if (this.f8282a != 0) {
                if (A((int) x9, (int) y9)) {
                    P(this.f8300s, pointerId3);
                    return;
                }
                return;
            } else {
                P(t((int) x9, (int) y9), pointerId3);
                int i13 = this.f8289h[pointerId3];
                int i14 = this.f8297p;
                if ((i13 & i14) != 0) {
                    this.f8299r.h(i13 & i14, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.f8282a == 1 && pointerId4 == this.f8284c) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i7 >= pointerCount2) {
                    i6 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i7);
                if (pointerId5 != this.f8284c) {
                    View viewT3 = t((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                    View view = this.f8300s;
                    if (viewT3 == view && P(view, pointerId5)) {
                        i6 = this.f8284c;
                        break;
                    }
                }
                i7++;
            }
            if (i6 == -1) {
                F();
            }
        }
        j(pointerId4);
    }

    void J(int i6) {
        this.f8302u.removeCallbacks(this.f8303v);
        if (this.f8282a != i6) {
            this.f8282a = i6;
            this.f8299r.j(i6);
            if (this.f8282a == 0) {
                this.f8300s = null;
            }
        }
    }

    public void K(int i6) {
        this.f8297p = i6;
    }

    public void L(float f6) {
        this.f8295n = f6;
    }

    public boolean M(int i6, int i7) {
        if (this.f8301t) {
            return u(i6, i7, (int) this.f8293l.getXVelocity(this.f8284c), (int) this.f8293l.getYVelocity(this.f8284c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean N(android.view.MotionEvent r18) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.c.N(android.view.MotionEvent):boolean");
    }

    public boolean O(View view, int i6, int i7) {
        this.f8300s = view;
        this.f8284c = -1;
        boolean zU = u(i6, i7, 0, 0);
        if (!zU && this.f8282a == 0 && this.f8300s != null) {
            this.f8300s = null;
        }
        return zU;
    }

    boolean P(View view, int i6) {
        if (view == this.f8300s && this.f8284c == i6) {
            return true;
        }
        if (view == null || !this.f8299r.m(view, i6)) {
            return false;
        }
        this.f8284c = i6;
        b(view, i6);
        return true;
    }

    public void a() {
        this.f8284c = -1;
        i();
        VelocityTracker velocityTracker = this.f8293l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f8293l = null;
        }
    }

    public void b(View view, int i6) {
        if (view.getParent() == this.f8302u) {
            this.f8300s = view;
            this.f8284c = i6;
            this.f8299r.i(view, i6);
            J(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f8302u + ")");
    }

    public boolean d(int i6) {
        int length = this.f8285d.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (e(i6, i7)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i6, int i7) {
        if (!B(i7)) {
            return false;
        }
        boolean z6 = (i6 & 1) == 1;
        boolean z7 = (i6 & 2) == 2;
        float f6 = this.f8287f[i7] - this.f8285d[i7];
        float f7 = this.f8288g[i7] - this.f8286e[i7];
        if (!z6 || !z7) {
            return z6 ? Math.abs(f6) > ((float) this.f8283b) : z7 && Math.abs(f7) > ((float) this.f8283b);
        }
        float f8 = (f6 * f6) + (f7 * f7);
        int i8 = this.f8283b;
        return f8 > ((float) (i8 * i8));
    }

    public boolean m(boolean z6) {
        if (this.f8282a == 2) {
            boolean zComputeScrollOffset = this.f8298q.computeScrollOffset();
            int currX = this.f8298q.getCurrX();
            int currY = this.f8298q.getCurrY();
            int left = currX - this.f8300s.getLeft();
            int top = currY - this.f8300s.getTop();
            if (left != 0) {
                X.J(this.f8300s, left);
            }
            if (top != 0) {
                X.K(this.f8300s, top);
            }
            if (left != 0 || top != 0) {
                this.f8299r.k(this.f8300s, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.f8298q.getFinalX() && currY == this.f8298q.getFinalY()) {
                this.f8298q.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z6) {
                    this.f8302u.post(this.f8303v);
                } else {
                    J(0);
                }
            }
        }
        return this.f8282a == 2;
    }

    public View t(int i6, int i7) {
        for (int childCount = this.f8302u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f8302u.getChildAt(this.f8299r.c(childCount));
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.f8300s;
    }

    public int w() {
        return this.f8296o;
    }

    public int y() {
        return this.f8283b;
    }

    public int z() {
        return this.f8282a;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.customview.widget.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0166c {
        public abstract int a(View view, int i6, int i7);

        public abstract int b(View view, int i6, int i7);

        public abstract int d(View view);

        public int e(View view) {
            return 0;
        }

        public abstract void f(int i6, int i7);

        public abstract boolean g(int i6);

        public abstract void h(int i6, int i7);

        public abstract void i(View view, int i6);

        public abstract void j(int i6);

        public abstract void k(View view, int i6, int i7, int i8, int i9);

        public abstract void l(View view, float f6, float f7);

        public abstract boolean m(View view, int i6);

        public int c(int i6) {
            return i6;
        }
    }
}
