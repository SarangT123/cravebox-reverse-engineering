package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.E;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class A extends androidx.lifecycle.D {

    /* renamed from: k, reason: collision with root package name */
    private static final E.b f8745k = new a();

    /* renamed from: g, reason: collision with root package name */
    private final boolean f8749g;

    /* renamed from: d, reason: collision with root package name */
    private final HashMap f8746d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final HashMap f8747e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    private final HashMap f8748f = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    private boolean f8750h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f8751i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f8752j = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements E.b {
        a() {
        }

        @Override // androidx.lifecycle.E.b
        public androidx.lifecycle.D a(Class cls) {
            return new A(true);
        }
    }

    A(boolean z6) {
        this.f8749g = z6;
    }

    private void i(String str) {
        A a6 = (A) this.f8747e.get(str);
        if (a6 != null) {
            a6.d();
            this.f8747e.remove(str);
        }
        androidx.lifecycle.G g6 = (androidx.lifecycle.G) this.f8748f.get(str);
        if (g6 != null) {
            g6.a();
            this.f8748f.remove(str);
        }
    }

    static A l(androidx.lifecycle.G g6) {
        return (A) new androidx.lifecycle.E(g6, f8745k).a(A.class);
    }

    @Override // androidx.lifecycle.D
    protected void d() {
        if (x.H0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f8750h = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && A.class == obj.getClass()) {
            A a6 = (A) obj;
            if (this.f8746d.equals(a6.f8746d) && this.f8747e.equals(a6.f8747e) && this.f8748f.equals(a6.f8748f)) {
                return true;
            }
        }
        return false;
    }

    void f(Fragment fragment) {
        if (this.f8752j) {
            if (x.H0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f8746d.containsKey(fragment.mWho)) {
                return;
            }
            this.f8746d.put(fragment.mWho, fragment);
            if (x.H0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void g(Fragment fragment) {
        if (x.H0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        i(fragment.mWho);
    }

    void h(String str) {
        if (x.H0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        i(str);
    }

    public int hashCode() {
        return (((this.f8746d.hashCode() * 31) + this.f8747e.hashCode()) * 31) + this.f8748f.hashCode();
    }

    Fragment j(String str) {
        return (Fragment) this.f8746d.get(str);
    }

    A k(Fragment fragment) {
        A a6 = (A) this.f8747e.get(fragment.mWho);
        if (a6 != null) {
            return a6;
        }
        A a7 = new A(this.f8749g);
        this.f8747e.put(fragment.mWho, a7);
        return a7;
    }

    Collection m() {
        return new ArrayList(this.f8746d.values());
    }

    androidx.lifecycle.G n(Fragment fragment) {
        androidx.lifecycle.G g6 = (androidx.lifecycle.G) this.f8748f.get(fragment.mWho);
        if (g6 != null) {
            return g6;
        }
        androidx.lifecycle.G g7 = new androidx.lifecycle.G();
        this.f8748f.put(fragment.mWho, g7);
        return g7;
    }

    boolean o() {
        return this.f8750h;
    }

    void p(Fragment fragment) {
        if (this.f8752j) {
            if (x.H0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f8746d.remove(fragment.mWho) == null || !x.H0(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void q(boolean z6) {
        this.f8752j = z6;
    }

    boolean r(Fragment fragment) {
        if (this.f8746d.containsKey(fragment.mWho)) {
            return this.f8749g ? this.f8750h : !this.f8751i;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f8746d.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f8747e.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f8748f.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
