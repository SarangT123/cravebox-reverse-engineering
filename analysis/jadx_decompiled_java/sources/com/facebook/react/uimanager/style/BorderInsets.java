package com.facebook.react.uimanager.style;

import android.content.Context;
import android.graphics.RectF;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BorderInsets {
    private final Float[] edgeInsets = new Float[LogicalEdge.values().length];

    public final RectF resolve(int i6, Context context) {
        m.f(context, "context");
        if (i6 == 0) {
            Float f6 = this.edgeInsets[LogicalEdge.START.ordinal()];
            float fFloatValue = (f6 == null && (f6 = this.edgeInsets[LogicalEdge.LEFT.ordinal()]) == null && (f6 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f6 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f6.floatValue();
            Float f7 = this.edgeInsets[LogicalEdge.BLOCK_START.ordinal()];
            float fFloatValue2 = (f7 == null && (f7 = this.edgeInsets[LogicalEdge.TOP.ordinal()]) == null && (f7 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f7 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f7 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f7.floatValue();
            Float f8 = this.edgeInsets[LogicalEdge.END.ordinal()];
            float fFloatValue3 = (f8 == null && (f8 = this.edgeInsets[LogicalEdge.RIGHT.ordinal()]) == null && (f8 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f8 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f8.floatValue();
            Float f9 = this.edgeInsets[LogicalEdge.BLOCK_END.ordinal()];
            return new RectF(fFloatValue, fFloatValue2, fFloatValue3, (f9 == null && (f9 = this.edgeInsets[LogicalEdge.BOTTOM.ordinal()]) == null && (f9 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f9 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f9 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f9.floatValue());
        }
        if (i6 != 1) {
            throw new IllegalArgumentException("Expected resolved layout direction");
        }
        if (I18nUtil.Companion.getInstance().doLeftAndRightSwapInRTL(context)) {
            Float f10 = this.edgeInsets[LogicalEdge.END.ordinal()];
            float fFloatValue4 = (f10 == null && (f10 = this.edgeInsets[LogicalEdge.RIGHT.ordinal()]) == null && (f10 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f10 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f10.floatValue();
            Float f11 = this.edgeInsets[LogicalEdge.BLOCK_START.ordinal()];
            float fFloatValue5 = (f11 == null && (f11 = this.edgeInsets[LogicalEdge.TOP.ordinal()]) == null && (f11 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f11 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f11 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f11.floatValue();
            Float f12 = this.edgeInsets[LogicalEdge.START.ordinal()];
            float fFloatValue6 = (f12 == null && (f12 = this.edgeInsets[LogicalEdge.LEFT.ordinal()]) == null && (f12 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f12 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f12.floatValue();
            Float f13 = this.edgeInsets[LogicalEdge.BLOCK_END.ordinal()];
            return new RectF(fFloatValue4, fFloatValue5, fFloatValue6, (f13 == null && (f13 = this.edgeInsets[LogicalEdge.BOTTOM.ordinal()]) == null && (f13 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f13 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f13 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f13.floatValue());
        }
        Float f14 = this.edgeInsets[LogicalEdge.END.ordinal()];
        float fFloatValue7 = (f14 == null && (f14 = this.edgeInsets[LogicalEdge.LEFT.ordinal()]) == null && (f14 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f14 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f14.floatValue();
        Float f15 = this.edgeInsets[LogicalEdge.BLOCK_START.ordinal()];
        float fFloatValue8 = (f15 == null && (f15 = this.edgeInsets[LogicalEdge.TOP.ordinal()]) == null && (f15 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f15 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f15 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f15.floatValue();
        Float f16 = this.edgeInsets[LogicalEdge.START.ordinal()];
        float fFloatValue9 = (f16 == null && (f16 = this.edgeInsets[LogicalEdge.RIGHT.ordinal()]) == null && (f16 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f16 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f16.floatValue();
        Float f17 = this.edgeInsets[LogicalEdge.BLOCK_END.ordinal()];
        return new RectF(fFloatValue7, fFloatValue8, fFloatValue9, (f17 == null && (f17 = this.edgeInsets[LogicalEdge.BOTTOM.ordinal()]) == null && (f17 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f17 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f17 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f17.floatValue());
    }

    public final void setBorderWidth(LogicalEdge edge, Float f6) {
        m.f(edge, "edge");
        this.edgeInsets[edge.ordinal()] = f6;
    }
}
