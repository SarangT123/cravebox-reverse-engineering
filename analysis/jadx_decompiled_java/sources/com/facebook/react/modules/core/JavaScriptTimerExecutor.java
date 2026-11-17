package com.facebook.react.modules.core;

import com.facebook.react.bridge.WritableArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface JavaScriptTimerExecutor {
    void callIdleCallbacks(double d6);

    void callTimers(WritableArray writableArray);

    void emitTimeDriftWarning(String str);
}
