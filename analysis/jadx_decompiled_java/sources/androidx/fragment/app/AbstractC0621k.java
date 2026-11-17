package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.fragment.app.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0621k {
    private static int a(Fragment fragment, boolean z6, boolean z7) {
        return z7 ? z6 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z6 ? fragment.getEnterAnim() : fragment.getExitAnim();
    }

    static a b(Context context, Fragment fragment, boolean z6, boolean z7) throws Resources.NotFoundException {
        int nextTransition = fragment.getNextTransition();
        int iA = a(fragment, z6, z7);
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(F.b.f925c) != null) {
            fragment.mContainer.setTag(F.b.f925c, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z6, iA);
        if (animationOnCreateAnimation != null) {
            return new a(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z6, iA);
        if (animatorOnCreateAnimator != null) {
            return new a(animatorOnCreateAnimator);
        }
        if (iA == 0 && nextTransition != 0) {
            iA = d(context, nextTransition, z6);
        }
        if (iA != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iA));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                } catch (Resources.NotFoundException e6) {
                    throw e6;
                } catch (RuntimeException unused) {
                }
            } else {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iA);
                    if (animatorLoadAnimator != null) {
                        return new a(animatorLoadAnimator);
                    }
                } catch (RuntimeException e7) {
                    if (zEquals) {
                        throw e7;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iA);
                    if (animationLoadAnimation2 != null) {
                        return new a(animationLoadAnimation2);
                    }
                }
            }
        }
        return null;
    }

    private static int c(Context context, int i6) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R.style.Animation.Activity, new int[]{i6});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    private static int d(Context context, int i6, boolean z6) {
        if (i6 == 4097) {
            return z6 ? F.a.f921e : F.a.f922f;
        }
        if (i6 == 8194) {
            return z6 ? F.a.f917a : F.a.f918b;
        }
        if (i6 == 8197) {
            return z6 ? c(context, R.attr.activityCloseEnterAnimation) : c(context, R.attr.activityCloseExitAnimation);
        }
        if (i6 == 4099) {
            return z6 ? F.a.f919c : F.a.f920d;
        }
        if (i6 != 4100) {
            return -1;
        }
        return z6 ? c(context, R.attr.activityOpenEnterAnimation) : c(context, R.attr.activityOpenExitAnimation);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.k$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Animation f8984a;

        /* renamed from: b, reason: collision with root package name */
        public final Animator f8985b;

        a(Animation animation) {
            this.f8984a = animation;
            this.f8985b = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        a(Animator animator) {
            this.f8984a = null;
            this.f8985b = animator;
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.k$b */
    static class b extends AnimationSet implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        private final ViewGroup f8986m;

        /* renamed from: n, reason: collision with root package name */
        private final View f8987n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f8988o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f8989p;

        /* renamed from: q, reason: collision with root package name */
        private boolean f8990q;

        b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f8990q = true;
            this.f8986m = viewGroup;
            this.f8987n = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j6, Transformation transformation) {
            this.f8990q = true;
            if (this.f8988o) {
                return !this.f8989p;
            }
            if (!super.getTransformation(j6, transformation)) {
                this.f8988o = true;
                androidx.core.view.J.a(this.f8986m, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8988o || !this.f8990q) {
                this.f8986m.endViewTransition(this.f8987n);
                this.f8989p = true;
            } else {
                this.f8990q = false;
                this.f8986m.post(this);
            }
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j6, Transformation transformation, float f6) {
            this.f8990q = true;
            if (this.f8988o) {
                return !this.f8989p;
            }
            if (!super.getTransformation(j6, transformation, f6)) {
                this.f8988o = true;
                androidx.core.view.J.a(this.f8986m, this);
            }
            return true;
        }
    }
}
