package com.facebook.react.uimanager;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class NativeKind {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NativeKind[] $VALUES;
    public static final NativeKind PARENT = new NativeKind("PARENT", 0);
    public static final NativeKind LEAF = new NativeKind("LEAF", 1);
    public static final NativeKind NONE = new NativeKind("NONE", 2);

    private static final /* synthetic */ NativeKind[] $values() {
        return new NativeKind[]{PARENT, LEAF, NONE};
    }

    static {
        NativeKind[] nativeKindArr$values = $values();
        $VALUES = nativeKindArr$values;
        $ENTRIES = Z4.a.a(nativeKindArr$values);
    }

    private NativeKind(String str, int i6) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static NativeKind valueOf(String str) {
        return (NativeKind) Enum.valueOf(NativeKind.class, str);
    }

    public static NativeKind[] values() {
        return (NativeKind[]) $VALUES.clone();
    }
}
