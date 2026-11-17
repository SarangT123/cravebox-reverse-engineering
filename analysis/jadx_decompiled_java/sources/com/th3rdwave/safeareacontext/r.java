package com.th3rdwave.safeareacontext;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r {
    public static final ReactContext a(View view) {
        kotlin.jvm.internal.m.f(view, "view");
        return UIManagerHelper.getReactContext(view);
    }

    public static final int b(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        return UIManagerHelper.getSurfaceId(context);
    }
}
