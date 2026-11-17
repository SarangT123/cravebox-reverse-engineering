package com.facebook.react.uimanager.style;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BackgroundRepeatKeyword {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BackgroundRepeatKeyword[] $VALUES;
    public static final BackgroundRepeatKeyword Repeat = new BackgroundRepeatKeyword("Repeat", 0);
    public static final BackgroundRepeatKeyword Space = new BackgroundRepeatKeyword("Space", 1);
    public static final BackgroundRepeatKeyword Round = new BackgroundRepeatKeyword("Round", 2);
    public static final BackgroundRepeatKeyword NoRepeat = new BackgroundRepeatKeyword("NoRepeat", 3);

    private static final /* synthetic */ BackgroundRepeatKeyword[] $values() {
        return new BackgroundRepeatKeyword[]{Repeat, Space, Round, NoRepeat};
    }

    static {
        BackgroundRepeatKeyword[] backgroundRepeatKeywordArr$values = $values();
        $VALUES = backgroundRepeatKeywordArr$values;
        $ENTRIES = a.a(backgroundRepeatKeywordArr$values);
    }

    private BackgroundRepeatKeyword(String str, int i6) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BackgroundRepeatKeyword valueOf(String str) {
        return (BackgroundRepeatKeyword) Enum.valueOf(BackgroundRepeatKeyword.class, str);
    }

    public static BackgroundRepeatKeyword[] values() {
        return (BackgroundRepeatKeyword[]) $VALUES.clone();
    }
}
