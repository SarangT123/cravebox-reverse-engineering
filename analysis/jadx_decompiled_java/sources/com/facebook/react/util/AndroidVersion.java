package com.facebook.react.util;

import android.content.Context;
import android.os.Build;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class AndroidVersion {
    public static final AndroidVersion INSTANCE = new AndroidVersion();
    private static final int VERSION_CODE_BAKLAVA = 36;

    private AndroidVersion() {
    }

    public static final boolean isAtLeastTargetSdk36(Context context) {
        m.f(context, "context");
        return Build.VERSION.SDK_INT >= VERSION_CODE_BAKLAVA && context.getApplicationInfo().targetSdkVersion >= VERSION_CODE_BAKLAVA;
    }
}
