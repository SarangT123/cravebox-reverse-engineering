package b2;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e0 extends Fragment implements InterfaceC0672h {

    /* renamed from: n, reason: collision with root package name */
    private static final WeakHashMap f9476n = new WeakHashMap();

    /* renamed from: m, reason: collision with root package name */
    private final g0 f9477m = new g0();

    public static e0 d(Activity activity) {
        e0 e0Var;
        WeakHashMap weakHashMap = f9476n;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference != null && (e0Var = (e0) weakReference.get()) != null) {
            return e0Var;
        }
        try {
            e0 e0Var2 = (e0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
            if (e0Var2 == null || e0Var2.isRemoving()) {
                e0Var2 = new e0();
                activity.getFragmentManager().beginTransaction().add(e0Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
            }
            weakHashMap.put(activity, new WeakReference(e0Var2));
            return e0Var2;
        } catch (ClassCastException e6) {
            throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e6);
        }
    }

    @Override // b2.InterfaceC0672h
    public final void a(String str, AbstractC0671g abstractC0671g) {
        this.f9477m.b(str, abstractC0671g);
    }

    @Override // b2.InterfaceC0672h
    public final AbstractC0671g b(String str, Class cls) {
        return this.f9477m.a(str, cls);
    }

    @Override // b2.InterfaceC0672h
    public final Activity c() {
        return getActivity();
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f9477m.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        this.f9477m.f(i6, i7, intent);
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9477m.c(bundle);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f9477m.i();
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f9477m.e();
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f9477m.g(bundle);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f9477m.d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f9477m.h();
    }
}
