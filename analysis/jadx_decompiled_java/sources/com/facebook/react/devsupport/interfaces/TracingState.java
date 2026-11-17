package com.facebook.react.devsupport.interfaces;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TracingState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TracingState[] $VALUES;
    public static final TracingState DISABLED = new TracingState("DISABLED", 0);
    public static final TracingState ENABLEDINBACKGROUNDMODE = new TracingState("ENABLEDINBACKGROUNDMODE", 1);
    public static final TracingState ENABLEDINCDPMODE = new TracingState("ENABLEDINCDPMODE", 2);

    private static final /* synthetic */ TracingState[] $values() {
        return new TracingState[]{DISABLED, ENABLEDINBACKGROUNDMODE, ENABLEDINCDPMODE};
    }

    static {
        TracingState[] tracingStateArr$values = $values();
        $VALUES = tracingStateArr$values;
        $ENTRIES = a.a(tracingStateArr$values);
    }

    private TracingState(String str, int i6) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TracingState valueOf(String str) {
        return (TracingState) Enum.valueOf(TracingState.class, str);
    }

    public static TracingState[] values() {
        return (TracingState[]) $VALUES.clone();
    }
}
