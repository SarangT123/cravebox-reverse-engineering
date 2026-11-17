package androidx.swiperefreshlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.core.view.X;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class a extends ImageView {

    /* renamed from: m, reason: collision with root package name */
    private Animation.AnimationListener f9314m;

    /* renamed from: n, reason: collision with root package name */
    private int f9315n;

    /* renamed from: o, reason: collision with root package name */
    private int f9316o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.swiperefreshlayout.widget.a$a, reason: collision with other inner class name */
    private static class C0189a extends OvalShape {

        /* renamed from: m, reason: collision with root package name */
        private Paint f9317m = new Paint();

        /* renamed from: n, reason: collision with root package name */
        private int f9318n;

        /* renamed from: o, reason: collision with root package name */
        private a f9319o;

        C0189a(a aVar, int i6) {
            this.f9319o = aVar;
            this.f9318n = i6;
            a((int) rect().width());
        }

        private void a(int i6) {
            float f6 = i6 / 2;
            this.f9317m.setShader(new RadialGradient(f6, f6, this.f9318n, new int[]{1023410176, 0}, (float[]) null, Shader.TileMode.CLAMP));
        }

        @Override // android.graphics.drawable.shapes.OvalShape, android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        public void draw(Canvas canvas, Paint paint) {
            float width = this.f9319o.getWidth() / 2;
            float height = this.f9319o.getHeight() / 2;
            canvas.drawCircle(width, height, width, this.f9317m);
            canvas.drawCircle(width, height, r0 - this.f9318n, paint);
        }

        @Override // android.graphics.drawable.shapes.RectShape, android.graphics.drawable.shapes.Shape
        protected void onResize(float f6, float f7) {
            super.onResize(f6, f7);
            a((int) f6);
        }
    }

    a(Context context) {
        ShapeDrawable shapeDrawable;
        super(context);
        float f6 = getContext().getResources().getDisplayMetrics().density;
        int i6 = (int) (1.75f * f6);
        int i7 = (int) (0.0f * f6);
        this.f9315n = (int) (3.5f * f6);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(R.a.f4165f);
        this.f9316o = typedArrayObtainStyledAttributes.getColor(R.a.f4166g, -328966);
        typedArrayObtainStyledAttributes.recycle();
        if (a()) {
            shapeDrawable = new ShapeDrawable(new OvalShape());
            X.d0(this, f6 * 4.0f);
        } else {
            ShapeDrawable shapeDrawable2 = new ShapeDrawable(new C0189a(this, this.f9315n));
            setLayerType(1, shapeDrawable2.getPaint());
            shapeDrawable2.getPaint().setShadowLayer(this.f9315n, i7, i6, 503316480);
            int i8 = this.f9315n;
            setPadding(i8, i8, i8, i8);
            shapeDrawable = shapeDrawable2;
        }
        shapeDrawable.getPaint().setColor(this.f9316o);
        X.a0(this, shapeDrawable);
    }

    private boolean a() {
        return true;
    }

    public void b(Animation.AnimationListener animationListener) {
        this.f9314m = animationListener;
    }

    @Override // android.view.View
    public void onAnimationEnd() {
        super.onAnimationEnd();
        Animation.AnimationListener animationListener = this.f9314m;
        if (animationListener != null) {
            animationListener.onAnimationEnd(getAnimation());
        }
    }

    @Override // android.view.View
    public void onAnimationStart() {
        super.onAnimationStart();
        Animation.AnimationListener animationListener = this.f9314m;
        if (animationListener != null) {
            animationListener.onAnimationStart(getAnimation());
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (a()) {
            return;
        }
        setMeasuredDimension(getMeasuredWidth() + (this.f9315n * 2), getMeasuredHeight() + (this.f9315n * 2));
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        if (getBackground() instanceof ShapeDrawable) {
            ((ShapeDrawable) getBackground()).getPaint().setColor(i6);
            this.f9316o = i6;
        }
    }
}
