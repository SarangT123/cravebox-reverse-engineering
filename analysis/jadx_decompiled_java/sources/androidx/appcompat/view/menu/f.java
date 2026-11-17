package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.DialogInterfaceC0520c;
import androidx.appcompat.view.menu.j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class f implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, j.a {

    /* renamed from: m, reason: collision with root package name */
    private e f7166m;

    /* renamed from: n, reason: collision with root package name */
    private DialogInterfaceC0520c f7167n;

    /* renamed from: o, reason: collision with root package name */
    c f7168o;

    /* renamed from: p, reason: collision with root package name */
    private j.a f7169p;

    public f(e eVar) {
        this.f7166m = eVar;
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void a(e eVar, boolean z6) {
        if (z6 || eVar == this.f7166m) {
            c();
        }
        j.a aVar = this.f7169p;
        if (aVar != null) {
            aVar.a(eVar, z6);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public boolean b(e eVar) {
        j.a aVar = this.f7169p;
        if (aVar != null) {
            return aVar.b(eVar);
        }
        return false;
    }

    public void c() {
        DialogInterfaceC0520c dialogInterfaceC0520c = this.f7167n;
        if (dialogInterfaceC0520c != null) {
            dialogInterfaceC0520c.dismiss();
        }
    }

    public void d(IBinder iBinder) {
        e eVar = this.f7166m;
        DialogInterfaceC0520c.a aVar = new DialogInterfaceC0520c.a(eVar.u());
        c cVar = new c(aVar.b(), d.g.f14514j);
        this.f7168o = cVar;
        cVar.f(this);
        this.f7166m.b(this.f7168o);
        aVar.c(this.f7168o.h(), this);
        View viewY = eVar.y();
        if (viewY != null) {
            aVar.d(viewY);
        } else {
            aVar.e(eVar.w()).m(eVar.x());
        }
        aVar.j(this);
        DialogInterfaceC0520c dialogInterfaceC0520cA = aVar.a();
        this.f7167n = dialogInterfaceC0520cA;
        dialogInterfaceC0520cA.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f7167n.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f7167n.show();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i6) {
        this.f7166m.M((g) this.f7168o.h().getItem(i6), 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f7168o.a(this.f7166m, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i6, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i6 == 82 || i6 == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f7167n.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f7167n.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f7166m.e(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f7166m.performShortcut(i6, keyEvent, 0);
    }
}
