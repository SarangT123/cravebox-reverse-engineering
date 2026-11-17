package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.V;
import androidx.appcompat.widget.W;
import androidx.core.view.AbstractC0578s;
import d.AbstractC1346d;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends h implements j, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: N, reason: collision with root package name */
    private static final int f7085N = d.g.f14509e;

    /* renamed from: A, reason: collision with root package name */
    private View f7086A;

    /* renamed from: B, reason: collision with root package name */
    View f7087B;

    /* renamed from: D, reason: collision with root package name */
    private boolean f7089D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f7090E;

    /* renamed from: F, reason: collision with root package name */
    private int f7091F;

    /* renamed from: G, reason: collision with root package name */
    private int f7092G;

    /* renamed from: I, reason: collision with root package name */
    private boolean f7094I;

    /* renamed from: J, reason: collision with root package name */
    private j.a f7095J;

    /* renamed from: K, reason: collision with root package name */
    ViewTreeObserver f7096K;

    /* renamed from: L, reason: collision with root package name */
    private PopupWindow.OnDismissListener f7097L;

    /* renamed from: M, reason: collision with root package name */
    boolean f7098M;

    /* renamed from: n, reason: collision with root package name */
    private final Context f7099n;

    /* renamed from: o, reason: collision with root package name */
    private final int f7100o;

    /* renamed from: p, reason: collision with root package name */
    private final int f7101p;

    /* renamed from: q, reason: collision with root package name */
    private final int f7102q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f7103r;

    /* renamed from: s, reason: collision with root package name */
    final Handler f7104s;

    /* renamed from: t, reason: collision with root package name */
    private final List f7105t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    final List f7106u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f7107v = new a();

    /* renamed from: w, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f7108w = new ViewOnAttachStateChangeListenerC0142b();

    /* renamed from: x, reason: collision with root package name */
    private final V f7109x = new c();

    /* renamed from: y, reason: collision with root package name */
    private int f7110y = 0;

    /* renamed from: z, reason: collision with root package name */
    private int f7111z = 0;

    /* renamed from: H, reason: collision with root package name */
    private boolean f7093H = false;

    /* renamed from: C, reason: collision with root package name */
    private int f7088C = B();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (!b.this.isShowing() || b.this.f7106u.size() <= 0 || ((d) b.this.f7106u.get(0)).f7119a.v()) {
                return;
            }
            View view = b.this.f7087B;
            if (view == null || !view.isShown()) {
                b.this.dismiss();
                return;
            }
            Iterator it = b.this.f7106u.iterator();
            while (it.hasNext()) {
                ((d) it.next()).f7119a.show();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements V {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements Runnable {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ d f7115m;

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ MenuItem f7116n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ e f7117o;

            a(d dVar, MenuItem menuItem, e eVar) {
                this.f7115m = dVar;
                this.f7116n = menuItem;
                this.f7117o = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = this.f7115m;
                if (dVar != null) {
                    b.this.f7098M = true;
                    dVar.f7120b.e(false);
                    b.this.f7098M = false;
                }
                if (this.f7116n.isEnabled() && this.f7116n.hasSubMenu()) {
                    this.f7117o.M(this.f7116n, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.V
        public void b(e eVar, MenuItem menuItem) {
            b.this.f7104s.removeCallbacksAndMessages(null);
            int size = b.this.f7106u.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    i6 = -1;
                    break;
                } else if (eVar == ((d) b.this.f7106u.get(i6)).f7120b) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 == -1) {
                return;
            }
            int i7 = i6 + 1;
            b.this.f7104s.postAtTime(new a(i7 < b.this.f7106u.size() ? (d) b.this.f7106u.get(i7) : null, menuItem, eVar), eVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.V
        public void e(e eVar, MenuItem menuItem) {
            b.this.f7104s.removeCallbacksAndMessages(eVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d {

        /* renamed from: a, reason: collision with root package name */
        public final W f7119a;

        /* renamed from: b, reason: collision with root package name */
        public final e f7120b;

        /* renamed from: c, reason: collision with root package name */
        public final int f7121c;

        public d(W w6, e eVar, int i6) {
            this.f7119a = w6;
            this.f7120b = eVar;
            this.f7121c = i6;
        }

        public ListView a() {
            return this.f7119a.h();
        }
    }

    public b(Context context, View view, int i6, int i7, boolean z6) {
        this.f7099n = context;
        this.f7086A = view;
        this.f7101p = i6;
        this.f7102q = i7;
        this.f7103r = z6;
        Resources resources = context.getResources();
        this.f7100o = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(AbstractC1346d.f14420b));
        this.f7104s = new Handler();
    }

    private View A(d dVar, e eVar) {
        androidx.appcompat.view.menu.d dVar2;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemZ = z(dVar.f7120b, eVar);
        if (menuItemZ == null) {
            return null;
        }
        ListView listViewA = dVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i6 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            dVar2 = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
        } else {
            dVar2 = (androidx.appcompat.view.menu.d) adapter;
            headersCount = 0;
        }
        int count = dVar2.getCount();
        while (true) {
            if (i6 >= count) {
                i6 = -1;
                break;
            }
            if (menuItemZ == dVar2.getItem(i6)) {
                break;
            }
            i6++;
        }
        if (i6 != -1 && (firstVisiblePosition = (i6 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int B() {
        return this.f7086A.getLayoutDirection() == 1 ? 0 : 1;
    }

    private int C(int i6) {
        List list = this.f7106u;
        ListView listViewA = ((d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f7087B.getWindowVisibleDisplayFrame(rect);
        return this.f7088C == 1 ? (iArr[0] + listViewA.getWidth()) + i6 > rect.right ? 0 : 1 : iArr[0] - i6 < 0 ? 1 : 0;
    }

    private void D(e eVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        d dVar;
        View viewA;
        int i6;
        int i7;
        int i8;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f7099n);
        androidx.appcompat.view.menu.d dVar2 = new androidx.appcompat.view.menu.d(eVar, layoutInflaterFrom, this.f7103r, f7085N);
        if (!isShowing() && this.f7093H) {
            dVar2.d(true);
        } else if (isShowing()) {
            dVar2.d(h.v(eVar));
        }
        int iM = h.m(dVar2, null, this.f7099n, this.f7100o);
        W wX = x();
        wX.n(dVar2);
        wX.z(iM);
        wX.A(this.f7111z);
        if (this.f7106u.size() > 0) {
            List list = this.f7106u;
            dVar = (d) list.get(list.size() - 1);
            viewA = A(dVar, eVar);
        } else {
            dVar = null;
            viewA = null;
        }
        if (viewA != null) {
            wX.O(false);
            wX.L(null);
            int iC = C(iM);
            boolean z6 = iC == 1;
            this.f7088C = iC;
            if (Build.VERSION.SDK_INT >= 26) {
                wX.x(viewA);
                i7 = 0;
                i6 = 0;
            } else {
                int[] iArr = new int[2];
                this.f7086A.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewA.getLocationOnScreen(iArr2);
                if ((this.f7111z & 7) == 5) {
                    iArr[0] = iArr[0] + this.f7086A.getWidth();
                    iArr2[0] = iArr2[0] + viewA.getWidth();
                }
                i6 = iArr2[0] - iArr[0];
                i7 = iArr2[1] - iArr[1];
            }
            if ((this.f7111z & 5) == 5) {
                if (!z6) {
                    iM = viewA.getWidth();
                    i8 = i6 - iM;
                }
                i8 = i6 + iM;
            } else {
                if (z6) {
                    iM = viewA.getWidth();
                    i8 = i6 + iM;
                }
                i8 = i6 - iM;
            }
            wX.c(i8);
            wX.G(true);
            wX.j(i7);
        } else {
            if (this.f7089D) {
                wX.c(this.f7091F);
            }
            if (this.f7090E) {
                wX.j(this.f7092G);
            }
            wX.B(l());
        }
        this.f7106u.add(new d(wX, eVar, this.f7088C));
        wX.show();
        ListView listViewH = wX.h();
        listViewH.setOnKeyListener(this);
        if (dVar == null && this.f7094I && eVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(d.g.f14516l, (ViewGroup) listViewH, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(eVar.x());
            listViewH.addHeaderView(frameLayout, null, false);
            wX.show();
        }
    }

    private W x() {
        W w6 = new W(this.f7099n, null, this.f7101p, this.f7102q);
        w6.N(this.f7109x);
        w6.F(this);
        w6.E(this);
        w6.x(this.f7086A);
        w6.A(this.f7111z);
        w6.D(true);
        w6.C(2);
        return w6;
    }

    private int y(e eVar) {
        int size = this.f7106u.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (eVar == ((d) this.f7106u.get(i6)).f7120b) {
                return i6;
            }
        }
        return -1;
    }

    private MenuItem z(e eVar, e eVar2) {
        int size = eVar.size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = eVar.getItem(i6);
            if (item.hasSubMenu() && eVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.j
    public void a(e eVar, boolean z6) {
        int iY = y(eVar);
        if (iY < 0) {
            return;
        }
        int i6 = iY + 1;
        if (i6 < this.f7106u.size()) {
            ((d) this.f7106u.get(i6)).f7120b.e(false);
        }
        d dVar = (d) this.f7106u.remove(iY);
        dVar.f7120b.P(this);
        if (this.f7098M) {
            dVar.f7119a.M(null);
            dVar.f7119a.y(0);
        }
        dVar.f7119a.dismiss();
        int size = this.f7106u.size();
        if (size > 0) {
            this.f7088C = ((d) this.f7106u.get(size - 1)).f7121c;
        } else {
            this.f7088C = B();
        }
        if (size != 0) {
            if (z6) {
                ((d) this.f7106u.get(0)).f7120b.e(false);
                return;
            }
            return;
        }
        dismiss();
        j.a aVar = this.f7095J;
        if (aVar != null) {
            aVar.a(eVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f7096K;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f7096K.removeGlobalOnLayoutListener(this.f7107v);
            }
            this.f7096K = null;
        }
        this.f7087B.removeOnAttachStateChangeListener(this.f7108w);
        this.f7097L.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.j
    public void b(boolean z6) {
        Iterator it = this.f7106u.iterator();
        while (it.hasNext()) {
            h.w(((d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean c() {
        return false;
    }

    @Override // i.e
    public void dismiss() {
        int size = this.f7106u.size();
        if (size > 0) {
            d[] dVarArr = (d[]) this.f7106u.toArray(new d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = dVarArr[i6];
                if (dVar.f7119a.isShowing()) {
                    dVar.f7119a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.j
    public void f(j.a aVar) {
        this.f7095J = aVar;
    }

    @Override // i.e
    public ListView h() {
        if (this.f7106u.isEmpty()) {
            return null;
        }
        return ((d) this.f7106u.get(r0.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.j
    public boolean i(m mVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        for (d dVar : this.f7106u) {
            if (mVar == dVar.f7120b) {
                dVar.a().requestFocus();
                return true;
            }
        }
        if (!mVar.hasVisibleItems()) {
            return false;
        }
        j(mVar);
        j.a aVar = this.f7095J;
        if (aVar != null) {
            aVar.b(mVar);
        }
        return true;
    }

    @Override // i.e
    public boolean isShowing() {
        return this.f7106u.size() > 0 && ((d) this.f7106u.get(0)).f7119a.isShowing();
    }

    @Override // androidx.appcompat.view.menu.h
    public void j(e eVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        eVar.c(this, this.f7099n);
        if (isShowing()) {
            D(eVar);
        } else {
            this.f7105t.add(eVar);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    protected boolean k() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.h
    public void n(View view) {
        if (this.f7086A != view) {
            this.f7086A = view;
            this.f7111z = AbstractC0578s.a(this.f7110y, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        d dVar;
        int size = this.f7106u.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) this.f7106u.get(i6);
            if (!dVar.f7119a.isShowing()) {
                break;
            } else {
                i6++;
            }
        }
        if (dVar != null) {
            dVar.f7120b.e(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i6 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.h
    public void p(boolean z6) {
        this.f7093H = z6;
    }

    @Override // androidx.appcompat.view.menu.h
    public void q(int i6) {
        if (this.f7110y != i6) {
            this.f7110y = i6;
            this.f7111z = AbstractC0578s.a(i6, this.f7086A.getLayoutDirection());
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void r(int i6) {
        this.f7089D = true;
        this.f7091F = i6;
    }

    @Override // androidx.appcompat.view.menu.h
    public void s(PopupWindow.OnDismissListener onDismissListener) {
        this.f7097L = onDismissListener;
    }

    @Override // i.e
    public void show() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (isShowing()) {
            return;
        }
        Iterator it = this.f7105t.iterator();
        while (it.hasNext()) {
            D((e) it.next());
        }
        this.f7105t.clear();
        View view = this.f7086A;
        this.f7087B = view;
        if (view != null) {
            boolean z6 = this.f7096K == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f7096K = viewTreeObserver;
            if (z6) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f7107v);
            }
            this.f7087B.addOnAttachStateChangeListener(this.f7108w);
        }
    }

    @Override // androidx.appcompat.view.menu.h
    public void t(boolean z6) {
        this.f7094I = z6;
    }

    @Override // androidx.appcompat.view.menu.h
    public void u(int i6) {
        this.f7090E = true;
        this.f7092G = i6;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.view.menu.b$b, reason: collision with other inner class name */
    class ViewOnAttachStateChangeListenerC0142b implements View.OnAttachStateChangeListener {
        ViewOnAttachStateChangeListenerC0142b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = b.this.f7096K;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    b.this.f7096K = view.getViewTreeObserver();
                }
                b bVar = b.this;
                bVar.f7096K.removeGlobalOnLayoutListener(bVar.f7107v);
            }
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
