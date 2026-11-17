package com.facebook.react.common.annotations.internal;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LegacyArchitectureLogLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LegacyArchitectureLogLevel[] $VALUES;
    public static final LegacyArchitectureLogLevel WARNING = new LegacyArchitectureLogLevel("WARNING", 0);
    public static final LegacyArchitectureLogLevel ERROR = new LegacyArchitectureLogLevel("ERROR", 1);

    private static final /* synthetic */ LegacyArchitectureLogLevel[] $values() {
        return new LegacyArchitectureLogLevel[]{WARNING, ERROR};
    }

    static {
        LegacyArchitectureLogLevel[] legacyArchitectureLogLevelArr$values = $values();
        $VALUES = legacyArchitectureLogLevelArr$values;
        $ENTRIES = a.a(legacyArchitectureLogLevelArr$values);
    }

    private LegacyArchitectureLogLevel(String str, int i6) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LegacyArchitectureLogLevel valueOf(String str) {
        return (LegacyArchitectureLogLevel) Enum.valueOf(LegacyArchitectureLogLevel.class, str);
    }

    public static LegacyArchitectureLogLevel[] values() {
        return (LegacyArchitectureLogLevel[]) $VALUES.clone();
    }
}
