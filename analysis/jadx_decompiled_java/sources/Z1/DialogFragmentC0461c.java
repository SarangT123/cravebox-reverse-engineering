package Z1;

import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import c2.AbstractC0733p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class DialogFragmentC0461c extends DialogFragment {

    /* renamed from: m, reason: collision with root package name */
    private Dialog f6029m;

    /* renamed from: n, reason: collision with root package name */
    private DialogInterface.OnCancelListener f6030n;

    /* renamed from: o, reason: collision with root package name */
    private Dialog f6031o;

    public static DialogFragmentC0461c a(Dialog dialog, DialogInterface.OnCancelListener onCancelListener) {
        DialogFragmentC0461c dialogFragmentC0461c = new DialogFragmentC0461c();
        Dialog dialog2 = (Dialog) AbstractC0733p.m(dialog, "Cannot display null dialog");
        dialog2.setOnCancelListener(null);
        dialog2.setOnDismissListener(null);
        dialogFragmentC0461c.f6029m = dialog2;
        if (onCancelListener != null) {
            dialogFragmentC0461c.f6030n = onCancelListener;
        }
        return dialogFragmentC0461c;
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f6030n;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f6029m;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f6031o == null) {
            this.f6031o = new AlertDialog.Builder((Context) AbstractC0733p.l(getActivity())).create();
        }
        return this.f6031o;
    }

    @Override // android.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
