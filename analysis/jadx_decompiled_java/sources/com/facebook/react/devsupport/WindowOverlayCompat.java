package com.facebook.react.devsupport;

import android.os.Build;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class WindowOverlayCompat {
    public static final WindowOverlayCompat INSTANCE = new WindowOverlayCompat();
    private static final int TYPE_APPLICATION_OVERLAY = 2038;
    public static final int TYPE_SYSTEM_OVERLAY;

    static {
        TYPE_SYSTEM_OVERLAY = Build.VERSION.SDK_INT < 26 ? 2006 : TYPE_APPLICATION_OVERLAY;
    }

    private WindowOverlayCompat() {
    }

    public static /* synthetic */ void getTYPE_SYSTEM_OVERLAY$annotations() {
    }
}
