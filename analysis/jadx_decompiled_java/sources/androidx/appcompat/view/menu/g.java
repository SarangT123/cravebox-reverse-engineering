package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.k;
import androidx.core.view.AbstractC0548b;
import com.facebook.react.uimanager.events.PointerEventHelper;
import e.AbstractC1424a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements o.b {

    /* renamed from: A, reason: collision with root package name */
    private View f7170A;

    /* renamed from: B, reason: collision with root package name */
    private AbstractC0548b f7171B;

    /* renamed from: C, reason: collision with root package name */
    private MenuItem.OnActionExpandListener f7172C;

    /* renamed from: E, reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f7174E;

    /* renamed from: a, reason: collision with root package name */
    private final int f7175a;

    /* renamed from: b, reason: collision with root package name */
    private final int f7176b;

    /* renamed from: c, reason: collision with root package name */
    private final int f7177c;

    /* renamed from: d, reason: collision with root package name */
    private final int f7178d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f7179e;

    /* renamed from: f, reason: collision with root package name */
    private CharSequence f7180f;

    /* renamed from: g, reason: collision with root package name */
    private Intent f7181g;

    /* renamed from: h, reason: collision with root package name */
    private char f7182h;

    /* renamed from: j, reason: collision with root package name */
    private char f7184j;

    /* renamed from: l, reason: collision with root package name */
    private Drawable f7186l;

    /* renamed from: n, reason: collision with root package name */
    e f7188n;

    /* renamed from: o, reason: collision with root package name */
    private m f7189o;

    /* renamed from: p, reason: collision with root package name */
    private Runnable f7190p;

    /* renamed from: q, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f7191q;

    /* renamed from: r, reason: collision with root package name */
    private CharSequence f7192r;

    /* renamed from: s, reason: collision with root package name */
    private CharSequence f7193s;

    /* renamed from: z, reason: collision with root package name */
    private int f7200z;

    /* renamed from: i, reason: collision with root package name */
    private int f7183i = 4096;

    /* renamed from: k, reason: collision with root package name */
    private int f7185k = 4096;

    /* renamed from: m, reason: collision with root package name */
    private int f7187m = 0;

    /* renamed from: t, reason: collision with root package name */
    private ColorStateList f7194t = null;

    /* renamed from: u, reason: collision with root package name */
    private PorterDuff.Mode f7195u = null;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7196v = false;

    /* renamed from: w, reason: collision with root package name */
    private boolean f7197w = false;

    /* renamed from: x, reason: collision with root package name */
    private boolean f7198x = false;

    /* renamed from: y, reason: collision with root package name */
    private int f7199y = 16;

    /* renamed from: D, reason: collision with root package name */
    private boolean f7173D = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements AbstractC0548b.InterfaceC0161b {
        a() {
        }

        @Override // androidx.core.view.AbstractC0548b.InterfaceC0161b
        public void onActionProviderVisibilityChanged(boolean z6) {
            g gVar = g.this;
            gVar.f7188n.K(gVar);
        }
    }

    g(e eVar, int i6, int i7, int i8, int i9, CharSequence charSequence, int i10) {
        this.f7188n = eVar;
        this.f7175a = i7;
        this.f7176b = i6;
        this.f7177c = i8;
        this.f7178d = i9;
        this.f7179e = charSequence;
        this.f7200z = i10;
    }

    private static void d(StringBuilder sb, int i6, int i7, String str) {
        if ((i6 & i7) == i7) {
            sb.append(str);
        }
    }

    private Drawable e(Drawable drawable) {
        if (drawable != null && this.f7198x && (this.f7196v || this.f7197w)) {
            drawable = androidx.core.graphics.drawable.a.j(drawable).mutate();
            if (this.f7196v) {
                androidx.core.graphics.drawable.a.g(drawable, this.f7194t);
            }
            if (this.f7197w) {
                androidx.core.graphics.drawable.a.h(drawable, this.f7195u);
            }
            this.f7198x = false;
        }
        return drawable;
    }

    boolean A() {
        return this.f7188n.I() && g() != 0;
    }

    public boolean B() {
        return (this.f7200z & 4) == 4;
    }

    @Override // o.b
    public o.b a(AbstractC0548b abstractC0548b) {
        AbstractC0548b abstractC0548b2 = this.f7171B;
        if (abstractC0548b2 != null) {
            abstractC0548b2.g();
        }
        this.f7170A = null;
        this.f7171B = abstractC0548b;
        this.f7188n.L(true);
        AbstractC0548b abstractC0548b3 = this.f7171B;
        if (abstractC0548b3 != null) {
            abstractC0548b3.i(new a());
        }
        return this;
    }

    @Override // o.b
    public AbstractC0548b b() {
        return this.f7171B;
    }

    public void c() {
        this.f7188n.J(this);
    }

    @Override // o.b, android.view.MenuItem
    public boolean collapseActionView() {
        if ((this.f7200z & 8) == 0) {
            return false;
        }
        if (this.f7170A == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f7172C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f7188n.f(this);
        }
        return false;
    }

    @Override // o.b, android.view.MenuItem
    public boolean expandActionView() {
        if (!j()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f7172C;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f7188n.k(this);
        }
        return false;
    }

    public int f() {
        return this.f7178d;
    }

    char g() {
        return this.f7188n.H() ? this.f7184j : this.f7182h;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // o.b, android.view.MenuItem
    public View getActionView() {
        View view = this.f7170A;
        if (view != null) {
            return view;
        }
        AbstractC0548b abstractC0548b = this.f7171B;
        if (abstractC0548b == null) {
            return null;
        }
        View viewC = abstractC0548b.c(this);
        this.f7170A = viewC;
        return viewC;
    }

    @Override // o.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f7185k;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f7184j;
    }

    @Override // o.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f7192r;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f7176b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        Drawable drawable = this.f7186l;
        if (drawable != null) {
            return e(drawable);
        }
        if (this.f7187m == 0) {
            return null;
        }
        Drawable drawableB = AbstractC1424a.b(this.f7188n.u(), this.f7187m);
        this.f7187m = 0;
        this.f7186l = drawableB;
        return e(drawableB);
    }

    @Override // o.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f7194t;
    }

    @Override // o.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f7195u;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f7181g;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f7175a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return this.f7174E;
    }

    @Override // o.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f7183i;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f7182h;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f7177c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return this.f7189o;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f7179e;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f7180f;
        return charSequence != null ? charSequence : this.f7179e;
    }

    @Override // o.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f7193s;
    }

    String h() {
        char cG = g();
        if (cG == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        Resources resources = this.f7188n.u().getResources();
        StringBuilder sb = new StringBuilder();
        if (ViewConfiguration.get(this.f7188n.u()).hasPermanentMenuKey()) {
            sb.append(resources.getString(d.h.f14535m));
        }
        int i6 = this.f7188n.H() ? this.f7185k : this.f7183i;
        d(sb, i6, 65536, resources.getString(d.h.f14531i));
        d(sb, i6, 4096, resources.getString(d.h.f14527e));
        d(sb, i6, 2, resources.getString(d.h.f14526d));
        d(sb, i6, 1, resources.getString(d.h.f14532j));
        d(sb, i6, 4, resources.getString(d.h.f14534l));
        d(sb, i6, 8, resources.getString(d.h.f14530h));
        if (cG == '\b') {
            sb.append(resources.getString(d.h.f14528f));
        } else if (cG == '\n') {
            sb.append(resources.getString(d.h.f14529g));
        } else if (cG != ' ') {
            sb.append(cG);
        } else {
            sb.append(resources.getString(d.h.f14533k));
        }
        return sb.toString();
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return this.f7189o != null;
    }

    CharSequence i(k.a aVar) {
        return (aVar == null || !aVar.c()) ? getTitle() : getTitleCondensed();
    }

    @Override // o.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return this.f7173D;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f7199y & 1) == 1;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f7199y & 2) == 2;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f7199y & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        AbstractC0548b abstractC0548b = this.f7171B;
        return (abstractC0548b == null || !abstractC0548b.f()) ? (this.f7199y & 8) == 0 : (this.f7199y & 8) == 0 && this.f7171B.b();
    }

    public boolean j() {
        AbstractC0548b abstractC0548b;
        if ((this.f7200z & 8) != 0) {
            if (this.f7170A == null && (abstractC0548b = this.f7171B) != null) {
                this.f7170A = abstractC0548b.c(this);
            }
            if (this.f7170A != null) {
                return true;
            }
        }
        return false;
    }

    public boolean k() {
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = this.f7191q;
        if (onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(this)) {
            return true;
        }
        e eVar = this.f7188n;
        if (eVar.h(eVar, this)) {
            return true;
        }
        Runnable runnable = this.f7190p;
        if (runnable != null) {
            runnable.run();
            return true;
        }
        if (this.f7181g != null) {
            try {
                this.f7188n.u().startActivity(this.f7181g);
                return true;
            } catch (ActivityNotFoundException e6) {
                Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e6);
            }
        }
        AbstractC0548b abstractC0548b = this.f7171B;
        return abstractC0548b != null && abstractC0548b.d();
    }

    public boolean l() {
        return (this.f7199y & 32) == 32;
    }

    public boolean m() {
        return (this.f7199y & 4) != 0;
    }

    public boolean n() {
        return (this.f7200z & 1) == 1;
    }

    public boolean o() {
        return (this.f7200z & 2) == 2;
    }

    @Override // o.b, android.view.MenuItem
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public o.b setActionView(int i6) {
        Context contextU = this.f7188n.u();
        setActionView(LayoutInflater.from(contextU).inflate(i6, (ViewGroup) new LinearLayout(contextU), false));
        return this;
    }

    @Override // o.b, android.view.MenuItem
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public o.b setActionView(View view) {
        int i6;
        this.f7170A = view;
        this.f7171B = null;
        if (view != null && view.getId() == -1 && (i6 = this.f7175a) > 0) {
            view.setId(i6);
        }
        this.f7188n.J(this);
        return this;
    }

    public void r(boolean z6) {
        this.f7173D = z6;
        this.f7188n.L(false);
    }

    void s(boolean z6) {
        int i6 = this.f7199y;
        int i7 = (z6 ? 2 : 0) | (i6 & (-3));
        this.f7199y = i7;
        if (i6 != i7) {
            this.f7188n.L(false);
        }
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        if (this.f7184j == c6) {
            return this;
        }
        this.f7184j = Character.toLowerCase(c6);
        this.f7188n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z6) {
        int i6 = this.f7199y;
        int i7 = (z6 ? 1 : 0) | (i6 & (-2));
        this.f7199y = i7;
        if (i6 != i7) {
            this.f7188n.L(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z6) {
        if ((this.f7199y & 4) != 0) {
            this.f7188n.U(this);
            return this;
        }
        s(z6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z6) {
        if (z6) {
            this.f7199y |= 16;
        } else {
            this.f7199y &= -17;
        }
        this.f7188n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f7187m = 0;
        this.f7186l = drawable;
        this.f7198x = true;
        this.f7188n.L(false);
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f7194t = colorStateList;
        this.f7196v = true;
        this.f7198x = true;
        this.f7188n.L(false);
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f7195u = mode;
        this.f7197w = true;
        this.f7198x = true;
        this.f7188n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f7181g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        if (this.f7182h == c6) {
            return this;
        }
        this.f7182h = c6;
        this.f7188n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f7172C = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f7191q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f7182h = c6;
        this.f7184j = Character.toLowerCase(c7);
        this.f7188n.L(false);
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public void setShowAsAction(int i6) {
        int i7 = i6 & 3;
        if (i7 != 0 && i7 != 1 && i7 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f7200z = i6;
        this.f7188n.J(this);
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f7179e = charSequence;
        this.f7188n.L(false);
        m mVar = this.f7189o;
        if (mVar != null) {
            mVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f7180f = charSequence;
        this.f7188n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z6) {
        if (y(z6)) {
            this.f7188n.K(this);
        }
        return this;
    }

    public void t(boolean z6) {
        this.f7199y = (z6 ? 4 : 0) | (this.f7199y & (-5));
    }

    public String toString() {
        CharSequence charSequence = this.f7179e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    public void u(boolean z6) {
        if (z6) {
            this.f7199y |= 32;
        } else {
            this.f7199y &= -33;
        }
    }

    void v(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f7174E = contextMenuInfo;
    }

    @Override // o.b, android.view.MenuItem
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public o.b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    public void x(m mVar) {
        this.f7189o = mVar;
        mVar.setHeaderTitle(getTitle());
    }

    boolean y(boolean z6) {
        int i6 = this.f7199y;
        int i7 = (z6 ? 0 : 8) | (i6 & (-9));
        this.f7199y = i7;
        return i6 != i7;
    }

    public boolean z() {
        return this.f7188n.A();
    }

    @Override // android.view.MenuItem
    public o.b setContentDescription(CharSequence charSequence) {
        this.f7192r = charSequence;
        this.f7188n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public o.b setTooltipText(CharSequence charSequence) {
        this.f7193s = charSequence;
        this.f7188n.L(false);
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        if (this.f7184j == c6 && this.f7185k == i6) {
            return this;
        }
        this.f7184j = Character.toLowerCase(c6);
        this.f7185k = KeyEvent.normalizeMetaState(i6);
        this.f7188n.L(false);
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        if (this.f7182h == c6 && this.f7183i == i6) {
            return this;
        }
        this.f7182h = c6;
        this.f7183i = KeyEvent.normalizeMetaState(i6);
        this.f7188n.L(false);
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f7182h = c6;
        this.f7183i = KeyEvent.normalizeMetaState(i6);
        this.f7184j = Character.toLowerCase(c7);
        this.f7185k = KeyEvent.normalizeMetaState(i7);
        this.f7188n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f7186l = null;
        this.f7187m = i6;
        this.f7198x = true;
        this.f7188n.L(false);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        return setTitle(this.f7188n.u().getString(i6));
    }
}
