package Z1;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0615e;
import c2.AbstractC0733p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0476s extends DialogInterfaceOnCancelListenerC0615e {

    /* renamed from: m, reason: collision with root package name */
    private Dialog f6052m;

    /* renamed from: n, reason: collision with root package name */
    private DialogInterface.OnCancelListener f6053n;

    /* renamed from: o, reason: collision with root package name */
    private Dialog f6054o;

    public static C0476s m(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        C0476s c0476s = new C0476s();
        Dialog dialog2 = (Dialog) AbstractC0733p.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        c0476s.f6052m = dialog2;
        if (onCancelListener != null) {
            c0476s.f6053n = onCancelListener;
        }
        return c0476s;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0615e, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f6053n;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0615e
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f6052m;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f6054o == null) {
            this.f6054o = new AlertDialog.Builder((Context) AbstractC0733p.l(getContext())).create();
        }
        return this.f6054o;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0615e
    public void show(androidx.fragment.app.x xVar, String str) {
        super.show(xVar, str);
    }
}
