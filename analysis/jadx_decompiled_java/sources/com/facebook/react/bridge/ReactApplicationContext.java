package com.facebook.react.bridge;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class ReactApplicationContext extends ReactContext {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactApplicationContext(Context context) {
        super(context.getApplicationContext());
        kotlin.jvm.internal.m.f(context, "context");
    }
}
