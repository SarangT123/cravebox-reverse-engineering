package com.facebook.react.bridge;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReadableArrayBuilder {
    private final WritableArray array;

    public ReadableArrayBuilder(WritableArray array) {
        kotlin.jvm.internal.m.f(array, "array");
        this.array = array;
    }

    public final void add(String str) {
        this.array.pushString(str);
    }

    public final void addArray(Function1 builder) {
        kotlin.jvm.internal.m.f(builder, "builder");
        WritableArray writableArray = this.array;
        WritableArray writableArrayCreateArray = Arguments.createArray();
        builder.d(new ReadableArrayBuilder(writableArrayCreateArray));
        writableArray.pushArray(writableArrayCreateArray);
    }

    public final void addMap(Function1 builder) {
        kotlin.jvm.internal.m.f(builder, "builder");
        WritableArray writableArray = this.array;
        WritableMap writableMapCreateMap = Arguments.createMap();
        builder.d(new ReadableMapBuilder(writableMapCreateMap));
        writableArray.pushMap(writableMapCreateMap);
    }

    public final void addNull() {
        this.array.pushNull();
    }

    public final void add(int i6) {
        this.array.pushInt(i6);
    }

    public final void add(boolean z6) {
        this.array.pushBoolean(z6);
    }

    public final void add(double d6) {
        this.array.pushDouble(d6);
    }

    public final void add(long j6) {
        this.array.pushDouble(j6);
    }

    public final void add(ReadableMap value) {
        kotlin.jvm.internal.m.f(value, "value");
        this.array.pushMap(value);
    }

    public final void add(ReadableArray value) {
        kotlin.jvm.internal.m.f(value, "value");
        this.array.pushArray(value);
    }
}
