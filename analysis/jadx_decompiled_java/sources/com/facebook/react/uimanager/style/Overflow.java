package com.facebook.react.uimanager.style;

import Z4.a;
import com.facebook.react.uimanager.ViewProps;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Overflow {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Overflow[] $VALUES;
    public static final Companion Companion;
    public static final Overflow VISIBLE = new Overflow("VISIBLE", 0);
    public static final Overflow HIDDEN = new Overflow("HIDDEN", 1);
    public static final Overflow SCROLL = new Overflow("SCROLL", 2);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Overflow fromString(String overflow) {
            m.f(overflow, "overflow");
            String lowerCase = overflow.toLowerCase(Locale.ROOT);
            m.e(lowerCase, "toLowerCase(...)");
            int iHashCode = lowerCase.hashCode();
            if (iHashCode == -1217487446) {
                if (lowerCase.equals(ViewProps.HIDDEN)) {
                    return Overflow.HIDDEN;
                }
                return null;
            }
            if (iHashCode == -907680051) {
                if (lowerCase.equals(ViewProps.SCROLL)) {
                    return Overflow.SCROLL;
                }
                return null;
            }
            if (iHashCode == 466743410 && lowerCase.equals(ViewProps.VISIBLE)) {
                return Overflow.VISIBLE;
            }
            return null;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ Overflow[] $values() {
        return new Overflow[]{VISIBLE, HIDDEN, SCROLL};
    }

    static {
        Overflow[] overflowArr$values = $values();
        $VALUES = overflowArr$values;
        $ENTRIES = a.a(overflowArr$values);
        Companion = new Companion(null);
    }

    private Overflow(String str, int i6) {
    }

    public static final Overflow fromString(String str) {
        return Companion.fromString(str);
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static Overflow valueOf(String str) {
        return (Overflow) Enum.valueOf(Overflow.class, str);
    }

    public static Overflow[] values() {
        return (Overflow[]) $VALUES.clone();
    }
}
