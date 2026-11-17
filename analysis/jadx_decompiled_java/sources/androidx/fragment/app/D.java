package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.X;
import androidx.fragment.app.L;
import androidx.lifecycle.AbstractC0631g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class D {

    /* renamed from: a, reason: collision with root package name */
    private final r f8766a;

    /* renamed from: b, reason: collision with root package name */
    private final E f8767b;

    /* renamed from: c, reason: collision with root package name */
    private final Fragment f8768c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8769d = false;

    /* renamed from: e, reason: collision with root package name */
    private int f8770e = -1;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8773a;

        static {
            int[] iArr = new int[AbstractC0631g.b.values().length];
            f8773a = iArr;
            try {
                iArr[AbstractC0631g.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8773a[AbstractC0631g.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8773a[AbstractC0631g.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8773a[AbstractC0631g.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    D(r rVar, E e6, Fragment fragment) {
        this.f8766a = rVar;
        this.f8767b = e6;
        this.f8768c = fragment;
    }

    private boolean l(View view) {
        if (view == this.f8768c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f8768c.mView) {
                return true;
            }
        }
        return false;
    }

    private Bundle q() {
        Bundle bundle = new Bundle();
        this.f8768c.performSaveInstanceState(bundle);
        this.f8766a.j(this.f8768c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f8768c.mView != null) {
            s();
        }
        if (this.f8768c.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f8768c.mSavedViewState);
        }
        if (this.f8768c.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f8768c.mSavedViewRegistryState);
        }
        if (!this.f8768c.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f8768c.mUserVisibleHint);
        }
        return bundle;
    }

    void a() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f8768c);
        }
        Fragment fragment = this.f8768c;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        r rVar = this.f8766a;
        Fragment fragment2 = this.f8768c;
        rVar.a(fragment2, fragment2.mSavedFragmentState, false);
    }

    void b() {
        int iJ = this.f8767b.j(this.f8768c);
        Fragment fragment = this.f8768c;
        fragment.mContainer.addView(fragment.mView, iJ);
    }

    void c() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f8768c);
        }
        Fragment fragment = this.f8768c;
        Fragment fragment2 = fragment.mTarget;
        D dN = null;
        if (fragment2 != null) {
            D dN2 = this.f8767b.n(fragment2.mWho);
            if (dN2 == null) {
                throw new IllegalStateException("Fragment " + this.f8768c + " declared target fragment " + this.f8768c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f8768c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            dN = dN2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (dN = this.f8767b.n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f8768c + " declared target fragment " + this.f8768c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (dN != null) {
            dN.m();
        }
        Fragment fragment4 = this.f8768c;
        fragment4.mHost = fragment4.mFragmentManager.u0();
        Fragment fragment5 = this.f8768c;
        fragment5.mParentFragment = fragment5.mFragmentManager.x0();
        this.f8766a.g(this.f8768c, false);
        this.f8768c.performAttach();
        this.f8766a.b(this.f8768c, false);
    }

    int d() {
        Fragment fragment = this.f8768c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f8770e;
        int i6 = b.f8773a[fragment.mMaxState.ordinal()];
        if (i6 != 1) {
            iMin = i6 != 2 ? i6 != 3 ? i6 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0) : Math.min(iMin, 1) : Math.min(iMin, 5);
        }
        Fragment fragment2 = this.f8768c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f8770e, 2);
                View view = this.f8768c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f8770e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.f8768c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.f8768c;
        ViewGroup viewGroup = fragment3.mContainer;
        L.e.b bVarL = viewGroup != null ? L.n(viewGroup, fragment3.getParentFragmentManager()).l(this) : null;
        if (bVarL == L.e.b.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (bVarL == L.e.b.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f8768c;
            if (fragment4.mRemoving) {
                iMin = fragment4.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f8768c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (x.H0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f8768c);
        }
        return iMin;
    }

    void e() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f8768c);
        }
        Fragment fragment = this.f8768c;
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            this.f8768c.mState = 1;
            return;
        }
        this.f8766a.h(fragment, fragment.mSavedFragmentState, false);
        Fragment fragment2 = this.f8768c;
        fragment2.performCreate(fragment2.mSavedFragmentState);
        r rVar = this.f8766a;
        Fragment fragment3 = this.f8768c;
        rVar.c(fragment3, fragment3.mSavedFragmentState, false);
    }

    void f() throws Resources.NotFoundException {
        String resourceName;
        if (this.f8768c.mFromLayout) {
            return;
        }
        if (x.H0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f8768c);
        }
        Fragment fragment = this.f8768c;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        Fragment fragment2 = this.f8768c;
        ViewGroup viewGroup = fragment2.mContainer;
        if (viewGroup == null) {
            int i6 = fragment2.mContainerId;
            if (i6 == 0) {
                viewGroup = null;
            } else {
                if (i6 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f8768c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.mFragmentManager.q0().c(this.f8768c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f8768c;
                    if (!fragment3.mRestored) {
                        try {
                            resourceName = fragment3.getResources().getResourceName(this.f8768c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f8768c.mContainerId) + " (" + resourceName + ") for fragment " + this.f8768c);
                    }
                } else if (!(viewGroup instanceof C0623m)) {
                    G.b.n(this.f8768c, viewGroup);
                }
            }
        }
        Fragment fragment4 = this.f8768c;
        fragment4.mContainer = viewGroup;
        fragment4.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, fragment4.mSavedFragmentState);
        View view = this.f8768c.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f8768c;
            fragment5.mView.setTag(F.b.f923a, fragment5);
            if (viewGroup != null) {
                b();
            }
            Fragment fragment6 = this.f8768c;
            if (fragment6.mHidden) {
                fragment6.mView.setVisibility(8);
            }
            if (X.E(this.f8768c.mView)) {
                X.T(this.f8768c.mView);
            } else {
                View view2 = this.f8768c.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f8768c.performViewCreated();
            r rVar = this.f8766a;
            Fragment fragment7 = this.f8768c;
            rVar.m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
            int visibility = this.f8768c.mView.getVisibility();
            this.f8768c.setPostOnViewCreatedAlpha(this.f8768c.mView.getAlpha());
            Fragment fragment8 = this.f8768c;
            if (fragment8.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment8.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f8768c.setFocusedView(viewFindFocus);
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f8768c);
                    }
                }
                this.f8768c.mView.setAlpha(0.0f);
            }
        }
        this.f8768c.mState = 2;
    }

    void g() {
        Fragment fragmentF;
        if (x.H0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f8768c);
        }
        Fragment fragment = this.f8768c;
        boolean zIsChangingConfigurations = true;
        boolean z6 = fragment.mRemoving && !fragment.isInBackStack();
        if (z6) {
            Fragment fragment2 = this.f8768c;
            if (!fragment2.mBeingSaved) {
                this.f8767b.B(fragment2.mWho, null);
            }
        }
        if (!z6 && !this.f8767b.p().r(this.f8768c)) {
            String str = this.f8768c.mTargetWho;
            if (str != null && (fragmentF = this.f8767b.f(str)) != null && fragmentF.mRetainInstance) {
                this.f8768c.mTarget = fragmentF;
            }
            this.f8768c.mState = 0;
            return;
        }
        p pVar = this.f8768c.mHost;
        if (pVar instanceof androidx.lifecycle.H) {
            zIsChangingConfigurations = this.f8767b.p().o();
        } else if (pVar.f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) pVar.f()).isChangingConfigurations();
        }
        if ((z6 && !this.f8768c.mBeingSaved) || zIsChangingConfigurations) {
            this.f8767b.p().g(this.f8768c);
        }
        this.f8768c.performDestroy();
        this.f8766a.d(this.f8768c, false);
        for (D d6 : this.f8767b.k()) {
            if (d6 != null) {
                Fragment fragmentK = d6.k();
                if (this.f8768c.mWho.equals(fragmentK.mTargetWho)) {
                    fragmentK.mTarget = this.f8768c;
                    fragmentK.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f8768c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f8767b.f(str2);
        }
        this.f8767b.s(this);
    }

    void h() {
        View view;
        if (x.H0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f8768c);
        }
        Fragment fragment = this.f8768c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f8768c.performDestroyView();
        this.f8766a.n(this.f8768c, false);
        Fragment fragment2 = this.f8768c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.n(null);
        this.f8768c.mInLayout = false;
    }

    void i() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f8768c);
        }
        this.f8768c.performDetach();
        this.f8766a.e(this.f8768c, false);
        Fragment fragment = this.f8768c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f8767b.p().r(this.f8768c)) {
            return;
        }
        if (x.H0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f8768c);
        }
        this.f8768c.initState();
    }

    void j() {
        Fragment fragment = this.f8768c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (x.H0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f8768c);
            }
            Fragment fragment2 = this.f8768c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.f8768c.mSavedFragmentState);
            View view = this.f8768c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f8768c;
                fragment3.mView.setTag(F.b.f923a, fragment3);
                Fragment fragment4 = this.f8768c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f8768c.performViewCreated();
                r rVar = this.f8766a;
                Fragment fragment5 = this.f8768c;
                rVar.m(fragment5, fragment5.mView, fragment5.mSavedFragmentState, false);
                this.f8768c.mState = 2;
            }
        }
    }

    Fragment k() {
        return this.f8768c;
    }

    void m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f8769d) {
            if (x.H0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + k());
                return;
            }
            return;
        }
        try {
            this.f8769d = true;
            boolean z6 = false;
            while (true) {
                int iD = d();
                Fragment fragment = this.f8768c;
                int i6 = fragment.mState;
                if (iD == i6) {
                    if (!z6 && i6 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f8768c.mBeingSaved) {
                        if (x.H0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f8768c);
                        }
                        this.f8767b.p().g(this.f8768c);
                        this.f8767b.s(this);
                        if (x.H0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f8768c);
                        }
                        this.f8768c.initState();
                    }
                    Fragment fragment2 = this.f8768c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            L lN = L.n(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f8768c.mHidden) {
                                lN.c(this);
                            } else {
                                lN.e(this);
                            }
                        }
                        Fragment fragment3 = this.f8768c;
                        x xVar = fragment3.mFragmentManager;
                        if (xVar != null) {
                            xVar.F0(fragment3);
                        }
                        Fragment fragment4 = this.f8768c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f8768c.mChildFragmentManager.J();
                    }
                    this.f8769d = false;
                    return;
                }
                if (iD <= i6) {
                    switch (i6 - 1) {
                        case -1:
                            i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f8767b.q(fragment.mWho) == null) {
                                r();
                            }
                            g();
                            break;
                        case 1:
                            h();
                            this.f8768c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (x.H0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f8768c);
                            }
                            Fragment fragment5 = this.f8768c;
                            if (fragment5.mBeingSaved) {
                                r();
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                s();
                            }
                            Fragment fragment6 = this.f8768c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                L.n(viewGroup2, fragment6.getParentFragmentManager()).d(this);
                            }
                            this.f8768c.mState = 3;
                            break;
                        case 4:
                            v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            n();
                            break;
                    }
                } else {
                    switch (i6 + 1) {
                        case 0:
                            c();
                            break;
                        case 1:
                            e();
                            break;
                        case 2:
                            j();
                            f();
                            break;
                        case 3:
                            a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                L.n(viewGroup3, fragment.getParentFragmentManager()).b(L.e.c.i(this.f8768c.mView.getVisibility()), this);
                            }
                            this.f8768c.mState = 4;
                            break;
                        case 5:
                            u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            p();
                            break;
                    }
                }
                z6 = true;
            }
        } catch (Throwable th) {
            this.f8769d = false;
            throw th;
        }
    }

    void n() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f8768c);
        }
        this.f8768c.performPause();
        this.f8766a.f(this.f8768c, false);
    }

    void o(ClassLoader classLoader) {
        Bundle bundle = this.f8768c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f8768c;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f8768c;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f8768c;
        fragment3.mTargetWho = fragment3.mSavedFragmentState.getString("android:target_state");
        Fragment fragment4 = this.f8768c;
        if (fragment4.mTargetWho != null) {
            fragment4.mTargetRequestCode = fragment4.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f8768c;
        Boolean bool = fragment5.mSavedUserVisibleHint;
        if (bool != null) {
            fragment5.mUserVisibleHint = bool.booleanValue();
            this.f8768c.mSavedUserVisibleHint = null;
        } else {
            fragment5.mUserVisibleHint = fragment5.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f8768c;
        if (fragment6.mUserVisibleHint) {
            return;
        }
        fragment6.mDeferStart = true;
    }

    void p() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f8768c);
        }
        View focusedView = this.f8768c.getFocusedView();
        if (focusedView != null && l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (x.H0(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("requestFocus: Restoring focused view ");
                sb.append(focusedView);
                sb.append(" ");
                sb.append(zRequestFocus ? "succeeded" : "failed");
                sb.append(" on Fragment ");
                sb.append(this.f8768c);
                sb.append(" resulting in focused view ");
                sb.append(this.f8768c.mView.findFocus());
                Log.v("FragmentManager", sb.toString());
            }
        }
        this.f8768c.setFocusedView(null);
        this.f8768c.performResume();
        this.f8766a.i(this.f8768c, false);
        Fragment fragment = this.f8768c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    void r() {
        C c6 = new C(this.f8768c);
        Fragment fragment = this.f8768c;
        if (fragment.mState <= -1 || c6.f8765y != null) {
            c6.f8765y = fragment.mSavedFragmentState;
        } else {
            Bundle bundleQ = q();
            c6.f8765y = bundleQ;
            if (this.f8768c.mTargetWho != null) {
                if (bundleQ == null) {
                    c6.f8765y = new Bundle();
                }
                c6.f8765y.putString("android:target_state", this.f8768c.mTargetWho);
                int i6 = this.f8768c.mTargetRequestCode;
                if (i6 != 0) {
                    c6.f8765y.putInt("android:target_req_state", i6);
                }
            }
        }
        this.f8767b.B(this.f8768c.mWho, c6);
    }

    void s() {
        if (this.f8768c.mView == null) {
            return;
        }
        if (x.H0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f8768c + " with view " + this.f8768c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f8768c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f8768c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f8768c.mViewLifecycleOwner.e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f8768c.mSavedViewRegistryState = bundle;
    }

    void t(int i6) {
        this.f8770e = i6;
    }

    void u() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f8768c);
        }
        this.f8768c.performStart();
        this.f8766a.k(this.f8768c, false);
    }

    void v() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f8768c);
        }
        this.f8768c.performStop();
        this.f8766a.l(this.f8768c, false);
    }

    D(r rVar, E e6, ClassLoader classLoader, o oVar, C c6) {
        this.f8766a = rVar;
        this.f8767b = e6;
        Fragment fragmentA = c6.a(oVar, classLoader);
        this.f8768c = fragmentA;
        if (x.H0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentA);
        }
    }

    D(r rVar, E e6, Fragment fragment, C c6) {
        this.f8766a = rVar;
        this.f8767b = e6;
        this.f8768c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = c6.f8765y;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements View.OnAttachStateChangeListener {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ View f8771m;

        a(View view) {
            this.f8771m = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f8771m.removeOnAttachStateChangeListener(this);
            X.T(this.f8771m);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
