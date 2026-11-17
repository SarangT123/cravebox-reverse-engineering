package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import r.f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* renamed from: s, reason: collision with root package name */
    private static final Interpolator f9320s = new LinearInterpolator();

    /* renamed from: t, reason: collision with root package name */
    private static final Interpolator f9321t = new H.a();

    /* renamed from: u, reason: collision with root package name */
    private static final int[] f9322u = {-16777216};

    /* renamed from: m, reason: collision with root package name */
    private final c f9323m;

    /* renamed from: n, reason: collision with root package name */
    private float f9324n;

    /* renamed from: o, reason: collision with root package name */
    private Resources f9325o;

    /* renamed from: p, reason: collision with root package name */
    private Animator f9326p;

    /* renamed from: q, reason: collision with root package name */
    float f9327q;

    /* renamed from: r, reason: collision with root package name */
    boolean f9328r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f9329a;

        a(c cVar) {
            this.f9329a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(fFloatValue, this.f9329a);
            b.this.b(fFloatValue, this.f9329a, false);
            b.this.invalidateSelf();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final RectF f9333a = new RectF();

        /* renamed from: b, reason: collision with root package name */
        final Paint f9334b;

        /* renamed from: c, reason: collision with root package name */
        final Paint f9335c;

        /* renamed from: d, reason: collision with root package name */
        final Paint f9336d;

        /* renamed from: e, reason: collision with root package name */
        float f9337e;

        /* renamed from: f, reason: collision with root package name */
        float f9338f;

        /* renamed from: g, reason: collision with root package name */
        float f9339g;

        /* renamed from: h, reason: collision with root package name */
        float f9340h;

        /* renamed from: i, reason: collision with root package name */
        int[] f9341i;

        /* renamed from: j, reason: collision with root package name */
        int f9342j;

        /* renamed from: k, reason: collision with root package name */
        float f9343k;

        /* renamed from: l, reason: collision with root package name */
        float f9344l;

        /* renamed from: m, reason: collision with root package name */
        float f9345m;

        /* renamed from: n, reason: collision with root package name */
        boolean f9346n;

        /* renamed from: o, reason: collision with root package name */
        Path f9347o;

        /* renamed from: p, reason: collision with root package name */
        float f9348p;

        /* renamed from: q, reason: collision with root package name */
        float f9349q;

        /* renamed from: r, reason: collision with root package name */
        int f9350r;

        /* renamed from: s, reason: collision with root package name */
        int f9351s;

        /* renamed from: t, reason: collision with root package name */
        int f9352t;

        /* renamed from: u, reason: collision with root package name */
        int f9353u;

        c() {
            Paint paint = new Paint();
            this.f9334b = paint;
            Paint paint2 = new Paint();
            this.f9335c = paint2;
            Paint paint3 = new Paint();
            this.f9336d = paint3;
            this.f9337e = 0.0f;
            this.f9338f = 0.0f;
            this.f9339g = 0.0f;
            this.f9340h = 5.0f;
            this.f9348p = 1.0f;
            this.f9352t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f9343k = this.f9337e;
            this.f9344l = this.f9338f;
            this.f9345m = this.f9339g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f9333a;
            float f6 = this.f9349q;
            float fMin = (this.f9340h / 2.0f) + f6;
            if (f6 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f9350r * this.f9348p) / 2.0f, this.f9340h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f7 = this.f9337e;
            float f8 = this.f9339g;
            float f9 = (f7 + f8) * 360.0f;
            float f10 = ((this.f9338f + f8) * 360.0f) - f9;
            this.f9334b.setColor(this.f9353u);
            this.f9334b.setAlpha(this.f9352t);
            float f11 = this.f9340h / 2.0f;
            rectF.inset(f11, f11);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f9336d);
            float f12 = -f11;
            rectF.inset(f12, f12);
            canvas.drawArc(rectF, f9, f10, false, this.f9334b);
            b(canvas, f9, f10, rectF);
        }

        void b(Canvas canvas, float f6, float f7, RectF rectF) {
            if (this.f9346n) {
                Path path = this.f9347o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f9347o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f8 = (this.f9350r * this.f9348p) / 2.0f;
                this.f9347o.moveTo(0.0f, 0.0f);
                this.f9347o.lineTo(this.f9350r * this.f9348p, 0.0f);
                Path path3 = this.f9347o;
                float f9 = this.f9350r;
                float f10 = this.f9348p;
                path3.lineTo((f9 * f10) / 2.0f, this.f9351s * f10);
                this.f9347o.offset((fMin + rectF.centerX()) - f8, rectF.centerY() + (this.f9340h / 2.0f));
                this.f9347o.close();
                this.f9335c.setColor(this.f9353u);
                this.f9335c.setAlpha(this.f9352t);
                canvas.save();
                canvas.rotate(f6 + f7, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f9347o, this.f9335c);
                canvas.restore();
            }
        }

        int c() {
            return this.f9352t;
        }

        float d() {
            return this.f9338f;
        }

        int e() {
            return this.f9341i[f()];
        }

        int f() {
            return (this.f9342j + 1) % this.f9341i.length;
        }

        float g() {
            return this.f9337e;
        }

        int h() {
            return this.f9341i[this.f9342j];
        }

        float i() {
            return this.f9344l;
        }

        float j() {
            return this.f9345m;
        }

        float k() {
            return this.f9343k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f9343k = 0.0f;
            this.f9344l = 0.0f;
            this.f9345m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i6) {
            this.f9352t = i6;
        }

        void o(float f6, float f7) {
            this.f9350r = (int) f6;
            this.f9351s = (int) f7;
        }

        void p(float f6) {
            if (f6 != this.f9348p) {
                this.f9348p = f6;
            }
        }

        void q(float f6) {
            this.f9349q = f6;
        }

        void r(int i6) {
            this.f9353u = i6;
        }

        void s(ColorFilter colorFilter) {
            this.f9334b.setColorFilter(colorFilter);
        }

        void t(int i6) {
            this.f9342j = i6;
            this.f9353u = this.f9341i[i6];
        }

        void u(int[] iArr) {
            this.f9341i = iArr;
            t(0);
        }

        void v(float f6) {
            this.f9338f = f6;
        }

        void w(float f6) {
            this.f9339g = f6;
        }

        void x(boolean z6) {
            if (this.f9346n != z6) {
                this.f9346n = z6;
            }
        }

        void y(float f6) {
            this.f9337e = f6;
        }

        void z(float f6) {
            this.f9340h = f6;
            this.f9334b.setStrokeWidth(f6);
        }
    }

    public b(Context context) {
        this.f9325o = ((Context) f.f(context)).getResources();
        c cVar = new c();
        this.f9323m = cVar;
        cVar.u(f9322u);
        k(2.5f);
        m();
    }

    private void a(float f6, c cVar) {
        n(f6, cVar);
        float fFloor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f6));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((fFloor - cVar.j()) * f6));
    }

    private int c(float f6, int i6, int i7) {
        return ((((i6 >> 24) & 255) + ((int) ((((i7 >> 24) & 255) - r0) * f6))) << 24) | ((((i6 >> 16) & 255) + ((int) ((((i7 >> 16) & 255) - r1) * f6))) << 16) | ((((i6 >> 8) & 255) + ((int) ((((i7 >> 8) & 255) - r2) * f6))) << 8) | ((i6 & 255) + ((int) (f6 * ((i7 & 255) - r8))));
    }

    private void h(float f6) {
        this.f9324n = f6;
    }

    private void i(float f6, float f7, float f8, float f9) {
        c cVar = this.f9323m;
        float f10 = this.f9325o.getDisplayMetrics().density;
        cVar.z(f7 * f10);
        cVar.q(f6 * f10);
        cVar.t(0);
        cVar.o(f8 * f10, f9 * f10);
    }

    private void m() {
        c cVar = this.f9323m;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new a(cVar));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f9320s);
        valueAnimatorOfFloat.addListener(new C0190b(cVar));
        this.f9326p = valueAnimatorOfFloat;
    }

    void b(float f6, c cVar, boolean z6) {
        float interpolation;
        float interpolation2;
        if (this.f9328r) {
            a(f6, cVar);
            return;
        }
        if (f6 != 1.0f || z6) {
            float fJ = cVar.j();
            if (f6 < 0.5f) {
                interpolation = cVar.k();
                interpolation2 = (f9321t.getInterpolation(f6 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fK = cVar.k() + 0.79f;
                interpolation = fK - (((1.0f - f9321t.getInterpolation((f6 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fK;
            }
            float f7 = fJ + (0.20999998f * f6);
            float f8 = (f6 + this.f9327q) * 216.0f;
            cVar.y(interpolation);
            cVar.v(interpolation2);
            cVar.w(f7);
            h(f8);
        }
    }

    public void d(boolean z6) {
        this.f9323m.x(z6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f9324n, bounds.exactCenterX(), bounds.exactCenterY());
        this.f9323m.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f6) {
        this.f9323m.p(f6);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f9323m.u(iArr);
        this.f9323m.t(0);
        invalidateSelf();
    }

    public void g(float f6) {
        this.f9323m.w(f6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9323m.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f9326p.isRunning();
    }

    public void j(float f6, float f7) {
        this.f9323m.y(f6);
        this.f9323m.v(f7);
        invalidateSelf();
    }

    public void k(float f6) {
        this.f9323m.z(f6);
        invalidateSelf();
    }

    public void l(int i6) {
        if (i6 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f6, c cVar) {
        if (f6 > 0.75f) {
            cVar.r(c((f6 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f9323m.n(i6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9323m.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f9326p.cancel();
        this.f9323m.A();
        if (this.f9323m.d() != this.f9323m.g()) {
            this.f9328r = true;
            this.f9326p.setDuration(666L);
            this.f9326p.start();
        } else {
            this.f9323m.t(0);
            this.f9323m.m();
            this.f9326p.setDuration(1332L);
            this.f9326p.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f9326p.cancel();
        h(0.0f);
        this.f9323m.x(false);
        this.f9323m.t(0);
        this.f9323m.m();
        invalidateSelf();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    class C0190b implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f9331a;

        C0190b(c cVar) {
            this.f9331a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f9331a, true);
            this.f9331a.A();
            this.f9331a.l();
            b bVar = b.this;
            if (!bVar.f9328r) {
                bVar.f9327q += 1.0f;
                return;
            }
            bVar.f9328r = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f9331a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f9327q = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
