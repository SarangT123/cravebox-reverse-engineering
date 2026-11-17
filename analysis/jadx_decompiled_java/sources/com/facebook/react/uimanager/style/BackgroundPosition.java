package com.facebook.react.uimanager.style;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BackgroundPosition {
    public static final Companion Companion = new Companion(null);
    private final LengthPercentage bottom;
    private final LengthPercentage left;
    private final LengthPercentage right;
    private final LengthPercentage top;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BackgroundPosition parse(ReadableMap readableMap) throws NumberFormatException {
            LengthPercentage fromDynamic = null;
            if (readableMap == null) {
                return null;
            }
            LengthPercentage fromDynamic2 = (!readableMap.hasKey(ViewProps.TOP) || readableMap.getType(ViewProps.TOP) == ReadableType.Null) ? null : LengthPercentage.Companion.setFromDynamic(readableMap.getDynamic(ViewProps.TOP), true);
            LengthPercentage fromDynamic3 = (!readableMap.hasKey(ViewProps.LEFT) || readableMap.getType(ViewProps.LEFT) == ReadableType.Null) ? null : LengthPercentage.Companion.setFromDynamic(readableMap.getDynamic(ViewProps.LEFT), true);
            LengthPercentage fromDynamic4 = (!readableMap.hasKey(ViewProps.RIGHT) || readableMap.getType(ViewProps.RIGHT) == ReadableType.Null) ? null : LengthPercentage.Companion.setFromDynamic(readableMap.getDynamic(ViewProps.RIGHT), true);
            if (readableMap.hasKey(ViewProps.BOTTOM) && readableMap.getType(ViewProps.BOTTOM) != ReadableType.Null) {
                fromDynamic = LengthPercentage.Companion.setFromDynamic(readableMap.getDynamic(ViewProps.BOTTOM), true);
            }
            return new BackgroundPosition(fromDynamic2, fromDynamic3, fromDynamic4, fromDynamic);
        }

        private Companion() {
        }
    }

    public BackgroundPosition(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4) {
        this.top = lengthPercentage;
        this.left = lengthPercentage2;
        this.right = lengthPercentage3;
        this.bottom = lengthPercentage4;
    }

    public final LengthPercentage getBottom() {
        return this.bottom;
    }

    public final LengthPercentage getLeft() {
        return this.left;
    }

    public final LengthPercentage getRight() {
        return this.right;
    }

    public final LengthPercentage getTop() {
        return this.top;
    }
}
