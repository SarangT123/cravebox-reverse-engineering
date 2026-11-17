package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.os.d;
import androidx.core.view.X;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class L {

    /* renamed from: a, reason: collision with root package name */
    private final ViewGroup f8878a;

    /* renamed from: b, reason: collision with root package name */
    final ArrayList f8879b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    final ArrayList f8880c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    boolean f8881d = false;

    /* renamed from: e, reason: collision with root package name */
    boolean f8882e = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ d f8883m;

        a(d dVar) {
            this.f8883m = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (L.this.f8879b.contains(this.f8883m)) {
                this.f8883m.e().e(this.f8883m.f().mView);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ d f8885m;

        b(d dVar) {
            this.f8885m = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            L.this.f8879b.remove(this.f8885m);
            L.this.f8880c.remove(this.f8885m);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8887a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f8888b;

        static {
            int[] iArr = new int[e.b.values().length];
            f8888b = iArr;
            try {
                iArr[e.b.ADDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8888b[e.b.REMOVING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8888b[e.b.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[e.c.values().length];
            f8887a = iArr2;
            try {
                iArr2[e.c.REMOVED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8887a[e.c.VISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8887a[e.c.GONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8887a[e.c.INVISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d extends e {

        /* renamed from: h, reason: collision with root package name */
        private final D f8889h;

        d(e.c cVar, e.b bVar, D d6, androidx.core.os.d dVar) {
            super(cVar, bVar, d6.k(), dVar);
            this.f8889h = d6;
        }

        @Override // androidx.fragment.app.L.e
        public void c() {
            super.c();
            this.f8889h.m();
        }

        @Override // androidx.fragment.app.L.e
        void l() {
            if (g() != e.b.ADDING) {
                if (g() == e.b.REMOVING) {
                    Fragment fragmentK = this.f8889h.k();
                    View viewRequireView = fragmentK.requireView();
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "Clearing focus " + viewRequireView.findFocus() + " on view " + viewRequireView + " for Fragment " + fragmentK);
                    }
                    viewRequireView.clearFocus();
                    return;
                }
                return;
            }
            Fragment fragmentK2 = this.f8889h.k();
            View viewFindFocus = fragmentK2.mView.findFocus();
            if (viewFindFocus != null) {
                fragmentK2.setFocusedView(viewFindFocus);
                if (x.H0(2)) {
                    Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + fragmentK2);
                }
            }
            View viewRequireView2 = f().requireView();
            if (viewRequireView2.getParent() == null) {
                this.f8889h.b();
                viewRequireView2.setAlpha(0.0f);
            }
            if (viewRequireView2.getAlpha() == 0.0f && viewRequireView2.getVisibility() == 0) {
                viewRequireView2.setVisibility(4);
            }
            viewRequireView2.setAlpha(fragmentK2.getPostOnViewCreatedAlpha());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class e {

        /* renamed from: a, reason: collision with root package name */
        private c f8890a;

        /* renamed from: b, reason: collision with root package name */
        private b f8891b;

        /* renamed from: c, reason: collision with root package name */
        private final Fragment f8892c;

        /* renamed from: d, reason: collision with root package name */
        private final List f8893d = new ArrayList();

        /* renamed from: e, reason: collision with root package name */
        private final HashSet f8894e = new HashSet();

        /* renamed from: f, reason: collision with root package name */
        private boolean f8895f = false;

        /* renamed from: g, reason: collision with root package name */
        private boolean f8896g = false;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements d.a {
            a() {
            }

            @Override // androidx.core.os.d.a
            public void onCancel() {
                e.this.b();
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        enum b {
            NONE,
            ADDING,
            REMOVING
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        enum c {
            REMOVED,
            VISIBLE,
            GONE,
            INVISIBLE;

            static c i(int i6) {
                if (i6 == 0) {
                    return VISIBLE;
                }
                if (i6 == 4) {
                    return INVISIBLE;
                }
                if (i6 == 8) {
                    return GONE;
                }
                throw new IllegalArgumentException("Unknown visibility " + i6);
            }

            static c j(View view) {
                return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? INVISIBLE : i(view.getVisibility());
            }

            void e(View view) {
                int i6 = c.f8887a[ordinal()];
                if (i6 == 1) {
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        if (x.H0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                        }
                        viewGroup.removeView(view);
                        return;
                    }
                    return;
                }
                if (i6 == 2) {
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
                    }
                    view.setVisibility(0);
                    return;
                }
                if (i6 == 3) {
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
                    }
                    view.setVisibility(8);
                    return;
                }
                if (i6 != 4) {
                    return;
                }
                if (x.H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
                }
                view.setVisibility(4);
            }
        }

        e(c cVar, b bVar, Fragment fragment, androidx.core.os.d dVar) {
            this.f8890a = cVar;
            this.f8891b = bVar;
            this.f8892c = fragment;
            dVar.b(new a());
        }

        final void a(Runnable runnable) {
            this.f8893d.add(runnable);
        }

        final void b() {
            if (h()) {
                return;
            }
            this.f8895f = true;
            if (this.f8894e.isEmpty()) {
                c();
                return;
            }
            ArrayList arrayList = new ArrayList(this.f8894e);
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((androidx.core.os.d) obj).a();
            }
        }

        public void c() {
            if (this.f8896g) {
                return;
            }
            if (x.H0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: " + this + " has called complete.");
            }
            this.f8896g = true;
            Iterator it = this.f8893d.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }

        public final void d(androidx.core.os.d dVar) {
            if (this.f8894e.remove(dVar) && this.f8894e.isEmpty()) {
                c();
            }
        }

        public c e() {
            return this.f8890a;
        }

        public final Fragment f() {
            return this.f8892c;
        }

        b g() {
            return this.f8891b;
        }

        final boolean h() {
            return this.f8895f;
        }

        final boolean i() {
            return this.f8896g;
        }

        public final void j(androidx.core.os.d dVar) {
            l();
            this.f8894e.add(dVar);
        }

        final void k(c cVar, b bVar) {
            int i6 = c.f8888b[bVar.ordinal()];
            if (i6 == 1) {
                if (this.f8890a == c.REMOVED) {
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f8892c + " mFinalState = REMOVED -> VISIBLE. mLifecycleImpact = " + this.f8891b + " to ADDING.");
                    }
                    this.f8890a = c.VISIBLE;
                    this.f8891b = b.ADDING;
                    return;
                }
                return;
            }
            if (i6 == 2) {
                if (x.H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f8892c + " mFinalState = " + this.f8890a + " -> REMOVED. mLifecycleImpact  = " + this.f8891b + " to REMOVING.");
                }
                this.f8890a = c.REMOVED;
                this.f8891b = b.REMOVING;
                return;
            }
            if (i6 == 3 && this.f8890a != c.REMOVED) {
                if (x.H0(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: For fragment " + this.f8892c + " mFinalState = " + this.f8890a + " -> " + cVar + ". ");
                }
                this.f8890a = cVar;
            }
        }

        abstract void l();

        public String toString() {
            return "Operation {" + Integer.toHexString(System.identityHashCode(this)) + "} {mFinalState = " + this.f8890a + "} {mLifecycleImpact = " + this.f8891b + "} {mFragment = " + this.f8892c + "}";
        }
    }

    L(ViewGroup viewGroup) {
        this.f8878a = viewGroup;
    }

    private void a(e.c cVar, e.b bVar, D d6) {
        synchronized (this.f8879b) {
            try {
                androidx.core.os.d dVar = new androidx.core.os.d();
                e eVarH = h(d6.k());
                if (eVarH != null) {
                    eVarH.k(cVar, bVar);
                    return;
                }
                d dVar2 = new d(cVar, bVar, d6, dVar);
                this.f8879b.add(dVar2);
                dVar2.a(new a(dVar2));
                dVar2.a(new b(dVar2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private e h(Fragment fragment) {
        ArrayList arrayList = this.f8879b;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            e eVar = (e) obj;
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    private e i(Fragment fragment) {
        ArrayList arrayList = this.f8880c;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            e eVar = (e) obj;
            if (eVar.f().equals(fragment) && !eVar.h()) {
                return eVar;
            }
        }
        return null;
    }

    static L n(ViewGroup viewGroup, x xVar) {
        return o(viewGroup, xVar.z0());
    }

    static L o(ViewGroup viewGroup, M m6) {
        Object tag = viewGroup.getTag(F.b.f924b);
        if (tag instanceof L) {
            return (L) tag;
        }
        L lA = m6.a(viewGroup);
        viewGroup.setTag(F.b.f924b, lA);
        return lA;
    }

    private void q() {
        ArrayList arrayList = this.f8879b;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            e eVar = (e) obj;
            if (eVar.g() == e.b.ADDING) {
                eVar.k(e.c.i(eVar.f().requireView().getVisibility()), e.b.NONE);
            }
        }
    }

    void b(e.c cVar, D d6) {
        if (x.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + d6.k());
        }
        a(cVar, e.b.ADDING, d6);
    }

    void c(D d6) {
        if (x.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + d6.k());
        }
        a(e.c.GONE, e.b.NONE, d6);
    }

    void d(D d6) {
        if (x.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + d6.k());
        }
        a(e.c.REMOVED, e.b.REMOVING, d6);
    }

    void e(D d6) {
        if (x.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + d6.k());
        }
        a(e.c.VISIBLE, e.b.NONE, d6);
    }

    abstract void f(List list, boolean z6);

    void g() {
        if (this.f8882e) {
            return;
        }
        if (!X.E(this.f8878a)) {
            j();
            this.f8881d = false;
            return;
        }
        synchronized (this.f8879b) {
            try {
                if (!this.f8879b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f8880c);
                    this.f8880c.clear();
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj = arrayList.get(i6);
                        i6++;
                        e eVar = (e) obj;
                        if (x.H0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + eVar);
                        }
                        eVar.b();
                        if (!eVar.i()) {
                            this.f8880c.add(eVar);
                        }
                    }
                    q();
                    ArrayList arrayList2 = new ArrayList(this.f8879b);
                    this.f8879b.clear();
                    this.f8880c.addAll(arrayList2);
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                    }
                    int size2 = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj2 = arrayList2.get(i7);
                        i7++;
                        ((e) obj2).l();
                    }
                    f(arrayList2, this.f8881d);
                    this.f8881d = false;
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void j() {
        String str;
        String str2;
        if (x.H0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zE = X.E(this.f8878a);
        synchronized (this.f8879b) {
            try {
                q();
                ArrayList arrayList = this.f8879b;
                int size = arrayList.size();
                int i6 = 0;
                int i7 = 0;
                while (i7 < size) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    ((e) obj).l();
                }
                ArrayList arrayList2 = new ArrayList(this.f8880c);
                int size2 = arrayList2.size();
                int i8 = 0;
                while (i8 < size2) {
                    Object obj2 = arrayList2.get(i8);
                    i8++;
                    e eVar = (e) obj2;
                    if (x.H0(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (zE) {
                            str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                        } else {
                            str2 = "Container " + this.f8878a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(eVar);
                        Log.v("FragmentManager", sb.toString());
                    }
                    eVar.b();
                }
                ArrayList arrayList3 = new ArrayList(this.f8879b);
                int size3 = arrayList3.size();
                while (i6 < size3) {
                    Object obj3 = arrayList3.get(i6);
                    i6++;
                    e eVar2 = (e) obj3;
                    if (x.H0(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (zE) {
                            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                        } else {
                            str = "Container " + this.f8878a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(eVar2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    eVar2.b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void k() {
        if (this.f8882e) {
            if (x.H0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.f8882e = false;
            g();
        }
    }

    e.b l(D d6) {
        e eVarH = h(d6.k());
        e.b bVarG = eVarH != null ? eVarH.g() : null;
        e eVarI = i(d6.k());
        return (eVarI == null || !(bVarG == null || bVarG == e.b.NONE)) ? bVarG : eVarI.g();
    }

    public ViewGroup m() {
        return this.f8878a;
    }

    void p() {
        synchronized (this.f8879b) {
            try {
                q();
                this.f8882e = false;
                int size = this.f8879b.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e eVar = (e) this.f8879b.get(size);
                    e.c cVarJ = e.c.j(eVar.f().mView);
                    e.c cVarE = eVar.e();
                    e.c cVar = e.c.VISIBLE;
                    if (cVarE == cVar && cVarJ != cVar) {
                        this.f8882e = eVar.f().isPostponed();
                        break;
                    }
                    size--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void r(boolean z6) {
        this.f8881d = z6;
    }
}
