package com.facebook.react.uimanager.style;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BoxShadow {
    public static final Companion Companion = new Companion(null);
    private final Float blurRadius;
    private final Integer color;
    private final Boolean inset;
    private final float offsetX;
    private final float offsetY;
    private final Float spreadDistance;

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
                    iArr[ReadableType.Map.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BoxShadow parse(ReadableMap readableMap, Context context) {
            Integer num;
            Integer numValueOf;
            m.f(context, "context");
            if (readableMap == null || !readableMap.hasKey("offsetX") || !readableMap.hasKey("offsetY")) {
                return null;
            }
            float f6 = (float) readableMap.getDouble("offsetX");
            float f7 = (float) readableMap.getDouble("offsetY");
            if (readableMap.hasKey(ViewProps.COLOR)) {
                ReadableType type = readableMap.getType(ViewProps.COLOR);
                int i6 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i6 == 1) {
                    numValueOf = Integer.valueOf(readableMap.getInt(ViewProps.COLOR));
                } else {
                    if (i6 != 2) {
                        throw new JSApplicationCausedNativeException("Unsupported color type " + type);
                    }
                    numValueOf = ColorPropConverter.getColor(readableMap.getMap(ViewProps.COLOR), context);
                }
                num = numValueOf;
            } else {
                num = null;
            }
            return new BoxShadow(f6, f7, num, readableMap.hasKey("blurRadius") ? Float.valueOf((float) readableMap.getDouble("blurRadius")) : null, readableMap.hasKey("spreadDistance") ? Float.valueOf((float) readableMap.getDouble("spreadDistance")) : null, readableMap.hasKey("inset") ? Boolean.valueOf(readableMap.getBoolean("inset")) : null);
        }

        private Companion() {
        }
    }

    public BoxShadow(float f6, float f7, Integer num, Float f8, Float f9, Boolean bool) {
        this.offsetX = f6;
        this.offsetY = f7;
        this.color = num;
        this.blurRadius = f8;
        this.spreadDistance = f9;
        this.inset = bool;
    }

    public static /* synthetic */ BoxShadow copy$default(BoxShadow boxShadow, float f6, float f7, Integer num, Float f8, Float f9, Boolean bool, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            f6 = boxShadow.offsetX;
        }
        if ((i6 & 2) != 0) {
            f7 = boxShadow.offsetY;
        }
        if ((i6 & 4) != 0) {
            num = boxShadow.color;
        }
        if ((i6 & 8) != 0) {
            f8 = boxShadow.blurRadius;
        }
        if ((i6 & 16) != 0) {
            f9 = boxShadow.spreadDistance;
        }
        if ((i6 & 32) != 0) {
            bool = boxShadow.inset;
        }
        Float f10 = f9;
        Boolean bool2 = bool;
        return boxShadow.copy(f6, f7, num, f8, f10, bool2);
    }

    public static final BoxShadow parse(ReadableMap readableMap, Context context) {
        return Companion.parse(readableMap, context);
    }

    public final float component1() {
        return this.offsetX;
    }

    public final float component2() {
        return this.offsetY;
    }

    public final Integer component3() {
        return this.color;
    }

    public final Float component4() {
        return this.blurRadius;
    }

    public final Float component5() {
        return this.spreadDistance;
    }

    public final Boolean component6() {
        return this.inset;
    }

    public final BoxShadow copy(float f6, float f7, Integer num, Float f8, Float f9, Boolean bool) {
        return new BoxShadow(f6, f7, num, f8, f9, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxShadow)) {
            return false;
        }
        BoxShadow boxShadow = (BoxShadow) obj;
        return Float.compare(this.offsetX, boxShadow.offsetX) == 0 && Float.compare(this.offsetY, boxShadow.offsetY) == 0 && m.b(this.color, boxShadow.color) && m.b(this.blurRadius, boxShadow.blurRadius) && m.b(this.spreadDistance, boxShadow.spreadDistance) && m.b(this.inset, boxShadow.inset);
    }

    public final Float getBlurRadius() {
        return this.blurRadius;
    }

    public final Integer getColor() {
        return this.color;
    }

    public final Boolean getInset() {
        return this.inset;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final Float getSpreadDistance() {
        return this.spreadDistance;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.offsetX) * 31) + Float.hashCode(this.offsetY)) * 31;
        Integer num = this.color;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f6 = this.blurRadius;
        int iHashCode3 = (iHashCode2 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.spreadDistance;
        int iHashCode4 = (iHashCode3 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Boolean bool = this.inset;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BoxShadow(offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", color=" + this.color + ", blurRadius=" + this.blurRadius + ", spreadDistance=" + this.spreadDistance + ", inset=" + this.inset + ")";
    }

    public /* synthetic */ BoxShadow(float f6, float f7, Integer num, Float f8, Float f9, Boolean bool, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(f6, f7, (i6 & 4) != 0 ? null : num, (i6 & 8) != 0 ? null : f8, (i6 & 16) != 0 ? null : f9, (i6 & 32) != 0 ? null : bool);
    }
}
