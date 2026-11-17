package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class E {

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f8774a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f8775b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f8776c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private A f8777d;

    E() {
    }

    void A(A a6) {
        this.f8777d = a6;
    }

    C B(String str, C c6) {
        return c6 != null ? (C) this.f8776c.put(str, c6) : (C) this.f8776c.remove(str);
    }

    void a(Fragment fragment) {
        if (this.f8774a.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f8774a) {
            this.f8774a.add(fragment);
        }
        fragment.mAdded = true;
    }

    void b() {
        this.f8775b.values().removeAll(Collections.singleton(null));
    }

    boolean c(String str) {
        return this.f8775b.get(str) != null;
    }

    void d(int i6) {
        for (D d6 : this.f8775b.values()) {
            if (d6 != null) {
                d6.t(i6);
            }
        }
    }

    void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f8775b.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (D d6 : this.f8775b.values()) {
                printWriter.print(str);
                if (d6 != null) {
                    Fragment fragmentK = d6.k();
                    printWriter.println(fragmentK);
                    fragmentK.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f8774a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i6 = 0; i6 < size; i6++) {
                Fragment fragment = (Fragment) this.f8774a.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
    }

    Fragment f(String str) {
        D d6 = (D) this.f8775b.get(str);
        if (d6 != null) {
            return d6.k();
        }
        return null;
    }

    Fragment g(int i6) {
        for (int size = this.f8774a.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) this.f8774a.get(size);
            if (fragment != null && fragment.mFragmentId == i6) {
                return fragment;
            }
        }
        for (D d6 : this.f8775b.values()) {
            if (d6 != null) {
                Fragment fragmentK = d6.k();
                if (fragmentK.mFragmentId == i6) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment h(String str) {
        if (str != null) {
            for (int size = this.f8774a.size() - 1; size >= 0; size--) {
                Fragment fragment = (Fragment) this.f8774a.get(size);
                if (fragment != null && str.equals(fragment.mTag)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (D d6 : this.f8775b.values()) {
            if (d6 != null) {
                Fragment fragmentK = d6.k();
                if (str.equals(fragmentK.mTag)) {
                    return fragmentK;
                }
            }
        }
        return null;
    }

    Fragment i(String str) {
        Fragment fragmentFindFragmentByWho;
        for (D d6 : this.f8775b.values()) {
            if (d6 != null && (fragmentFindFragmentByWho = d6.k().findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    int j(Fragment fragment) {
        View view;
        View view2;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f8774a.indexOf(fragment);
        for (int i6 = iIndexOf - 1; i6 >= 0; i6--) {
            Fragment fragment2 = (Fragment) this.f8774a.get(i6);
            if (fragment2.mContainer == viewGroup && (view2 = fragment2.mView) != null) {
                return viewGroup.indexOfChild(view2) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f8774a.size()) {
                return -1;
            }
            Fragment fragment3 = (Fragment) this.f8774a.get(iIndexOf);
            if (fragment3.mContainer == viewGroup && (view = fragment3.mView) != null) {
                return viewGroup.indexOfChild(view);
            }
        }
    }

    List k() {
        ArrayList arrayList = new ArrayList();
        for (D d6 : this.f8775b.values()) {
            if (d6 != null) {
                arrayList.add(d6);
            }
        }
        return arrayList;
    }

    List l() {
        ArrayList arrayList = new ArrayList();
        for (D d6 : this.f8775b.values()) {
            if (d6 != null) {
                arrayList.add(d6.k());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    ArrayList m() {
        return new ArrayList(this.f8776c.values());
    }

    D n(String str) {
        return (D) this.f8775b.get(str);
    }

    List o() {
        ArrayList arrayList;
        if (this.f8774a.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (this.f8774a) {
            arrayList = new ArrayList(this.f8774a);
        }
        return arrayList;
    }

    A p() {
        return this.f8777d;
    }

    C q(String str) {
        return (C) this.f8776c.get(str);
    }

    void r(D d6) {
        Fragment fragmentK = d6.k();
        if (c(fragmentK.mWho)) {
            return;
        }
        this.f8775b.put(fragmentK.mWho, d6);
        if (fragmentK.mRetainInstanceChangedWhileDetached) {
            if (fragmentK.mRetainInstance) {
                this.f8777d.f(fragmentK);
            } else {
                this.f8777d.p(fragmentK);
            }
            fragmentK.mRetainInstanceChangedWhileDetached = false;
        }
        if (x.H0(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragmentK);
        }
    }

    void s(D d6) {
        Fragment fragmentK = d6.k();
        if (fragmentK.mRetainInstance) {
            this.f8777d.p(fragmentK);
        }
        if (((D) this.f8775b.put(fragmentK.mWho, null)) != null && x.H0(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragmentK);
        }
    }

    void t() {
        ArrayList arrayList = this.f8774a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            D d6 = (D) this.f8775b.get(((Fragment) obj).mWho);
            if (d6 != null) {
                d6.m();
            }
        }
        for (D d7 : this.f8775b.values()) {
            if (d7 != null) {
                d7.m();
                Fragment fragmentK = d7.k();
                if (fragmentK.mRemoving && !fragmentK.isInBackStack()) {
                    if (fragmentK.mBeingSaved && !this.f8776c.containsKey(fragmentK.mWho)) {
                        d7.r();
                    }
                    s(d7);
                }
            }
        }
    }

    void u(Fragment fragment) {
        synchronized (this.f8774a) {
            this.f8774a.remove(fragment);
        }
        fragment.mAdded = false;
    }

    void v() {
        this.f8775b.clear();
    }

    void w(List list) {
        this.f8774a.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Fragment fragmentF = f(str);
                if (fragmentF == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (x.H0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + fragmentF);
                }
                a(fragmentF);
            }
        }
    }

    void x(ArrayList arrayList) {
        this.f8776c.clear();
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            C c6 = (C) obj;
            this.f8776c.put(c6.f8754n, c6);
        }
    }

    ArrayList y() {
        ArrayList arrayList = new ArrayList(this.f8775b.size());
        for (D d6 : this.f8775b.values()) {
            if (d6 != null) {
                Fragment fragmentK = d6.k();
                d6.r();
                arrayList.add(fragmentK.mWho);
                if (x.H0(2)) {
                    Log.v("FragmentManager", "Saved state of " + fragmentK + ": " + fragmentK.mSavedFragmentState);
                }
            }
        }
        return arrayList;
    }

    ArrayList z() {
        synchronized (this.f8774a) {
            try {
                if (this.f8774a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(this.f8774a.size());
                ArrayList arrayList2 = this.f8774a;
                int size = arrayList2.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList2.get(i6);
                    i6++;
                    Fragment fragment = (Fragment) obj;
                    arrayList.add(fragment.mWho);
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + fragment.mWho + "): " + fragment);
                    }
                }
                return arrayList;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
