package i;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import o.InterfaceMenuC1736a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d extends b implements Menu {

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceMenuC1736a f15762d;

    public d(Context context, InterfaceMenuC1736a interfaceMenuC1736a) {
        super(context);
        if (interfaceMenuC1736a == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f15762d = interfaceMenuC1736a;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return c(this.f15762d.add(charSequence));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i6, int i7, int i8, ComponentName componentName, Intent[] intentArr, Intent intent, int i9, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f15762d.addIntentOptions(i6, i7, i8, componentName, intentArr, intent, i9, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i10 = 0; i10 < length; i10++) {
                menuItemArr[i10] = c(menuItemArr2[i10]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return d(this.f15762d.addSubMenu(charSequence));
    }

    @Override // android.view.Menu
    public void clear() {
        e();
        this.f15762d.clear();
    }

    @Override // android.view.Menu
    public void close() {
        this.f15762d.close();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i6) {
        return c(this.f15762d.findItem(i6));
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i6) {
        return c(this.f15762d.getItem(i6));
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        return this.f15762d.hasVisibleItems();
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i6, KeyEvent keyEvent) {
        return this.f15762d.isShortcutKey(i6, keyEvent);
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i6, int i7) {
        return this.f15762d.performIdentifierAction(i6, i7);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i6, KeyEvent keyEvent, int i7) {
        return this.f15762d.performShortcut(i6, keyEvent, i7);
    }

    @Override // android.view.Menu
    public void removeGroup(int i6) {
        f(i6);
        this.f15762d.removeGroup(i6);
    }

    @Override // android.view.Menu
    public void removeItem(int i6) {
        g(i6);
        this.f15762d.removeItem(i6);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i6, boolean z6, boolean z7) {
        this.f15762d.setGroupCheckable(i6, z6, z7);
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i6, boolean z6) {
        this.f15762d.setGroupEnabled(i6, z6);
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i6, boolean z6) {
        this.f15762d.setGroupVisible(i6, z6);
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z6) {
        this.f15762d.setQwertyMode(z6);
    }

    @Override // android.view.Menu
    public int size() {
        return this.f15762d.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i6) {
        return c(this.f15762d.add(i6));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6) {
        return d(this.f15762d.addSubMenu(i6));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, CharSequence charSequence) {
        return c(this.f15762d.add(i6, i7, i8, charSequence));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, CharSequence charSequence) {
        return d(this.f15762d.addSubMenu(i6, i7, i8, charSequence));
    }

    @Override // android.view.Menu
    public MenuItem add(int i6, int i7, int i8, int i9) {
        return c(this.f15762d.add(i6, i7, i8, i9));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i6, int i7, int i8, int i9) {
        return d(this.f15762d.addSubMenu(i6, i7, i8, i9));
    }
}
