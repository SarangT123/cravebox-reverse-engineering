package com.facebook.react.modules.dialog;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.DialogInterfaceC0520c;
import androidx.core.view.C0546a;
import androidx.core.view.X;
import androidx.fragment.app.AbstractActivityC0620j;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0615e;
import com.facebook.react.R;
import com.facebook.react.modules.dialog.DialogModule;
import d.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import p1.AbstractC1798a;
import s.w;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@SuppressLint({"fragment_subclass_nonempty_constructor"})
/* loaded from: classes.dex */
public final class AlertFragment extends DialogInterfaceOnCancelListenerC0615e implements DialogInterface.OnClickListener {
    public static final String ARG_BUTTON_NEGATIVE = "button_negative";
    public static final String ARG_BUTTON_NEUTRAL = "button_neutral";
    public static final String ARG_BUTTON_POSITIVE = "button_positive";
    public static final String ARG_ITEMS = "items";
    public static final String ARG_MESSAGE = "message";
    public static final String ARG_TITLE = "title";
    public static final Companion Companion = new Companion(null);
    private final DialogModule.AlertFragmentListener listener;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Dialog createAppCompatDialog(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
            DialogInterfaceC0520c.a aVar = new DialogInterfaceC0520c.a(context);
            if (bundle.containsKey(AlertFragment.ARG_TITLE)) {
                String str = (String) AbstractC1798a.c(bundle.getString(AlertFragment.ARG_TITLE));
                m.c(str);
                aVar.d(getAccessibleTitle(context, str));
            }
            if (bundle.containsKey(AlertFragment.ARG_BUTTON_POSITIVE)) {
                aVar.k(bundle.getString(AlertFragment.ARG_BUTTON_POSITIVE), onClickListener);
            }
            if (bundle.containsKey(AlertFragment.ARG_BUTTON_NEGATIVE)) {
                aVar.h(bundle.getString(AlertFragment.ARG_BUTTON_NEGATIVE), onClickListener);
            }
            if (bundle.containsKey(AlertFragment.ARG_BUTTON_NEUTRAL)) {
                aVar.i(bundle.getString(AlertFragment.ARG_BUTTON_NEUTRAL), onClickListener);
            }
            if (bundle.containsKey("message")) {
                aVar.g(bundle.getString("message"));
            }
            if (bundle.containsKey(AlertFragment.ARG_ITEMS)) {
                aVar.f(bundle.getCharSequenceArray(AlertFragment.ARG_ITEMS), onClickListener);
            }
            DialogInterfaceC0520c dialogInterfaceC0520cA = aVar.a();
            m.e(dialogInterfaceC0520cA, "create(...)");
            return dialogInterfaceC0520cA;
        }

        private final Dialog createAppDialog(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            if (bundle.containsKey(AlertFragment.ARG_TITLE)) {
                String str = (String) AbstractC1798a.c(bundle.getString(AlertFragment.ARG_TITLE));
                m.c(str);
                builder.setCustomTitle(getAccessibleTitle(context, str));
            }
            if (bundle.containsKey(AlertFragment.ARG_BUTTON_POSITIVE)) {
                builder.setPositiveButton(bundle.getString(AlertFragment.ARG_BUTTON_POSITIVE), onClickListener);
            }
            if (bundle.containsKey(AlertFragment.ARG_BUTTON_NEGATIVE)) {
                builder.setNegativeButton(bundle.getString(AlertFragment.ARG_BUTTON_NEGATIVE), onClickListener);
            }
            if (bundle.containsKey(AlertFragment.ARG_BUTTON_NEUTRAL)) {
                builder.setNeutralButton(bundle.getString(AlertFragment.ARG_BUTTON_NEUTRAL), onClickListener);
            }
            if (bundle.containsKey("message")) {
                builder.setMessage(bundle.getString("message"));
            }
            if (bundle.containsKey(AlertFragment.ARG_ITEMS)) {
                builder.setItems(bundle.getCharSequenceArray(AlertFragment.ARG_ITEMS), onClickListener);
            }
            AlertDialog alertDialogCreate = builder.create();
            m.e(alertDialogCreate, "create(...)");
            return alertDialogCreate;
        }

        private final View getAccessibleTitle(Context context, String str) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.alert_title_layout, (ViewGroup) null);
            m.e(viewInflate, "inflate(...)");
            Object objC = AbstractC1798a.c(viewInflate.findViewById(R.id.alert_title));
            m.e(objC, "assertNotNull(...)");
            final TextView textView = (TextView) objC;
            textView.setText(str);
            textView.setFocusable(true);
            if (Build.VERSION.SDK_INT >= 28) {
                textView.setAccessibilityHeading(true);
                return viewInflate;
            }
            X.W(textView, new C0546a() { // from class: com.facebook.react.modules.dialog.AlertFragment$Companion$getAccessibleTitle$1
                @Override // androidx.core.view.C0546a
                public void onInitializeAccessibilityNodeInfo(View view, w info) {
                    m.f(view, "view");
                    m.f(info, "info");
                    super.onInitializeAccessibilityNodeInfo(textView, info);
                    info.x0(true);
                }
            });
            return viewInflate;
        }

        private final boolean isAppCompatTheme(Context context) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(j.f14766y0);
            m.e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(j.f14554D0);
            typedArrayObtainStyledAttributes.recycle();
            return zHasValue;
        }

        public final Dialog createDialog(Context activityContext, Bundle arguments, DialogInterface.OnClickListener fragment) {
            m.f(activityContext, "activityContext");
            m.f(arguments, "arguments");
            m.f(fragment, "fragment");
            return isAppCompatTheme(activityContext) ? createAppCompatDialog(activityContext, arguments, fragment) : createAppDialog(activityContext, arguments, fragment);
        }

        private Companion() {
        }
    }

    public AlertFragment() {
        this.listener = null;
    }

    public static final Dialog createDialog(Context context, Bundle bundle, DialogInterface.OnClickListener onClickListener) {
        return Companion.createDialog(context, bundle, onClickListener);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialog, int i6) {
        m.f(dialog, "dialog");
        DialogModule.AlertFragmentListener alertFragmentListener = this.listener;
        if (alertFragmentListener != null) {
            alertFragmentListener.onClick(dialog, i6);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0615e
    public Dialog onCreateDialog(Bundle bundle) {
        Companion companion = Companion;
        AbstractActivityC0620j abstractActivityC0620jRequireActivity = requireActivity();
        m.e(abstractActivityC0620jRequireActivity, "requireActivity(...)");
        Bundle bundleRequireArguments = requireArguments();
        m.e(bundleRequireArguments, "requireArguments(...)");
        return companion.createDialog(abstractActivityC0620jRequireActivity, bundleRequireArguments, this);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0615e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        m.f(dialog, "dialog");
        super.onDismiss(dialog);
        DialogModule.AlertFragmentListener alertFragmentListener = this.listener;
        if (alertFragmentListener != null) {
            alertFragmentListener.onDismiss(dialog);
        }
    }

    @SuppressLint({"ValidFragment"})
    public AlertFragment(DialogModule.AlertFragmentListener alertFragmentListener, Bundle bundle) {
        this.listener = alertFragmentListener;
        setArguments(bundle);
    }
}
