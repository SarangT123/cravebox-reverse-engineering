package androidx.fragment.app;

import G.b;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.e;
import androidx.core.view.InterfaceC0581v;
import androidx.fragment.app.F;
import androidx.lifecycle.AbstractC0631g;
import androidx.savedstate.a;
import c.AbstractC0697a;
import c.C0698b;
import c.C0699c;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import r.InterfaceC1854a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class x {

    /* renamed from: S, reason: collision with root package name */
    private static boolean f9020S = false;

    /* renamed from: D, reason: collision with root package name */
    private androidx.activity.result.c f9024D;

    /* renamed from: E, reason: collision with root package name */
    private androidx.activity.result.c f9025E;

    /* renamed from: F, reason: collision with root package name */
    private androidx.activity.result.c f9026F;

    /* renamed from: H, reason: collision with root package name */
    private boolean f9028H;

    /* renamed from: I, reason: collision with root package name */
    private boolean f9029I;

    /* renamed from: J, reason: collision with root package name */
    private boolean f9030J;

    /* renamed from: K, reason: collision with root package name */
    private boolean f9031K;

    /* renamed from: L, reason: collision with root package name */
    private boolean f9032L;

    /* renamed from: M, reason: collision with root package name */
    private ArrayList f9033M;

    /* renamed from: N, reason: collision with root package name */
    private ArrayList f9034N;

    /* renamed from: O, reason: collision with root package name */
    private ArrayList f9035O;

    /* renamed from: P, reason: collision with root package name */
    private A f9036P;

    /* renamed from: Q, reason: collision with root package name */
    private b.c f9037Q;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9040b;

    /* renamed from: d, reason: collision with root package name */
    ArrayList f9042d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f9043e;

    /* renamed from: g, reason: collision with root package name */
    private OnBackPressedDispatcher f9045g;

    /* renamed from: m, reason: collision with root package name */
    private ArrayList f9051m;

    /* renamed from: v, reason: collision with root package name */
    private p f9060v;

    /* renamed from: w, reason: collision with root package name */
    private AbstractC0622l f9061w;

    /* renamed from: x, reason: collision with root package name */
    private Fragment f9062x;

    /* renamed from: y, reason: collision with root package name */
    Fragment f9063y;

    /* renamed from: a, reason: collision with root package name */
    private final ArrayList f9039a = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final E f9041c = new E();

    /* renamed from: f, reason: collision with root package name */
    private final q f9044f = new q(this);

    /* renamed from: h, reason: collision with root package name */
    private final androidx.activity.m f9046h = new b(false);

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f9047i = new AtomicInteger();

    /* renamed from: j, reason: collision with root package name */
    private final Map f9048j = Collections.synchronizedMap(new HashMap());

    /* renamed from: k, reason: collision with root package name */
    private final Map f9049k = Collections.synchronizedMap(new HashMap());

    /* renamed from: l, reason: collision with root package name */
    private final Map f9050l = Collections.synchronizedMap(new HashMap());

    /* renamed from: n, reason: collision with root package name */
    private final r f9052n = new r(this);

    /* renamed from: o, reason: collision with root package name */
    private final CopyOnWriteArrayList f9053o = new CopyOnWriteArrayList();

    /* renamed from: p, reason: collision with root package name */
    private final InterfaceC1854a f9054p = new InterfaceC1854a() { // from class: androidx.fragment.app.s
        @Override // r.InterfaceC1854a
        public final void accept(Object obj) {
            x.e(this.f9008a, (Configuration) obj);
        }
    };

    /* renamed from: q, reason: collision with root package name */
    private final InterfaceC1854a f9055q = new InterfaceC1854a() { // from class: androidx.fragment.app.t
        @Override // r.InterfaceC1854a
        public final void accept(Object obj) {
            x.a(this.f9016a, (Integer) obj);
        }
    };

    /* renamed from: r, reason: collision with root package name */
    private final InterfaceC1854a f9056r = new InterfaceC1854a() { // from class: androidx.fragment.app.u
        @Override // r.InterfaceC1854a
        public final void accept(Object obj) {
            x.d(this.f9017a, (androidx.core.app.h) obj);
        }
    };

    /* renamed from: s, reason: collision with root package name */
    private final InterfaceC1854a f9057s = new InterfaceC1854a() { // from class: androidx.fragment.app.v
        @Override // r.InterfaceC1854a
        public final void accept(Object obj) {
            x.c(this.f9018a, (androidx.core.app.r) obj);
        }
    };

    /* renamed from: t, reason: collision with root package name */
    private final androidx.core.view.A f9058t = new c();

    /* renamed from: u, reason: collision with root package name */
    int f9059u = -1;

    /* renamed from: z, reason: collision with root package name */
    private o f9064z = null;

    /* renamed from: A, reason: collision with root package name */
    private o f9021A = new d();

    /* renamed from: B, reason: collision with root package name */
    private M f9022B = null;

    /* renamed from: C, reason: collision with root package name */
    private M f9023C = new e();

    /* renamed from: G, reason: collision with root package name */
    ArrayDeque f9027G = new ArrayDeque();

    /* renamed from: R, reason: collision with root package name */
    private Runnable f9038R = new f();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements androidx.activity.result.b {
        a() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Map map) {
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                iArr[i6] = ((Boolean) arrayList.get(i6)).booleanValue() ? 0 : -1;
            }
            k kVar = (k) x.this.f9027G.pollFirst();
            if (kVar == null) {
                Log.w("FragmentManager", "No permissions were requested for " + this);
                return;
            }
            String str = kVar.f9075m;
            int i7 = kVar.f9076n;
            Fragment fragmentI = x.this.f9041c.i(str);
            if (fragmentI != null) {
                fragmentI.onRequestPermissionsResult(i7, strArr, iArr);
                return;
            }
            Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends androidx.activity.m {
        b(boolean z6) {
            super(z6);
        }

        @Override // androidx.activity.m
        public void handleOnBackPressed() {
            x.this.D0();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements androidx.core.view.A {
        c() {
        }

        @Override // androidx.core.view.A
        public boolean a(MenuItem menuItem) {
            return x.this.K(menuItem);
        }

        @Override // androidx.core.view.A
        public void b(Menu menu) {
            x.this.L(menu);
        }

        @Override // androidx.core.view.A
        public void c(Menu menu, MenuInflater menuInflater) {
            x.this.D(menu, menuInflater);
        }

        @Override // androidx.core.view.A
        public void d(Menu menu) {
            x.this.P(menu);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d extends o {
        d() {
        }

        @Override // androidx.fragment.app.o
        public Fragment a(ClassLoader classLoader, String str) {
            return x.this.u0().b(x.this.u0().f(), str, null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class e implements M {
        e() {
        }

        @Override // androidx.fragment.app.M
        public L a(ViewGroup viewGroup) {
            return new C0614d(viewGroup);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x.this.b0(true);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class g implements B {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Fragment f9071m;

        g(Fragment fragment) {
            this.f9071m = fragment;
        }

        @Override // androidx.fragment.app.B
        public void a(x xVar, Fragment fragment) {
            this.f9071m.onAttachFragment(fragment);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class h implements androidx.activity.result.b {
        h() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.activity.result.a aVar) {
            k kVar = (k) x.this.f9027G.pollFirst();
            if (kVar == null) {
                Log.w("FragmentManager", "No Activities were started for result for " + this);
                return;
            }
            String str = kVar.f9075m;
            int i6 = kVar.f9076n;
            Fragment fragmentI = x.this.f9041c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i6, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Activity result delivered for unknown Fragment " + str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class i implements androidx.activity.result.b {
        i() {
        }

        @Override // androidx.activity.result.b
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(androidx.activity.result.a aVar) {
            k kVar = (k) x.this.f9027G.pollFirst();
            if (kVar == null) {
                Log.w("FragmentManager", "No IntentSenders were started for " + this);
                return;
            }
            String str = kVar.f9075m;
            int i6 = kVar.f9076n;
            Fragment fragmentI = x.this.f9041c.i(str);
            if (fragmentI != null) {
                fragmentI.onActivityResult(i6, aVar.b(), aVar.a());
                return;
            }
            Log.w("FragmentManager", "Intent Sender result delivered for unknown Fragment " + str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class j extends AbstractC0697a {
        j() {
        }

        @Override // c.AbstractC0697a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, androidx.activity.result.e eVar) {
            Bundle bundleExtra;
            Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
            Intent intentA = eVar.a();
            if (intentA != null && (bundleExtra = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                if (intentA.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                    eVar = new e.a(eVar.d()).b(null).c(eVar.c(), eVar.b()).a();
                }
            }
            intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", eVar);
            if (x.H0(2)) {
                Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @Override // c.AbstractC0697a
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public androidx.activity.result.a c(int i6, Intent intent) {
            return new androidx.activity.result.a(i6, intent);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface l {
        boolean a(ArrayList arrayList, ArrayList arrayList2);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class m implements l {

        /* renamed from: a, reason: collision with root package name */
        final String f9077a;

        /* renamed from: b, reason: collision with root package name */
        final int f9078b;

        /* renamed from: c, reason: collision with root package name */
        final int f9079c;

        m(String str, int i6, int i7) {
            this.f9077a = str;
            this.f9078b = i6;
            this.f9079c = i7;
        }

        @Override // androidx.fragment.app.x.l
        public boolean a(ArrayList arrayList, ArrayList arrayList2) {
            Fragment fragment = x.this.f9063y;
            if (fragment == null || this.f9078b >= 0 || this.f9077a != null || !fragment.getChildFragmentManager().X0()) {
                return x.this.a1(arrayList, arrayList2, this.f9077a, this.f9078b, this.f9079c);
            }
            return false;
        }
    }

    static Fragment B0(View view) {
        Object tag = view.getTag(F.b.f923a);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    public static boolean H0(int i6) {
        return f9020S || Log.isLoggable("FragmentManager", i6);
    }

    private boolean I0(Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.q();
    }

    private boolean J0() {
        Fragment fragment = this.f9062x;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f9062x.getParentFragmentManager().J0();
    }

    private void M(Fragment fragment) {
        if (fragment == null || !fragment.equals(f0(fragment.mWho))) {
            return;
        }
        fragment.performPrimaryNavigationFragmentChanged();
    }

    private void T(int i6) {
        try {
            this.f9040b = true;
            this.f9041c.d(i6);
            S0(i6, false);
            Iterator it = u().iterator();
            while (it.hasNext()) {
                ((L) it.next()).j();
            }
            this.f9040b = false;
            b0(true);
        } catch (Throwable th) {
            this.f9040b = false;
            throw th;
        }
    }

    private void W() {
        if (this.f9032L) {
            this.f9032L = false;
            o1();
        }
    }

    private void Y() {
        Iterator it = u().iterator();
        while (it.hasNext()) {
            ((L) it.next()).j();
        }
    }

    private boolean Z0(String str, int i6, int i7) {
        b0(false);
        a0(true);
        Fragment fragment = this.f9063y;
        if (fragment != null && i6 < 0 && str == null && fragment.getChildFragmentManager().X0()) {
            return true;
        }
        boolean zA1 = a1(this.f9033M, this.f9034N, str, i6, i7);
        if (zA1) {
            this.f9040b = true;
            try {
                c1(this.f9033M, this.f9034N);
            } finally {
                s();
            }
        }
        q1();
        W();
        this.f9041c.b();
        return zA1;
    }

    public static /* synthetic */ void a(x xVar, Integer num) {
        if (xVar.J0() && num.intValue() == 80) {
            xVar.G(false);
        }
    }

    private void a0(boolean z6) {
        if (this.f9040b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f9060v == null) {
            if (!this.f9031K) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f9060v.g().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z6) {
            r();
        }
        if (this.f9033M == null) {
            this.f9033M = new ArrayList();
            this.f9034N = new ArrayList();
        }
    }

    public static /* synthetic */ void c(x xVar, androidx.core.app.r rVar) {
        if (xVar.J0()) {
            xVar.O(rVar.a(), false);
        }
    }

    private void c1(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i6 < size) {
            if (!((C0611a) arrayList.get(i6)).f8795r) {
                if (i7 != i6) {
                    e0(arrayList, arrayList2, i7, i6);
                }
                i7 = i6 + 1;
                if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                    while (i7 < size && ((Boolean) arrayList2.get(i7)).booleanValue() && !((C0611a) arrayList.get(i7)).f8795r) {
                        i7++;
                    }
                }
                e0(arrayList, arrayList2, i6, i7);
                i6 = i7 - 1;
            }
            i6++;
        }
        if (i7 != size) {
            e0(arrayList, arrayList2, i7, size);
        }
    }

    public static /* synthetic */ void d(x xVar, androidx.core.app.h hVar) {
        if (xVar.J0()) {
            xVar.H(hVar.a(), false);
        }
    }

    private static void d0(ArrayList arrayList, ArrayList arrayList2, int i6, int i7) {
        while (i6 < i7) {
            C0611a c0611a = (C0611a) arrayList.get(i6);
            if (((Boolean) arrayList2.get(i6)).booleanValue()) {
                c0611a.n(-1);
                c0611a.s();
            } else {
                c0611a.n(1);
                c0611a.r();
            }
            i6++;
        }
    }

    public static /* synthetic */ void e(x xVar, Configuration configuration) {
        if (xVar.J0()) {
            xVar.A(configuration, false);
        }
    }

    private void e0(ArrayList arrayList, ArrayList arrayList2, int i6, int i7) {
        boolean z6 = ((C0611a) arrayList.get(i6)).f8795r;
        ArrayList arrayList3 = this.f9035O;
        if (arrayList3 == null) {
            this.f9035O = new ArrayList();
        } else {
            arrayList3.clear();
        }
        this.f9035O.addAll(this.f9041c.o());
        Fragment fragmentY0 = y0();
        boolean z7 = false;
        for (int i8 = i6; i8 < i7; i8++) {
            C0611a c0611a = (C0611a) arrayList.get(i8);
            fragmentY0 = !((Boolean) arrayList2.get(i8)).booleanValue() ? c0611a.t(this.f9035O, fragmentY0) : c0611a.w(this.f9035O, fragmentY0);
            z7 = z7 || c0611a.f8786i;
        }
        this.f9035O.clear();
        if (!z6 && this.f9059u >= 1) {
            for (int i9 = i6; i9 < i7; i9++) {
                ArrayList arrayList4 = ((C0611a) arrayList.get(i9)).f8780c;
                int size = arrayList4.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList4.get(i10);
                    i10++;
                    Fragment fragment = ((F.a) obj).f8798b;
                    if (fragment != null && fragment.mFragmentManager != null) {
                        this.f9041c.r(w(fragment));
                    }
                }
            }
        }
        d0(arrayList, arrayList2, i6, i7);
        boolean zBooleanValue = ((Boolean) arrayList2.get(i7 - 1)).booleanValue();
        for (int i11 = i6; i11 < i7; i11++) {
            C0611a c0611a2 = (C0611a) arrayList.get(i11);
            if (zBooleanValue) {
                for (int size2 = c0611a2.f8780c.size() - 1; size2 >= 0; size2--) {
                    Fragment fragment2 = ((F.a) c0611a2.f8780c.get(size2)).f8798b;
                    if (fragment2 != null) {
                        w(fragment2).m();
                    }
                }
            } else {
                ArrayList arrayList5 = c0611a2.f8780c;
                int size3 = arrayList5.size();
                int i12 = 0;
                while (i12 < size3) {
                    Object obj2 = arrayList5.get(i12);
                    i12++;
                    Fragment fragment3 = ((F.a) obj2).f8798b;
                    if (fragment3 != null) {
                        w(fragment3).m();
                    }
                }
            }
        }
        S0(this.f9059u, true);
        for (L l6 : v(arrayList, i6, i7)) {
            l6.r(zBooleanValue);
            l6.p();
            l6.g();
        }
        while (i6 < i7) {
            C0611a c0611a3 = (C0611a) arrayList.get(i6);
            if (((Boolean) arrayList2.get(i6)).booleanValue() && c0611a3.f8909v >= 0) {
                c0611a3.f8909v = -1;
            }
            c0611a3.v();
            i6++;
        }
        if (z7) {
            e1();
        }
    }

    private void e1() {
        ArrayList arrayList = this.f9051m;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        androidx.appcompat.app.y.a(this.f9051m.get(0));
        throw null;
    }

    private int g0(String str, int i6, boolean z6) {
        ArrayList arrayList = this.f9042d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str == null && i6 < 0) {
            if (z6) {
                return 0;
            }
            return this.f9042d.size() - 1;
        }
        int size = this.f9042d.size() - 1;
        while (size >= 0) {
            C0611a c0611a = (C0611a) this.f9042d.get(size);
            if ((str != null && str.equals(c0611a.u())) || (i6 >= 0 && i6 == c0611a.f8909v)) {
                break;
            }
            size--;
        }
        if (size < 0) {
            return size;
        }
        if (!z6) {
            if (size == this.f9042d.size() - 1) {
                return -1;
            }
            return size + 1;
        }
        while (size > 0) {
            C0611a c0611a2 = (C0611a) this.f9042d.get(size - 1);
            if ((str == null || !str.equals(c0611a2.u())) && (i6 < 0 || i6 != c0611a2.f8909v)) {
                break;
            }
            size--;
        }
        return size;
    }

    static int g1(int i6) {
        if (i6 == 4097) {
            return 8194;
        }
        if (i6 == 8194) {
            return 4097;
        }
        if (i6 == 8197) {
            return 4100;
        }
        if (i6 != 4099) {
            return i6 != 4100 ? 0 : 8197;
        }
        return 4099;
    }

    static x k0(View view) {
        AbstractActivityC0620j abstractActivityC0620j;
        Fragment fragmentL0 = l0(view);
        if (fragmentL0 != null) {
            if (fragmentL0.isAdded()) {
                return fragmentL0.getChildFragmentManager();
            }
            throw new IllegalStateException("The Fragment " + fragmentL0 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
        Context context = view.getContext();
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                abstractActivityC0620j = null;
                break;
            }
            if (context instanceof AbstractActivityC0620j) {
                abstractActivityC0620j = (AbstractActivityC0620j) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (abstractActivityC0620j != null) {
            return abstractActivityC0620j.getSupportFragmentManager();
        }
        throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
    }

    private static Fragment l0(View view) {
        while (view != null) {
            Fragment fragmentB0 = B0(view);
            if (fragmentB0 != null) {
                return fragmentB0;
            }
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void m0() {
        Iterator it = u().iterator();
        while (it.hasNext()) {
            ((L) it.next()).k();
        }
    }

    private void m1(Fragment fragment) {
        ViewGroup viewGroupR0 = r0(fragment);
        if (viewGroupR0 == null || fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() <= 0) {
            return;
        }
        if (viewGroupR0.getTag(F.b.f925c) == null) {
            viewGroupR0.setTag(F.b.f925c, fragment);
        }
        ((Fragment) viewGroupR0.getTag(F.b.f925c)).setPopDirection(fragment.getPopDirection());
    }

    private boolean n0(ArrayList arrayList, ArrayList arrayList2) {
        synchronized (this.f9039a) {
            if (this.f9039a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f9039a.size();
                boolean zA = false;
                for (int i6 = 0; i6 < size; i6++) {
                    zA |= ((l) this.f9039a.get(i6)).a(arrayList, arrayList2);
                }
                return zA;
            } finally {
                this.f9039a.clear();
                this.f9060v.g().removeCallbacks(this.f9038R);
            }
        }
    }

    private void o1() {
        Iterator it = this.f9041c.k().iterator();
        while (it.hasNext()) {
            V0((D) it.next());
        }
    }

    private A p0(Fragment fragment) {
        return this.f9036P.k(fragment);
    }

    private void p1(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new K("FragmentManager"));
        p pVar = this.f9060v;
        if (pVar != null) {
            try {
                pVar.h("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e6) {
                Log.e("FragmentManager", "Failed dumping state", e6);
                throw runtimeException;
            }
        }
        try {
            X("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e7) {
            Log.e("FragmentManager", "Failed dumping state", e7);
            throw runtimeException;
        }
    }

    private void q1() {
        synchronized (this.f9039a) {
            try {
                if (this.f9039a.isEmpty()) {
                    this.f9046h.setEnabled(o0() > 0 && M0(this.f9062x));
                } else {
                    this.f9046h.setEnabled(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void r() {
        if (O0()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private ViewGroup r0(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f9061w.d()) {
            View viewC = this.f9061w.c(fragment.mContainerId);
            if (viewC instanceof ViewGroup) {
                return (ViewGroup) viewC;
            }
        }
        return null;
    }

    private void s() {
        this.f9040b = false;
        this.f9034N.clear();
        this.f9033M.clear();
    }

    private void t() {
        p pVar = this.f9060v;
        if (pVar instanceof androidx.lifecycle.H ? this.f9041c.p().o() : pVar.f() instanceof Activity ? !((Activity) this.f9060v.f()).isChangingConfigurations() : true) {
            Iterator it = this.f9048j.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((C0613c) it.next()).f8925m.iterator();
                while (it2.hasNext()) {
                    this.f9041c.p().h((String) it2.next());
                }
            }
        }
    }

    private Set u() {
        HashSet hashSet = new HashSet();
        Iterator it = this.f9041c.k().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((D) it.next()).k().mContainer;
            if (viewGroup != null) {
                hashSet.add(L.o(viewGroup, z0()));
            }
        }
        return hashSet;
    }

    private Set v(ArrayList arrayList, int i6, int i7) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i6 < i7) {
            ArrayList arrayList2 = ((C0611a) arrayList.get(i6)).f8780c;
            int size = arrayList2.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList2.get(i8);
                i8++;
                Fragment fragment = ((F.a) obj).f8798b;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    hashSet.add(L.n(viewGroup, this));
                }
            }
            i6++;
        }
        return hashSet;
    }

    void A(Configuration configuration, boolean z6) {
        if (z6 && (this.f9060v instanceof androidx.core.content.c)) {
            p1(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null) {
                fragment.performConfigurationChanged(configuration);
                if (z6) {
                    fragment.mChildFragmentManager.A(configuration, true);
                }
            }
        }
    }

    public b.c A0() {
        return this.f9037Q;
    }

    boolean B(MenuItem menuItem) {
        if (this.f9059u < 1) {
            return false;
        }
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null && fragment.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void C() {
        this.f9029I = false;
        this.f9030J = false;
        this.f9036P.q(false);
        T(1);
    }

    androidx.lifecycle.G C0(Fragment fragment) {
        return this.f9036P.n(fragment);
    }

    boolean D(Menu menu, MenuInflater menuInflater) {
        if (this.f9059u < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z6 = false;
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null && L0(fragment) && fragment.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(fragment);
                z6 = true;
            }
        }
        if (this.f9043e != null) {
            for (int i6 = 0; i6 < this.f9043e.size(); i6++) {
                Fragment fragment2 = (Fragment) this.f9043e.get(i6);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.onDestroyOptionsMenu();
                }
            }
        }
        this.f9043e = arrayList;
        return z6;
    }

    void D0() {
        b0(true);
        if (this.f9046h.isEnabled()) {
            X0();
        } else {
            this.f9045g.e();
        }
    }

    void E() {
        this.f9031K = true;
        b0(true);
        Y();
        t();
        T(-1);
        Object obj = this.f9060v;
        if (obj instanceof androidx.core.content.d) {
            ((androidx.core.content.d) obj).removeOnTrimMemoryListener(this.f9055q);
        }
        Object obj2 = this.f9060v;
        if (obj2 instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj2).removeOnConfigurationChangedListener(this.f9054p);
        }
        Object obj3 = this.f9060v;
        if (obj3 instanceof androidx.core.app.o) {
            ((androidx.core.app.o) obj3).removeOnMultiWindowModeChangedListener(this.f9056r);
        }
        Object obj4 = this.f9060v;
        if (obj4 instanceof androidx.core.app.p) {
            ((androidx.core.app.p) obj4).removeOnPictureInPictureModeChangedListener(this.f9057s);
        }
        Object obj5 = this.f9060v;
        if ((obj5 instanceof InterfaceC0581v) && this.f9062x == null) {
            ((InterfaceC0581v) obj5).removeMenuProvider(this.f9058t);
        }
        this.f9060v = null;
        this.f9061w = null;
        this.f9062x = null;
        if (this.f9045g != null) {
            this.f9046h.remove();
            this.f9045g = null;
        }
        androidx.activity.result.c cVar = this.f9024D;
        if (cVar != null) {
            cVar.c();
            this.f9025E.c();
            this.f9026F.c();
        }
    }

    void E0(Fragment fragment) {
        if (H0(2)) {
            Log.v("FragmentManager", "hide: " + fragment);
        }
        if (fragment.mHidden) {
            return;
        }
        fragment.mHidden = true;
        fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
        m1(fragment);
    }

    void F() {
        T(1);
    }

    void F0(Fragment fragment) {
        if (fragment.mAdded && I0(fragment)) {
            this.f9028H = true;
        }
    }

    void G(boolean z6) {
        if (z6 && (this.f9060v instanceof androidx.core.content.d)) {
            p1(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null) {
                fragment.performLowMemory();
                if (z6) {
                    fragment.mChildFragmentManager.G(true);
                }
            }
        }
    }

    public boolean G0() {
        return this.f9031K;
    }

    void H(boolean z6, boolean z7) {
        if (z7 && (this.f9060v instanceof androidx.core.app.o)) {
            p1(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null) {
                fragment.performMultiWindowModeChanged(z6);
                if (z7) {
                    fragment.mChildFragmentManager.H(z6, true);
                }
            }
        }
    }

    void I(Fragment fragment) {
        Iterator it = this.f9053o.iterator();
        while (it.hasNext()) {
            ((B) it.next()).a(this, fragment);
        }
    }

    void J() {
        for (Fragment fragment : this.f9041c.l()) {
            if (fragment != null) {
                fragment.onHiddenChanged(fragment.isHidden());
                fragment.mChildFragmentManager.J();
            }
        }
    }

    boolean K(MenuItem menuItem) {
        if (this.f9059u < 1) {
            return false;
        }
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null && fragment.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    boolean K0(Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    void L(Menu menu) {
        if (this.f9059u < 1) {
            return;
        }
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null) {
                fragment.performOptionsMenuClosed(menu);
            }
        }
    }

    boolean L0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    boolean M0(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        x xVar = fragment.mFragmentManager;
        return fragment.equals(xVar.y0()) && M0(xVar.f9062x);
    }

    void N() {
        T(5);
    }

    boolean N0(int i6) {
        return this.f9059u >= i6;
    }

    void O(boolean z6, boolean z7) {
        if (z7 && (this.f9060v instanceof androidx.core.app.p)) {
            p1(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null) {
                fragment.performPictureInPictureModeChanged(z6);
                if (z7) {
                    fragment.mChildFragmentManager.O(z6, true);
                }
            }
        }
    }

    public boolean O0() {
        return this.f9029I || this.f9030J;
    }

    boolean P(Menu menu) {
        boolean z6 = false;
        if (this.f9059u < 1) {
            return false;
        }
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null && L0(fragment) && fragment.performPrepareOptionsMenu(menu)) {
                z6 = true;
            }
        }
        return z6;
    }

    void P0(Fragment fragment, String[] strArr, int i6) {
        if (this.f9026F == null) {
            this.f9060v.k(fragment, strArr, i6);
            return;
        }
        this.f9027G.addLast(new k(fragment.mWho, i6));
        this.f9026F.a(strArr);
    }

    void Q() {
        q1();
        M(this.f9063y);
    }

    void Q0(Fragment fragment, Intent intent, int i6, Bundle bundle) {
        if (this.f9024D == null) {
            this.f9060v.m(fragment, intent, i6, bundle);
            return;
        }
        this.f9027G.addLast(new k(fragment.mWho, i6));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        this.f9024D.a(intent);
    }

    void R() {
        this.f9029I = false;
        this.f9030J = false;
        this.f9036P.q(false);
        T(7);
    }

    void R0(Fragment fragment, IntentSender intentSender, int i6, Intent intent, int i7, int i8, int i9, Bundle bundle) {
        if (this.f9025E == null) {
            this.f9060v.n(fragment, intentSender, i6, intent, i7, i8, i9, bundle);
            return;
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (H0(2)) {
                Log.v("FragmentManager", "ActivityOptions " + bundle + " were added to fillInIntent " + intent + " for fragment " + fragment);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        androidx.activity.result.e eVarA = new e.a(intentSender).b(intent).c(i8, i7).a();
        this.f9027G.addLast(new k(fragment.mWho, i6));
        if (H0(2)) {
            Log.v("FragmentManager", "Fragment " + fragment + "is launching an IntentSender for result ");
        }
        this.f9025E.a(eVarA);
    }

    void S() {
        this.f9029I = false;
        this.f9030J = false;
        this.f9036P.q(false);
        T(5);
    }

    void S0(int i6, boolean z6) {
        p pVar;
        if (this.f9060v == null && i6 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z6 || i6 != this.f9059u) {
            this.f9059u = i6;
            this.f9041c.t();
            o1();
            if (this.f9028H && (pVar = this.f9060v) != null && this.f9059u == 7) {
                pVar.o();
                this.f9028H = false;
            }
        }
    }

    void T0() {
        if (this.f9060v == null) {
            return;
        }
        this.f9029I = false;
        this.f9030J = false;
        this.f9036P.q(false);
        for (Fragment fragment : this.f9041c.o()) {
            if (fragment != null) {
                fragment.noteStateNotSaved();
            }
        }
    }

    void U() {
        this.f9030J = true;
        this.f9036P.q(true);
        T(4);
    }

    void U0(C0623m c0623m) {
        View view;
        for (D d6 : this.f9041c.k()) {
            Fragment fragmentK = d6.k();
            if (fragmentK.mContainerId == c0623m.getId() && (view = fragmentK.mView) != null && view.getParent() == null) {
                fragmentK.mContainer = c0623m;
                d6.b();
            }
        }
    }

    void V() {
        T(2);
    }

    void V0(D d6) {
        Fragment fragmentK = d6.k();
        if (fragmentK.mDeferStart) {
            if (this.f9040b) {
                this.f9032L = true;
            } else {
                fragmentK.mDeferStart = false;
                d6.m();
            }
        }
    }

    void W0(int i6, int i7, boolean z6) {
        if (i6 >= 0) {
            Z(new m(null, i6, i7), z6);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i6);
    }

    public void X(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f9041c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList arrayList = this.f9043e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i6 = 0; i6 < size2; i6++) {
                Fragment fragment = (Fragment) this.f9043e.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(fragment.toString());
            }
        }
        ArrayList arrayList2 = this.f9042d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i7 = 0; i7 < size; i7++) {
                C0611a c0611a = (C0611a) this.f9042d.get(i7);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i7);
                printWriter.print(": ");
                printWriter.println(c0611a.toString());
                c0611a.p(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f9047i.get());
        synchronized (this.f9039a) {
            try {
                int size3 = this.f9039a.size();
                if (size3 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i8 = 0; i8 < size3; i8++) {
                        l lVar = (l) this.f9039a.get(i8);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i8);
                        printWriter.print(": ");
                        printWriter.println(lVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f9060v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f9061w);
        if (this.f9062x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f9062x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f9059u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f9029I);
        printWriter.print(" mStopped=");
        printWriter.print(this.f9030J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f9031K);
        if (this.f9028H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.f9028H);
        }
    }

    public boolean X0() {
        return Z0(null, -1, 0);
    }

    public boolean Y0(int i6, int i7) {
        if (i6 >= 0) {
            return Z0(null, i6, i7);
        }
        throw new IllegalArgumentException("Bad id: " + i6);
    }

    void Z(l lVar, boolean z6) {
        if (!z6) {
            if (this.f9060v == null) {
                if (!this.f9031K) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            r();
        }
        synchronized (this.f9039a) {
            try {
                if (this.f9060v == null) {
                    if (!z6) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.f9039a.add(lVar);
                    i1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean a1(ArrayList arrayList, ArrayList arrayList2, String str, int i6, int i7) {
        int iG0 = g0(str, i6, (i7 & 1) != 0);
        if (iG0 < 0) {
            return false;
        }
        for (int size = this.f9042d.size() - 1; size >= iG0; size--) {
            arrayList.add((C0611a) this.f9042d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    boolean b0(boolean z6) {
        a0(z6);
        boolean z7 = false;
        while (n0(this.f9033M, this.f9034N)) {
            z7 = true;
            this.f9040b = true;
            try {
                c1(this.f9033M, this.f9034N);
            } finally {
                s();
            }
        }
        q1();
        W();
        this.f9041c.b();
        return z7;
    }

    void b1(Fragment fragment) {
        if (H0(2)) {
            Log.v("FragmentManager", "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        this.f9041c.u(fragment);
        if (I0(fragment)) {
            this.f9028H = true;
        }
        fragment.mRemoving = true;
        m1(fragment);
    }

    void c0(l lVar, boolean z6) {
        if (z6 && (this.f9060v == null || this.f9031K)) {
            return;
        }
        a0(z6);
        if (lVar.a(this.f9033M, this.f9034N)) {
            this.f9040b = true;
            try {
                c1(this.f9033M, this.f9034N);
            } finally {
                s();
            }
        }
        q1();
        W();
        this.f9041c.b();
    }

    void d1(Fragment fragment) {
        this.f9036P.p(fragment);
    }

    Fragment f0(String str) {
        return this.f9041c.f(str);
    }

    void f1(Parcelable parcelable) {
        D d6;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable == null) {
            return;
        }
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.f9060v.f().getClassLoader());
                this.f9049k.put(str.substring(7), bundle2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.f9060v.f().getClassLoader());
                arrayList.add((C) bundle.getParcelable("state"));
            }
        }
        this.f9041c.x(arrayList);
        z zVar = (z) bundle3.getParcelable("state");
        if (zVar == null) {
            return;
        }
        this.f9041c.v();
        ArrayList arrayList2 = zVar.f9081m;
        int size = arrayList2.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList2.get(i6);
            i6++;
            C cB = this.f9041c.B((String) obj, null);
            if (cB != null) {
                Fragment fragmentJ = this.f9036P.j(cB.f8754n);
                if (fragmentJ != null) {
                    if (H0(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + fragmentJ);
                    }
                    d6 = new D(this.f9052n, this.f9041c, fragmentJ, cB);
                } else {
                    d6 = new D(this.f9052n, this.f9041c, this.f9060v.f().getClassLoader(), s0(), cB);
                }
                Fragment fragmentK = d6.k();
                fragmentK.mFragmentManager = this;
                if (H0(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + fragmentK.mWho + "): " + fragmentK);
                }
                d6.o(this.f9060v.f().getClassLoader());
                this.f9041c.r(d6);
                d6.t(this.f9059u);
            }
        }
        for (Fragment fragment : this.f9036P.m()) {
            if (!this.f9041c.c(fragment.mWho)) {
                if (H0(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + fragment + " that was not found in the set of active Fragments " + zVar.f9081m);
                }
                this.f9036P.p(fragment);
                fragment.mFragmentManager = this;
                D d7 = new D(this.f9052n, this.f9041c, fragment);
                d7.t(1);
                d7.m();
                fragment.mRemoving = true;
                d7.m();
            }
        }
        this.f9041c.w(zVar.f9082n);
        if (zVar.f9083o != null) {
            this.f9042d = new ArrayList(zVar.f9083o.length);
            int i7 = 0;
            while (true) {
                C0612b[] c0612bArr = zVar.f9083o;
                if (i7 >= c0612bArr.length) {
                    break;
                }
                C0611a c0611aB = c0612bArr[i7].b(this);
                if (H0(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i7 + " (index " + c0611aB.f8909v + "): " + c0611aB);
                    PrintWriter printWriter = new PrintWriter(new K("FragmentManager"));
                    c0611aB.q("  ", printWriter, false);
                    printWriter.close();
                }
                this.f9042d.add(c0611aB);
                i7++;
            }
        } else {
            this.f9042d = null;
        }
        this.f9047i.set(zVar.f9084p);
        String str3 = zVar.f9085q;
        if (str3 != null) {
            Fragment fragmentF0 = f0(str3);
            this.f9063y = fragmentF0;
            M(fragmentF0);
        }
        ArrayList arrayList3 = zVar.f9086r;
        if (arrayList3 != null) {
            for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                this.f9048j.put((String) arrayList3.get(i8), (C0613c) zVar.f9087s.get(i8));
            }
        }
        this.f9027G = new ArrayDeque(zVar.f9088t);
    }

    public Fragment h0(int i6) {
        return this.f9041c.g(i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle h1() {
        C0612b[] c0612bArr;
        int size;
        Bundle bundle = new Bundle();
        m0();
        Y();
        b0(true);
        this.f9029I = true;
        this.f9036P.q(true);
        ArrayList arrayListY = this.f9041c.y();
        ArrayList arrayListM = this.f9041c.m();
        if (!arrayListM.isEmpty()) {
            ArrayList arrayListZ = this.f9041c.z();
            ArrayList arrayList = this.f9042d;
            int i6 = 0;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                c0612bArr = null;
            } else {
                c0612bArr = new C0612b[size];
                for (int i7 = 0; i7 < size; i7++) {
                    c0612bArr[i7] = new C0612b((C0611a) this.f9042d.get(i7));
                    if (H0(2)) {
                        Log.v("FragmentManager", "saveAllState: adding back stack #" + i7 + ": " + this.f9042d.get(i7));
                    }
                }
            }
            z zVar = new z();
            zVar.f9081m = arrayListY;
            zVar.f9082n = arrayListZ;
            zVar.f9083o = c0612bArr;
            zVar.f9084p = this.f9047i.get();
            Fragment fragment = this.f9063y;
            if (fragment != null) {
                zVar.f9085q = fragment.mWho;
            }
            zVar.f9086r.addAll(this.f9048j.keySet());
            zVar.f9087s.addAll(this.f9048j.values());
            zVar.f9088t = new ArrayList(this.f9027G);
            bundle.putParcelable("state", zVar);
            for (String str : this.f9049k.keySet()) {
                bundle.putBundle("result_" + str, (Bundle) this.f9049k.get(str));
            }
            int size2 = arrayListM.size();
            while (i6 < size2) {
                Object obj = arrayListM.get(i6);
                i6++;
                C c6 = (C) obj;
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", c6);
                bundle.putBundle("fragment_" + c6.f8754n, bundle2);
            }
        } else if (H0(2)) {
            Log.v("FragmentManager", "saveAllState: no fragments!");
            return bundle;
        }
        return bundle;
    }

    void i(C0611a c0611a) {
        if (this.f9042d == null) {
            this.f9042d = new ArrayList();
        }
        this.f9042d.add(c0611a);
    }

    public Fragment i0(String str) {
        return this.f9041c.h(str);
    }

    void i1() {
        synchronized (this.f9039a) {
            try {
                if (this.f9039a.size() == 1) {
                    this.f9060v.g().removeCallbacks(this.f9038R);
                    this.f9060v.g().post(this.f9038R);
                    q1();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    D j(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            G.b.f(fragment, str);
        }
        if (H0(2)) {
            Log.v("FragmentManager", "add: " + fragment);
        }
        D dW = w(fragment);
        fragment.mFragmentManager = this;
        this.f9041c.r(dW);
        if (!fragment.mDetached) {
            this.f9041c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (I0(fragment)) {
                this.f9028H = true;
            }
        }
        return dW;
    }

    Fragment j0(String str) {
        return this.f9041c.i(str);
    }

    void j1(Fragment fragment, boolean z6) {
        ViewGroup viewGroupR0 = r0(fragment);
        if (viewGroupR0 == null || !(viewGroupR0 instanceof C0623m)) {
            return;
        }
        ((C0623m) viewGroupR0).setDrawDisappearingViewsLast(!z6);
    }

    public void k(B b6) {
        this.f9053o.add(b6);
    }

    void k1(Fragment fragment, AbstractC0631g.b bVar) {
        if (fragment.equals(f0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = bVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    void l(Fragment fragment) {
        this.f9036P.f(fragment);
    }

    void l1(Fragment fragment) {
        if (fragment == null || (fragment.equals(f0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f9063y;
            this.f9063y = fragment;
            M(fragment2);
            M(this.f9063y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    int m() {
        return this.f9047i.getAndIncrement();
    }

    /* JADX WARN: Multi-variable type inference failed */
    void n(p pVar, AbstractC0622l abstractC0622l, Fragment fragment) {
        String str;
        if (this.f9060v != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f9060v = pVar;
        this.f9061w = abstractC0622l;
        this.f9062x = fragment;
        if (fragment != null) {
            k(new g(fragment));
        } else if (pVar instanceof B) {
            k((B) pVar);
        }
        if (this.f9062x != null) {
            q1();
        }
        if (pVar instanceof androidx.activity.o) {
            androidx.activity.o oVar = (androidx.activity.o) pVar;
            OnBackPressedDispatcher onBackPressedDispatcher = oVar.getOnBackPressedDispatcher();
            this.f9045g = onBackPressedDispatcher;
            androidx.lifecycle.l lVar = oVar;
            if (fragment != null) {
                lVar = fragment;
            }
            onBackPressedDispatcher.b(lVar, this.f9046h);
        }
        if (fragment != null) {
            this.f9036P = fragment.mFragmentManager.p0(fragment);
        } else if (pVar instanceof androidx.lifecycle.H) {
            this.f9036P = A.l(((androidx.lifecycle.H) pVar).getViewModelStore());
        } else {
            this.f9036P = new A(false);
        }
        this.f9036P.q(O0());
        this.f9041c.A(this.f9036P);
        Object obj = this.f9060v;
        if ((obj instanceof P.d) && fragment == null) {
            androidx.savedstate.a savedStateRegistry = ((P.d) obj).getSavedStateRegistry();
            savedStateRegistry.h("android:support:fragments", new a.c() { // from class: androidx.fragment.app.w
                @Override // androidx.savedstate.a.c
                public final Bundle a() {
                    return this.f9019a.h1();
                }
            });
            Bundle bundleB = savedStateRegistry.b("android:support:fragments");
            if (bundleB != null) {
                f1(bundleB);
            }
        }
        Object obj2 = this.f9060v;
        if (obj2 instanceof androidx.activity.result.d) {
            ActivityResultRegistry activityResultRegistry = ((androidx.activity.result.d) obj2).getActivityResultRegistry();
            if (fragment != null) {
                str = fragment.mWho + ":";
            } else {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            String str2 = "FragmentManager:" + str;
            this.f9024D = activityResultRegistry.j(str2 + "StartActivityForResult", new C0699c(), new h());
            this.f9025E = activityResultRegistry.j(str2 + "StartIntentSenderForResult", new j(), new i());
            this.f9026F = activityResultRegistry.j(str2 + "RequestPermissions", new C0698b(), new a());
        }
        Object obj3 = this.f9060v;
        if (obj3 instanceof androidx.core.content.c) {
            ((androidx.core.content.c) obj3).addOnConfigurationChangedListener(this.f9054p);
        }
        Object obj4 = this.f9060v;
        if (obj4 instanceof androidx.core.content.d) {
            ((androidx.core.content.d) obj4).addOnTrimMemoryListener(this.f9055q);
        }
        Object obj5 = this.f9060v;
        if (obj5 instanceof androidx.core.app.o) {
            ((androidx.core.app.o) obj5).addOnMultiWindowModeChangedListener(this.f9056r);
        }
        Object obj6 = this.f9060v;
        if (obj6 instanceof androidx.core.app.p) {
            ((androidx.core.app.p) obj6).addOnPictureInPictureModeChangedListener(this.f9057s);
        }
        Object obj7 = this.f9060v;
        if ((obj7 instanceof InterfaceC0581v) && fragment == null) {
            ((InterfaceC0581v) obj7).addMenuProvider(this.f9058t);
        }
    }

    void n1(Fragment fragment) {
        if (H0(2)) {
            Log.v("FragmentManager", "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    void o(Fragment fragment) {
        if (H0(2)) {
            Log.v("FragmentManager", "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.f9041c.a(fragment);
            if (H0(2)) {
                Log.v("FragmentManager", "add from attach: " + fragment);
            }
            if (I0(fragment)) {
                this.f9028H = true;
            }
        }
    }

    public int o0() {
        ArrayList arrayList = this.f9042d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public F p() {
        return new C0611a(this);
    }

    boolean q() {
        boolean zI0 = false;
        for (Fragment fragment : this.f9041c.l()) {
            if (fragment != null) {
                zI0 = I0(fragment);
            }
            if (zI0) {
                return true;
            }
        }
        return false;
    }

    AbstractC0622l q0() {
        return this.f9061w;
    }

    public o s0() {
        o oVar = this.f9064z;
        if (oVar != null) {
            return oVar;
        }
        Fragment fragment = this.f9062x;
        return fragment != null ? fragment.mFragmentManager.s0() : this.f9021A;
    }

    public List t0() {
        return this.f9041c.o();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.f9062x;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.f9062x)));
            sb.append("}");
        } else {
            p pVar = this.f9060v;
            if (pVar != null) {
                sb.append(pVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.f9060v)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public p u0() {
        return this.f9060v;
    }

    LayoutInflater.Factory2 v0() {
        return this.f9044f;
    }

    D w(Fragment fragment) {
        D dN = this.f9041c.n(fragment.mWho);
        if (dN != null) {
            return dN;
        }
        D d6 = new D(this.f9052n, this.f9041c, fragment);
        d6.o(this.f9060v.f().getClassLoader());
        d6.t(this.f9059u);
        return d6;
    }

    r w0() {
        return this.f9052n;
    }

    void x(Fragment fragment) {
        if (H0(2)) {
            Log.v("FragmentManager", "detach: " + fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (H0(2)) {
                Log.v("FragmentManager", "remove from detach: " + fragment);
            }
            this.f9041c.u(fragment);
            if (I0(fragment)) {
                this.f9028H = true;
            }
            m1(fragment);
        }
    }

    Fragment x0() {
        return this.f9062x;
    }

    void y() {
        this.f9029I = false;
        this.f9030J = false;
        this.f9036P.q(false);
        T(4);
    }

    public Fragment y0() {
        return this.f9063y;
    }

    void z() {
        this.f9029I = false;
        this.f9030J = false;
        this.f9036P.q(false);
        T(0);
    }

    M z0() {
        M m6 = this.f9022B;
        if (m6 != null) {
            return m6;
        }
        Fragment fragment = this.f9062x;
        return fragment != null ? fragment.mFragmentManager.z0() : this.f9023C;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* renamed from: m, reason: collision with root package name */
        String f9075m;

        /* renamed from: n, reason: collision with root package name */
        int f9076n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public k[] newArray(int i6) {
                return new k[i6];
            }
        }

        k(String str, int i6) {
            this.f9075m = str;
            this.f9076n = i6;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            parcel.writeString(this.f9075m);
            parcel.writeInt(this.f9076n);
        }

        k(Parcel parcel) {
            this.f9075m = parcel.readString();
            this.f9076n = parcel.readInt();
        }
    }
}
