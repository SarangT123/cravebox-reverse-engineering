package com.facebook.react.runtime;

import kotlin.jvm.internal.DefaultConstructorMarker;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactHostStateTracker {
    private static final Companion Companion = new Companion(null);
    private static final String TAG = "BridgelessReact";
    private final int id;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ReactHostStateTracker(int i6) {
        this.id = i6;
    }

    public static /* synthetic */ void enterState$default(ReactHostStateTracker reactHostStateTracker, String str, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = null;
        }
        reactHostStateTracker.enterState(str, str2);
    }

    public final void enterState(String method, String str) {
        kotlin.jvm.internal.m.f(method, "method");
        if (str == null) {
            AbstractC1855a.K(TAG, "ReactHost{%d}.%s", Integer.valueOf(this.id), method);
        } else {
            AbstractC1855a.K(TAG, "ReactHost{%d}.%s: %s", Integer.valueOf(this.id), method, str);
        }
    }
}
