package com.facebook.react.bridge;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReadableMapBuilder {
    private final WritableMap map;

    public ReadableMapBuilder(WritableMap map) {
        kotlin.jvm.internal.m.f(map, "map");
        this.map = map;
    }

    public final void put(String key, String str) {
        kotlin.jvm.internal.m.f(key, "key");
        this.map.putString(key, str);
    }

    public final void putArray(String key, Function1 builder) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(builder, "builder");
        WritableMap writableMap = this.map;
        WritableArray writableArrayCreateArray = Arguments.createArray();
        builder.d(new ReadableArrayBuilder(writableArrayCreateArray));
        writableMap.putArray(key, writableArrayCreateArray);
    }

    public final void putMap(String key, Function1 builder) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(builder, "builder");
        WritableMap writableMap = this.map;
        WritableMap writableMapCreateMap = Arguments.createMap();
        builder.d(new ReadableMapBuilder(writableMapCreateMap));
        writableMap.putMap(key, writableMapCreateMap);
    }

    public final void putNull(String key) {
        kotlin.jvm.internal.m.f(key, "key");
        this.map.putNull(key);
    }

    public final void put(String key, int i6) {
        kotlin.jvm.internal.m.f(key, "key");
        this.map.putInt(key, i6);
    }

    public final void put(String key, boolean z6) {
        kotlin.jvm.internal.m.f(key, "key");
        this.map.putBoolean(key, z6);
    }

    public final void put(String key, double d6) {
        kotlin.jvm.internal.m.f(key, "key");
        this.map.putDouble(key, d6);
    }

    public final void put(String key, long j6) {
        kotlin.jvm.internal.m.f(key, "key");
        this.map.putDouble(key, j6);
    }

    public final void put(String key, ReadableMap value) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(value, "value");
        this.map.putMap(key, value);
    }

    public final void put(String key, ReadableArray value) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(value, "value");
        this.map.putArray(key, value);
    }
}
