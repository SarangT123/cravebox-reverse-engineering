package com.facebook.react.uimanager.events;

import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface RCTModernEventEmitter extends RCTEventEmitter {
    void receiveEvent(int i6, int i7, String str, WritableMap writableMap);

    void receiveEvent(int i6, int i7, String str, boolean z6, int i8, WritableMap writableMap, int i9);
}
