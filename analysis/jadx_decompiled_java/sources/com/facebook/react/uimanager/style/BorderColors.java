package com.facebook.react.uimanager.style;

import android.content.Context;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BorderColors {
    private final Integer[] edgeColors;

    private /* synthetic */ BorderColors(Integer[] numArr) {
        this.edgeColors = numArr;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BorderColors m7boximpl(Integer[] numArr) {
        return new BorderColors(numArr);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static Integer[] m8constructorimpl(Integer[] edgeColors) {
        m.f(edgeColors, "edgeColors");
        return edgeColors;
    }

    /* renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ Integer[] m9constructorimpl$default(Integer[] numArr, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i6 & 1) != 0) {
            numArr = new Integer[LogicalEdge.values().length];
        }
        return m8constructorimpl(numArr);
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m10equalsimpl(Integer[] numArr, Object obj) {
        return (obj instanceof BorderColors) && m.b(numArr, ((BorderColors) obj).m15unboximpl());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m11equalsimpl0(Integer[] numArr, Integer[] numArr2) {
        return m.b(numArr, numArr2);
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m12hashCodeimpl(Integer[] numArr) {
        return Arrays.hashCode(numArr);
    }

    /* renamed from: resolve-impl, reason: not valid java name */
    public static final ColorEdges m13resolveimpl(Integer[] numArr, int i6, Context context) {
        m.f(context, "context");
        int iIntValue = -16777216;
        if (i6 == 0) {
            Integer num = numArr[LogicalEdge.START.ordinal()];
            int iIntValue2 = (num == null && (num = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num.intValue();
            Integer num2 = numArr[LogicalEdge.BLOCK_START.ordinal()];
            int iIntValue3 = (num2 == null && (num2 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num2 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num2 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num2 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num2.intValue();
            Integer num3 = numArr[LogicalEdge.END.ordinal()];
            int iIntValue4 = (num3 == null && (num3 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num3 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num3 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num3.intValue();
            Integer num4 = numArr[LogicalEdge.BLOCK_END.ordinal()];
            if (num4 == null && (num4 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num4 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num4 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                Integer num5 = numArr[LogicalEdge.ALL.ordinal()];
                if (num5 != null) {
                    iIntValue = num5.intValue();
                }
            } else {
                iIntValue = num4.intValue();
            }
            return new ColorEdges(iIntValue2, iIntValue3, iIntValue4, iIntValue);
        }
        if (i6 != 1) {
            throw new IllegalArgumentException("Expected resolved layout direction");
        }
        if (I18nUtil.Companion.getInstance().doLeftAndRightSwapInRTL(context)) {
            Integer num6 = numArr[LogicalEdge.END.ordinal()];
            int iIntValue5 = (num6 == null && (num6 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num6 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num6 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num6.intValue();
            Integer num7 = numArr[LogicalEdge.BLOCK_START.ordinal()];
            int iIntValue6 = (num7 == null && (num7 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num7 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num7 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num7 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num7.intValue();
            Integer num8 = numArr[LogicalEdge.START.ordinal()];
            int iIntValue7 = (num8 == null && (num8 = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num8 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num8 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num8.intValue();
            Integer num9 = numArr[LogicalEdge.BLOCK_END.ordinal()];
            if (num9 == null && (num9 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num9 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num9 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                Integer num10 = numArr[LogicalEdge.ALL.ordinal()];
                if (num10 != null) {
                    iIntValue = num10.intValue();
                }
            } else {
                iIntValue = num9.intValue();
            }
            return new ColorEdges(iIntValue5, iIntValue6, iIntValue7, iIntValue);
        }
        Integer num11 = numArr[LogicalEdge.END.ordinal()];
        int iIntValue8 = (num11 == null && (num11 = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num11 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num11 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num11.intValue();
        Integer num12 = numArr[LogicalEdge.BLOCK_START.ordinal()];
        int iIntValue9 = (num12 == null && (num12 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num12 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num12 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num12 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num12.intValue();
        Integer num13 = numArr[LogicalEdge.START.ordinal()];
        int iIntValue10 = (num13 == null && (num13 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num13 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num13 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num13.intValue();
        Integer num14 = numArr[LogicalEdge.BLOCK_END.ordinal()];
        if (num14 == null && (num14 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num14 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num14 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
            Integer num15 = numArr[LogicalEdge.ALL.ordinal()];
            if (num15 != null) {
                iIntValue = num15.intValue();
            }
        } else {
            iIntValue = num14.intValue();
        }
        return new ColorEdges(iIntValue8, iIntValue9, iIntValue10, iIntValue);
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m14toStringimpl(Integer[] numArr) {
        return "BorderColors(edgeColors=" + Arrays.toString(numArr) + ")";
    }

    public boolean equals(Object obj) {
        return m10equalsimpl(this.edgeColors, obj);
    }

    public final Integer[] getEdgeColors() {
        return this.edgeColors;
    }

    public int hashCode() {
        return m12hashCodeimpl(this.edgeColors);
    }

    public String toString() {
        return m14toStringimpl(this.edgeColors);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Integer[] m15unboximpl() {
        return this.edgeColors;
    }
}
