package com.facebook.react.bridge;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BaseActivityEventListener implements ActivityEventListener {
    public void onActivityResult(int i6, int i7, Intent data) {
        kotlin.jvm.internal.m.f(data, "data");
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        kotlin.jvm.internal.m.f(intent, "intent");
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i6, int i7, Intent intent) {
        kotlin.jvm.internal.m.f(activity, "activity");
    }
}
