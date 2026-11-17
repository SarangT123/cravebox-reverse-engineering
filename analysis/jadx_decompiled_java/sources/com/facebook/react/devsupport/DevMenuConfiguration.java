package com.facebook.react.devsupport;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DevMenuConfiguration {
    private final boolean devMenuEnabled;
    private final boolean keyboardShortcutsEnabled;
    private final boolean shakeGestureEnabled;

    public DevMenuConfiguration() {
        this(false, false, false, 7, null);
    }

    public final boolean getDevMenuEnabled() {
        return this.devMenuEnabled;
    }

    public final boolean getKeyboardShortcutsEnabled() {
        return this.keyboardShortcutsEnabled;
    }

    public final boolean getShakeGestureEnabled() {
        return this.shakeGestureEnabled;
    }

    public DevMenuConfiguration(boolean z6, boolean z7, boolean z8) {
        this.devMenuEnabled = z6;
        this.shakeGestureEnabled = z7;
        this.keyboardShortcutsEnabled = z8;
    }

    public /* synthetic */ DevMenuConfiguration(boolean z6, boolean z7, boolean z8, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? false : z6, (i6 & 2) != 0 ? true : z7, (i6 & 4) != 0 ? true : z8);
    }
}
