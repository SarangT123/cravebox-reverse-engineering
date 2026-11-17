package com.facebook.react.bridge;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReadableArrayBuilderKt {
    public static final ReadableArray buildReadableArray(Function1 builder) {
        kotlin.jvm.internal.m.f(builder, "builder");
        WritableArray writableArrayCreateArray = Arguments.createArray();
        builder.d(new ReadableArrayBuilder(writableArrayCreateArray));
        return writableArrayCreateArray;
    }
}
