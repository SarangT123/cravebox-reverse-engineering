package com.google.android.gms.common.util;

import com.facebook.react.views.progressbar.ProgressBarContainerView;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class s {
    public static int a(int i6) {
        if (i6 == -1) {
            return -1;
        }
        return i6 / ProgressBarContainerView.MAX_PROGRESS;
    }
}
