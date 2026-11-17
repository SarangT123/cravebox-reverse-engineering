package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.C0569l0;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.R;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.SurfaceDelegate;
import com.facebook.react.devsupport.RedBoxDialogSurfaceDelegate;
import com.facebook.react.devsupport.interfaces.DevSupportManager;
import com.facebook.react.devsupport.interfaces.RedBoxHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class RedBoxDialogSurfaceDelegate implements SurfaceDelegate {
    public static final Companion Companion = new Companion(null);
    private final DevSupportManager devSupportManager;
    private Dialog dialog;
    private final DoubleTapReloadRecognizer doubleTapReloadRecognizer;
    private RedBoxContentView redBoxContentView;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void runAfterHostResume(final ReactContext reactContext, final Runnable runnable) {
            reactContext.addLifecycleEventListener(new LifecycleEventListener() { // from class: com.facebook.react.devsupport.RedBoxDialogSurfaceDelegate$Companion$runAfterHostResume$1
                @Override // com.facebook.react.bridge.LifecycleEventListener
                public void onHostResume() {
                    runnable.run();
                    reactContext.removeLifecycleEventListener(this);
                }

                @Override // com.facebook.react.bridge.LifecycleEventListener
                public void onHostDestroy() {
                }

                @Override // com.facebook.react.bridge.LifecycleEventListener
                public void onHostPause() {
                }
            });
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.react.devsupport.RedBoxDialogSurfaceDelegate$show$2, reason: invalid class name */
    public static final class AnonymousClass2 extends Dialog {
        final /* synthetic */ RedBoxDialogSurfaceDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Activity activity, RedBoxDialogSurfaceDelegate redBoxDialogSurfaceDelegate, int i6) {
            super(activity, i6);
            this.this$0 = redBoxDialogSurfaceDelegate;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C0569l0 onCreate$lambda$0(int i6, View view, C0569l0 windowInsetsCompat) {
            kotlin.jvm.internal.m.f(view, "view");
            kotlin.jvm.internal.m.f(windowInsetsCompat, "windowInsetsCompat");
            androidx.core.graphics.b bVarF = windowInsetsCompat.f(i6);
            kotlin.jvm.internal.m.e(bVarF, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            kotlin.jvm.internal.m.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).setMargins(bVarF.f7999a, bVarF.f8000b, bVarF.f8001c, bVarF.f8002d);
            return C0569l0.f8147b;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            Window window = getWindow();
            if (window == null) {
                throw new IllegalStateException("Required value was null.");
            }
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
            final int iE = C0569l0.m.e() | C0569l0.m.a();
            RedBoxContentView redBoxContentView = this.this$0.redBoxContentView;
            if (redBoxContentView == null) {
                throw new IllegalStateException("Required value was null.");
            }
            androidx.core.view.X.h0(redBoxContentView, new androidx.core.view.G() { // from class: com.facebook.react.devsupport.j0
                @Override // androidx.core.view.G
                public final C0569l0 a(View view, C0569l0 c0569l0) {
                    return RedBoxDialogSurfaceDelegate.AnonymousClass2.onCreate$lambda$0(iE, view, c0569l0);
                }
            });
        }

        @Override // android.app.Dialog, android.view.KeyEvent.Callback
        public boolean onKeyUp(int i6, KeyEvent event) {
            kotlin.jvm.internal.m.f(event, "event");
            if (i6 == 82) {
                this.this$0.devSupportManager.showDevOptionsDialog();
                return true;
            }
            if (this.this$0.doubleTapReloadRecognizer.didDoubleTapR(i6, getCurrentFocus())) {
                this.this$0.devSupportManager.handleReloadJS();
            }
            return super.onKeyUp(i6, event);
        }
    }

    public RedBoxDialogSurfaceDelegate(DevSupportManager devSupportManager) {
        kotlin.jvm.internal.m.f(devSupportManager, "devSupportManager");
        this.devSupportManager = devSupportManager;
        this.doubleTapReloadRecognizer = new DoubleTapReloadRecognizer();
    }

    @Override // com.facebook.react.common.SurfaceDelegate
    public void createContentView(String appKey) {
        kotlin.jvm.internal.m.f(appKey, "appKey");
        RedBoxHandler redBoxHandler = this.devSupportManager.getRedBoxHandler();
        Activity currentActivity = this.devSupportManager.getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing()) {
            RedBoxContentView redBoxContentView = new RedBoxContentView(currentActivity, this.devSupportManager, redBoxHandler);
            redBoxContentView.init();
            this.redBoxContentView = redBoxContentView;
            return;
        }
        String lastErrorTitle = this.devSupportManager.getLastErrorTitle();
        if (lastErrorTitle == null) {
            lastErrorTitle = "N/A";
        }
        AbstractC1855a.m("ReactNative", "Unable to launch redbox because react activity is not available, here is the error that redbox would've displayed: " + lastErrorTitle);
    }

    @Override // com.facebook.react.common.SurfaceDelegate
    public void destroyContentView() {
        this.redBoxContentView = null;
    }

    @Override // com.facebook.react.common.SurfaceDelegate
    public void hide() {
        try {
            Dialog dialog = this.dialog;
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (IllegalArgumentException e6) {
            AbstractC1855a.n("ReactNative", "RedBoxDialogSurfaceDelegate: error while dismissing dialog: ", e6);
        }
        destroyContentView();
        this.dialog = null;
    }

    @Override // com.facebook.react.common.SurfaceDelegate
    public boolean isContentViewReady() {
        return this.redBoxContentView != null;
    }

    @Override // com.facebook.react.common.SurfaceDelegate
    public boolean isShowing() {
        Dialog dialog = this.dialog;
        return dialog != null && dialog.isShowing();
    }

    @Override // com.facebook.react.common.SurfaceDelegate
    public void show() {
        String lastErrorTitle = this.devSupportManager.getLastErrorTitle();
        Activity currentActivity = this.devSupportManager.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing()) {
            ReactContext currentReactContext = this.devSupportManager.getCurrentReactContext();
            if (currentReactContext != null) {
                Companion.runAfterHostResume(currentReactContext, new Runnable() { // from class: com.facebook.react.devsupport.i0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f10738m.show();
                    }
                });
                return;
            }
            if (lastErrorTitle == null) {
                lastErrorTitle = "N/A";
            }
            AbstractC1855a.m("ReactNative", "Unable to launch redbox because react activity and react context is not available, here is the error that redbox would've displayed: " + lastErrorTitle);
            return;
        }
        RedBoxContentView redBoxContentView = this.redBoxContentView;
        if ((redBoxContentView != null ? redBoxContentView.getContext() : null) != currentActivity) {
            createContentView(NativeRedBoxSpec.NAME);
        }
        RedBoxContentView redBoxContentView2 = this.redBoxContentView;
        if (redBoxContentView2 != null) {
            redBoxContentView2.refreshContentView();
        }
        if (this.dialog == null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(currentActivity, this, R.style.Theme_Catalyst_RedBox);
            anonymousClass2.requestWindowFeature(1);
            RedBoxContentView redBoxContentView3 = this.redBoxContentView;
            if (redBoxContentView3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            anonymousClass2.setContentView(redBoxContentView3);
            this.dialog = anonymousClass2;
        }
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.show();
        }
    }
}
