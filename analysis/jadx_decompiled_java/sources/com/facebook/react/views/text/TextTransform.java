package com.facebook.react.views.text;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TextTransform {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TextTransform[] $VALUES;
    public static final Companion Companion;
    public static final TextTransform NONE = new TextTransform("NONE", 0);
    public static final TextTransform UPPERCASE = new TextTransform("UPPERCASE", 1);
    public static final TextTransform LOWERCASE = new TextTransform("LOWERCASE", 2);
    public static final TextTransform CAPITALIZE = new TextTransform("CAPITALIZE", 3);
    public static final TextTransform UNSET = new TextTransform("UNSET", 4);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String apply(String text, TextTransform textTransform) {
            m.f(text, "text");
            return TextTransformKt.applyTextTransform(text, textTransform);
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ TextTransform[] $values() {
        return new TextTransform[]{NONE, UPPERCASE, LOWERCASE, CAPITALIZE, UNSET};
    }

    static {
        TextTransform[] textTransformArr$values = $values();
        $VALUES = textTransformArr$values;
        $ENTRIES = Z4.a.a(textTransformArr$values);
        Companion = new Companion(null);
    }

    private TextTransform(String str, int i6) {
    }

    public static final String apply(String str, TextTransform textTransform) {
        return Companion.apply(str, textTransform);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static TextTransform valueOf(String str) {
        return (TextTransform) Enum.valueOf(TextTransform.class, str);
    }

    public static TextTransform[] values() {
        return (TextTransform[]) $VALUES.clone();
    }
}
