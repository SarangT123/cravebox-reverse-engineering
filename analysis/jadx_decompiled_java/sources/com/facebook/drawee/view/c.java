package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.facebook.drawee.view.a;
import q0.AbstractC1823i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c extends ImageView {
    private static boolean sGlobalLegacyVisibilityHandlingEnabled = false;
    private float mAspectRatio;
    private b mDraweeHolder;
    private Object mExtraData;
    private boolean mInitialised;
    private boolean mLegacyVisibilityHandlingEnabled;
    private final a.C0198a mMeasureSpec;

    public c(Context context) {
        super(context);
        this.mMeasureSpec = new a.C0198a();
        this.mAspectRatio = 0.0f;
        this.mInitialised = false;
        this.mLegacyVisibilityHandlingEnabled = false;
        this.mExtraData = null;
        a(context);
    }

    private void a(Context context) {
        try {
            if (k1.b.d()) {
                k1.b.a("DraweeView#init");
            }
            if (this.mInitialised) {
                if (k1.b.d()) {
                    k1.b.b();
                    return;
                }
                return;
            }
            boolean z6 = true;
            this.mInitialised = true;
            this.mDraweeHolder = b.c(null, context);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                if (k1.b.d()) {
                    k1.b.b();
                    return;
                }
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!sGlobalLegacyVisibilityHandlingEnabled || context.getApplicationInfo().targetSdkVersion < 24) {
                z6 = false;
            }
            this.mLegacyVisibilityHandlingEnabled = z6;
            if (k1.b.d()) {
                k1.b.b();
            }
        } catch (Throwable th) {
            if (k1.b.d()) {
                k1.b.b();
            }
            throw th;
        }
    }

    private void b() {
        Drawable drawable;
        if (!this.mLegacyVisibilityHandlingEnabled || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z6) {
        sGlobalLegacyVisibilityHandlingEnabled = z6;
    }

    protected void doAttach() {
        this.mDraweeHolder.k();
    }

    protected void doDetach() {
        this.mDraweeHolder.l();
    }

    public float getAspectRatio() {
        return this.mAspectRatio;
    }

    public O0.a getController() {
        return this.mDraweeHolder.e();
    }

    public Object getExtraData() {
        return this.mExtraData;
    }

    public O0.b getHierarchy() {
        return this.mDraweeHolder.g();
    }

    public Drawable getTopLevelDrawable() {
        return this.mDraweeHolder.h();
    }

    public boolean hasController() {
        return this.mDraweeHolder.e() != null;
    }

    public boolean hasHierarchy() {
        return this.mDraweeHolder.i();
    }

    protected void onAttach() {
        doAttach();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        onAttach();
    }

    protected void onDetach() {
        doDetach();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        onDetach();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        b();
        onAttach();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i6, int i7) {
        a.C0198a c0198a = this.mMeasureSpec;
        c0198a.f10018a = i6;
        c0198a.f10019b = i7;
        a.b(c0198a, this.mAspectRatio, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        a.C0198a c0198a2 = this.mMeasureSpec;
        super.onMeasure(c0198a2.f10018a, c0198a2.f10019b);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        b();
        onDetach();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mDraweeHolder.m(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i6) {
        super.onVisibilityChanged(view, i6);
        b();
    }

    public void resetActualImage() {
        setController(null);
    }

    public void setAspectRatio(float f6) {
        if (f6 == this.mAspectRatio) {
            return;
        }
        this.mAspectRatio = f6;
        requestLayout();
    }

    public void setController(O0.a aVar) {
        this.mDraweeHolder.p(aVar);
        super.setImageDrawable(this.mDraweeHolder.h());
    }

    public void setExtraData(Object obj) {
        this.mExtraData = obj;
    }

    public void setHierarchy(O0.b bVar) {
        this.mDraweeHolder.q(bVar);
        super.setImageDrawable(this.mDraweeHolder.h());
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        a(getContext());
        this.mDraweeHolder.o();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        a(getContext());
        this.mDraweeHolder.o();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i6) {
        a(getContext());
        this.mDraweeHolder.o();
        super.setImageResource(i6);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        a(getContext());
        this.mDraweeHolder.o();
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z6) {
        this.mLegacyVisibilityHandlingEnabled = z6;
    }

    @Override // android.view.View
    public String toString() {
        AbstractC1823i.a aVarB = AbstractC1823i.b(this);
        b bVar = this.mDraweeHolder;
        return aVarB.b("holder", bVar != null ? bVar.toString() : "<no holder set>").toString();
    }
}
