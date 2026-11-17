package com.facebook.react.uimanager.style;

import Z4.a;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class OutlineStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OutlineStyle[] $VALUES;
    public static final Companion Companion;
    public static final OutlineStyle SOLID = new OutlineStyle("SOLID", 0);
    public static final OutlineStyle DASHED = new OutlineStyle("DASHED", 1);
    public static final OutlineStyle DOTTED = new OutlineStyle("DOTTED", 2);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OutlineStyle fromString(String outlineStyle) {
            m.f(outlineStyle, "outlineStyle");
            String lowerCase = outlineStyle.toLowerCase(Locale.ROOT);
            m.e(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -1338941519) {
                if (lowerCase.equals("dashed")) {
                    return OutlineStyle.DASHED;
                }
                return null;
            }
            if (iHashCode == -1325970902) {
                if (lowerCase.equals("dotted")) {
                    return OutlineStyle.DOTTED;
                }
                return null;
            }
            if (iHashCode == 109618859 && lowerCase.equals("solid")) {
                return OutlineStyle.SOLID;
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ OutlineStyle[] $values() {
        return new OutlineStyle[]{SOLID, DASHED, DOTTED};
    }

    static {
        OutlineStyle[] outlineStyleArr$values = $values();
        $VALUES = outlineStyleArr$values;
        $ENTRIES = a.a(outlineStyleArr$values);
        Companion = new Companion(null);
    }

    private OutlineStyle(String str, int i6) {
    }

    public static final OutlineStyle fromString(String str) {
        return Companion.fromString(str);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static OutlineStyle valueOf(String str) {
        return (OutlineStyle) Enum.valueOf(OutlineStyle.class, str);
    }

    public static OutlineStyle[] values() {
        return (OutlineStyle[]) $VALUES.clone();
    }
}
