package com.facebook.react.views.virtual;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class VirtualViewMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ VirtualViewMode[] $VALUES;
    private final int value;
    public static final VirtualViewMode Visible = new VirtualViewMode("Visible", 0, 0);
    public static final VirtualViewMode Prerender = new VirtualViewMode("Prerender", 1, 1);
    public static final VirtualViewMode Hidden = new VirtualViewMode("Hidden", 2, 2);

    private static final /* synthetic */ VirtualViewMode[] $values() {
        return new VirtualViewMode[]{Visible, Prerender, Hidden};
    }

    static {
        VirtualViewMode[] virtualViewModeArr$values = $values();
        $VALUES = virtualViewModeArr$values;
        $ENTRIES = a.a(virtualViewModeArr$values);
    }

    private VirtualViewMode(String str, int i6, int i7) {
        this.value = i7;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static VirtualViewMode valueOf(String str) {
        return (VirtualViewMode) Enum.valueOf(VirtualViewMode.class, str);
    }

    public static VirtualViewMode[] values() {
        return (VirtualViewMode[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
