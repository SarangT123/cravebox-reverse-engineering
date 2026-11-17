package com.facebook.react.common;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReleaseLevel {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ReleaseLevel[] $VALUES;
    public static final ReleaseLevel EXPERIMENTAL = new ReleaseLevel("EXPERIMENTAL", 0);
    public static final ReleaseLevel CANARY = new ReleaseLevel("CANARY", 1);
    public static final ReleaseLevel STABLE = new ReleaseLevel("STABLE", 2);

    private static final /* synthetic */ ReleaseLevel[] $values() {
        return new ReleaseLevel[]{EXPERIMENTAL, CANARY, STABLE};
    }

    static {
        ReleaseLevel[] releaseLevelArr$values = $values();
        $VALUES = releaseLevelArr$values;
        $ENTRIES = a.a(releaseLevelArr$values);
    }

    private ReleaseLevel(String str, int i6) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static ReleaseLevel valueOf(String str) {
        return (ReleaseLevel) Enum.valueOf(ReleaseLevel.class, str);
    }

    public static ReleaseLevel[] values() {
        return (ReleaseLevel[]) $VALUES.clone();
    }
}
