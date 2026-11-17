package com.facebook.react.bridge;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReadableMapBuilderKt {
    public static final ReadableMap buildReadableMap(Function1 builder) {
        kotlin.jvm.internal.m.f(builder, "builder");
        WritableMap writableMapCreateMap = Arguments.createMap();
        builder.d(new ReadableMapBuilder(writableMapCreateMap));
        return writableMapCreateMap;
    }
}
