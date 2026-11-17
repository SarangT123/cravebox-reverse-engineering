package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.C0569l0;
import com.facebook.react.R;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LogBoxDialog extends Dialog {
    private final View reactRootView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogBoxDialog(Activity context, View view) {
        super(context, R.style.Theme_Catalyst_LogBox);
        kotlin.jvm.internal.m.f(context, "context");
        this.reactRootView = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0569l0 onCreate$lambda$3$lambda$1(int i6, View view, C0569l0 windowInsets) {
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(windowInsets, "windowInsets");
        androidx.core.graphics.b bVarF = windowInsets.f(i6);
        kotlin.jvm.internal.m.e(bVarF, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.m.d(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).setMargins(bVarF.f7999a, bVarF.f8000b, bVarF.f8001c, bVarF.f8002d);
        return C0569l0.f8147b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0569l0 onCreate$lambda$3$lambda$2(Function2 function2, View p02, C0569l0 p12) {
        kotlin.jvm.internal.m.f(p02, "p0");
        kotlin.jvm.internal.m.f(p12, "p1");
        return (C0569l0) function2.invoke(p02, p12);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        View view = this.reactRootView;
        if (view != null) {
            final int iE = C0569l0.m.e() | C0569l0.m.a();
            final Function2 function2 = new Function2() { // from class: com.facebook.react.devsupport.X
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogBoxDialog.onCreate$lambda$3$lambda$1(iE, (View) obj, (C0569l0) obj2);
                }
            };
            androidx.core.view.X.h0(view, new androidx.core.view.G() { // from class: com.facebook.react.devsupport.Y
                @Override // androidx.core.view.G
                public final C0569l0 a(View view2, C0569l0 c0569l0) {
                    return LogBoxDialog.onCreate$lambda$3$lambda$2(function2, view2, c0569l0);
                }
            });
        }
    }
}
