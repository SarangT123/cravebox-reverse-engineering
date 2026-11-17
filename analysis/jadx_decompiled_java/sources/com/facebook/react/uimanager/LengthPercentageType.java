package com.facebook.react.uimanager;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LengthPercentageType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LengthPercentageType[] $VALUES;
    public static final LengthPercentageType POINT = new LengthPercentageType("POINT", 0);
    public static final LengthPercentageType PERCENT = new LengthPercentageType("PERCENT", 1);

    private static final /* synthetic */ LengthPercentageType[] $values() {
        return new LengthPercentageType[]{POINT, PERCENT};
    }

    static {
        LengthPercentageType[] lengthPercentageTypeArr$values = $values();
        $VALUES = lengthPercentageTypeArr$values;
        $ENTRIES = Z4.a.a(lengthPercentageTypeArr$values);
    }

    private LengthPercentageType(String str, int i6) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static LengthPercentageType valueOf(String str) {
        return (LengthPercentageType) Enum.valueOf(LengthPercentageType.class, str);
    }

    public static LengthPercentageType[] values() {
        return (LengthPercentageType[]) $VALUES.clone();
    }
}
