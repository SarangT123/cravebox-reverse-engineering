package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class LengthPercentage {
    public static final Companion Companion = new Companion(null);
    private final LengthPercentageType type;
    private final float value;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.String.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ LengthPercentage setFromDynamic$default(Companion companion, Dynamic dynamic, boolean z6, int i6, Object obj) {
            if ((i6 & 2) != 0) {
                z6 = false;
            }
            return companion.setFromDynamic(dynamic, z6);
        }

        public final LengthPercentage setFromDynamic(Dynamic dynamic, boolean z6) throws NumberFormatException {
            kotlin.jvm.internal.m.f(dynamic, "dynamic");
            int i6 = WhenMappings.$EnumSwitchMapping$0[dynamic.getType().ordinal()];
            if (i6 == 1) {
                double dAsDouble = dynamic.asDouble();
                if (dAsDouble >= 0.0d || z6) {
                    return new LengthPercentage((float) dAsDouble, LengthPercentageType.POINT);
                }
                return null;
            }
            if (i6 != 2) {
                AbstractC1855a.I("ReactNative", "Unsupported type for radius property: " + dynamic.getType());
                return null;
            }
            String strAsString = dynamic.asString();
            if (strAsString == null || !AbstractC1715h.v(strAsString, "%", false, 2, null)) {
                AbstractC1855a.I("ReactNative", "Invalid string value: " + strAsString);
                return null;
            }
            try {
                String strSubstring = strAsString.substring(0, strAsString.length() - 1);
                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                float f6 = Float.parseFloat(strSubstring);
                if (f6 >= 0.0f || z6) {
                    return new LengthPercentage(f6, LengthPercentageType.PERCENT);
                }
                return null;
            } catch (NumberFormatException unused) {
                AbstractC1855a.I("ReactNative", "Invalid percentage format: " + strAsString);
                return null;
            }
        }

        private Companion() {
        }
    }

    public LengthPercentage(float f6, LengthPercentageType type) {
        kotlin.jvm.internal.m.f(type, "type");
        this.value = f6;
        this.type = type;
    }

    private final float component1() {
        return this.value;
    }

    public static /* synthetic */ LengthPercentage copy$default(LengthPercentage lengthPercentage, float f6, LengthPercentageType lengthPercentageType, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = lengthPercentage.value;
        }
        if ((i6 & 2) != 0) {
            lengthPercentageType = lengthPercentage.type;
        }
        return lengthPercentage.copy(f6, lengthPercentageType);
    }

    public static final LengthPercentage setFromDynamic(Dynamic dynamic, boolean z6) {
        return Companion.setFromDynamic(dynamic, z6);
    }

    public final LengthPercentageType component2() {
        return this.type;
    }

    public final LengthPercentage copy(float f6, LengthPercentageType type) {
        kotlin.jvm.internal.m.f(type, "type");
        return new LengthPercentage(f6, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LengthPercentage)) {
            return false;
        }
        LengthPercentage lengthPercentage = (LengthPercentage) obj;
        return Float.compare(this.value, lengthPercentage.value) == 0 && this.type == lengthPercentage.type;
    }

    public final LengthPercentageType getType() {
        return this.type;
    }

    public int hashCode() {
        return (Float.hashCode(this.value) * 31) + this.type.hashCode();
    }

    public final float resolve(float f6) {
        return this.type == LengthPercentageType.PERCENT ? (this.value / 100) * f6 : this.value;
    }

    public String toString() {
        return "LengthPercentage(value=" + this.value + ", type=" + this.type + ")";
    }

    public LengthPercentage() {
        this(0.0f, LengthPercentageType.POINT);
    }
}
