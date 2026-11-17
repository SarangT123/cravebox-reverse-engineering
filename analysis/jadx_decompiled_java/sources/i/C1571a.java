package i;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.view.AbstractC0548b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1571a implements o.b {

    /* renamed from: a, reason: collision with root package name */
    private final int f15729a;

    /* renamed from: b, reason: collision with root package name */
    private final int f15730b;

    /* renamed from: c, reason: collision with root package name */
    private final int f15731c;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f15732d;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f15733e;

    /* renamed from: f, reason: collision with root package name */
    private Intent f15734f;

    /* renamed from: g, reason: collision with root package name */
    private char f15735g;

    /* renamed from: i, reason: collision with root package name */
    private char f15737i;

    /* renamed from: k, reason: collision with root package name */
    private Drawable f15739k;

    /* renamed from: l, reason: collision with root package name */
    private Context f15740l;

    /* renamed from: m, reason: collision with root package name */
    private MenuItem.OnMenuItemClickListener f15741m;

    /* renamed from: n, reason: collision with root package name */
    private CharSequence f15742n;

    /* renamed from: o, reason: collision with root package name */
    private CharSequence f15743o;

    /* renamed from: h, reason: collision with root package name */
    private int f15736h = 4096;

    /* renamed from: j, reason: collision with root package name */
    private int f15738j = 4096;

    /* renamed from: p, reason: collision with root package name */
    private ColorStateList f15744p = null;

    /* renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f15745q = null;

    /* renamed from: r, reason: collision with root package name */
    private boolean f15746r = false;

    /* renamed from: s, reason: collision with root package name */
    private boolean f15747s = false;

    /* renamed from: t, reason: collision with root package name */
    private int f15748t = 16;

    public C1571a(Context context, int i6, int i7, int i8, int i9, CharSequence charSequence) {
        this.f15740l = context;
        this.f15729a = i7;
        this.f15730b = i6;
        this.f15731c = i9;
        this.f15732d = charSequence;
    }

    private void c() {
        Drawable drawable = this.f15739k;
        if (drawable != null) {
            if (this.f15746r || this.f15747s) {
                Drawable drawableJ = androidx.core.graphics.drawable.a.j(drawable);
                this.f15739k = drawableJ;
                Drawable drawableMutate = drawableJ.mutate();
                this.f15739k = drawableMutate;
                if (this.f15746r) {
                    androidx.core.graphics.drawable.a.g(drawableMutate, this.f15744p);
                }
                if (this.f15747s) {
                    androidx.core.graphics.drawable.a.h(this.f15739k, this.f15745q);
                }
            }
        }
    }

    @Override // o.b
    public o.b a(AbstractC0548b abstractC0548b) {
        throw new UnsupportedOperationException();
    }

    @Override // o.b
    public AbstractC0548b b() {
        return null;
    }

    @Override // o.b, android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // o.b, android.view.MenuItem
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public o.b setActionView(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // o.b, android.view.MenuItem
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public o.b setActionView(View view) {
        throw new UnsupportedOperationException();
    }

    @Override // o.b, android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // o.b, android.view.MenuItem
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public o.b setShowAsActionFlags(int i6) {
        setShowAsAction(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // o.b, android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // o.b, android.view.MenuItem
    public int getAlphabeticModifiers() {
        return this.f15738j;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.f15737i;
    }

    @Override // o.b, android.view.MenuItem
    public CharSequence getContentDescription() {
        return this.f15742n;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.f15730b;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.f15739k;
    }

    @Override // o.b, android.view.MenuItem
    public ColorStateList getIconTintList() {
        return this.f15744p;
    }

    @Override // o.b, android.view.MenuItem
    public PorterDuff.Mode getIconTintMode() {
        return this.f15745q;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.f15734f;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.f15729a;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // o.b, android.view.MenuItem
    public int getNumericModifiers() {
        return this.f15736h;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.f15735g;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.f15731c;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.f15732d;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f15733e;
        return charSequence != null ? charSequence : this.f15732d;
    }

    @Override // o.b, android.view.MenuItem
    public CharSequence getTooltipText() {
        return this.f15743o;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // o.b, android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return (this.f15748t & 1) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return (this.f15748t & 2) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return (this.f15748t & 16) != 0;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return (this.f15748t & 8) == 0;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6) {
        this.f15737i = Character.toLowerCase(c6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean z6) {
        this.f15748t = (z6 ? 1 : 0) | (this.f15748t & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean z6) {
        this.f15748t = (z6 ? 2 : 0) | (this.f15748t & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean z6) {
        this.f15748t = (z6 ? 16 : 0) | (this.f15748t & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable drawable) {
        this.f15739k = drawable;
        c();
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f15744p = colorStateList;
        this.f15746r = true;
        c();
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f15745q = mode;
        this.f15747s = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.f15734f = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char c6) {
        this.f15735g = c6;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f15741m = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7) {
        this.f15735g = c6;
        this.f15737i = Character.toLowerCase(c7);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence charSequence) {
        this.f15732d = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f15733e = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean z6) {
        this.f15748t = (this.f15748t & 8) | (z6 ? 0 : 8);
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char c6, int i6) {
        this.f15737i = Character.toLowerCase(c6);
        this.f15738j = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public o.b setContentDescription(CharSequence charSequence) {
        this.f15742n = charSequence;
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setNumericShortcut(char c6, int i6) {
        this.f15735g = c6;
        this.f15736h = KeyEvent.normalizeMetaState(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int i6) {
        this.f15732d = this.f15740l.getResources().getString(i6);
        return this;
    }

    @Override // android.view.MenuItem
    public o.b setTooltipText(CharSequence charSequence) {
        this.f15743o = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int i6) {
        this.f15739k = androidx.core.content.a.e(this.f15740l, i6);
        c();
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public MenuItem setShortcut(char c6, char c7, int i6, int i7) {
        this.f15735g = c6;
        this.f15736h = KeyEvent.normalizeMetaState(i6);
        this.f15737i = Character.toLowerCase(c7);
        this.f15738j = KeyEvent.normalizeMetaState(i7);
        return this;
    }

    @Override // o.b, android.view.MenuItem
    public void setShowAsAction(int i6) {
    }
}
