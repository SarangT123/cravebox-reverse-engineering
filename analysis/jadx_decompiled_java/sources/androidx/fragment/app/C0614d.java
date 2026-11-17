package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.core.os.d;
import androidx.core.view.AbstractC0551c0;
import androidx.core.view.X;
import androidx.fragment.app.AbstractC0621k;
import androidx.fragment.app.L;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.fragment.app.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0614d extends L {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8927a;

        static {
            int[] iArr = new int[L.e.c.values().length];
            f8927a = iArr;
            try {
                iArr[L.e.c.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8927a[L.e.c.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8927a[L.e.c.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8927a[L.e.c.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$b */
    class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ List f8928m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ L.e f8929n;

        b(List list, L.e eVar) {
            this.f8928m = list;
            this.f8929n = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8928m.contains(this.f8929n)) {
                this.f8928m.remove(this.f8929n);
                C0614d.this.s(this.f8929n);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$c */
    class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f8931a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f8932b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f8933c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ L.e f8934d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ k f8935e;

        c(ViewGroup viewGroup, View view, boolean z6, L.e eVar, k kVar) {
            this.f8931a = viewGroup;
            this.f8932b = view;
            this.f8933c = z6;
            this.f8934d = eVar;
            this.f8935e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f8931a.endViewTransition(this.f8932b);
            if (this.f8933c) {
                this.f8934d.e().e(this.f8932b);
            }
            this.f8935e.a();
            if (x.H0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f8934d + " has ended.");
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$d, reason: collision with other inner class name */
    class C0176d implements d.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Animator f8937a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ L.e f8938b;

        C0176d(Animator animator, L.e eVar) {
            this.f8937a = animator;
            this.f8938b = eVar;
        }

        @Override // androidx.core.os.d.a
        public void onCancel() {
            this.f8937a.end();
            if (x.H0(2)) {
                Log.v("FragmentManager", "Animator from operation " + this.f8938b + " has been canceled.");
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$f */
    class f implements d.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f8946a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f8947b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ k f8948c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ L.e f8949d;

        f(View view, ViewGroup viewGroup, k kVar, L.e eVar) {
            this.f8946a = view;
            this.f8947b = viewGroup;
            this.f8948c = kVar;
            this.f8949d = eVar;
        }

        @Override // androidx.core.os.d.a
        public void onCancel() {
            this.f8946a.clearAnimation();
            this.f8947b.endViewTransition(this.f8946a);
            this.f8948c.a();
            if (x.H0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f8949d + " has been cancelled.");
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$g */
    class g implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ L.e f8951m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ L.e f8952n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ boolean f8953o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ C1679a f8954p;

        g(L.e eVar, L.e eVar2, boolean z6, C1679a c1679a) {
            this.f8951m = eVar;
            this.f8952n = eVar2;
            this.f8953o = z6;
            this.f8954p = c1679a;
        }

        @Override // java.lang.Runnable
        public void run() {
            G.a(this.f8951m.f(), this.f8952n.f(), this.f8953o, this.f8954p, false);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$h */
    class h implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ I f8956m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ View f8957n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Rect f8958o;

        h(I i6, View view, Rect rect) {
            this.f8956m = i6;
            this.f8957n = view;
            this.f8958o = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8956m.h(this.f8957n, this.f8958o);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$i */
    class i implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ ArrayList f8960m;

        i(ArrayList arrayList) {
            this.f8960m = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            G.d(this.f8960m, 4);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$j */
    class j implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ m f8962m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ L.e f8963n;

        j(m mVar, L.e eVar) {
            this.f8962m = mVar;
            this.f8963n = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f8962m.a();
            if (x.H0(2)) {
                Log.v("FragmentManager", "Transition for operation " + this.f8963n + "has completed");
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$k */
    private static class k extends l {

        /* renamed from: c, reason: collision with root package name */
        private boolean f8965c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f8966d;

        /* renamed from: e, reason: collision with root package name */
        private AbstractC0621k.a f8967e;

        k(L.e eVar, androidx.core.os.d dVar, boolean z6) {
            super(eVar, dVar);
            this.f8966d = false;
            this.f8965c = z6;
        }

        AbstractC0621k.a e(Context context) throws Resources.NotFoundException {
            if (this.f8966d) {
                return this.f8967e;
            }
            AbstractC0621k.a aVarB = AbstractC0621k.b(context, b().f(), b().e() == L.e.c.VISIBLE, this.f8965c);
            this.f8967e = aVarB;
            this.f8966d = true;
            return aVarB;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$l */
    private static class l {

        /* renamed from: a, reason: collision with root package name */
        private final L.e f8968a;

        /* renamed from: b, reason: collision with root package name */
        private final androidx.core.os.d f8969b;

        l(L.e eVar, androidx.core.os.d dVar) {
            this.f8968a = eVar;
            this.f8969b = dVar;
        }

        void a() {
            this.f8968a.d(this.f8969b);
        }

        L.e b() {
            return this.f8968a;
        }

        androidx.core.os.d c() {
            return this.f8969b;
        }

        boolean d() {
            L.e.c cVarJ = L.e.c.j(this.f8968a.f().mView);
            L.e.c cVarE = this.f8968a.e();
            if (cVarJ == cVarE) {
                return true;
            }
            L.e.c cVar = L.e.c.VISIBLE;
            return (cVarJ == cVar || cVarE == cVar) ? false : true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$m */
    private static class m extends l {

        /* renamed from: c, reason: collision with root package name */
        private final Object f8970c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f8971d;

        /* renamed from: e, reason: collision with root package name */
        private final Object f8972e;

        m(L.e eVar, androidx.core.os.d dVar, boolean z6, boolean z7) {
            super(eVar, dVar);
            if (eVar.e() == L.e.c.VISIBLE) {
                this.f8970c = z6 ? eVar.f().getReenterTransition() : eVar.f().getEnterTransition();
                this.f8971d = z6 ? eVar.f().getAllowReturnTransitionOverlap() : eVar.f().getAllowEnterTransitionOverlap();
            } else {
                this.f8970c = z6 ? eVar.f().getReturnTransition() : eVar.f().getExitTransition();
                this.f8971d = true;
            }
            if (!z7) {
                this.f8972e = null;
            } else if (z6) {
                this.f8972e = eVar.f().getSharedElementReturnTransition();
            } else {
                this.f8972e = eVar.f().getSharedElementEnterTransition();
            }
        }

        private I f(Object obj) {
            if (obj == null) {
                return null;
            }
            I i6 = G.f8848a;
            if (i6 != null && i6.e(obj)) {
                return i6;
            }
            I i7 = G.f8849b;
            if (i7 != null && i7.e(obj)) {
                return i7;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        I e() {
            I iF = f(this.f8970c);
            I iF2 = f(this.f8972e);
            if (iF == null || iF2 == null || iF == iF2) {
                return iF != null ? iF : iF2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.f8970c + " which uses a different Transition  type than its shared element transition " + this.f8972e);
        }

        public Object g() {
            return this.f8972e;
        }

        Object h() {
            return this.f8970c;
        }

        public boolean i() {
            return this.f8972e != null;
        }

        boolean j() {
            return this.f8971d;
        }
    }

    C0614d(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(List list, List list2, boolean z6, Map map) throws Resources.NotFoundException {
        L.e eVar;
        k kVar;
        View view;
        ViewGroup viewGroupM = m();
        Context context = viewGroupM.getContext();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i6 = 0;
        boolean z7 = false;
        while (it.hasNext()) {
            k kVar2 = (k) it.next();
            if (kVar2.d()) {
                kVar2.a();
            } else {
                AbstractC0621k.a aVarE = kVar2.e(context);
                if (aVarE == null) {
                    kVar2.a();
                } else {
                    Animator animator = aVarE.f8985b;
                    if (animator == null) {
                        arrayList.add(kVar2);
                    } else {
                        L.e eVarB = kVar2.b();
                        Fragment fragmentF = eVarB.f();
                        if (Boolean.TRUE.equals(map.get(eVarB))) {
                            if (x.H0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragmentF + " as this Fragment was involved in a Transition.");
                            }
                            kVar2.a();
                        } else {
                            boolean z8 = eVarB.e() == L.e.c.GONE;
                            if (z8) {
                                list2.remove(eVarB);
                            }
                            View view2 = fragmentF.mView;
                            viewGroupM.startViewTransition(view2);
                            ViewGroup viewGroup = viewGroupM;
                            viewGroupM = viewGroup;
                            animator.addListener(new c(viewGroup, view2, z8, eVarB, kVar2));
                            animator.setTarget(view2);
                            animator.start();
                            if (x.H0(2)) {
                                Log.v("FragmentManager", "Animator from operation " + eVarB + " has started.");
                            }
                            kVar2.c().b(new C0176d(animator, eVarB));
                            z7 = true;
                        }
                    }
                }
            }
        }
        int size = arrayList.size();
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            k kVar3 = (k) obj;
            L.e eVarB2 = kVar3.b();
            Fragment fragmentF2 = eVarB2.f();
            if (z6) {
                if (x.H0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentF2 + " as Animations cannot run alongside Transitions.");
                }
                kVar3.a();
            } else if (z7) {
                if (x.H0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentF2 + " as Animations cannot run alongside Animators.");
                }
                kVar3.a();
            } else {
                View view3 = fragmentF2.mView;
                Animation animation = (Animation) r.f.f(((AbstractC0621k.a) r.f.f(kVar3.e(context))).f8984a);
                if (eVarB2.e() != L.e.c.REMOVED) {
                    view3.startAnimation(animation);
                    kVar3.a();
                    eVar = eVarB2;
                    kVar = kVar3;
                    view = view3;
                } else {
                    viewGroupM.startViewTransition(view3);
                    AbstractC0621k.b bVar = new AbstractC0621k.b(animation, viewGroupM, view3);
                    eVar = eVarB2;
                    kVar = kVar3;
                    view = view3;
                    bVar.setAnimationListener(new e(eVar, viewGroupM, view, kVar));
                    view.startAnimation(bVar);
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "Animation from operation " + eVar + " has started.");
                    }
                }
                kVar.c().b(new f(view, viewGroupM, kVar, eVar));
            }
        }
    }

    private Map x(List list, List list2, boolean z6, L.e eVar, L.e eVar2) {
        String str;
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        View view;
        View view2;
        Object objK;
        Object objK2;
        String str3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Object obj;
        Rect rect;
        L.e eVar3;
        View view3;
        Rect rect2;
        ArrayList arrayList5;
        C1679a c1679a;
        View view4;
        ArrayList arrayList6;
        int i6;
        View view5;
        boolean z7 = z6;
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        I i7 = null;
        while (it.hasNext()) {
            m mVar = (m) it.next();
            if (!mVar.d()) {
                I iE = mVar.e();
                if (i7 == null) {
                    i7 = iE;
                } else if (iE != null && i7 != iE) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (i7 == null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                m mVar2 = (m) it2.next();
                map.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
        } else {
            View view6 = new View(m().getContext());
            Rect rect3 = new Rect();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            C1679a c1679a2 = new C1679a();
            Iterator it3 = list.iterator();
            Object obj2 = null;
            View view7 = null;
            boolean z8 = false;
            while (true) {
                str = "FragmentManager";
                if (!it3.hasNext()) {
                    break;
                }
                m mVar3 = (m) it3.next();
                if (!mVar3.i() || eVar == null || eVar2 == null) {
                    view3 = view6;
                    rect2 = rect3;
                    arrayList5 = arrayList7;
                    c1679a = c1679a2;
                    view4 = view7;
                    arrayList6 = arrayList8;
                } else {
                    Object objU = i7.u(i7.f(mVar3.g()));
                    ArrayList<String> sharedElementSourceNames = eVar2.f().getSharedElementSourceNames();
                    ArrayList<String> sharedElementSourceNames2 = eVar.f().getSharedElementSourceNames();
                    ArrayList<String> sharedElementTargetNames = eVar.f().getSharedElementTargetNames();
                    int i8 = 0;
                    while (i8 < sharedElementTargetNames.size()) {
                        int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i8));
                        ArrayList<String> arrayList9 = sharedElementTargetNames;
                        if (iIndexOf != -1) {
                            sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i8));
                        }
                        i8++;
                        sharedElementTargetNames = arrayList9;
                    }
                    ArrayList<String> sharedElementTargetNames2 = eVar2.f().getSharedElementTargetNames();
                    if (z7) {
                        eVar.f().getEnterTransitionCallback();
                        eVar2.f().getExitTransitionCallback();
                    } else {
                        eVar.f().getExitTransitionCallback();
                        eVar2.f().getEnterTransitionCallback();
                    }
                    int i9 = 0;
                    for (int size = sharedElementSourceNames.size(); i9 < size; size = size) {
                        c1679a2.put(sharedElementSourceNames.get(i9), sharedElementTargetNames2.get(i9));
                        i9++;
                    }
                    if (x.H0(2)) {
                        Log.v("FragmentManager", ">>> entering view names <<<");
                        int i10 = 0;
                        for (int size2 = sharedElementTargetNames2.size(); i10 < size2; size2 = size2) {
                            String str4 = sharedElementTargetNames2.get(i10);
                            Log.v("FragmentManager", "Name: " + str4);
                            i10++;
                        }
                        Log.v("FragmentManager", ">>> exiting view names <<<");
                        int i11 = 0;
                        for (int size3 = sharedElementSourceNames.size(); i11 < size3; size3 = size3) {
                            String str5 = sharedElementSourceNames.get(i11);
                            Log.v("FragmentManager", "Name: " + str5);
                            i11++;
                        }
                    }
                    C1679a c1679a3 = new C1679a();
                    u(c1679a3, eVar.f().mView);
                    c1679a3.n(sharedElementSourceNames);
                    c1679a2.n(c1679a3.keySet());
                    C1679a c1679a4 = new C1679a();
                    u(c1679a4, eVar2.f().mView);
                    c1679a4.n(sharedElementTargetNames2);
                    c1679a4.n(c1679a2.values());
                    G.c(c1679a2, c1679a4);
                    v(c1679a3, c1679a2.keySet());
                    v(c1679a4, c1679a2.values());
                    if (c1679a2.isEmpty()) {
                        arrayList7.clear();
                        arrayList8.clear();
                        view3 = view6;
                        rect2 = rect3;
                        arrayList5 = arrayList7;
                        c1679a = c1679a2;
                        arrayList6 = arrayList8;
                        obj2 = null;
                        z7 = z6;
                        arrayList7 = arrayList5;
                        arrayList8 = arrayList6;
                        c1679a2 = c1679a;
                        rect3 = rect2;
                        view6 = view3;
                    } else {
                        c1679a = c1679a2;
                        G.a(eVar2.f(), eVar.f(), z7, c1679a3, true);
                        view4 = view7;
                        androidx.core.view.J.a(m(), new g(eVar2, eVar, z7, c1679a4));
                        arrayList7.addAll(c1679a3.values());
                        if (sharedElementSourceNames.isEmpty()) {
                            i6 = 0;
                        } else {
                            i6 = 0;
                            View view8 = (View) c1679a3.get((String) sharedElementSourceNames.get(0));
                            i7.p(objU, view8);
                            view4 = view8;
                        }
                        arrayList8.addAll(c1679a4.values());
                        if (!sharedElementTargetNames2.isEmpty() && (view5 = (View) c1679a4.get((String) sharedElementTargetNames2.get(i6))) != null) {
                            androidx.core.view.J.a(m(), new h(i7, view5, rect3));
                            z8 = true;
                        }
                        i7.s(objU, view6, arrayList7);
                        rect2 = rect3;
                        ArrayList arrayList10 = arrayList7;
                        view3 = view6;
                        i7.n(objU, null, null, null, null, objU, arrayList8);
                        arrayList6 = arrayList8;
                        Boolean bool = Boolean.TRUE;
                        map.put(eVar, bool);
                        map.put(eVar2, bool);
                        arrayList5 = arrayList10;
                        obj2 = objU;
                    }
                }
                view7 = view4;
                z7 = z6;
                arrayList7 = arrayList5;
                arrayList8 = arrayList6;
                c1679a2 = c1679a;
                rect3 = rect2;
                view6 = view3;
            }
            L.e eVar4 = eVar;
            L.e eVar5 = eVar2;
            View view9 = view6;
            ArrayList arrayList11 = arrayList7;
            C1679a c1679a5 = c1679a2;
            View view10 = view7;
            Rect rect4 = rect3;
            ArrayList arrayList12 = arrayList8;
            ArrayList arrayList13 = new ArrayList();
            Iterator it4 = list.iterator();
            Object obj3 = null;
            Object obj4 = null;
            while (it4.hasNext()) {
                m mVar4 = (m) it4.next();
                if (mVar4.d()) {
                    map.put(mVar4.b(), Boolean.FALSE);
                    mVar4.a();
                } else {
                    Object objF = i7.f(mVar4.h());
                    L.e eVarB = mVar4.b();
                    boolean z9 = obj2 != null && (eVarB == eVar4 || eVarB == eVar5);
                    if (objF == null) {
                        if (!z9) {
                            map.put(eVarB, Boolean.FALSE);
                            mVar4.a();
                        }
                        view = view9;
                        arrayList4 = arrayList11;
                        arrayList2 = arrayList12;
                        rect = rect4;
                        view2 = view10;
                        str3 = str;
                        arrayList3 = arrayList13;
                    } else {
                        Rect rect5 = rect4;
                        ArrayList arrayList14 = new ArrayList();
                        ArrayList arrayList15 = arrayList13;
                        t(arrayList14, eVarB.f().mView);
                        if (z9) {
                            if (eVarB == eVar4) {
                                arrayList14.removeAll(arrayList11);
                            } else {
                                arrayList14.removeAll(arrayList12);
                            }
                        }
                        if (arrayList14.isEmpty()) {
                            i7.a(objF, view9);
                            view = view9;
                            arrayList2 = arrayList12;
                            objK2 = obj3;
                            objK = obj4;
                            eVar3 = eVarB;
                            view2 = view10;
                            str3 = str;
                            arrayList3 = arrayList15;
                            arrayList4 = arrayList11;
                            obj = objF;
                            rect = rect5;
                        } else {
                            i7.b(objF, arrayList14);
                            arrayList2 = arrayList12;
                            view = view9;
                            view2 = view10;
                            objK = obj4;
                            objK2 = obj3;
                            str3 = str;
                            arrayList3 = arrayList15;
                            arrayList4 = arrayList11;
                            obj = objF;
                            rect = rect5;
                            i7.n(obj, objF, arrayList14, null, null, null, null);
                            if (eVarB.e() == L.e.c.GONE) {
                                eVar3 = eVarB;
                                list2.remove(eVar3);
                                ArrayList arrayList16 = new ArrayList(arrayList14);
                                arrayList16.remove(eVar3.f().mView);
                                i7.m(obj, eVar3.f().mView, arrayList16);
                                androidx.core.view.J.a(m(), new i(arrayList14));
                            } else {
                                eVar3 = eVarB;
                            }
                        }
                        if (eVar3.e() == L.e.c.VISIBLE) {
                            arrayList3.addAll(arrayList14);
                            if (z8) {
                                i7.o(obj, rect);
                            }
                        } else {
                            i7.p(obj, view2);
                        }
                        map.put(eVar3, Boolean.TRUE);
                        if (mVar4.j()) {
                            objK2 = i7.k(objK2, obj, null);
                        } else {
                            objK = i7.k(objK, obj, null);
                        }
                        obj3 = objK2;
                        obj4 = objK;
                    }
                    arrayList11 = arrayList4;
                    eVar4 = eVar;
                    eVar5 = eVar2;
                    rect4 = rect;
                    arrayList13 = arrayList3;
                    str = str3;
                    arrayList12 = arrayList2;
                    view10 = view2;
                    view9 = view;
                }
            }
            String str6 = str;
            ArrayList arrayList17 = arrayList11;
            ArrayList arrayList18 = arrayList12;
            ArrayList arrayList19 = arrayList13;
            Object objJ = i7.j(obj3, obj4, obj2);
            if (objJ != null) {
                Iterator it5 = list.iterator();
                while (it5.hasNext()) {
                    m mVar5 = (m) it5.next();
                    if (!mVar5.d()) {
                        Object objH = mVar5.h();
                        L.e eVarB2 = mVar5.b();
                        boolean z10 = obj2 != null && (eVarB2 == eVar || eVarB2 == eVar2);
                        if (objH == null && !z10) {
                            str2 = str6;
                        } else if (X.F(m())) {
                            str2 = str6;
                            i7.q(mVar5.b().f(), objJ, mVar5.c(), new j(mVar5, eVarB2));
                        } else {
                            if (x.H0(2)) {
                                str2 = str6;
                                Log.v(str2, "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + eVarB2);
                            } else {
                                str2 = str6;
                            }
                            mVar5.a();
                        }
                        str6 = str2;
                    }
                }
                String str7 = str6;
                if (X.F(m())) {
                    G.d(arrayList19, 4);
                    ArrayList arrayListL = i7.l(arrayList18);
                    if (x.H0(2)) {
                        Log.v(str7, ">>>>> Beginning transition <<<<<");
                        Log.v(str7, ">>>>> SharedElementFirstOutViews <<<<<");
                        int size4 = arrayList17.size();
                        int i12 = 0;
                        while (i12 < size4) {
                            Object obj5 = arrayList17.get(i12);
                            i12++;
                            View view11 = (View) obj5;
                            Log.v(str7, "View: " + view11 + " Name: " + X.A(view11));
                        }
                        arrayList = arrayList17;
                        Log.v(str7, ">>>>> SharedElementLastInViews <<<<<");
                        int size5 = arrayList18.size();
                        int i13 = 0;
                        while (i13 < size5) {
                            Object obj6 = arrayList18.get(i13);
                            i13++;
                            View view12 = (View) obj6;
                            Log.v(str7, "View: " + view12 + " Name: " + X.A(view12));
                        }
                    } else {
                        arrayList = arrayList17;
                    }
                    i7.c(m(), objJ);
                    ArrayList arrayList20 = arrayList;
                    i7.r(m(), arrayList20, arrayList18, arrayListL, c1679a5);
                    G.d(arrayList19, 0);
                    i7.t(obj2, arrayList20, arrayList18);
                    return map;
                }
            }
        }
        return map;
    }

    private void y(List list) {
        Fragment fragmentF = ((L.e) list.get(list.size() - 1)).f();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            L.e eVar = (L.e) it.next();
            eVar.f().mAnimationInfo.f8826c = fragmentF.mAnimationInfo.f8826c;
            eVar.f().mAnimationInfo.f8827d = fragmentF.mAnimationInfo.f8827d;
            eVar.f().mAnimationInfo.f8828e = fragmentF.mAnimationInfo.f8828e;
            eVar.f().mAnimationInfo.f8829f = fragmentF.mAnimationInfo.f8829f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    @Override // androidx.fragment.app.L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void f(java.util.List r14, boolean r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0614d.f(java.util.List, boolean):void");
    }

    void s(L.e eVar) {
        eVar.e().e(eVar.f().mView);
    }

    void t(ArrayList arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (AbstractC0551c0.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if (childAt.getVisibility() == 0) {
                t(arrayList, childAt);
            }
        }
    }

    void u(Map map, View view) {
        String strA = X.A(view);
        if (strA != null) {
            map.put(strA, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    void v(C1679a c1679a, Collection collection) {
        Iterator it = c1679a.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(X.A((View) ((Map.Entry) it.next()).getValue()))) {
                it.remove();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.fragment.app.d$e */
    class e implements Animation.AnimationListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ L.e f8940a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f8941b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f8942c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ k f8943d;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.fragment.app.d$e$a */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.f8941b.endViewTransition(eVar.f8942c);
                e.this.f8943d.a();
            }
        }

        e(L.e eVar, ViewGroup viewGroup, View view, k kVar) {
            this.f8940a = eVar;
            this.f8941b = viewGroup;
            this.f8942c = view;
            this.f8943d = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f8941b.post(new a());
            if (x.H0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f8940a + " has ended.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            if (x.H0(2)) {
                Log.v("FragmentManager", "Animation from operation " + this.f8940a + " has reached onAnimationStart.");
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }
    }
}
