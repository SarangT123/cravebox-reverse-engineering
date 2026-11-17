package com.facebook.react.views.text;

import com.facebook.react.uimanager.PixelUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TextAttributes {
    public static final Companion Companion = new Companion(null);
    public static final float DEFAULT_MAX_FONT_SIZE_MULTIPLIER = 0.0f;
    private boolean allowFontScaling = true;
    private float fontSize = Float.NaN;
    private float lineHeight = Float.NaN;
    private float letterSpacing = Float.NaN;
    private float heightOfTallestInlineViewOrImage = Float.NaN;
    public TextTransform textTransform = TextTransform.UNSET;
    private float maxFontSizeMultiplier = Float.NaN;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final TextAttributes applyChild(TextAttributes child) {
        m.f(child, "child");
        TextAttributes textAttributes = new TextAttributes();
        textAttributes.allowFontScaling = this.allowFontScaling;
        textAttributes.fontSize = !Float.isNaN(child.fontSize) ? child.fontSize : this.fontSize;
        textAttributes.lineHeight = !Float.isNaN(child.lineHeight) ? child.lineHeight : this.lineHeight;
        textAttributes.letterSpacing = !Float.isNaN(child.letterSpacing) ? child.letterSpacing : this.letterSpacing;
        textAttributes.setMaxFontSizeMultiplier(!Float.isNaN(child.maxFontSizeMultiplier) ? child.maxFontSizeMultiplier : this.maxFontSizeMultiplier);
        textAttributes.heightOfTallestInlineViewOrImage = !Float.isNaN(child.heightOfTallestInlineViewOrImage) ? child.heightOfTallestInlineViewOrImage : this.heightOfTallestInlineViewOrImage;
        TextTransform textTransform = child.textTransform;
        if (textTransform == TextTransform.UNSET) {
            textTransform = this.textTransform;
        }
        textAttributes.textTransform = textTransform;
        return textAttributes;
    }

    public final boolean getAllowFontScaling() {
        return this.allowFontScaling;
    }

    public final int getEffectiveFontSize() {
        float f6 = !Float.isNaN(this.fontSize) ? this.fontSize : 14.0f;
        return (int) (this.allowFontScaling ? Math.ceil(PixelUtil.toPixelFromSP(f6, getEffectiveMaxFontSizeMultiplier())) : Math.ceil(PixelUtil.toPixelFromDIP(f6)));
    }

    public final float getEffectiveLetterSpacing() {
        if (Float.isNaN(this.letterSpacing)) {
            return Float.NaN;
        }
        return (this.allowFontScaling ? PixelUtil.toPixelFromSP(this.letterSpacing, getEffectiveMaxFontSizeMultiplier()) : PixelUtil.toPixelFromDIP(this.letterSpacing)) / getEffectiveFontSize();
    }

    public final float getEffectiveLineHeight() {
        if (Float.isNaN(this.lineHeight)) {
            return Float.NaN;
        }
        float pixelFromSP = this.allowFontScaling ? PixelUtil.toPixelFromSP(this.lineHeight, getEffectiveMaxFontSizeMultiplier()) : PixelUtil.toPixelFromDIP(this.lineHeight);
        if (!Float.isNaN(this.heightOfTallestInlineViewOrImage)) {
            float f6 = this.heightOfTallestInlineViewOrImage;
            if (f6 > pixelFromSP) {
                return f6;
            }
        }
        return pixelFromSP;
    }

    public final float getEffectiveMaxFontSizeMultiplier() {
        if (Float.isNaN(this.maxFontSizeMultiplier)) {
            return 0.0f;
        }
        return this.maxFontSizeMultiplier;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final float getHeightOfTallestInlineViewOrImage() {
        return this.heightOfTallestInlineViewOrImage;
    }

    public final float getLetterSpacing() {
        return this.letterSpacing;
    }

    public final float getLineHeight() {
        return this.lineHeight;
    }

    public final float getMaxFontSizeMultiplier() {
        return this.maxFontSizeMultiplier;
    }

    public final void setAllowFontScaling(boolean z6) {
        this.allowFontScaling = z6;
    }

    public final void setFontSize(float f6) {
        this.fontSize = f6;
    }

    public final void setHeightOfTallestInlineViewOrImage(float f6) {
        this.heightOfTallestInlineViewOrImage = f6;
    }

    public final void setLetterSpacing(float f6) {
        this.letterSpacing = f6;
    }

    public final void setLineHeight(float f6) {
        this.lineHeight = f6;
    }

    public final void setMaxFontSizeMultiplier(float f6) {
        if (f6 == 0.0f || f6 >= 1.0f || Float.isNaN(f6)) {
            this.maxFontSizeMultiplier = f6;
        } else {
            AbstractC1855a.I("ReactNative", "maxFontSizeMultiplier must be NaN, 0, or >= 1");
            this.maxFontSizeMultiplier = Float.NaN;
        }
    }

    public String toString() {
        return AbstractC1715h.j("\n        TextAttributes {\n          getAllowFontScaling(): " + this.allowFontScaling + "\n          getFontSize(): " + this.fontSize + "\n          getEffectiveFontSize(): " + getEffectiveFontSize() + "\n          getHeightOfTallestInlineViewOrImage(): " + this.heightOfTallestInlineViewOrImage + "\n          getLetterSpacing(): " + this.letterSpacing + "\n          getEffectiveLetterSpacing(): " + getEffectiveLetterSpacing() + "\n          getLineHeight(): " + this.lineHeight + "\n          getEffectiveLineHeight(): " + getEffectiveLineHeight() + "\n          getTextTransform(): " + this.textTransform + "\n          getMaxFontSizeMultiplier(): " + this.maxFontSizeMultiplier + "\n          getEffectiveMaxFontSizeMultiplier(): " + getEffectiveMaxFontSizeMultiplier() + "\n        }\n      ");
    }
}
