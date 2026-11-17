package com.facebook.react.bridge;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface WritableArray extends ReadableArray {
    void pushArray(ReadableArray readableArray);

    void pushBoolean(boolean z6);

    void pushDouble(double d6);

    void pushInt(int i6);

    void pushLong(long j6);

    void pushMap(ReadableMap readableMap);

    void pushNull();

    void pushString(String str);
}
