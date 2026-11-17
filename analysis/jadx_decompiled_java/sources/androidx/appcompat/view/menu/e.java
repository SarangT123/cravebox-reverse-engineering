package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.AbstractC0548b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import o.InterfaceMenuC1736a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e implements InterfaceMenuC1736a {

    /* renamed from: A, reason: collision with root package name */
    private static final int[] f7139A = {1, 4, 5, 3, 2, 0};

    /* renamed from: a, reason: collision with root package name */
    private final Context f7140a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources f7141b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7142c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7143d;

    /* renamed from: e, reason: collision with root package name */
    private a f7144e;

    /* renamed from: m, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f7152m;

    /* renamed from: n, reason: collision with root package name */
    CharSequence f7153n;

    /* renamed from: o, reason: collision with root package name */
    Drawable f7154o;

    /* renamed from: p, reason: collision with root package name */
    View f7155p;

    /* renamed from: x, reason: collision with root package name */
    private g f7163x;

    /* renamed from: z, reason: collision with root package name */
    private boolean f7165z;

    /* renamed from: l, reason: collision with root package name */
    private int f7151l = 0;

    /* renamed from: q, reason: collision with root package name */
    private boolean f7156q = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f7157r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f7158s = false;

    /* renamed from: t, reason: collision with root package name */
    private boolean f7159t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f7160u = false;

    /* renamed from: v, reason: collision with root package name */
    private ArrayList f7161v = new ArrayList();

    /* renamed from: w, reason: collision with root package name */
    private CopyOnWriteArrayList f7162w = new CopyOnWriteArrayList();

    /* renamed from: y, reason: collision with root package name */
    private boolean f7164y = false;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f7145f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private ArrayList f7146g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    private boolean f7147h = true;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f7148i = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    private ArrayList f7149j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private boolean f7150k = true;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        boolean a(e eVar, MenuItem menuItem);

        void b(e eVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b {
        boolean a(g gVar);
    }

    public e(Context context) {
        this.f7140a = context;
        this.f7141b = context.getResources();
        c0(true);
    }

    private static int B(int i6) {
        int i7 = ((-65536) & i6) >> 16;
        if (i7 >= 0) {
            int[] iArr = f7139A;
            if (i7 < iArr.length) {
                return (i6 & 65535) | (iArr[i7] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void O(int i6, boolean z6) {
        if (i6 < 0 || i6 >= this.f7145f.size()) {
            return;
        }
        this.f7145f.remove(i6);
        if (z6) {
            L(true);
        }
    }

    private void X(int i6, CharSequence charSequence, int i7, Drawable drawable, View view) {
        Resources resourcesC = C();
        if (view != null) {
            this.f7155p = view;
            this.f7153n = null;
            this.f7154o = null;
        } else {
            if (i6 > 0) {
                this.f7153n = resourcesC.getText(i6);
            } else if (charSequence != null) {
                this.f7153n = charSequence;
            }
            if (i7 > 0) {
                this.f7154o = androidx.core.content.a.e(u(), i7);
            } else if (drawable != null) {
                this.f7154o = drawable;
            }
            this.f7155p = null;
        }
        L(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void c0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L1c
            android.content.res.Resources r3 = r2.f7141b
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L1c
            android.content.Context r3 = r2.f7140a
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f7140a
            boolean r3 = androidx.core.view.AbstractC0549b0.i(r3, r1)
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            r2.f7143d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.e.c0(boolean):void");
    }

    private g g(int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        return new g(this, i6, i7, i8, i9, charSequence, i10);
    }

    private void i(boolean z6) {
        if (this.f7162w.isEmpty()) {
            return;
        }
        e0();
        Iterator it = this.f7162w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f7162w.remove(weakReference);
            } else {
                jVar.b(z6);
            }
        }
        d0();
    }

    private boolean j(m mVar, j jVar) {
        if (this.f7162w.isEmpty()) {
            return false;
        }
        boolean zI = jVar != null ? jVar.i(mVar) : false;
        Iterator it = this.f7162w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar2 = (j) weakReference.get();
            if (jVar2 == null) {
                this.f7162w.remove(weakReference);
            } else if (!zI) {
                zI = jVar2.i(mVar);
            }
        }
        return zI;
    }

    private static int n(ArrayList arrayList, int i6) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((g) arrayList.get(size)).f() <= i6) {
                return size + 1;
            }
        }
        return 0;
    }

    boolean A() {
        return this.f7159t;
    }

    Resources C() {
        return this.f7141b;
    }

    public ArrayList E() {
        if (!this.f7147h) {
            return this.f7146g;
        }
        this.f7146g.clear();
        int size = this.f7145f.size();
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) this.f7145f.get(i6);
            if (gVar.isVisible()) {
                this.f7146g.add(gVar);
            }
        }
        this.f7147h = false;
        this.f7150k = true;
        return this.f7146g;
    }

    public boolean F() {
        return !this.f7156q;
    }

    public boolean G() {
        return this.f7164y;
    }

    boolean H() {
        return this.f7142c;
    }

    public boolean I() {
        return this.f7143d;
    }

    void J(g gVar) {
        this.f7150k = true;
        L(true);
    }

    void K(g gVar) {
        this.f7147h = true;
        L(true);
    }

    public void L(boolean z6) {
        if (this.f7156q) {
            this.f7157r = true;
            if (z6) {
                this.f7158s = true;
                return;
            }
            return;
        }
        if (z6) {
            this.f7147h = true;
            this.f7150k = true;
        }
        i(z6);
    }

    public boolean M(MenuItem menuItem, int i6) {
        return N(menuItem, null, i6);
    }

    public boolean N(MenuItem menuItem, j jVar, int i6) {
        g gVar = (g) menuItem;
        if (gVar == null || !gVar.isEnabled()) {
            return false;
        }
        boolean zK = gVar.k();
        AbstractC0548b abstractC0548bB = gVar.b();
        boolean z6 = abstractC0548bB != null && abstractC0548bB.a();
        if (gVar.j()) {
            boolean zExpandActionView = gVar.expandActionView() | zK;
            if (zExpandActionView) {
                e(true);
            }
            return zExpandActionView;
        }
        if (!gVar.hasSubMenu() && !z6) {
            if ((i6 & 1) == 0) {
                e(true);
            }
            return zK;
        }
        if ((i6 & 4) == 0) {
            e(false);
        }
        if (!gVar.hasSubMenu()) {
            gVar.x(new m(u(), this, gVar));
        }
        m mVar = (m) gVar.getSubMenu();
        if (z6) {
            abstractC0548bB.e(mVar);
        }
        boolean zJ = j(mVar, jVar) | zK;
        if (!zJ) {
            e(true);
        }
        return zJ;
    }

    public void P(j jVar) {
        Iterator it = this.f7162w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar2 = (j) weakReference.get();
            if (jVar2 == null || jVar2 == jVar) {
                this.f7162w.remove(weakReference);
            }
        }
    }

    public void Q(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(t());
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).Q(bundle);
            }
        }
        int i7 = bundle.getInt("android:menu:expandedactionview");
        if (i7 <= 0 || (menuItemFindItem = findItem(i7)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void R(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i6 = 0; i6 < size; i6++) {
            MenuItem item = getItem(i6);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((m) item.getSubMenu()).R(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(t(), sparseArray);
        }
    }

    public void S(a aVar) {
        this.f7144e = aVar;
    }

    public e T(int i6) {
        this.f7151l = i6;
        return this;
    }

    void U(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f7145f.size();
        e0();
        for (int i6 = 0; i6 < size; i6++) {
            g gVar = (g) this.f7145f.get(i6);
            if (gVar.getGroupId() == groupId && gVar.m() && gVar.isCheckable()) {
                gVar.s(gVar == menuItem);
            }
        }
        d0();
    }

    protected e V(int i6) {
        X(0, null, i6, null, null);
        return this;
    }

    protected e W(Drawable drawable) {
        X(0, null, 0, drawable, null);
        return this;
    }

    protected e Y(int i6) {
        X(i6, null, 0, null, null);
        return this;
    }

    protected e Z(CharSequence charSequence) {
        X(0, charSequence, 0, null, null);
        return this;
    }

    protected MenuItem a(int i6, int i7, int i8, CharSequence charSequence) {
        int iB = B(i8);
        g gVarG = g(i6, i7, i8, iB, charSequence, this.f7151l);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f7152m;
        if (contextMenuInfo != null) {
            gVarG.v(contextMenuInfo);
        }
        ArrayList arrayList = this.f7145f;
        arrayList.add(n(arrayList, iB), gVarG);
        L(true);
        return gVarG;
    }

    protected e a0(View view) {
        X(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        int i10;
        PackageManager packageManager = this.f7140a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i9 & 1) == 0) {
            removeGroup(i6);
        }
        for (int i11 = 0; i11 < size; i11++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i11);
            int i12 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i12 < 0 ? intent : intentArr[i12]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i6, i7, i8, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i10 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i10] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(j jVar) {
        c(jVar, this.f7140a);
    }

    public void b0(boolean z6) {
        this.f7165z = z6;
    }

    public void c(j jVar, Context context) {
        this.f7162w.add(new WeakReference(jVar));
        jVar.g(context, this);
        this.f7150k = true;
    }

    @Override // android.view.Menu
    public void clear() {
        g gVar = this.f7163x;
        if (gVar != null) {
            f(gVar);
        }
        this.f7145f.clear();
        L(true);
    }

    public void clearHeader() {
        this.f7154o = null;
        this.f7153n = null;
        this.f7155p = null;
        L(false);
    }

    @Override // android.view.Menu
    public void close() {
        e(true);
    }

    public void d() {
        a aVar = this.f7144e;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void d0() {
        this.f7156q = false;
        if (this.f7157r) {
            this.f7157r = false;
            L(this.f7158s);
        }
    }

    public final void e(boolean z6) {
        if (this.f7160u) {
            return;
        }
        this.f7160u = true;
        Iterator it = this.f7162w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f7162w.remove(weakReference);
            } else {
                jVar.a(this, z6);
            }
        }
        this.f7160u = false;
    }

    public void e0() {
        if (this.f7156q) {
            return;
        }
        this.f7156q = true;
        this.f7157r = false;
        this.f7158s = false;
    }

    public boolean f(g gVar) {
        boolean zD = false;
        if (!this.f7162w.isEmpty() && this.f7163x == gVar) {
            e0();
            Iterator it = this.f7162w.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                j jVar = (j) weakReference.get();
                if (jVar == null) {
                    this.f7162w.remove(weakReference);
                } else {
                    zD = jVar.d(this, gVar);
                    if (zD) {
                        break;
                    }
                }
            }
            d0();
            if (zD) {
                this.f7163x = null;
            }
        }
        return zD;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i6) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) this.f7145f.get(i7);
            if (gVar.getItemId() == i6) {
                return gVar;
            }
            if (gVar.hasSubMenu() && (menuItemFindItem = gVar.getSubMenu().findItem(i6)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i6) {
        return (MenuItem) this.f7145f.get(i6);
    }

    boolean h(e eVar, MenuItem menuItem) {
        a aVar = this.f7144e;
        return aVar != null && aVar.a(eVar, menuItem);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.f7165z) {
            return true;
        }
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((g) this.f7145f.get(i6)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        return p(i6, keyEvent) != null;
    }

    public boolean k(g gVar) {
        boolean zE = false;
        if (this.f7162w.isEmpty()) {
            return false;
        }
        e0();
        Iterator it = this.f7162w.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            j jVar = (j) weakReference.get();
            if (jVar == null) {
                this.f7162w.remove(weakReference);
            } else {
                zE = jVar.e(this, gVar);
                if (zE) {
                    break;
                }
            }
        }
        d0();
        if (zE) {
            this.f7163x = gVar;
        }
        return zE;
    }

    public int l(int i6) {
        return m(i6, 0);
    }

    public int m(int i6, int i7) {
        int size = size();
        if (i7 < 0) {
            i7 = 0;
        }
        while (i7 < size) {
            if (((g) this.f7145f.get(i7)).getGroupId() == i6) {
                return i7;
            }
            i7++;
        }
        return -1;
    }

    public int o(int i6) {
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (((g) this.f7145f.get(i7)).getItemId() == i6) {
                return i7;
            }
        }
        return -1;
    }

    g p(int i6, KeyEvent keyEvent) {
        ArrayList arrayList = this.f7161v;
        arrayList.clear();
        q(arrayList, i6, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (g) arrayList.get(0);
        }
        boolean zH = H();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) arrayList.get(i7);
            char alphabeticShortcut = zH ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zH && alphabeticShortcut == '\b' && i6 == 67))) {
                return gVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i6, int i7) {
        return M(findItem(i6), i7);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        g gVarP = p(i6, keyEvent);
        boolean zM = gVarP != null ? M(gVarP, i7) : false;
        if ((i7 & 2) != 0) {
            e(true);
        }
        return zM;
    }

    void q(List list, int i6, KeyEvent keyEvent) {
        boolean zH = H();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i6 == 67) {
            int size = this.f7145f.size();
            for (int i7 = 0; i7 < size; i7++) {
                g gVar = (g) this.f7145f.get(i7);
                if (gVar.hasSubMenu()) {
                    ((e) gVar.getSubMenu()).q(list, i6, keyEvent);
                }
                char alphabeticShortcut = zH ? gVar.getAlphabeticShortcut() : gVar.getNumericShortcut();
                if ((modifiers & 69647) == ((zH ? gVar.getAlphabeticModifiers() : gVar.getNumericModifiers()) & 69647) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zH && alphabeticShortcut == '\b' && i6 == 67)) && gVar.isEnabled()) {
                        list.add(gVar);
                    }
                }
            }
        }
    }

    public void r() {
        ArrayList arrayListE = E();
        if (this.f7150k) {
            Iterator it = this.f7162w.iterator();
            boolean zC = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                j jVar = (j) weakReference.get();
                if (jVar == null) {
                    this.f7162w.remove(weakReference);
                } else {
                    zC |= jVar.c();
                }
            }
            if (zC) {
                this.f7148i.clear();
                this.f7149j.clear();
                int size = arrayListE.size();
                for (int i6 = 0; i6 < size; i6++) {
                    g gVar = (g) arrayListE.get(i6);
                    if (gVar.l()) {
                        this.f7148i.add(gVar);
                    } else {
                        this.f7149j.add(gVar);
                    }
                }
            } else {
                this.f7148i.clear();
                this.f7149j.clear();
                this.f7149j.addAll(E());
            }
            this.f7150k = false;
        }
    }

    @Override // android.view.Menu
    public void removeGroup(int i6) {
        int iL = l(i6);
        if (iL >= 0) {
            int size = this.f7145f.size() - iL;
            int i7 = 0;
            while (true) {
                int i8 = i7 + 1;
                if (i7 >= size || ((g) this.f7145f.get(iL)).getGroupId() != i6) {
                    break;
                }
                O(iL, false);
                i7 = i8;
            }
            L(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i6) {
        O(o(i6), true);
    }

    public ArrayList s() {
        r();
        return this.f7148i;
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i6, boolean z6, boolean z7) {
        int size = this.f7145f.size();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) this.f7145f.get(i7);
            if (gVar.getGroupId() == i6) {
                gVar.t(z7);
                gVar.setCheckable(z6);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z6) {
        this.f7164y = z6;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i6, boolean z6) {
        int size = this.f7145f.size();
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) this.f7145f.get(i7);
            if (gVar.getGroupId() == i6) {
                gVar.setEnabled(z6);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i6, boolean z6) {
        int size = this.f7145f.size();
        boolean z7 = false;
        for (int i7 = 0; i7 < size; i7++) {
            g gVar = (g) this.f7145f.get(i7);
            if (gVar.getGroupId() == i6 && gVar.y(z6)) {
                z7 = true;
            }
        }
        if (z7) {
            L(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z6) {
        this.f7142c = z6;
        L(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f7145f.size();
    }

    protected String t() {
        return "android:menu:actionviewstates";
    }

    public Context u() {
        return this.f7140a;
    }

    public g v() {
        return this.f7163x;
    }

    public Drawable w() {
        return this.f7154o;
    }

    public CharSequence x() {
        return this.f7153n;
    }

    public View y() {
        return this.f7155p;
    }

    public ArrayList z() {
        r();
        return this.f7149j;
    }

    @Override // android.view.Menu
    public MenuItem add(int i6) {
        return a(0, 0, 0, this.f7141b.getString(i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6) {
        return addSubMenu(0, 0, 0, this.f7141b.getString(i6));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return a(i6, i7, i8, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        g gVar = (g) a(i6, i7, i8, charSequence);
        m mVar = new m(this.f7140a, this, gVar);
        gVar.x(mVar);
        return mVar;
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, int i9) {
        return a(i6, i7, i8, this.f7141b.getString(i9));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return addSubMenu(i6, i7, i8, this.f7141b.getString(i9));
    }

    public e D() {
        return this;
    }
}
