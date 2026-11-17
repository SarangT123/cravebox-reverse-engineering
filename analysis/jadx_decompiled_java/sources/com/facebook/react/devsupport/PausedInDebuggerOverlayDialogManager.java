package com.facebook.react.devsupport;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.facebook.react.R;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class PausedInDebuggerOverlayDialogManager implements PausedInDebuggerOverlayManager {
    private final r.h contextSupplier;
    private Dialog pausedInDebuggerDialog;

    public PausedInDebuggerOverlayDialogManager(r.h contextSupplier) {
        kotlin.jvm.internal.m.f(contextSupplier, "contextSupplier");
        this.contextSupplier = contextSupplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hidePausedInDebuggerOverlay$lambda$4(PausedInDebuggerOverlayDialogManager pausedInDebuggerOverlayDialogManager) {
        Dialog dialog = pausedInDebuggerOverlayDialogManager.pausedInDebuggerDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        pausedInDebuggerOverlayDialogManager.pausedInDebuggerDialog = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPausedInDebuggerOverlay$lambda$3(PausedInDebuggerOverlayDialogManager pausedInDebuggerOverlayDialogManager, String str, final DevSupportManager.PausedInDebuggerOverlayCommandListener pausedInDebuggerOverlayCommandListener) {
        Dialog dialog = pausedInDebuggerOverlayDialogManager.pausedInDebuggerDialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        Context context = (Context) pausedInDebuggerOverlayDialogManager.contextSupplier.get();
        if (context == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.paused_in_debugger_view, (ViewGroup) null);
        kotlin.jvm.internal.m.e(viewInflate, "inflate(...)");
        viewInflate.findViewById(R.id.button).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                pausedInDebuggerOverlayCommandListener.onResume();
            }
        });
        ((TextView) viewInflate.findViewById(R.id.button_text)).setText(str);
        Dialog dialog2 = new Dialog(context, R.style.NoAnimationDialog);
        dialog2.setContentView(viewInflate);
        dialog2.setCancelable(false);
        pausedInDebuggerOverlayDialogManager.pausedInDebuggerDialog = dialog2;
        Window window = dialog2.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            kotlin.jvm.internal.m.e(attributes, "getAttributes(...)");
            attributes.dimAmount = 0.2f;
            window.setAttributes(attributes);
            window.addFlags(2);
            window.setGravity(48);
            window.setElevation(0.0f);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setBackgroundDrawableResource(R.drawable.paused_in_debugger_background);
        }
        Dialog dialog3 = pausedInDebuggerOverlayDialogManager.pausedInDebuggerDialog;
        if (dialog3 != null) {
            dialog3.show();
        }
    }

    @Override // com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager
    public void hidePausedInDebuggerOverlay() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.e0
            @Override // java.lang.Runnable
            public final void run() {
                PausedInDebuggerOverlayDialogManager.hidePausedInDebuggerOverlay$lambda$4(this.f10729m);
            }
        });
    }

    @Override // com.facebook.react.devsupport.interfaces.PausedInDebuggerOverlayManager
    public void showPausedInDebuggerOverlay(final String message, final DevSupportManager.PausedInDebuggerOverlayCommandListener listener) {
        kotlin.jvm.internal.m.f(message, "message");
        kotlin.jvm.internal.m.f(listener, "listener");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.d0
            @Override // java.lang.Runnable
            public final void run() {
                PausedInDebuggerOverlayDialogManager.showPausedInDebuggerOverlay$lambda$3(this.f10723m, message, listener);
            }
        });
    }
}
