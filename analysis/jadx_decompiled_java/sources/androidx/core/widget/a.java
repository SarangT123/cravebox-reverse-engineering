package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.X;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: D, reason: collision with root package name */
    private static final int f8239D = ViewConfiguration.getTapTimeout();

    /* renamed from: A, reason: collision with root package name */
    boolean f8240A;

    /* renamed from: B, reason: collision with root package name */
    private boolean f8241B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f8242C;

    /* renamed from: o, reason: collision with root package name */
    final View f8245o;

    /* renamed from: p, reason: collision with root package name */
    private Runnable f8246p;

    /* renamed from: s, reason: collision with root package name */
    private int f8249s;

    /* renamed from: t, reason: collision with root package name */
    private int f8250t;

    /* renamed from: x, reason: collision with root package name */
    private boolean f8254x;

    /* renamed from: y, reason: collision with root package name */
    boolean f8255y;

    /* renamed from: z, reason: collision with root package name */
    boolean f8256z;

    /* renamed from: m, reason: collision with root package name */
    final C0163a f8243m = new C0163a();

    /* renamed from: n, reason: collision with root package name */
    private final Interpolator f8244n = new AccelerateInterpolator();

    /* renamed from: q, reason: collision with root package name */
    private float[] f8247q = {0.0f, 0.0f};

    /* renamed from: r, reason: collision with root package name */
    private float[] f8248r = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: u, reason: collision with root package name */
    private float[] f8251u = {0.0f, 0.0f};

    /* renamed from: v, reason: collision with root package name */
    private float[] f8252v = {0.0f, 0.0f};

    /* renamed from: w, reason: collision with root package name */
    private float[] f8253w = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0163a {

        /* renamed from: a, reason: collision with root package name */
        private int f8257a;

        /* renamed from: b, reason: collision with root package name */
        private int f8258b;

        /* renamed from: c, reason: collision with root package name */
        private float f8259c;

        /* renamed from: d, reason: collision with root package name */
        private float f8260d;

        /* renamed from: j, reason: collision with root package name */
        private float f8266j;

        /* renamed from: k, reason: collision with root package name */
        private int f8267k;

        /* renamed from: e, reason: collision with root package name */
        private long f8261e = Long.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f8265i = -1;

        /* renamed from: f, reason: collision with root package name */
        private long f8262f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f8263g = 0;

        /* renamed from: h, reason: collision with root package name */
        private int f8264h = 0;

        C0163a() {
        }

        private float e(long j6) {
            if (j6 < this.f8261e) {
                return 0.0f;
            }
            long j7 = this.f8265i;
            if (j7 < 0 || j6 < j7) {
                return a.e((j6 - r0) / this.f8257a, 0.0f, 1.0f) * 0.5f;
            }
            float f6 = this.f8266j;
            return (1.0f - f6) + (f6 * a.e((j6 - j7) / this.f8267k, 0.0f, 1.0f));
        }

        private float g(float f6) {
            return ((-4.0f) * f6 * f6) + (f6 * 4.0f);
        }

        public void a() {
            if (this.f8262f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fG = g(e(jCurrentAnimationTimeMillis));
            long j6 = jCurrentAnimationTimeMillis - this.f8262f;
            this.f8262f = jCurrentAnimationTimeMillis;
            float f6 = j6 * fG;
            this.f8263g = (int) (this.f8259c * f6);
            this.f8264h = (int) (f6 * this.f8260d);
        }

        public int b() {
            return this.f8263g;
        }

        public int c() {
            return this.f8264h;
        }

        public int d() {
            float f6 = this.f8259c;
            return (int) (f6 / Math.abs(f6));
        }

        public int f() {
            float f6 = this.f8260d;
            return (int) (f6 / Math.abs(f6));
        }

        public boolean h() {
            return this.f8265i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f8265i + ((long) this.f8267k);
        }

        public void i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f8267k = a.f((int) (jCurrentAnimationTimeMillis - this.f8261e), 0, this.f8258b);
            this.f8266j = e(jCurrentAnimationTimeMillis);
            this.f8265i = jCurrentAnimationTimeMillis;
        }

        public void j(int i6) {
            this.f8258b = i6;
        }

        public void k(int i6) {
            this.f8257a = i6;
        }

        public void l(float f6, float f7) {
            this.f8259c = f6;
            this.f8260d = f7;
        }

        public void m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f8261e = jCurrentAnimationTimeMillis;
            this.f8265i = -1L;
            this.f8262f = jCurrentAnimationTimeMillis;
            this.f8266j = 0.5f;
            this.f8263g = 0;
            this.f8264h = 0;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f8240A) {
                if (aVar.f8255y) {
                    aVar.f8255y = false;
                    aVar.f8243m.m();
                }
                C0163a c0163a = a.this.f8243m;
                if (c0163a.h() || !a.this.u()) {
                    a.this.f8240A = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f8256z) {
                    aVar2.f8256z = false;
                    aVar2.c();
                }
                c0163a.a();
                a.this.j(c0163a.b(), c0163a.c());
                X.R(a.this.f8245o, this);
            }
        }
    }

    public a(View view) {
        this.f8245o = view;
        float f6 = Resources.getSystem().getDisplayMetrics().density;
        float f7 = (int) ((1575.0f * f6) + 0.5f);
        o(f7, f7);
        float f8 = (int) ((f6 * 315.0f) + 0.5f);
        p(f8, f8);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f8239D);
        r(500);
        q(500);
    }

    private float d(int i6, float f6, float f7, float f8) {
        float fH = h(this.f8247q[i6], f7, this.f8248r[i6], f6);
        if (fH == 0.0f) {
            return 0.0f;
        }
        float f9 = this.f8251u[i6];
        float f10 = this.f8252v[i6];
        float f11 = this.f8253w[i6];
        float f12 = f9 * f8;
        return fH > 0.0f ? e(fH * f12, f10, f11) : -e((-fH) * f12, f10, f11);
    }

    static float e(float f6, float f7, float f8) {
        return f6 > f8 ? f8 : f6 < f7 ? f7 : f6;
    }

    static int f(int i6, int i7, int i8) {
        return i6 > i8 ? i8 : i6 < i7 ? i7 : i6;
    }

    private float g(float f6, float f7) {
        if (f7 == 0.0f) {
            return 0.0f;
        }
        int i6 = this.f8249s;
        if (i6 == 0 || i6 == 1) {
            if (f6 < f7) {
                if (f6 >= 0.0f) {
                    return 1.0f - (f6 / f7);
                }
                if (this.f8240A && i6 == 1) {
                    return 1.0f;
                }
            }
        } else if (i6 == 2 && f6 < 0.0f) {
            return f6 / (-f7);
        }
        return 0.0f;
    }

    private float h(float f6, float f7, float f8, float f9) {
        float interpolation;
        float fE = e(f6 * f7, 0.0f, f8);
        float fG = g(f7 - f9, fE) - g(f9, fE);
        if (fG < 0.0f) {
            interpolation = -this.f8244n.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f8244n.getInterpolation(fG);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f8255y) {
            this.f8240A = false;
        } else {
            this.f8243m.i();
        }
    }

    private void v() {
        int i6;
        if (this.f8246p == null) {
            this.f8246p = new b();
        }
        this.f8240A = true;
        this.f8255y = true;
        if (this.f8254x || (i6 = this.f8250t) <= 0) {
            this.f8246p.run();
        } else {
            X.S(this.f8245o, this.f8246p, i6);
        }
        this.f8254x = true;
    }

    public abstract boolean a(int i6);

    public abstract boolean b(int i6);

    void c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f8245o.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    public abstract void j(int i6, int i7);

    public a k(int i6) {
        this.f8250t = i6;
        return this;
    }

    public a l(int i6) {
        this.f8249s = i6;
        return this;
    }

    public a m(boolean z6) {
        if (this.f8241B && !z6) {
            i();
        }
        this.f8241B = z6;
        return this;
    }

    public a n(float f6, float f7) {
        float[] fArr = this.f8248r;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    public a o(float f6, float f7) {
        float[] fArr = this.f8253w;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            boolean r0 = r5.f8241B
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1a
            if (r0 == r2) goto L16
            r3 = 2
            if (r0 == r3) goto L1e
            r6 = 3
            if (r0 == r6) goto L16
            goto L58
        L16:
            r5.i()
            goto L58
        L1a:
            r5.f8256z = r2
            r5.f8254x = r1
        L1e:
            float r0 = r7.getX()
            int r3 = r6.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r5.f8245o
            int r4 = r4.getWidth()
            float r4 = (float) r4
            float r0 = r5.d(r1, r0, r3, r4)
            float r7 = r7.getY()
            int r6 = r6.getHeight()
            float r6 = (float) r6
            android.view.View r3 = r5.f8245o
            int r3 = r3.getHeight()
            float r3 = (float) r3
            float r6 = r5.d(r2, r7, r6, r3)
            androidx.core.widget.a$a r7 = r5.f8243m
            r7.l(r0, r6)
            boolean r6 = r5.f8240A
            if (r6 != 0) goto L58
            boolean r6 = r5.u()
            if (r6 == 0) goto L58
            r5.v()
        L58:
            boolean r6 = r5.f8242C
            if (r6 == 0) goto L61
            boolean r6 = r5.f8240A
            if (r6 == 0) goto L61
            return r2
        L61:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public a p(float f6, float f7) {
        float[] fArr = this.f8252v;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    public a q(int i6) {
        this.f8243m.j(i6);
        return this;
    }

    public a r(int i6) {
        this.f8243m.k(i6);
        return this;
    }

    public a s(float f6, float f7) {
        float[] fArr = this.f8247q;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    public a t(float f6, float f7) {
        float[] fArr = this.f8251u;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    boolean u() {
        C0163a c0163a = this.f8243m;
        int iF = c0163a.f();
        int iD = c0163a.d();
        if (iF == 0 || !b(iF)) {
            return iD != 0 && a(iD);
        }
        return true;
    }
}
