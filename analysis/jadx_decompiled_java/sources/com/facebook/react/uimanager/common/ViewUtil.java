package com.facebook.react.uimanager.common;

import android.view.View;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ViewUtil {
    public static final ViewUtil INSTANCE = new ViewUtil();
    public static final int NO_SURFACE_ID = -1;

    private ViewUtil() {
    }

    public static final int getUIManagerType(int i6) {
        return i6 % 2 == 0 ? 2 : 1;
    }

    public static final boolean isRootTag(int i6) {
        return i6 % 10 == 1;
    }

    public static final int getUIManagerType(View view) {
        m.f(view, "view");
        return getUIManagerType(view.getId());
    }

    public static final int getUIManagerType(int i6, int i7) {
        int i8 = i7 == -1 ? 1 : 2;
        if (i8 == 1 && !isRootTag(i6) && i6 % 2 == 0) {
            return 2;
        }
        return i8;
    }
}
