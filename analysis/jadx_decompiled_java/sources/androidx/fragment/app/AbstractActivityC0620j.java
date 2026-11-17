package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.core.app.b;
import androidx.core.view.InterfaceC0581v;
import androidx.lifecycle.AbstractC0631g;
import androidx.savedstate.a;
import b.InterfaceC0636b;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import r.InterfaceC1854a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.fragment.app.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractActivityC0620j extends ComponentActivity implements b.e {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    boolean mResumed;
    final C0624n mFragments = C0624n.b(new a());
    final androidx.lifecycle.m mFragmentLifecycleRegistry = new androidx.lifecycle.m(this);
    boolean mStopped = true;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.j$a */
    class a extends p implements androidx.core.content.c, androidx.core.content.d, androidx.core.app.o, androidx.core.app.p, androidx.lifecycle.H, androidx.activity.o, androidx.activity.result.d, P.d, B, InterfaceC0581v {
        public a() {
            super(AbstractActivityC0620j.this);
        }

        @Override // androidx.fragment.app.B
        public void a(x xVar, Fragment fragment) {
            AbstractActivityC0620j.this.onAttachFragment(fragment);
        }

        @Override // androidx.core.view.InterfaceC0581v
        public void addMenuProvider(androidx.core.view.A a6) {
            AbstractActivityC0620j.this.addMenuProvider(a6);
        }

        @Override // androidx.core.content.c
        public void addOnConfigurationChangedListener(InterfaceC1854a interfaceC1854a) {
            AbstractActivityC0620j.this.addOnConfigurationChangedListener(interfaceC1854a);
        }

        @Override // androidx.core.app.o
        public void addOnMultiWindowModeChangedListener(InterfaceC1854a interfaceC1854a) {
            AbstractActivityC0620j.this.addOnMultiWindowModeChangedListener(interfaceC1854a);
        }

        @Override // androidx.core.app.p
        public void addOnPictureInPictureModeChangedListener(InterfaceC1854a interfaceC1854a) {
            AbstractActivityC0620j.this.addOnPictureInPictureModeChangedListener(interfaceC1854a);
        }

        @Override // androidx.core.content.d
        public void addOnTrimMemoryListener(InterfaceC1854a interfaceC1854a) {
            AbstractActivityC0620j.this.addOnTrimMemoryListener(interfaceC1854a);
        }

        @Override // androidx.fragment.app.AbstractC0622l
        public View c(int i6) {
            return AbstractActivityC0620j.this.findViewById(i6);
        }

        @Override // androidx.fragment.app.AbstractC0622l
        public boolean d() {
            Window window = AbstractActivityC0620j.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.activity.result.d
        public ActivityResultRegistry getActivityResultRegistry() {
            return AbstractActivityC0620j.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.l
        public AbstractC0631g getLifecycle() {
            return AbstractActivityC0620j.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.o
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return AbstractActivityC0620j.this.getOnBackPressedDispatcher();
        }

        @Override // P.d
        public androidx.savedstate.a getSavedStateRegistry() {
            return AbstractActivityC0620j.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.H
        public androidx.lifecycle.G getViewModelStore() {
            return AbstractActivityC0620j.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.p
        public void h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            AbstractActivityC0620j.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.p
        public LayoutInflater j() {
            return AbstractActivityC0620j.this.getLayoutInflater().cloneInContext(AbstractActivityC0620j.this);
        }

        @Override // androidx.fragment.app.p
        public boolean l(String str) {
            return androidx.core.app.b.v(AbstractActivityC0620j.this, str);
        }

        @Override // androidx.fragment.app.p
        public void o() {
            p();
        }

        public void p() {
            AbstractActivityC0620j.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.p
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public AbstractActivityC0620j i() {
            return AbstractActivityC0620j.this;
        }

        @Override // androidx.core.view.InterfaceC0581v
        public void removeMenuProvider(androidx.core.view.A a6) {
            AbstractActivityC0620j.this.removeMenuProvider(a6);
        }

        @Override // androidx.core.content.c
        public void removeOnConfigurationChangedListener(InterfaceC1854a interfaceC1854a) {
            AbstractActivityC0620j.this.removeOnConfigurationChangedListener(interfaceC1854a);
        }

        @Override // androidx.core.app.o
        public void removeOnMultiWindowModeChangedListener(InterfaceC1854a interfaceC1854a) {
            AbstractActivityC0620j.this.removeOnMultiWindowModeChangedListener(interfaceC1854a);
        }

        @Override // androidx.core.app.p
        public void removeOnPictureInPictureModeChangedListener(InterfaceC1854a interfaceC1854a) {
            AbstractActivityC0620j.this.removeOnPictureInPictureModeChangedListener(interfaceC1854a);
        }

        @Override // androidx.core.content.d
        public void removeOnTrimMemoryListener(InterfaceC1854a interfaceC1854a) {
            AbstractActivityC0620j.this.removeOnTrimMemoryListener(interfaceC1854a);
        }
    }

    public AbstractActivityC0620j() {
        k();
    }

    public static /* synthetic */ Bundle i(AbstractActivityC0620j abstractActivityC0620j) {
        abstractActivityC0620j.markFragmentsCreated();
        abstractActivityC0620j.mFragmentLifecycleRegistry.h(AbstractC0631g.a.ON_STOP);
        return new Bundle();
    }

    private void k() {
        getSavedStateRegistry().h(LIFECYCLE_TAG, new a.c() { // from class: androidx.fragment.app.f
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                return AbstractActivityC0620j.i(this.f8979a);
            }
        });
        addOnConfigurationChangedListener(new InterfaceC1854a() { // from class: androidx.fragment.app.g
            @Override // r.InterfaceC1854a
            public final void accept(Object obj) {
                this.f8980a.mFragments.m();
            }
        });
        addOnNewIntentListener(new InterfaceC1854a() { // from class: androidx.fragment.app.h
            @Override // r.InterfaceC1854a
            public final void accept(Object obj) {
                this.f8981a.mFragments.m();
            }
        });
        addOnContextAvailableListener(new InterfaceC0636b() { // from class: androidx.fragment.app.i
            @Override // b.InterfaceC0636b
            public final void a(Context context) {
                this.f8982a.mFragments.a(null);
            }
        });
    }

    private static boolean l(x xVar, AbstractC0631g.b bVar) {
        boolean zL = false;
        for (Fragment fragment : xVar.t0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zL |= l(fragment.getChildFragmentManager(), bVar);
                }
                J j6 = fragment.mViewLifecycleOwner;
                if (j6 != null && j6.getLifecycle().b().i(AbstractC0631g.b.STARTED)) {
                    fragment.mViewLifecycleOwner.f(bVar);
                    zL = true;
                }
                if (fragment.mLifecycleRegistry.b().i(AbstractC0631g.b.STARTED)) {
                    fragment.mLifecycleRegistry.m(bVar);
                    zL = true;
                }
            }
        }
        return zL;
    }

    final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.n(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                androidx.loader.app.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.l().X(str, fileDescriptor, printWriter, strArr);
        }
    }

    public x getSupportFragmentManager() {
        return this.mFragments.l();
    }

    @Deprecated
    public androidx.loader.app.a getSupportLoaderManager() {
        return androidx.loader.app.a.b(this);
    }

    void markFragmentsCreated() {
        while (l(getSupportFragmentManager(), AbstractC0631g.b.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i6, int i7, Intent intent) {
        this.mFragments.m();
        super.onActivityResult(i6, i7, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.h(AbstractC0631g.a.ON_CREATE);
        this.mFragments.e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mFragments.f();
        this.mFragmentLifecycleRegistry.h(AbstractC0631g.a.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 == 6) {
            return this.mFragments.d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.g();
        this.mFragmentLifecycleRegistry.h(AbstractC0631g.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        this.mFragments.m();
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.k();
    }

    protected void onResumeFragments() {
        this.mFragmentLifecycleRegistry.h(AbstractC0631g.a.ON_RESUME);
        this.mFragments.h();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.mFragments.m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.c();
        }
        this.mFragments.k();
        this.mFragmentLifecycleRegistry.h(AbstractC0631g.a.ON_START);
        this.mFragments.i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.j();
        this.mFragmentLifecycleRegistry.h(AbstractC0631g.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(androidx.core.app.t tVar) {
        androidx.core.app.b.t(this, tVar);
    }

    public void setExitSharedElementCallback(androidx.core.app.t tVar) {
        androidx.core.app.b.u(this, tVar);
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i6) {
        startActivityFromFragment(fragment, intent, i6, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) throws IntentSender.SendIntentException {
        if (i6 == -1) {
            androidx.core.app.b.x(this, intentSender, i6, intent, i7, i8, i9, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i6, intent, i7, i8, i9, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        androidx.core.app.b.p(this);
    }

    public void supportPostponeEnterTransition() {
        androidx.core.app.b.q(this);
    }

    public void supportStartPostponedEnterTransition() {
        androidx.core.app.b.y(this);
    }

    public void startActivityFromFragment(Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i6, Bundle bundle) {
        if (i6 == -1) {
            androidx.core.app.b.w(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i6, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // androidx.core.app.b.e
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i6) {
    }
}
