package com.facebook.react.uimanager.style;

import S4.j;
import android.content.Context;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.views.text.TextAttributeProps;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class BorderRadiusStyle {
    private LengthPercentage bottomEnd;
    private LengthPercentage bottomLeft;
    private LengthPercentage bottomRight;
    private LengthPercentage bottomStart;
    private LengthPercentage endEnd;
    private LengthPercentage endStart;
    private LengthPercentage startEnd;
    private LengthPercentage startStart;
    private LengthPercentage topEnd;
    private LengthPercentage topLeft;
    private LengthPercentage topRight;
    private LengthPercentage topStart;
    private LengthPercentage uniform;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BorderRadiusProp.values().length];
            try {
                iArr[BorderRadiusProp.BORDER_RADIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_TOP_LEFT_RADIUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_TOP_RIGHT_RADIUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_BOTTOM_LEFT_RADIUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_BOTTOM_RIGHT_RADIUS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_TOP_START_RADIUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_TOP_END_RADIUS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_BOTTOM_START_RADIUS.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_BOTTOM_END_RADIUS.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_START_START_RADIUS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_START_END_RADIUS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_END_START_RADIUS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BorderRadiusProp.BORDER_END_END_RADIUS.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BorderRadiusStyle() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public static /* synthetic */ BorderRadiusStyle copy$default(BorderRadiusStyle borderRadiusStyle, LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, LengthPercentage lengthPercentage5, LengthPercentage lengthPercentage6, LengthPercentage lengthPercentage7, LengthPercentage lengthPercentage8, LengthPercentage lengthPercentage9, LengthPercentage lengthPercentage10, LengthPercentage lengthPercentage11, LengthPercentage lengthPercentage12, LengthPercentage lengthPercentage13, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            lengthPercentage = borderRadiusStyle.uniform;
        }
        return borderRadiusStyle.copy(lengthPercentage, (i6 & 2) != 0 ? borderRadiusStyle.topLeft : lengthPercentage2, (i6 & 4) != 0 ? borderRadiusStyle.topRight : lengthPercentage3, (i6 & 8) != 0 ? borderRadiusStyle.bottomLeft : lengthPercentage4, (i6 & 16) != 0 ? borderRadiusStyle.bottomRight : lengthPercentage5, (i6 & 32) != 0 ? borderRadiusStyle.topStart : lengthPercentage6, (i6 & 64) != 0 ? borderRadiusStyle.topEnd : lengthPercentage7, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? borderRadiusStyle.bottomStart : lengthPercentage8, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? borderRadiusStyle.bottomEnd : lengthPercentage9, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? borderRadiusStyle.startStart : lengthPercentage10, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? borderRadiusStyle.startEnd : lengthPercentage11, (i6 & 2048) != 0 ? borderRadiusStyle.endStart : lengthPercentage12, (i6 & 4096) != 0 ? borderRadiusStyle.endEnd : lengthPercentage13);
    }

    private final ComputedBorderRadius ensureNoOverlap(CornerRadii cornerRadii, CornerRadii cornerRadii2, CornerRadii cornerRadii3, CornerRadii cornerRadii4, float f6, float f7) {
        float vertical = cornerRadii.getVertical() + cornerRadii3.getVertical();
        float horizontal = cornerRadii.getHorizontal() + cornerRadii2.getHorizontal();
        float vertical2 = cornerRadii2.getVertical() + cornerRadii4.getVertical();
        float horizontal2 = cornerRadii3.getHorizontal() + cornerRadii4.getHorizontal();
        float fMin = vertical > 0.0f ? Math.min(f7 / vertical, 1.0f) : 0.0f;
        float fMin2 = horizontal > 0.0f ? Math.min(f6 / horizontal, 1.0f) : 0.0f;
        float fMin3 = vertical2 > 0.0f ? Math.min(f7 / vertical2, 1.0f) : 0.0f;
        float fMin4 = horizontal2 > 0.0f ? Math.min(f6 / horizontal2, 1.0f) : 0.0f;
        return new ComputedBorderRadius(new CornerRadii(cornerRadii.getHorizontal() * Math.min(fMin2, fMin), cornerRadii.getVertical() * Math.min(fMin2, fMin)), new CornerRadii(cornerRadii2.getHorizontal() * Math.min(fMin3, fMin2), cornerRadii2.getVertical() * Math.min(fMin3, fMin2)), new CornerRadii(cornerRadii3.getHorizontal() * Math.min(fMin4, fMin), cornerRadii3.getVertical() * Math.min(fMin4, fMin)), new CornerRadii(cornerRadii4.getHorizontal() * Math.min(fMin4, fMin3), cornerRadii4.getVertical() * Math.min(fMin4, fMin3)));
    }

    public final LengthPercentage component1() {
        return this.uniform;
    }

    public final LengthPercentage component10() {
        return this.startStart;
    }

    public final LengthPercentage component11() {
        return this.startEnd;
    }

    public final LengthPercentage component12() {
        return this.endStart;
    }

    public final LengthPercentage component13() {
        return this.endEnd;
    }

    public final LengthPercentage component2() {
        return this.topLeft;
    }

    public final LengthPercentage component3() {
        return this.topRight;
    }

    public final LengthPercentage component4() {
        return this.bottomLeft;
    }

    public final LengthPercentage component5() {
        return this.bottomRight;
    }

    public final LengthPercentage component6() {
        return this.topStart;
    }

    public final LengthPercentage component7() {
        return this.topEnd;
    }

    public final LengthPercentage component8() {
        return this.bottomStart;
    }

    public final LengthPercentage component9() {
        return this.bottomEnd;
    }

    public final BorderRadiusStyle copy(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, LengthPercentage lengthPercentage5, LengthPercentage lengthPercentage6, LengthPercentage lengthPercentage7, LengthPercentage lengthPercentage8, LengthPercentage lengthPercentage9, LengthPercentage lengthPercentage10, LengthPercentage lengthPercentage11, LengthPercentage lengthPercentage12, LengthPercentage lengthPercentage13) {
        return new BorderRadiusStyle(lengthPercentage, lengthPercentage2, lengthPercentage3, lengthPercentage4, lengthPercentage5, lengthPercentage6, lengthPercentage7, lengthPercentage8, lengthPercentage9, lengthPercentage10, lengthPercentage11, lengthPercentage12, lengthPercentage13);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderRadiusStyle)) {
            return false;
        }
        BorderRadiusStyle borderRadiusStyle = (BorderRadiusStyle) obj;
        return m.b(this.uniform, borderRadiusStyle.uniform) && m.b(this.topLeft, borderRadiusStyle.topLeft) && m.b(this.topRight, borderRadiusStyle.topRight) && m.b(this.bottomLeft, borderRadiusStyle.bottomLeft) && m.b(this.bottomRight, borderRadiusStyle.bottomRight) && m.b(this.topStart, borderRadiusStyle.topStart) && m.b(this.topEnd, borderRadiusStyle.topEnd) && m.b(this.bottomStart, borderRadiusStyle.bottomStart) && m.b(this.bottomEnd, borderRadiusStyle.bottomEnd) && m.b(this.startStart, borderRadiusStyle.startStart) && m.b(this.startEnd, borderRadiusStyle.startEnd) && m.b(this.endStart, borderRadiusStyle.endStart) && m.b(this.endEnd, borderRadiusStyle.endEnd);
    }

    public final LengthPercentage get(BorderRadiusProp property) {
        m.f(property, "property");
        switch (WhenMappings.$EnumSwitchMapping$0[property.ordinal()]) {
            case 1:
                return this.uniform;
            case 2:
                return this.topLeft;
            case 3:
                return this.topRight;
            case 4:
                return this.bottomLeft;
            case 5:
                return this.bottomRight;
            case 6:
                return this.topStart;
            case 7:
                return this.topEnd;
            case 8:
                return this.bottomStart;
            case 9:
                return this.bottomEnd;
            case 10:
                return this.startStart;
            case 11:
                return this.startEnd;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                return this.endStart;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                return this.endEnd;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final LengthPercentage getBottomEnd() {
        return this.bottomEnd;
    }

    public final LengthPercentage getBottomLeft() {
        return this.bottomLeft;
    }

    public final LengthPercentage getBottomRight() {
        return this.bottomRight;
    }

    public final LengthPercentage getBottomStart() {
        return this.bottomStart;
    }

    public final LengthPercentage getEndEnd() {
        return this.endEnd;
    }

    public final LengthPercentage getEndStart() {
        return this.endStart;
    }

    public final LengthPercentage getStartEnd() {
        return this.startEnd;
    }

    public final LengthPercentage getStartStart() {
        return this.startStart;
    }

    public final LengthPercentage getTopEnd() {
        return this.topEnd;
    }

    public final LengthPercentage getTopLeft() {
        return this.topLeft;
    }

    public final LengthPercentage getTopRight() {
        return this.topRight;
    }

    public final LengthPercentage getTopStart() {
        return this.topStart;
    }

    public final LengthPercentage getUniform() {
        return this.uniform;
    }

    public final boolean hasRoundedBorders() {
        return (this.uniform == null && this.topLeft == null && this.topRight == null && this.bottomLeft == null && this.bottomRight == null && this.topStart == null && this.topEnd == null && this.bottomStart == null && this.bottomEnd == null && this.startStart == null && this.startEnd == null && this.endStart == null && this.endEnd == null) ? false : true;
    }

    public int hashCode() {
        LengthPercentage lengthPercentage = this.uniform;
        int iHashCode = (lengthPercentage == null ? 0 : lengthPercentage.hashCode()) * 31;
        LengthPercentage lengthPercentage2 = this.topLeft;
        int iHashCode2 = (iHashCode + (lengthPercentage2 == null ? 0 : lengthPercentage2.hashCode())) * 31;
        LengthPercentage lengthPercentage3 = this.topRight;
        int iHashCode3 = (iHashCode2 + (lengthPercentage3 == null ? 0 : lengthPercentage3.hashCode())) * 31;
        LengthPercentage lengthPercentage4 = this.bottomLeft;
        int iHashCode4 = (iHashCode3 + (lengthPercentage4 == null ? 0 : lengthPercentage4.hashCode())) * 31;
        LengthPercentage lengthPercentage5 = this.bottomRight;
        int iHashCode5 = (iHashCode4 + (lengthPercentage5 == null ? 0 : lengthPercentage5.hashCode())) * 31;
        LengthPercentage lengthPercentage6 = this.topStart;
        int iHashCode6 = (iHashCode5 + (lengthPercentage6 == null ? 0 : lengthPercentage6.hashCode())) * 31;
        LengthPercentage lengthPercentage7 = this.topEnd;
        int iHashCode7 = (iHashCode6 + (lengthPercentage7 == null ? 0 : lengthPercentage7.hashCode())) * 31;
        LengthPercentage lengthPercentage8 = this.bottomStart;
        int iHashCode8 = (iHashCode7 + (lengthPercentage8 == null ? 0 : lengthPercentage8.hashCode())) * 31;
        LengthPercentage lengthPercentage9 = this.bottomEnd;
        int iHashCode9 = (iHashCode8 + (lengthPercentage9 == null ? 0 : lengthPercentage9.hashCode())) * 31;
        LengthPercentage lengthPercentage10 = this.startStart;
        int iHashCode10 = (iHashCode9 + (lengthPercentage10 == null ? 0 : lengthPercentage10.hashCode())) * 31;
        LengthPercentage lengthPercentage11 = this.startEnd;
        int iHashCode11 = (iHashCode10 + (lengthPercentage11 == null ? 0 : lengthPercentage11.hashCode())) * 31;
        LengthPercentage lengthPercentage12 = this.endStart;
        int iHashCode12 = (iHashCode11 + (lengthPercentage12 == null ? 0 : lengthPercentage12.hashCode())) * 31;
        LengthPercentage lengthPercentage13 = this.endEnd;
        return iHashCode12 + (lengthPercentage13 != null ? lengthPercentage13.hashCode() : 0);
    }

    public final ComputedBorderRadius resolve(int i6, Context context, float f6, float f7) {
        m.f(context, "context");
        CornerRadii cornerRadii = new CornerRadii(0.0f, 0.0f);
        if (i6 == 0) {
            LengthPercentage lengthPercentage = this.startStart;
            if (lengthPercentage == null && (lengthPercentage = this.topStart) == null && (lengthPercentage = this.topLeft) == null) {
                lengthPercentage = this.uniform;
            }
            CornerRadii cornerRadii2 = lengthPercentage != null ? new CornerRadii(lengthPercentage, f6, f7) : cornerRadii;
            LengthPercentage lengthPercentage2 = this.endStart;
            if (lengthPercentage2 == null && (lengthPercentage2 = this.topEnd) == null && (lengthPercentage2 = this.topRight) == null) {
                lengthPercentage2 = this.uniform;
            }
            CornerRadii cornerRadii3 = lengthPercentage2 != null ? new CornerRadii(lengthPercentage2, f6, f7) : cornerRadii;
            LengthPercentage lengthPercentage3 = this.startEnd;
            if (lengthPercentage3 == null && (lengthPercentage3 = this.bottomStart) == null && (lengthPercentage3 = this.bottomLeft) == null) {
                lengthPercentage3 = this.uniform;
            }
            CornerRadii cornerRadii4 = lengthPercentage3 != null ? new CornerRadii(lengthPercentage3, f6, f7) : cornerRadii;
            LengthPercentage lengthPercentage4 = this.endEnd;
            if (lengthPercentage4 == null && (lengthPercentage4 = this.bottomEnd) == null && (lengthPercentage4 = this.bottomRight) == null) {
                lengthPercentage4 = this.uniform;
            }
            if (lengthPercentage4 != null) {
                cornerRadii = new CornerRadii(lengthPercentage4, f6, f7);
            }
            return ensureNoOverlap(cornerRadii2, cornerRadii3, cornerRadii4, cornerRadii, f6, f7);
        }
        if (i6 != 1) {
            throw new IllegalArgumentException("Expected?.resolved layout direction");
        }
        if (I18nUtil.Companion.getInstance().doLeftAndRightSwapInRTL(context)) {
            LengthPercentage lengthPercentage5 = this.endStart;
            if (lengthPercentage5 == null && (lengthPercentage5 = this.topEnd) == null && (lengthPercentage5 = this.topRight) == null) {
                lengthPercentage5 = this.uniform;
            }
            CornerRadii cornerRadii5 = lengthPercentage5 != null ? new CornerRadii(lengthPercentage5, f6, f7) : cornerRadii;
            LengthPercentage lengthPercentage6 = this.startStart;
            if (lengthPercentage6 == null && (lengthPercentage6 = this.topStart) == null && (lengthPercentage6 = this.topLeft) == null) {
                lengthPercentage6 = this.uniform;
            }
            CornerRadii cornerRadii6 = lengthPercentage6 != null ? new CornerRadii(lengthPercentage6, f6, f7) : cornerRadii;
            LengthPercentage lengthPercentage7 = this.endEnd;
            if (lengthPercentage7 == null && (lengthPercentage7 = this.bottomEnd) == null && (lengthPercentage7 = this.bottomRight) == null) {
                lengthPercentage7 = this.uniform;
            }
            CornerRadii cornerRadii7 = lengthPercentage7 != null ? new CornerRadii(lengthPercentage7, f6, f7) : cornerRadii;
            LengthPercentage lengthPercentage8 = this.startEnd;
            if (lengthPercentage8 == null && (lengthPercentage8 = this.bottomStart) == null && (lengthPercentage8 = this.bottomLeft) == null) {
                lengthPercentage8 = this.uniform;
            }
            if (lengthPercentage8 != null) {
                cornerRadii = new CornerRadii(lengthPercentage8, f6, f7);
            }
            return ensureNoOverlap(cornerRadii5, cornerRadii6, cornerRadii7, cornerRadii, f6, f7);
        }
        LengthPercentage lengthPercentage9 = this.endStart;
        if (lengthPercentage9 == null && (lengthPercentage9 = this.topEnd) == null && (lengthPercentage9 = this.topLeft) == null) {
            lengthPercentage9 = this.uniform;
        }
        CornerRadii cornerRadii8 = lengthPercentage9 != null ? new CornerRadii(lengthPercentage9, f6, f7) : cornerRadii;
        LengthPercentage lengthPercentage10 = this.startStart;
        if (lengthPercentage10 == null && (lengthPercentage10 = this.topStart) == null && (lengthPercentage10 = this.topRight) == null) {
            lengthPercentage10 = this.uniform;
        }
        CornerRadii cornerRadii9 = lengthPercentage10 != null ? new CornerRadii(lengthPercentage10, f6, f7) : cornerRadii;
        LengthPercentage lengthPercentage11 = this.endEnd;
        if (lengthPercentage11 == null && (lengthPercentage11 = this.bottomStart) == null && (lengthPercentage11 = this.bottomLeft) == null) {
            lengthPercentage11 = this.uniform;
        }
        CornerRadii cornerRadii10 = lengthPercentage11 != null ? new CornerRadii(lengthPercentage11, f6, f7) : cornerRadii;
        LengthPercentage lengthPercentage12 = this.startEnd;
        if (lengthPercentage12 == null && (lengthPercentage12 = this.bottomEnd) == null && (lengthPercentage12 = this.bottomRight) == null) {
            lengthPercentage12 = this.uniform;
        }
        if (lengthPercentage12 != null) {
            cornerRadii = new CornerRadii(lengthPercentage12, f6, f7);
        }
        return ensureNoOverlap(cornerRadii8, cornerRadii9, cornerRadii10, cornerRadii, f6, f7);
    }

    public final void set(BorderRadiusProp property, LengthPercentage lengthPercentage) {
        m.f(property, "property");
        switch (WhenMappings.$EnumSwitchMapping$0[property.ordinal()]) {
            case 1:
                this.uniform = lengthPercentage;
                return;
            case 2:
                this.topLeft = lengthPercentage;
                return;
            case 3:
                this.topRight = lengthPercentage;
                return;
            case 4:
                this.bottomLeft = lengthPercentage;
                return;
            case 5:
                this.bottomRight = lengthPercentage;
                return;
            case 6:
                this.topStart = lengthPercentage;
                return;
            case 7:
                this.topEnd = lengthPercentage;
                return;
            case 8:
                this.bottomStart = lengthPercentage;
                return;
            case 9:
                this.bottomEnd = lengthPercentage;
                return;
            case 10:
                this.startStart = lengthPercentage;
                return;
            case 11:
                this.startEnd = lengthPercentage;
                return;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                this.endStart = lengthPercentage;
                return;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                this.endEnd = lengthPercentage;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final void setBottomEnd(LengthPercentage lengthPercentage) {
        this.bottomEnd = lengthPercentage;
    }

    public final void setBottomLeft(LengthPercentage lengthPercentage) {
        this.bottomLeft = lengthPercentage;
    }

    public final void setBottomRight(LengthPercentage lengthPercentage) {
        this.bottomRight = lengthPercentage;
    }

    public final void setBottomStart(LengthPercentage lengthPercentage) {
        this.bottomStart = lengthPercentage;
    }

    public final void setEndEnd(LengthPercentage lengthPercentage) {
        this.endEnd = lengthPercentage;
    }

    public final void setEndStart(LengthPercentage lengthPercentage) {
        this.endStart = lengthPercentage;
    }

    public final void setStartEnd(LengthPercentage lengthPercentage) {
        this.startEnd = lengthPercentage;
    }

    public final void setStartStart(LengthPercentage lengthPercentage) {
        this.startStart = lengthPercentage;
    }

    public final void setTopEnd(LengthPercentage lengthPercentage) {
        this.topEnd = lengthPercentage;
    }

    public final void setTopLeft(LengthPercentage lengthPercentage) {
        this.topLeft = lengthPercentage;
    }

    public final void setTopRight(LengthPercentage lengthPercentage) {
        this.topRight = lengthPercentage;
    }

    public final void setTopStart(LengthPercentage lengthPercentage) {
        this.topStart = lengthPercentage;
    }

    public final void setUniform(LengthPercentage lengthPercentage) {
        this.uniform = lengthPercentage;
    }

    public String toString() {
        return "BorderRadiusStyle(uniform=" + this.uniform + ", topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomLeft=" + this.bottomLeft + ", bottomRight=" + this.bottomRight + ", topStart=" + this.topStart + ", topEnd=" + this.topEnd + ", bottomStart=" + this.bottomStart + ", bottomEnd=" + this.bottomEnd + ", startStart=" + this.startStart + ", startEnd=" + this.startEnd + ", endStart=" + this.endStart + ", endEnd=" + this.endEnd + ")";
    }

    public BorderRadiusStyle(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, LengthPercentage lengthPercentage5, LengthPercentage lengthPercentage6, LengthPercentage lengthPercentage7, LengthPercentage lengthPercentage8, LengthPercentage lengthPercentage9, LengthPercentage lengthPercentage10, LengthPercentage lengthPercentage11, LengthPercentage lengthPercentage12, LengthPercentage lengthPercentage13) {
        this.uniform = lengthPercentage;
        this.topLeft = lengthPercentage2;
        this.topRight = lengthPercentage3;
        this.bottomLeft = lengthPercentage4;
        this.bottomRight = lengthPercentage5;
        this.topStart = lengthPercentage6;
        this.topEnd = lengthPercentage7;
        this.bottomStart = lengthPercentage8;
        this.bottomEnd = lengthPercentage9;
        this.startStart = lengthPercentage10;
        this.startEnd = lengthPercentage11;
        this.endStart = lengthPercentage12;
        this.endEnd = lengthPercentage13;
    }

    public /* synthetic */ BorderRadiusStyle(LengthPercentage lengthPercentage, LengthPercentage lengthPercentage2, LengthPercentage lengthPercentage3, LengthPercentage lengthPercentage4, LengthPercentage lengthPercentage5, LengthPercentage lengthPercentage6, LengthPercentage lengthPercentage7, LengthPercentage lengthPercentage8, LengthPercentage lengthPercentage9, LengthPercentage lengthPercentage10, LengthPercentage lengthPercentage11, LengthPercentage lengthPercentage12, LengthPercentage lengthPercentage13, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : lengthPercentage, (i6 & 2) != 0 ? null : lengthPercentage2, (i6 & 4) != 0 ? null : lengthPercentage3, (i6 & 8) != 0 ? null : lengthPercentage4, (i6 & 16) != 0 ? null : lengthPercentage5, (i6 & 32) != 0 ? null : lengthPercentage6, (i6 & 64) != 0 ? null : lengthPercentage7, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? null : lengthPercentage8, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? null : lengthPercentage9, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING) != 0 ? null : lengthPercentage10, (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET) != 0 ? null : lengthPercentage11, (i6 & 2048) != 0 ? null : lengthPercentage12, (i6 & 4096) != 0 ? null : lengthPercentage13);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BorderRadiusStyle(List<? extends j> properties) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        m.f(properties, "properties");
        for (j jVar : properties) {
            set((BorderRadiusProp) jVar.a(), (LengthPercentage) jVar.b());
        }
    }
}
