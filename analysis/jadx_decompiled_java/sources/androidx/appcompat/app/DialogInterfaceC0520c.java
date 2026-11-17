package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;
import d.AbstractC1343a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.appcompat.app.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogInterfaceC0520c extends s implements DialogInterface {

    /* renamed from: r, reason: collision with root package name */
    final AlertController f6809r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.app.c$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final AlertController.b f6810a;

        /* renamed from: b, reason: collision with root package name */
        private final int f6811b;

        public a(Context context) {
            this(context, DialogInterfaceC0520c.j(context, 0));
        }

        public DialogInterfaceC0520c a() {
            DialogInterfaceC0520c dialogInterfaceC0520c = new DialogInterfaceC0520c(this.f6810a.f6724a, this.f6811b);
            this.f6810a.a(dialogInterfaceC0520c.f6809r);
            dialogInterfaceC0520c.setCancelable(this.f6810a.f6741r);
            if (this.f6810a.f6741r) {
                dialogInterfaceC0520c.setCanceledOnTouchOutside(true);
            }
            dialogInterfaceC0520c.setOnCancelListener(this.f6810a.f6742s);
            dialogInterfaceC0520c.setOnDismissListener(this.f6810a.f6743t);
            DialogInterface.OnKeyListener onKeyListener = this.f6810a.f6744u;
            if (onKeyListener != null) {
                dialogInterfaceC0520c.setOnKeyListener(onKeyListener);
            }
            return dialogInterfaceC0520c;
        }

        public Context b() {
            return this.f6810a.f6724a;
        }

        public a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f6810a;
            bVar.f6746w = listAdapter;
            bVar.f6747x = onClickListener;
            return this;
        }

        public a d(View view) {
            this.f6810a.f6730g = view;
            return this;
        }

        public a e(Drawable drawable) {
            this.f6810a.f6727d = drawable;
            return this;
        }

        public a f(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f6810a;
            bVar.f6745v = charSequenceArr;
            bVar.f6747x = onClickListener;
            return this;
        }

        public a g(CharSequence charSequence) {
            this.f6810a.f6731h = charSequence;
            return this;
        }

        public a h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f6810a;
            bVar.f6735l = charSequence;
            bVar.f6737n = onClickListener;
            return this;
        }

        public a i(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f6810a;
            bVar.f6738o = charSequence;
            bVar.f6740q = onClickListener;
            return this;
        }

        public a j(DialogInterface.OnKeyListener onKeyListener) {
            this.f6810a.f6744u = onKeyListener;
            return this;
        }

        public a k(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f6810a;
            bVar.f6732i = charSequence;
            bVar.f6734k = onClickListener;
            return this;
        }

        public a l(ListAdapter listAdapter, int i6, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.f6810a;
            bVar.f6746w = listAdapter;
            bVar.f6747x = onClickListener;
            bVar.f6717I = i6;
            bVar.f6716H = true;
            return this;
        }

        public a m(CharSequence charSequence) {
            this.f6810a.f6729f = charSequence;
            return this;
        }

        public a(Context context, int i6) {
            this.f6810a = new AlertController.b(new ContextThemeWrapper(context, DialogInterfaceC0520c.j(context, i6)));
            this.f6811b = i6;
        }
    }

    protected DialogInterfaceC0520c(Context context, int i6) {
        super(context, j(context, i6));
        this.f6809r = new AlertController(getContext(), this, getWindow());
    }

    static int j(Context context, int i6) {
        if (((i6 >>> 24) & 255) >= 1) {
            return i6;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(AbstractC1343a.f14395l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView i() {
        return this.f6809r.d();
    }

    @Override // androidx.appcompat.app.s, androidx.activity.i, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f6809r.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i6, KeyEvent keyEvent) {
        if (this.f6809r.f(i6, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i6, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i6, KeyEvent keyEvent) {
        if (this.f6809r.g(i6, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i6, keyEvent);
    }

    @Override // androidx.appcompat.app.s, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f6809r.p(charSequence);
    }
}
