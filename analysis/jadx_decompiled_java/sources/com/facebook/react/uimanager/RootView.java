package com.facebook.react.uimanager;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface RootView {
    void handleException(Throwable th);

    void onChildEndedNativeGesture(View view, MotionEvent motionEvent);

    default void onChildStartedNativeGesture(MotionEvent ev) {
        kotlin.jvm.internal.m.f(ev, "ev");
        onChildStartedNativeGesture(null, ev);
    }

    void onChildStartedNativeGesture(View view, MotionEvent motionEvent);
}
