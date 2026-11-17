package com.facebook.react.bridge;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class JSApplicationIllegalArgumentException extends JSApplicationCausedNativeException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSApplicationIllegalArgumentException(String detailMessage) {
        super(detailMessage);
        kotlin.jvm.internal.m.f(detailMessage, "detailMessage");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JSApplicationIllegalArgumentException(String detailMessage, Throwable t6) {
        super(detailMessage, t6);
        kotlin.jvm.internal.m.f(detailMessage, "detailMessage");
        kotlin.jvm.internal.m.f(t6, "t");
    }
}
