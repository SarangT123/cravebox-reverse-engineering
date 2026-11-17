package com.facebook.react.common;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LifecycleState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LifecycleState[] $VALUES;
    public static final LifecycleState BEFORE_CREATE = new LifecycleState("BEFORE_CREATE", 0);
    public static final LifecycleState BEFORE_RESUME = new LifecycleState("BEFORE_RESUME", 1);
    public static final LifecycleState RESUMED = new LifecycleState("RESUMED", 2);

    private static final /* synthetic */ LifecycleState[] $values() {
        return new LifecycleState[]{BEFORE_CREATE, BEFORE_RESUME, RESUMED};
    }

    static {
        LifecycleState[] lifecycleStateArr$values = $values();
        $VALUES = lifecycleStateArr$values;
        $ENTRIES = a.a(lifecycleStateArr$values);
    }

    private LifecycleState(String str, int i6) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LifecycleState valueOf(String str) {
        return (LifecycleState) Enum.valueOf(LifecycleState.class, str);
    }

    public static LifecycleState[] values() {
        return (LifecycleState[]) $VALUES.clone();
    }
}
