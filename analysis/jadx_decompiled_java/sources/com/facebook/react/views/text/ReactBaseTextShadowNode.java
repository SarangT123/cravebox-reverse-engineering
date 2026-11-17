package com.facebook.react.views.text;

import android.content.res.AssetManager;
import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.NativeViewHierarchyOptimizer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.ReactShadowNodeImpl;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.text.internal.ReactTextInlineImageShadowNode;
import com.facebook.react.views.text.internal.span.CustomLetterSpacingSpan;
import com.facebook.react.views.text.internal.span.CustomLineHeightSpan;
import com.facebook.react.views.text.internal.span.CustomStyleSpan;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.react.views.text.internal.span.ReactBackgroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactClickableSpan;
import com.facebook.react.views.text.internal.span.ReactForegroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactSpan;
import com.facebook.react.views.text.internal.span.ReactStrikethroughSpan;
import com.facebook.react.views.text.internal.span.ReactTagSpan;
import com.facebook.react.views.text.internal.span.ReactUnderlineSpan;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.facebook.react.views.text.internal.span.ShadowStyleSpan;
import com.facebook.react.views.text.internal.span.TextInlineImageSpan;
import com.facebook.react.views.text.internal.span.TextInlineViewPlaceholderSpan;
import com.facebook.yoga.YogaValue;
import com.facebook.yoga.w;
import com.microsoft.codepush.react.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class ReactBaseTextShadowNode extends LayoutShadowNode {
    public static final Companion Companion = new Companion(null);
    public static final int DEFAULT_TEXT_SHADOW_COLOR = 1426063360;
    private static final String INLINE_VIEW_PLACEHOLDER = "0";
    public static final String PROP_SHADOW_COLOR = "textShadowColor";
    public static final String PROP_SHADOW_OFFSET = "textShadowOffset";
    public static final String PROP_SHADOW_OFFSET_HEIGHT = "height";
    public static final String PROP_SHADOW_OFFSET_WIDTH = "width";
    public static final String PROP_SHADOW_RADIUS = "textShadowRadius";
    public static final String PROP_TEXT_TRANSFORM = "textTransform";
    private ReactAccessibilityDelegate.AccessibilityRole accessibilityRole;
    private boolean adjustsFontSizeToFit;
    private int backgroundColor;
    private int color;
    private boolean containsImages;
    private String fontFamily;
    private String fontFeatureSettings;
    private int fontStyle;
    private int fontWeight;
    private int hyphenationFrequency;
    private boolean includeFontPadding;
    private Map<Integer, ? extends ReactShadowNode<?>> inlineViews;
    private boolean isBackgroundColorSet;
    private boolean isColorSet;
    private boolean isLineThroughTextDecorationSet;
    private boolean isUnderlineTextDecorationSet;
    private int justificationMode;
    private float minimumFontScale;
    private int numberOfLines;
    private ReactTextViewManagerCallback reactTextViewManagerCallback;
    private ReactAccessibilityDelegate.Role role;
    private int textAlign;
    private TextAttributes textAttributes;
    private int textBreakStrategy;
    private int textShadowColor;
    private float textShadowOffsetDx;
    private float textShadowOffsetDy;
    private float textShadowRadius;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void buildSpannedFromShadowNode(ReactBaseTextShadowNode reactBaseTextShadowNode, SpannableStringBuilder spannableStringBuilder, List<SetSpanOperation> list, TextAttributes textAttributes, boolean z6, Map<Integer, ReactShadowNode<?>> map, int i6) {
            TextAttributes textAttributes2;
            float layoutWidth;
            float layoutHeight;
            if (textAttributes == null || (textAttributes2 = textAttributes.applyChild(reactBaseTextShadowNode.getTextAttributes())) == null) {
                textAttributes2 = reactBaseTextShadowNode.getTextAttributes();
            }
            TextAttributes textAttributes3 = textAttributes2;
            int childCount = reactBaseTextShadowNode.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                ReactShadowNodeImpl childAt = reactBaseTextShadowNode.getChildAt(i7);
                m.e(childAt, "getChildAt(...)");
                if (childAt instanceof ReactBaseTextShadowNode) {
                    buildSpannedFromShadowNode((ReactBaseTextShadowNode) childAt, spannableStringBuilder, list, textAttributes3, z6, map, spannableStringBuilder.length());
                } else if (childAt instanceof ReactTextInlineImageShadowNode) {
                    spannableStringBuilder.append(ReactBaseTextShadowNode.INLINE_VIEW_PLACEHOLDER);
                    list.add(new SetSpanOperation(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), ((ReactTextInlineImageShadowNode) childAt).buildInlineImageSpan()));
                } else {
                    if (!z6) {
                        throw new IllegalViewOperationException("Unexpected view type nested under a <Text> or <TextInput> node: " + childAt.getClass());
                    }
                    int reactTag = childAt.getReactTag();
                    YogaValue styleWidth = childAt.getStyleWidth();
                    YogaValue styleHeight = childAt.getStyleHeight();
                    w wVar = styleWidth.f11129b;
                    w wVar2 = w.POINT;
                    if (wVar == wVar2 && styleHeight.f11129b == wVar2) {
                        layoutWidth = styleWidth.f11128a;
                        layoutHeight = styleHeight.f11128a;
                    } else {
                        childAt.calculateLayout();
                        layoutWidth = childAt.getLayoutWidth();
                        layoutHeight = childAt.getLayoutHeight();
                    }
                    spannableStringBuilder.append(ReactBaseTextShadowNode.INLINE_VIEW_PLACEHOLDER);
                    list.add(new SetSpanOperation(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), new TextInlineViewPlaceholderSpan(reactTag, (int) layoutWidth, (int) layoutHeight)));
                    if (map == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    map.put(Integer.valueOf(reactTag), childAt);
                }
                childAt.markUpdateSeen();
            }
            int length = spannableStringBuilder.length();
            if (length >= i6) {
                if (reactBaseTextShadowNode.isColorSet()) {
                    list.add(new SetSpanOperation(i6, length, new ReactForegroundColorSpan(reactBaseTextShadowNode.getColor())));
                }
                if (reactBaseTextShadowNode.isBackgroundColorSet()) {
                    list.add(new SetSpanOperation(i6, length, new ReactBackgroundColorSpan(reactBaseTextShadowNode.getBackgroundColor())));
                }
                if (reactBaseTextShadowNode.getRole() == null ? reactBaseTextShadowNode.getAccessibilityRole() == ReactAccessibilityDelegate.AccessibilityRole.LINK : reactBaseTextShadowNode.getRole() == ReactAccessibilityDelegate.Role.LINK) {
                    list.add(new SetSpanOperation(i6, length, new ReactClickableSpan(reactBaseTextShadowNode.getReactTag())));
                }
                float effectiveLetterSpacing = textAttributes3.getEffectiveLetterSpacing();
                if (!Float.isNaN(effectiveLetterSpacing) && (textAttributes == null || textAttributes.getEffectiveLetterSpacing() != effectiveLetterSpacing)) {
                    list.add(new SetSpanOperation(i6, length, new CustomLetterSpacingSpan(effectiveLetterSpacing)));
                }
                int effectiveFontSize = textAttributes3.getEffectiveFontSize();
                if (textAttributes == null || textAttributes.getEffectiveFontSize() != effectiveFontSize) {
                    list.add(new SetSpanOperation(i6, length, new ReactAbsoluteSizeSpan(effectiveFontSize)));
                }
                if (reactBaseTextShadowNode.getFontStyle() != -1 || reactBaseTextShadowNode.getFontWeight() != -1 || reactBaseTextShadowNode.getFontFamily() != null) {
                    int fontStyle = reactBaseTextShadowNode.getFontStyle();
                    int fontWeight = reactBaseTextShadowNode.getFontWeight();
                    String fontFeatureSettings = reactBaseTextShadowNode.getFontFeatureSettings();
                    String fontFamily = reactBaseTextShadowNode.getFontFamily();
                    AssetManager assets = reactBaseTextShadowNode.getThemedContext().getAssets();
                    m.e(assets, "getAssets(...)");
                    list.add(new SetSpanOperation(i6, length, new CustomStyleSpan(fontStyle, fontWeight, fontFeatureSettings, fontFamily, assets)));
                }
                if (reactBaseTextShadowNode.isUnderlineTextDecorationSet()) {
                    list.add(new SetSpanOperation(i6, length, new ReactUnderlineSpan()));
                }
                if (reactBaseTextShadowNode.isLineThroughTextDecorationSet()) {
                    list.add(new SetSpanOperation(i6, length, new ReactStrikethroughSpan()));
                }
                if ((reactBaseTextShadowNode.getTextShadowOffsetDx() != 0.0f || reactBaseTextShadowNode.getTextShadowOffsetDy() != 0.0f || reactBaseTextShadowNode.getTextShadowRadius() != 0.0f) && Color.alpha(reactBaseTextShadowNode.getTextShadowColor()) != 0) {
                    list.add(new SetSpanOperation(i6, length, new ShadowStyleSpan(reactBaseTextShadowNode.getTextShadowOffsetDx(), reactBaseTextShadowNode.getTextShadowOffsetDy(), reactBaseTextShadowNode.getTextShadowRadius(), reactBaseTextShadowNode.getTextShadowColor())));
                }
                float effectiveLineHeight = textAttributes3.getEffectiveLineHeight();
                if (!Float.isNaN(effectiveLineHeight) && (textAttributes == null || textAttributes.getEffectiveLineHeight() != effectiveLineHeight)) {
                    list.add(new SetSpanOperation(i6, length, new CustomLineHeightSpan(effectiveLineHeight)));
                }
                list.add(new SetSpanOperation(i6, length, new ReactTagSpan(reactBaseTextShadowNode.getReactTag())));
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactBaseTextShadowNode() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    protected final ReactAccessibilityDelegate.AccessibilityRole getAccessibilityRole() {
        return this.accessibilityRole;
    }

    protected final boolean getAdjustsFontSizeToFit() {
        return this.adjustsFontSizeToFit;
    }

    protected final int getBackgroundColor() {
        return this.backgroundColor;
    }

    protected final int getColor() {
        return this.color;
    }

    protected final boolean getContainsImages() {
        return this.containsImages;
    }

    protected final String getFontFamily() {
        return this.fontFamily;
    }

    protected final String getFontFeatureSettings() {
        return this.fontFeatureSettings;
    }

    protected final int getFontStyle() {
        return this.fontStyle;
    }

    protected final int getFontWeight() {
        return this.fontWeight;
    }

    protected final int getHyphenationFrequency() {
        return this.hyphenationFrequency;
    }

    protected final boolean getIncludeFontPadding() {
        return this.includeFontPadding;
    }

    protected final Map<Integer, ReactShadowNode<?>> getInlineViews() {
        return this.inlineViews;
    }

    protected final int getJustificationMode() {
        return this.justificationMode;
    }

    protected final float getMinimumFontScale() {
        return this.minimumFontScale;
    }

    protected final int getNumberOfLines() {
        return this.numberOfLines;
    }

    protected final ReactTextViewManagerCallback getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    protected final ReactAccessibilityDelegate.Role getRole() {
        return this.role;
    }

    protected final int getTextAlign() {
        if (getLayoutDirection() != com.facebook.yoga.h.RTL) {
            return this.textAlign;
        }
        int i6 = this.textAlign;
        if (i6 == 3) {
            return 5;
        }
        if (i6 != 5) {
            return i6;
        }
        return 3;
    }

    protected final TextAttributes getTextAttributes() {
        return this.textAttributes;
    }

    protected final int getTextBreakStrategy() {
        return this.textBreakStrategy;
    }

    protected final int getTextShadowColor() {
        return this.textShadowColor;
    }

    protected final float getTextShadowOffsetDx() {
        return this.textShadowOffsetDx;
    }

    protected final float getTextShadowOffsetDy() {
        return this.textShadowOffsetDy;
    }

    protected final float getTextShadowRadius() {
        return this.textShadowRadius;
    }

    protected final boolean isBackgroundColorSet() {
        return this.isBackgroundColorSet;
    }

    protected final boolean isColorSet() {
        return this.isColorSet;
    }

    protected final boolean isLineThroughTextDecorationSet() {
        return this.isLineThroughTextDecorationSet;
    }

    protected final boolean isUnderlineTextDecorationSet() {
        return this.isUnderlineTextDecorationSet;
    }

    protected final void setAccessibilityRole(ReactAccessibilityDelegate.AccessibilityRole accessibilityRole) {
        this.accessibilityRole = accessibilityRole;
    }

    @ReactProp(name = ViewProps.ADJUSTS_FONT_SIZE_TO_FIT)
    public final void setAdjustFontSizeToFit(boolean z6) {
        if (z6 != this.adjustsFontSizeToFit) {
            this.adjustsFontSizeToFit = z6;
            markUpdated();
        }
    }

    protected final void setAdjustsFontSizeToFit(boolean z6) {
        this.adjustsFontSizeToFit = z6;
    }

    @ReactProp(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = ViewProps.ALLOW_FONT_SCALING)
    public final void setAllowFontScaling(boolean z6) {
        if (z6 != this.textAttributes.getAllowFontScaling()) {
            this.textAttributes.setAllowFontScaling(z6);
            markUpdated();
        }
    }

    protected final void setBackgroundColor(int i6) {
        this.backgroundColor = i6;
    }

    protected final void setBackgroundColorSet(boolean z6) {
        this.isBackgroundColorSet = z6;
    }

    protected final void setColor(int i6) {
        this.color = i6;
    }

    protected final void setColorSet(boolean z6) {
        this.isColorSet = z6;
    }

    protected final void setContainsImages(boolean z6) {
        this.containsImages = z6;
    }

    @ReactProp(name = ViewProps.FONT_FAMILY)
    public final void setFontFamily(String str) {
        this.fontFamily = str;
        markUpdated();
    }

    protected final void setFontFeatureSettings(String str) {
        this.fontFeatureSettings = str;
    }

    @ReactProp(defaultFloat = Float.NaN, name = ViewProps.FONT_SIZE)
    public final void setFontSize(float f6) {
        this.textAttributes.setFontSize(f6);
        markUpdated();
    }

    protected final void setFontStyle(int i6) {
        this.fontStyle = i6;
    }

    @ReactProp(name = ViewProps.FONT_VARIANT)
    public final void setFontVariant(ReadableArray readableArray) {
        String fontVariant = ReactTypefaceUtils.parseFontVariant(readableArray);
        if (m.b(fontVariant, this.fontFeatureSettings)) {
            return;
        }
        this.fontFeatureSettings = fontVariant;
        markUpdated();
    }

    protected final void setFontWeight(int i6) {
        this.fontWeight = i6;
    }

    protected final void setHyphenationFrequency(int i6) {
        this.hyphenationFrequency = i6;
    }

    @ReactProp(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = ViewProps.INCLUDE_FONT_PADDING)
    public final void setIncludeFontPadding(boolean z6) {
        this.includeFontPadding = z6;
    }

    protected final void setInlineViews(Map<Integer, ? extends ReactShadowNode<?>> map) {
        this.inlineViews = map;
    }

    protected final void setJustificationMode(int i6) {
        this.justificationMode = i6;
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.LETTER_SPACING)
    public final void setLetterSpacing(float f6) {
        this.textAttributes.setLetterSpacing(f6);
        markUpdated();
    }

    @ReactProp(defaultFloat = Float.NaN, name = ViewProps.LINE_HEIGHT)
    public final void setLineHeight(float f6) {
        this.textAttributes.setLineHeight(f6);
        markUpdated();
    }

    protected final void setLineThroughTextDecorationSet(boolean z6) {
        this.isLineThroughTextDecorationSet = z6;
    }

    @ReactProp(defaultFloat = Float.NaN, name = ViewProps.MAX_FONT_SIZE_MULTIPLIER)
    public final void setMaxFontSizeMultiplier(float f6) {
        if (f6 == this.textAttributes.getMaxFontSizeMultiplier()) {
            return;
        }
        this.textAttributes.setMaxFontSizeMultiplier(f6);
        markUpdated();
    }

    @ReactProp(name = ViewProps.MINIMUM_FONT_SCALE)
    public final void setMinimumFontScale(float f6) {
        if (f6 == this.minimumFontScale) {
            return;
        }
        this.minimumFontScale = f6;
        markUpdated();
    }

    @ReactProp(defaultInt = -1, name = ViewProps.NUMBER_OF_LINES)
    public final void setNumberOfLines(int i6) {
        if (i6 == 0) {
            i6 = -1;
        }
        this.numberOfLines = i6;
        markUpdated();
    }

    protected final void setReactTextViewManagerCallback(ReactTextViewManagerCallback reactTextViewManagerCallback) {
        this.reactTextViewManagerCallback = reactTextViewManagerCallback;
    }

    protected final void setRole(ReactAccessibilityDelegate.Role role) {
        this.role = role;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0037, code lost:
    
        if (r6.equals(com.facebook.react.uimanager.ViewProps.LEFT) == false) goto L27;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    @com.facebook.react.uimanager.annotations.ReactProp(name = com.facebook.react.uimanager.ViewProps.TEXT_ALIGN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlign(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "justify"
            boolean r0 = kotlin.jvm.internal.m.b(r0, r6)
            r1 = 3
            r2 = 1
            r3 = 26
            if (r0 == 0) goto L15
            int r6 = android.os.Build.VERSION.SDK_INT
            if (r6 < r3) goto L12
            r5.justificationMode = r2
        L12:
            r5.textAlign = r1
            goto L66
        L15:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            if (r0 < r3) goto L1c
            r5.justificationMode = r4
        L1c:
            if (r6 == 0) goto L61
            int r0 = r6.hashCode()
            switch(r0) {
                case -1364013995: goto L43;
                case 3005871: goto L3a;
                case 3317767: goto L31;
                case 108511772: goto L26;
                default: goto L25;
            }
        L25:
            goto L4b
        L26:
            java.lang.String r0 = "right"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L2f
            goto L4b
        L2f:
            r1 = 5
            goto L64
        L31:
            java.lang.String r0 = "left"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L64
            goto L4b
        L3a:
            java.lang.String r0 = "auto"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L61
            goto L4b
        L43:
            java.lang.String r0 = "center"
            boolean r0 = r6.equals(r0)
            if (r0 != 0) goto L63
        L4b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid textAlign: "
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "ReactNative"
            r0.AbstractC1855a.I(r0, r6)
        L61:
            r1 = r4
            goto L64
        L63:
            r1 = r2
        L64:
            r5.textAlign = r1
        L66:
            r5.markUpdated()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactBaseTextShadowNode.setTextAlign(java.lang.String):void");
    }

    protected final void setTextAttributes(TextAttributes textAttributes) {
        m.f(textAttributes, "<set-?>");
        this.textAttributes = textAttributes;
    }

    protected final void setTextBreakStrategy(int i6) {
        this.textBreakStrategy = i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    @com.facebook.react.uimanager.annotations.ReactProp(name = com.facebook.react.uimanager.ViewProps.TEXT_DECORATION_LINE)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextDecorationLine(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            r8.isUnderlineTextDecorationSet = r0
            r8.isLineThroughTextDecorationSet = r0
            if (r9 == 0) goto L6b
            java.lang.String r1 = " "
            java.lang.String[] r3 = new java.lang.String[]{r1}
            r6 = 6
            r7 = 0
            r4 = 0
            r5 = 0
            r2 = r9
            java.util.List r9 = m5.AbstractC1715h.z0(r2, r3, r4, r5, r6, r7)
            boolean r1 = r9.isEmpty()
            r2 = 1
            if (r1 != 0) goto L42
            int r1 = r9.size()
            java.util.ListIterator r1 = r9.listIterator(r1)
        L25:
            boolean r3 = r1.hasPrevious()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r1.previous()
            java.lang.String r3 = (java.lang.String) r3
            int r3 = r3.length()
            if (r3 != 0) goto L38
            goto L25
        L38:
            int r1 = r1.nextIndex()
            int r1 = r1 + r2
            java.util.List r9 = T4.AbstractC0390o.c0(r9, r1)
            goto L46
        L42:
            java.util.List r9 = T4.AbstractC0390o.i()
        L46:
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.Object[] r9 = r9.toArray(r1)
            java.lang.String[] r9 = (java.lang.String[]) r9
            int r1 = r9.length
        L4f:
            if (r0 >= r1) goto L6b
            r3 = r9[r0]
            java.lang.String r4 = "underline"
            boolean r4 = kotlin.jvm.internal.m.b(r4, r3)
            if (r4 == 0) goto L5e
            r8.isUnderlineTextDecorationSet = r2
            goto L68
        L5e:
            java.lang.String r4 = "line-through"
            boolean r3 = kotlin.jvm.internal.m.b(r4, r3)
            if (r3 == 0) goto L68
            r8.isLineThroughTextDecorationSet = r2
        L68:
            int r0 = r0 + 1
            goto L4f
        L6b:
            r8.markUpdated()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactBaseTextShadowNode.setTextDecorationLine(java.lang.String):void");
    }

    @ReactProp(customType = "Color", defaultInt = DEFAULT_TEXT_SHADOW_COLOR, name = PROP_SHADOW_COLOR)
    public final void setTextShadowColor(int i6) {
        if (i6 != this.textShadowColor) {
            this.textShadowColor = i6;
            markUpdated();
        }
    }

    @ReactProp(name = PROP_SHADOW_OFFSET)
    public final void setTextShadowOffset(ReadableMap readableMap) {
        this.textShadowOffsetDx = 0.0f;
        this.textShadowOffsetDy = 0.0f;
        if (readableMap != null) {
            if (readableMap.hasKey("width") && !readableMap.isNull("width")) {
                this.textShadowOffsetDx = PixelUtil.toPixelFromDIP(readableMap.getDouble("width"));
            }
            if (readableMap.hasKey("height") && !readableMap.isNull("height")) {
                this.textShadowOffsetDy = PixelUtil.toPixelFromDIP(readableMap.getDouble("height"));
            }
        }
        markUpdated();
    }

    protected final void setTextShadowOffsetDx(float f6) {
        this.textShadowOffsetDx = f6;
    }

    protected final void setTextShadowOffsetDy(float f6) {
        this.textShadowOffsetDy = f6;
    }

    @ReactProp(defaultInt = 1, name = PROP_SHADOW_RADIUS)
    public final void setTextShadowRadius(float f6) {
        if (f6 == this.textShadowRadius) {
            return;
        }
        this.textShadowRadius = f6;
        markUpdated();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    @com.facebook.react.uimanager.annotations.ReactProp(name = com.facebook.react.views.text.ReactBaseTextShadowNode.PROP_TEXT_TRANSFORM)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextTransform(java.lang.String r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L52
            int r0 = r3.hashCode()
            switch(r0) {
                case -1765638420: goto L2e;
                case -514507343: goto L22;
                case 3387192: goto L16;
                case 223523538: goto La;
                default: goto L9;
            }
        L9:
            goto L36
        La:
            java.lang.String r0 = "uppercase"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L13
            goto L36
        L13:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.UPPERCASE
            goto L54
        L16:
            java.lang.String r0 = "none"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L1f
            goto L36
        L1f:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.NONE
            goto L54
        L22:
            java.lang.String r0 = "lowercase"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L2b
            goto L36
        L2b:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.LOWERCASE
            goto L54
        L2e:
            java.lang.String r0 = "capitalize"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
        L36:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid textTransform: "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "ReactNative"
            r0.AbstractC1855a.I(r0, r3)
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.UNSET
            goto L54
        L4f:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.CAPITALIZE
            goto L54
        L52:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.UNSET
        L54:
            com.facebook.react.views.text.TextAttributes r0 = r2.textAttributes
            r0.textTransform = r3
            r2.markUpdated()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactBaseTextShadowNode.setTextTransform(java.lang.String):void");
    }

    protected final void setUnderlineTextDecorationSet(boolean z6) {
        this.isUnderlineTextDecorationSet = z6;
    }

    protected final Spannable spannedFromShadowNode(ReactBaseTextShadowNode textShadowNode, String str, boolean z6, NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer) {
        int height;
        m.f(textShadowNode, "textShadowNode");
        if (z6 && nativeViewHierarchyOptimizer == null) {
            throw new IllegalStateException("nativeViewHierarchyOptimizer is required when inline views are supported");
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        HashMap map = z6 ? new HashMap() : null;
        if (str != null) {
            spannableStringBuilder.append((CharSequence) TextTransform.Companion.apply(str, textShadowNode.textAttributes.textTransform));
        }
        Companion.buildSpannedFromShadowNode(textShadowNode, spannableStringBuilder, arrayList, null, z6, map, 0);
        textShadowNode.containsImages = false;
        textShadowNode.inlineViews = map;
        int size = arrayList.size();
        float f6 = Float.NaN;
        for (int i6 = 0; i6 < size; i6++) {
            SetSpanOperation setSpanOperation = (SetSpanOperation) arrayList.get((arrayList.size() - i6) - 1);
            ReactSpan reactSpan = setSpanOperation.what;
            boolean z7 = reactSpan instanceof TextInlineImageSpan;
            if (z7 || (reactSpan instanceof TextInlineViewPlaceholderSpan)) {
                if (z7) {
                    height = ((TextInlineImageSpan) reactSpan).getHeight();
                    textShadowNode.containsImages = true;
                } else {
                    m.d(reactSpan, "null cannot be cast to non-null type com.facebook.react.views.text.internal.span.TextInlineViewPlaceholderSpan");
                    TextInlineViewPlaceholderSpan textInlineViewPlaceholderSpan = (TextInlineViewPlaceholderSpan) reactSpan;
                    int height2 = textInlineViewPlaceholderSpan.getHeight();
                    if (map == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    ReactShadowNode reactShadowNode = (ReactShadowNode) map.get(Integer.valueOf(textInlineViewPlaceholderSpan.getReactTag()));
                    if (reactShadowNode == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    if (nativeViewHierarchyOptimizer == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    nativeViewHierarchyOptimizer.handleForceViewToBeNonLayoutOnly(reactShadowNode);
                    reactShadowNode.setLayoutParent(textShadowNode);
                    height = height2;
                }
                if (Float.isNaN(f6) || height > f6) {
                    f6 = height;
                }
            }
            setSpanOperation.execute(spannableStringBuilder, i6);
        }
        textShadowNode.textAttributes.setHeightOfTallestInlineViewOrImage(f6);
        ReactTextViewManagerCallback reactTextViewManagerCallback = this.reactTextViewManagerCallback;
        if (reactTextViewManagerCallback != null) {
            reactTextViewManagerCallback.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    public /* synthetic */ ReactBaseTextShadowNode(ReactTextViewManagerCallback reactTextViewManagerCallback, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : reactTextViewManagerCallback);
    }

    @ReactProp(name = ViewProps.ACCESSIBILITY_ROLE)
    public final void setAccessibilityRole(String str) {
        if (isVirtual()) {
            this.accessibilityRole = ReactAccessibilityDelegate.AccessibilityRole.Companion.fromValue(str);
            markUpdated();
        }
    }

    @ReactProp(customType = "Color", name = ViewProps.BACKGROUND_COLOR)
    public final void setBackgroundColor(Integer num) {
        if (isVirtual()) {
            if (num != null) {
                int iIntValue = num.intValue();
                this.isBackgroundColorSet = true;
                this.backgroundColor = iIntValue;
            }
            markUpdated();
        }
    }

    @ReactProp(customType = "Color", name = ViewProps.COLOR)
    public final void setColor(Integer num) {
        if (num != null) {
            int iIntValue = num.intValue();
            this.isColorSet = true;
            this.color = iIntValue;
        }
        markUpdated();
    }

    @ReactProp(name = ViewProps.FONT_STYLE)
    public final void setFontStyle(String str) {
        int fontStyle = ReactTypefaceUtils.parseFontStyle(str);
        if (fontStyle != this.fontStyle) {
            this.fontStyle = fontStyle;
            markUpdated();
        }
    }

    @ReactProp(name = ViewProps.FONT_WEIGHT)
    public final void setFontWeight(String str) {
        int fontWeight = ReactTypefaceUtils.parseFontWeight(str);
        if (fontWeight != this.fontWeight) {
            this.fontWeight = fontWeight;
            markUpdated();
        }
    }

    @ReactProp(name = ViewProps.ROLE)
    public final void setRole(String str) {
        if (isVirtual()) {
            this.role = ReactAccessibilityDelegate.Role.Companion.fromValue(str);
            markUpdated();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0033  */
    @com.facebook.react.uimanager.annotations.ReactProp(name = com.facebook.react.uimanager.ViewProps.TEXT_BREAK_STRATEGY)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTextBreakStrategy(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 1
            if (r4 == 0) goto L4b
            int r1 = r4.hashCode()
            r2 = -1924829944(0xffffffff8d456d08, float:-6.0836553E-31)
            if (r1 == r2) goto L2b
            r2 = -902286926(0xffffffffca3831b2, float:-3017836.5)
            if (r1 == r2) goto L20
            r2 = 336871677(0x141440fd, float:7.484907E-27)
            if (r1 == r2) goto L17
            goto L33
        L17:
            java.lang.String r1 = "highQuality"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L4b
            goto L33
        L20:
            java.lang.String r1 = "simple"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L29
            goto L33
        L29:
            r0 = 0
            goto L4b
        L2b:
            java.lang.String r1 = "balanced"
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L4a
        L33:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid textBreakStrategy: "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r1 = "ReactNative"
            r0.AbstractC1855a.I(r1, r4)
            goto L4b
        L4a:
            r0 = 2
        L4b:
            r3.textBreakStrategy = r0
            r3.markUpdated()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactBaseTextShadowNode.setTextBreakStrategy(java.lang.String):void");
    }

    public ReactBaseTextShadowNode(ReactTextViewManagerCallback reactTextViewManagerCallback) {
        this.reactTextViewManagerCallback = reactTextViewManagerCallback;
        this.textAttributes = new TextAttributes();
        this.numberOfLines = -1;
        this.textBreakStrategy = 1;
        this.justificationMode = 0;
        this.fontStyle = -1;
        this.fontWeight = -1;
        this.includeFontPadding = true;
        this.textShadowColor = DEFAULT_TEXT_SHADOW_COLOR;
    }
}
