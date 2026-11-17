package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class q implements LayoutInflater.Factory2 {

    /* renamed from: m, reason: collision with root package name */
    final x f9003m;

    q(x xVar) {
        this.f9003m = xVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        D dW;
        if (C0623m.class.getName().equals(str)) {
            return new C0623m(context, attributeSet, this.f9003m);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, F.c.f926a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(F.c.f927b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(F.c.f928c, -1);
        String string = typedArrayObtainStyledAttributes.getString(F.c.f929d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !o.b(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentH0 = resourceId != -1 ? this.f9003m.h0(resourceId) : null;
        if (fragmentH0 == null && string != null) {
            fragmentH0 = this.f9003m.i0(string);
        }
        if (fragmentH0 == null && id != -1) {
            fragmentH0 = this.f9003m.h0(id);
        }
        if (fragmentH0 == null) {
            fragmentH0 = this.f9003m.s0().a(context.getClassLoader(), attributeValue);
            fragmentH0.mFromLayout = true;
            fragmentH0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentH0.mContainerId = id;
            fragmentH0.mTag = string;
            fragmentH0.mInLayout = true;
            x xVar = this.f9003m;
            fragmentH0.mFragmentManager = xVar;
            fragmentH0.mHost = xVar.u0();
            fragmentH0.onInflate(this.f9003m.u0().f(), attributeSet, fragmentH0.mSavedFragmentState);
            dW = this.f9003m.j(fragmentH0);
            if (x.H0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentH0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentH0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentH0.mInLayout = true;
            x xVar2 = this.f9003m;
            fragmentH0.mFragmentManager = xVar2;
            fragmentH0.mHost = xVar2.u0();
            fragmentH0.onInflate(this.f9003m.u0().f(), attributeSet, fragmentH0.mSavedFragmentState);
            dW = this.f9003m.w(fragmentH0);
            if (x.H0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentH0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        G.b.g(fragmentH0, viewGroup);
        fragmentH0.mContainer = viewGroup;
        dW.m();
        dW.j();
        View view2 = fragmentH0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentH0.mView.getTag() == null) {
            fragmentH0.mView.setTag(string);
        }
        fragmentH0.mView.addOnAttachStateChangeListener(new a(dW));
        return fragmentH0.mView;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements View.OnAttachStateChangeListener {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ D f9004m;

        a(D d6) {
            this.f9004m = d6;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentK = this.f9004m.k();
            this.f9004m.m();
            L.n((ViewGroup) fragmentK.mView.getParent(), q.this.f9003m).j();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
