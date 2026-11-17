package com.facebook.react.bridge;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface ActivityEventListener {
    void onActivityResult(Activity activity, int i6, int i7, Intent intent);

    void onNewIntent(Intent intent);

    default void onUserLeaveHint(Activity activity) {
        kotlin.jvm.internal.m.f(activity, "activity");
    }
}
