package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface ViewManagerDelegate<T extends View> {
    /* synthetic */ void kotlinCompat$receiveCommand(View view, String str, ReadableArray readableArray);

    /* synthetic */ default void kotlinCompat$receiveCommandNullableArgs(View view, String commandName, ReadableArray readableArray) {
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(commandName, "commandName");
        if (readableArray == null) {
            throw new IllegalStateException("Required value was null.");
        }
        kotlinCompat$receiveCommand(view, commandName, readableArray);
    }

    /* synthetic */ void kotlinCompat$setProperty(View view, String str, Object obj);

    default void receiveCommand(T view, String str, ReadableArray readableArray) {
        kotlin.jvm.internal.m.f(view, "view");
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (readableArray == null) {
            throw new IllegalStateException("Required value was null.");
        }
        kotlinCompat$receiveCommand(view, str, readableArray);
    }

    default void setProperty(T view, String str, Object obj) {
        kotlin.jvm.internal.m.f(view, "view");
        if (str == null) {
            throw new IllegalStateException("Required value was null.");
        }
        kotlinCompat$setProperty(view, str, obj);
    }
}
