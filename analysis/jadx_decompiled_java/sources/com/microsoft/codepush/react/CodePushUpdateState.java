package com.microsoft.codepush.react;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum CodePushUpdateState {
    RUNNING(0),
    PENDING(1),
    LATEST(2);

    private final int value;

    CodePushUpdateState(int i6) {
        this.value = i6;
    }

    public int getValue() {
        return this.value;
    }
}
