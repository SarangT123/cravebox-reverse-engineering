package b2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.AbstractActivityC0620j;
import androidx.fragment.app.Fragment;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h0 extends Fragment implements InterfaceC0672h {

    /* renamed from: n, reason: collision with root package name */
    private static final WeakHashMap f9486n = new WeakHashMap();

    /* renamed from: m, reason: collision with root package name */
    private final g0 f9487m = new g0();

    public static h0 k(AbstractActivityC0620j abstractActivityC0620j) {
        h0 h0Var;
        androidx.fragment.app.x supportFragmentManager = abstractActivityC0620j.getSupportFragmentManager();
        WeakHashMap weakHashMap = f9486n;
        WeakReference weakReference = (WeakReference) weakHashMap.get(abstractActivityC0620j);
        if (weakReference != null && (h0Var = (h0) weakReference.get()) != null) {
            return h0Var;
        }
        try {
            h0 h0Var2 = (h0) supportFragmentManager.i0("SLifecycleFragmentImpl");
            if (h0Var2 == null || h0Var2.isRemoving()) {
                h0Var2 = new h0();
                supportFragmentManager.p().d(h0Var2, "SLifecycleFragmentImpl").g();
            }
            weakHashMap.put(abstractActivityC0620j, new WeakReference(h0Var2));
            return h0Var2;
        } catch (ClassCastException e6) {
            throw new IllegalStateException("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e6);
        }
    }

    @Override // b2.InterfaceC0672h
    public final void a(String str, AbstractC0671g abstractC0671g) {
        this.f9487m.b(str, abstractC0671g);
    }

    @Override // b2.InterfaceC0672h
    public final AbstractC0671g b(String str, Class cls) {
        return this.f9487m.a(str, cls);
    }

    @Override // b2.InterfaceC0672h
    public final Activity c() {
        return getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        this.f9487m.j(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i6, int i7, Intent intent) {
        super.onActivityResult(i6, i7, intent);
        this.f9487m.f(i6, i7, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f9487m.c(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f9487m.i();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f9487m.e();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        this.f9487m.g(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f9487m.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f9487m.h();
    }
}
