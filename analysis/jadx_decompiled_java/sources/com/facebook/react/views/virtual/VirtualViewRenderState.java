package com.facebook.react.views.virtual;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VirtualViewRenderState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VirtualViewRenderState[] $VALUES;
    private final int value;
    public static final VirtualViewRenderState Unknown = new VirtualViewRenderState("Unknown", 0, 0);
    public static final VirtualViewRenderState Rendered = new VirtualViewRenderState("Rendered", 1, 1);
    public static final VirtualViewRenderState None = new VirtualViewRenderState("None", 2, 2);

    private static final /* synthetic */ VirtualViewRenderState[] $values() {
        return new VirtualViewRenderState[]{Unknown, Rendered, None};
    }

    static {
        VirtualViewRenderState[] virtualViewRenderStateArr$values = $values();
        $VALUES = virtualViewRenderStateArr$values;
        $ENTRIES = a.a(virtualViewRenderStateArr$values);
    }

    private VirtualViewRenderState(String str, int i6, int i7) {
        this.value = i7;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static VirtualViewRenderState valueOf(String str) {
        return (VirtualViewRenderState) Enum.valueOf(VirtualViewRenderState.class, str);
    }

    public static VirtualViewRenderState[] values() {
        return (VirtualViewRenderState[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
