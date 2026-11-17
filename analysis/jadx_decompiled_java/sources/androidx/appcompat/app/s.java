package androidx.appcompat.app;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.b;
import androidx.core.view.AbstractC0579t;
import androidx.lifecycle.I;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class s extends androidx.activity.i implements e {

    /* renamed from: p, reason: collision with root package name */
    private g f6932p;

    /* renamed from: q, reason: collision with root package name */
    private final AbstractC0579t.a f6933q;

    public s(Context context, int i6) {
        super(context, f(context, i6));
        this.f6933q = new AbstractC0579t.a() { // from class: androidx.appcompat.app.r
            @Override // androidx.core.view.AbstractC0579t.a
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f6931m.g(keyEvent);
            }
        };
        g gVarE = e();
        gVarE.P(f(context, i6));
        gVarE.z(null);
    }

    private void c() {
        I.a(getWindow().getDecorView(), this);
        P.e.a(getWindow().getDecorView(), this);
        androidx.activity.r.a(getWindow().getDecorView(), this);
    }

    private static int f(Context context, int i6) {
        if (i6 != 0) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC1343a.f14406w, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // androidx.activity.i, android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e().e(view, layoutParams);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        e().A();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC0579t.e(this.f6933q, getWindow().getDecorView(), this, keyEvent);
    }

    public g e() {
        if (this.f6932p == null) {
            this.f6932p = g.k(this, this);
        }
        return this.f6932p;
    }

    @Override // android.app.Dialog
    public View findViewById(int i6) {
        return e().l(i6);
    }

    boolean g(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean h(int i6) {
        return e().I(i6);
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        e().w();
    }

    @Override // androidx.activity.i, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        e().v();
        super.onCreate(bundle);
        e().z(bundle);
    }

    @Override // androidx.activity.i, android.app.Dialog
    protected void onStop() {
        super.onStop();
        e().F();
    }

    @Override // androidx.appcompat.app.e
    public androidx.appcompat.view.b onWindowStartingSupportActionMode(b.a aVar) {
        return null;
    }

    @Override // androidx.activity.i, android.app.Dialog
    public void setContentView(int i6) {
        c();
        e().J(i6);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().Q(charSequence);
    }

    @Override // androidx.activity.i, android.app.Dialog
    public void setContentView(View view) {
        c();
        e().K(view);
    }

    @Override // android.app.Dialog
    public void setTitle(int i6) {
        super.setTitle(i6);
        e().Q(getContext().getString(i6));
    }

    @Override // androidx.activity.i, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        c();
        e().L(view, layoutParams);
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeFinished(androidx.appcompat.view.b bVar) {
    }

    @Override // androidx.appcompat.app.e
    public void onSupportActionModeStarted(androidx.appcompat.view.b bVar) {
    }
}
