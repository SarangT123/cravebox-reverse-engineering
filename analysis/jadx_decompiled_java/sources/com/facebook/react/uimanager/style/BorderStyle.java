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
public final class BorderStyle {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ BorderStyle[] $VALUES;
    public static final Companion Companion;
    public static final BorderStyle SOLID = new BorderStyle("SOLID", 0);
    public static final BorderStyle DASHED = new BorderStyle("DASHED", 1);
    public static final BorderStyle DOTTED = new BorderStyle("DOTTED", 2);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BorderStyle fromString(String borderStyle) {
            m.f(borderStyle, "borderStyle");
            String lowerCase = borderStyle.toLowerCase(Locale.ROOT);
            m.e(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -1338941519) {
                if (lowerCase.equals("dashed")) {
                    return BorderStyle.DASHED;
                }
                return null;
            }
            if (iHashCode == -1325970902) {
                if (lowerCase.equals("dotted")) {
                    return BorderStyle.DOTTED;
                }
                return null;
            }
            if (iHashCode == 109618859 && lowerCase.equals("solid")) {
                return BorderStyle.SOLID;
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ BorderStyle[] $values() {
        return new BorderStyle[]{SOLID, DASHED, DOTTED};
    }

    static {
        BorderStyle[] borderStyleArr$values = $values();
        $VALUES = borderStyleArr$values;
        $ENTRIES = a.a(borderStyleArr$values);
        Companion = new Companion(null);
    }

    private BorderStyle(String str, int i6) {
    }

    public static final BorderStyle fromString(String str) {
        return Companion.fromString(str);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static BorderStyle valueOf(String str) {
        return (BorderStyle) Enum.valueOf(BorderStyle.class, str);
    }

    public static BorderStyle[] values() {
        return (BorderStyle[]) $VALUES.clone();
    }
}
