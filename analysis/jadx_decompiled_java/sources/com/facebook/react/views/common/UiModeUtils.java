package com.facebook.react.views.common;

import android.content.Context;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class UiModeUtils {
    public static final UiModeUtils INSTANCE = new UiModeUtils();

    private UiModeUtils() {
    }

    public static final boolean isDarkMode(Context context) {
        m.f(context, "context");
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
