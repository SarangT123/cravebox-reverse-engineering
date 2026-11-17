package com.facebook.react.views.unimplementedview;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.appcompat.widget.D;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactUnimplementedView extends LinearLayout {
    private final D textView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactUnimplementedView(Context context) {
        super(context);
        m.f(context, "context");
        D d6 = new D(context);
        this.textView = d6;
        d6.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        d6.setGravity(17);
        d6.setTextColor(-1);
        d6.setText(PointerEventHelper.POINTER_TYPE_UNKNOWN);
        if (ReactBuildConfig.DEBUG) {
            setBackgroundColor(1442775040);
        }
        setGravity(1);
        setOrientation(1);
        addView(d6);
    }

    public final void setName$ReactAndroid_release(String name) {
        m.f(name, "name");
        if (ReactBuildConfig.DEBUG) {
            this.textView.setText("'" + name + "' is not registered.");
        }
    }
}
