package com.facebook.react.views.text;

import T4.AbstractC0390o;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.ViewProps;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.C1714g;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TextAttributeProps {
    private static final int DEFAULT_BREAK_STRATEGY = 1;
    private static final int DEFAULT_HYPHENATION_FREQUENCY = 0;
    private static final int DEFAULT_TEXT_SHADOW_COLOR = 1426063360;
    private static final String PROP_SHADOW_COLOR = "textShadowColor";
    private static final String PROP_SHADOW_OFFSET = "textShadowOffset";
    private static final String PROP_SHADOW_OFFSET_HEIGHT = "height";
    private static final String PROP_SHADOW_OFFSET_WIDTH = "width";
    private static final String PROP_SHADOW_RADIUS = "textShadowRadius";
    private static final String PROP_TEXT_TRANSFORM = "textTransform";
    public static final int TA_KEY_ACCESSIBILITY_ROLE = 24;
    public static final int TA_KEY_ALIGNMENT = 12;
    public static final int TA_KEY_ALLOW_FONT_SCALING = 9;
    public static final int TA_KEY_BACKGROUND_COLOR = 1;
    public static final int TA_KEY_BEST_WRITING_DIRECTION = 13;
    public static final int TA_KEY_FONT_FAMILY = 3;
    public static final int TA_KEY_FONT_SIZE = 4;
    public static final int TA_KEY_FONT_SIZE_MULTIPLIER = 5;
    public static final int TA_KEY_FONT_STYLE = 7;
    public static final int TA_KEY_FONT_VARIANT = 8;
    public static final int TA_KEY_FONT_WEIGHT = 6;
    public static final int TA_KEY_FOREGROUND_COLOR = 0;
    public static final int TA_KEY_IS_HIGHLIGHTED = 22;
    public static final int TA_KEY_LAYOUT_DIRECTION = 23;
    public static final int TA_KEY_LETTER_SPACING = 10;
    public static final int TA_KEY_LINE_BREAK_STRATEGY = 25;
    public static final int TA_KEY_LINE_HEIGHT = 11;
    public static final int TA_KEY_MAX_FONT_SIZE_MULTIPLIER = 29;
    public static final int TA_KEY_OPACITY = 2;
    public static final int TA_KEY_ROLE = 26;
    public static final int TA_KEY_TEXT_DECORATION_COLOR = 14;
    public static final int TA_KEY_TEXT_DECORATION_LINE = 15;
    public static final int TA_KEY_TEXT_DECORATION_STYLE = 16;
    public static final int TA_KEY_TEXT_SHADOW_COLOR = 19;
    public static final int TA_KEY_TEXT_SHADOW_OFFSET_DX = 20;
    public static final int TA_KEY_TEXT_SHADOW_OFFSET_DY = 21;
    public static final int TA_KEY_TEXT_SHADOW_RADIUS = 18;
    public static final int TA_KEY_TEXT_TRANSFORM = 27;
    public static final int UNSET = -1;
    private ReactAccessibilityDelegate.AccessibilityRole accessibilityRole;
    private boolean allowFontScaling;
    private Integer backgroundColor;
    private Integer color;
    private String fontFamily;
    private String fontFeatureSettings;
    private int fontSize;
    private float fontSizeInput;
    private int fontStyle;
    private int fontWeight;
    private boolean includeFontPadding;
    private boolean isBackgroundColorSet;
    private boolean isColorSet;
    private boolean isLineThroughTextDecorationSet;
    private boolean isUnderlineTextDecorationSet;
    private int layoutDirection;
    private float letterSpacingInput;
    private float lineHeight;
    private float lineHeightInput;
    private float maxFontSizeMultiplier;
    private int numberOfLines;
    private float opacity;
    private ReactAccessibilityDelegate.Role role;
    private int textShadowColor;
    private float textShadowOffsetDx;
    private float textShadowOffsetDy;
    private float textShadowRadius;
    private TextTransform textTransform;
    public static final Companion Companion = new Companion(null);
    private static final int DEFAULT_JUSTIFICATION_MODE = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final ReadableArray getArrayProp(ReactStylesDiffMap reactStylesDiffMap, String str) {
            if (reactStylesDiffMap.hasKey(str)) {
                return reactStylesDiffMap.getArray(str);
            }
            return null;
        }

        private final boolean getBooleanProp(ReactStylesDiffMap reactStylesDiffMap, String str, boolean z6) {
            return reactStylesDiffMap.hasKey(str) ? reactStylesDiffMap.getBoolean(str, z6) : z6;
        }

        private final float getFloatProp(ReactStylesDiffMap reactStylesDiffMap, String str, float f6) {
            return reactStylesDiffMap.hasKey(str) ? reactStylesDiffMap.getFloat(str, f6) : f6;
        }

        private final int getIntProp(ReactStylesDiffMap reactStylesDiffMap, String str, int i6) {
            return reactStylesDiffMap.hasKey(str) ? reactStylesDiffMap.getInt(str, i6) : i6;
        }

        private final String getStringProp(ReactStylesDiffMap reactStylesDiffMap, String str) {
            if (reactStylesDiffMap.hasKey(str)) {
                return reactStylesDiffMap.getString(str);
            }
            return null;
        }

        public final TextAttributeProps fromMapBuffer(MapBuffer props) {
            m.f(props, "props");
            TextAttributeProps textAttributeProps = new TextAttributeProps(null);
            for (MapBuffer.Entry entry : props) {
                switch (entry.getKey()) {
                    case 0:
                        textAttributeProps.setColor(Integer.valueOf(entry.getIntValue()));
                        break;
                    case 1:
                        textAttributeProps.setBackgroundColor(Integer.valueOf(entry.getIntValue()));
                        break;
                    case 2:
                        textAttributeProps.opacity = (float) entry.getDoubleValue();
                        break;
                    case 3:
                        textAttributeProps.fontFamily = entry.getStringValue();
                        break;
                    case 4:
                        textAttributeProps.setFontSize((float) entry.getDoubleValue());
                        break;
                    case 6:
                        textAttributeProps.setFontWeight(entry.getStringValue());
                        break;
                    case 7:
                        textAttributeProps.setFontStyle(entry.getStringValue());
                        break;
                    case 8:
                        textAttributeProps.setFontVariant(entry.getMapBufferValue());
                        break;
                    case 9:
                        textAttributeProps.setAllowFontScaling(entry.getBooleanValue());
                        break;
                    case 10:
                        textAttributeProps.setLetterSpacing((float) entry.getDoubleValue());
                        break;
                    case 11:
                        textAttributeProps.setLineHeight((float) entry.getDoubleValue());
                        break;
                    case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                        textAttributeProps.setTextDecorationLine(entry.getStringValue());
                        break;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                        textAttributeProps.setTextShadowRadius((float) entry.getDoubleValue());
                        break;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                        textAttributeProps.setTextShadowColor(entry.getIntValue());
                        break;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                        textAttributeProps.setTextShadowOffsetDx((float) entry.getDoubleValue());
                        break;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                        textAttributeProps.setTextShadowOffsetDy((float) entry.getDoubleValue());
                        break;
                    case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                        textAttributeProps.setLayoutDirection(entry.getStringValue());
                        break;
                    case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                        textAttributeProps.setAccessibilityRole(entry.getStringValue());
                        break;
                    case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                        textAttributeProps.setRole((ReactAccessibilityDelegate.Role) ReactAccessibilityDelegate.Role.getEntries().get(entry.getIntValue()));
                        break;
                    case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                        textAttributeProps.setTextTransform(entry.getStringValue());
                        break;
                    case 29:
                        textAttributeProps.setMaxFontSizeMultiplier((float) entry.getDoubleValue());
                        break;
                }
            }
            return textAttributeProps;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final TextAttributeProps fromReadableMap(ReactStylesDiffMap props) {
            m.f(props, "props");
            TextAttributeProps textAttributeProps = new TextAttributeProps(0 == true ? 1 : 0);
            textAttributeProps.setNumberOfLines(getIntProp(props, ViewProps.NUMBER_OF_LINES, -1));
            textAttributeProps.setLineHeight(getFloatProp(props, ViewProps.LINE_HEIGHT, -1.0f));
            textAttributeProps.setLetterSpacing(getFloatProp(props, ViewProps.LETTER_SPACING, Float.NaN));
            textAttributeProps.setAllowFontScaling(getBooleanProp(props, ViewProps.ALLOW_FONT_SCALING, true));
            textAttributeProps.setMaxFontSizeMultiplier(getFloatProp(props, ViewProps.MAX_FONT_SIZE_MULTIPLIER, Float.NaN));
            textAttributeProps.setFontSize(getFloatProp(props, ViewProps.FONT_SIZE, -1.0f));
            textAttributeProps.setColor(props.hasKey(ViewProps.COLOR) ? Integer.valueOf(props.getInt(ViewProps.COLOR, 0)) : null);
            textAttributeProps.setColor(props.hasKey(ViewProps.FOREGROUND_COLOR) ? Integer.valueOf(props.getInt(ViewProps.FOREGROUND_COLOR, 0)) : null);
            textAttributeProps.setBackgroundColor(props.hasKey(ViewProps.BACKGROUND_COLOR) ? Integer.valueOf(props.getInt(ViewProps.BACKGROUND_COLOR, 0)) : null);
            textAttributeProps.opacity = getFloatProp(props, ViewProps.OPACITY, Float.NaN);
            textAttributeProps.fontFamily = getStringProp(props, ViewProps.FONT_FAMILY);
            textAttributeProps.setFontWeight(getStringProp(props, ViewProps.FONT_WEIGHT));
            textAttributeProps.setFontStyle(getStringProp(props, ViewProps.FONT_STYLE));
            textAttributeProps.setFontVariant(getArrayProp(props, ViewProps.FONT_VARIANT));
            textAttributeProps.includeFontPadding = getBooleanProp(props, ViewProps.INCLUDE_FONT_PADDING, true);
            textAttributeProps.setTextDecorationLine(getStringProp(props, ViewProps.TEXT_DECORATION_LINE));
            textAttributeProps.setTextShadowOffset(props.hasKey("textShadowOffset") ? props.getMap("textShadowOffset") : null);
            textAttributeProps.setTextShadowRadius(getFloatProp(props, "textShadowRadius", 1.0f));
            textAttributeProps.setTextShadowColor(getIntProp(props, "textShadowColor", 1426063360));
            textAttributeProps.setTextTransform(getStringProp(props, "textTransform"));
            textAttributeProps.setLayoutDirection(getStringProp(props, ViewProps.LAYOUT_DIRECTION));
            textAttributeProps.setAccessibilityRole(getStringProp(props, ViewProps.ACCESSIBILITY_ROLE));
            textAttributeProps.setRole(getStringProp(props, ViewProps.ROLE));
            return textAttributeProps;
        }

        public final TextUtils.TruncateAt getEllipsizeMode(String str) {
            if (str == null) {
                return null;
            }
            switch (str.hashCode()) {
                case -1074341483:
                    if (str.equals("middle")) {
                        return TextUtils.TruncateAt.MIDDLE;
                    }
                    return null;
                case 3056464:
                    str.equals("clip");
                    return null;
                case 3198432:
                    if (str.equals("head")) {
                        return TextUtils.TruncateAt.START;
                    }
                    return null;
                case 3552336:
                    if (str.equals("tail")) {
                        return TextUtils.TruncateAt.END;
                    }
                    return null;
                default:
                    return null;
            }
        }

        public final int getHyphenationFrequency(String str) {
            if (str == null || m.b(str, ViewProps.NONE)) {
                return 0;
            }
            return m.b(str, "normal") ? 1 : 2;
        }

        public final int getJustificationMode(ReactStylesDiffMap props, int i6) {
            m.f(props, "props");
            if (!props.hasKey(ViewProps.TEXT_ALIGN)) {
                return i6;
            }
            if (!m.b("justify", props.getString(ViewProps.TEXT_ALIGN)) || Build.VERSION.SDK_INT < 26) {
                return TextAttributeProps.DEFAULT_JUSTIFICATION_MODE;
            }
            return 1;
        }

        public final int getLayoutDirection(String str) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -1038130864) {
                    if (iHashCode != 107498) {
                        if (iHashCode == 113258 && str.equals("rtl")) {
                            return 1;
                        }
                    } else if (str.equals("ltr")) {
                        return 0;
                    }
                } else if (!str.equals("undefined")) {
                }
                AbstractC1855a.I("ReactNative", "Invalid layoutDirection: " + str);
            }
            return -1;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x003f, code lost:
        
            if (r4.equals("auto") == false) goto L31;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int getTextAlignment(com.facebook.react.uimanager.ReactStylesDiffMap r4, boolean r5, int r6) {
            /*
                r3 = this;
                java.lang.String r0 = "props"
                kotlin.jvm.internal.m.f(r4, r0)
                java.lang.String r0 = "textAlign"
                boolean r1 = r4.hasKey(r0)
                if (r1 != 0) goto Le
                return r6
            Le:
                java.lang.String r4 = r4.getString(r0)
                r6 = 0
                if (r4 == 0) goto L6d
                int r0 = r4.hashCode()
                r1 = 5
                r2 = 3
                switch(r0) {
                    case -1364013995: goto L4c;
                    case -1249482096: goto L42;
                    case 3005871: goto L39;
                    case 3317767: goto L2c;
                    case 108511772: goto L1f;
                    default: goto L1e;
                }
            L1e:
                goto L54
            L1f:
                java.lang.String r0 = "right"
                boolean r0 = r4.equals(r0)
                if (r0 != 0) goto L28
                goto L54
            L28:
                if (r5 == 0) goto L2b
                return r2
            L2b:
                return r1
            L2c:
                java.lang.String r0 = "left"
                boolean r0 = r4.equals(r0)
                if (r0 != 0) goto L35
                goto L54
            L35:
                if (r5 == 0) goto L38
                return r1
            L38:
                return r2
            L39:
                java.lang.String r5 = "auto"
                boolean r5 = r4.equals(r5)
                if (r5 != 0) goto L6d
                goto L54
            L42:
                java.lang.String r5 = "justify"
                boolean r5 = r4.equals(r5)
                if (r5 != 0) goto L4b
                goto L54
            L4b:
                return r2
            L4c:
                java.lang.String r5 = "center"
                boolean r5 = r4.equals(r5)
                if (r5 != 0) goto L6b
            L54:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                java.lang.String r0 = "Invalid textAlign: "
                r5.append(r0)
                r5.append(r4)
                java.lang.String r4 = r5.toString()
                java.lang.String r5 = "ReactNative"
                r0.AbstractC1855a.I(r5, r4)
                return r6
            L6b:
                r4 = 1
                return r4
            L6d:
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.TextAttributeProps.Companion.getTextAlignment(com.facebook.react.uimanager.ReactStylesDiffMap, boolean, int):int");
        }

        public final int getTextBreakStrategy(String str) {
            if (str == null) {
                return 1;
            }
            if (m.b(str, "simple")) {
                return 0;
            }
            return m.b(str, "balanced") ? 2 : 1;
        }

        private Companion() {
        }
    }

    public /* synthetic */ TextAttributeProps(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAccessibilityRole(String str) {
        this.accessibilityRole = str == null ? null : ReactAccessibilityDelegate.AccessibilityRole.Companion.fromValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAllowFontScaling(boolean z6) {
        if (z6 != this.allowFontScaling) {
            this.allowFontScaling = z6;
            setFontSize(this.fontSizeInput);
            setLineHeight(this.lineHeightInput);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBackgroundColor(Integer num) {
        this.isBackgroundColorSet = num != null;
        if (num != null) {
            this.backgroundColor = num;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setColor(Integer num) {
        this.isColorSet = num != null;
        if (num != null) {
            this.color = num;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFontSize(float f6) {
        this.fontSizeInput = f6;
        if (f6 != -1.0f) {
            f6 = (float) (this.allowFontScaling ? Math.ceil(PixelUtil.toPixelFromSP(f6, this.maxFontSizeMultiplier)) : Math.ceil(PixelUtil.toPixelFromDIP(f6)));
        }
        this.fontSize = (int) f6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFontStyle(String str) {
        this.fontStyle = ReactTypefaceUtils.parseFontStyle(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFontVariant(ReadableArray readableArray) {
        this.fontFeatureSettings = ReactTypefaceUtils.parseFontVariant(readableArray);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFontWeight(String str) {
        this.fontWeight = ReactTypefaceUtils.parseFontWeight(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLayoutDirection(String str) {
        this.layoutDirection = Companion.getLayoutDirection(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLetterSpacing(float f6) {
        this.letterSpacingInput = f6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLineHeight(float f6) {
        this.lineHeightInput = f6;
        this.lineHeight = f6 == -1.0f ? Float.NaN : this.allowFontScaling ? PixelUtil.toPixelFromSP$default(f6, 0.0f, 2, null) : PixelUtil.toPixelFromDIP(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMaxFontSizeMultiplier(float f6) {
        if (f6 == this.maxFontSizeMultiplier) {
            return;
        }
        this.maxFontSizeMultiplier = f6;
        setFontSize(this.fontSizeInput);
        setLineHeight(this.lineHeightInput);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setNumberOfLines(int i6) {
        if (i6 == 0) {
            i6 = -1;
        }
        this.numberOfLines = i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRole(String str) {
        if (str == null) {
            this.role = null;
        } else {
            this.role = ReactAccessibilityDelegate.Role.Companion.fromValue(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextDecorationLine(String str) {
        List listI;
        this.isUnderlineTextDecorationSet = false;
        this.isLineThroughTextDecorationSet = false;
        if (str != null) {
            List listC = new C1714g("-").c(str, 0);
            if (listC.isEmpty()) {
                listI = AbstractC0390o.i();
            } else {
                ListIterator listIterator = listC.listIterator(listC.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listI = AbstractC0390o.c0(listC, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listI = AbstractC0390o.i();
            }
            for (String str2 : (String[]) listI.toArray(new String[0])) {
                if (m.b("underline", str2)) {
                    this.isUnderlineTextDecorationSet = true;
                } else if (m.b("strikethrough", str2)) {
                    this.isLineThroughTextDecorationSet = true;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowColor(int i6) {
        if (i6 != this.textShadowColor) {
            this.textShadowColor = i6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowOffset(ReadableMap readableMap) {
        setTextShadowOffsetDx(0.0f);
        setTextShadowOffsetDy(0.0f);
        if (readableMap != null) {
            if (readableMap.hasKey("width") && !readableMap.isNull("width")) {
                setTextShadowOffsetDx(PixelUtil.toPixelFromDIP(readableMap.getDouble("width")));
            }
            if (!readableMap.hasKey("height") || readableMap.isNull("height")) {
                return;
            }
            setTextShadowOffsetDy(PixelUtil.toPixelFromDIP(readableMap.getDouble("height")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowOffsetDx(float f6) {
        this.textShadowOffsetDx = PixelUtil.toPixelFromDIP(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowOffsetDy(float f6) {
        this.textShadowOffsetDy = PixelUtil.toPixelFromDIP(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTextShadowRadius(float f6) {
        if (f6 == this.textShadowRadius) {
            return;
        }
        this.textShadowRadius = f6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextTransform(java.lang.String r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L4f
            int r0 = r3.hashCode()
            switch(r0) {
                case -1765638420: goto L2b;
                case -514507343: goto L1f;
                case 3387192: goto L16;
                case 223523538: goto La;
                default: goto L9;
            }
        L9:
            goto L33
        La:
            java.lang.String r0 = "uppercase"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L13
            goto L33
        L13:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.UPPERCASE
            goto L51
        L16:
            java.lang.String r0 = "none"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L33
        L1f:
            java.lang.String r0 = "lowercase"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L28
            goto L33
        L28:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.LOWERCASE
            goto L51
        L2b:
            java.lang.String r0 = "capitalize"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
        L33:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid textTransform: "
            r0.append(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "ReactNative"
            r0.AbstractC1855a.I(r0, r3)
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.NONE
            goto L51
        L4c:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.CAPITALIZE
            goto L51
        L4f:
            com.facebook.react.views.text.TextTransform r3 = com.facebook.react.views.text.TextTransform.NONE
        L51:
            r2.textTransform = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.TextAttributeProps.setTextTransform(java.lang.String):void");
    }

    public final ReactAccessibilityDelegate.AccessibilityRole getAccessibilityRole() {
        return this.accessibilityRole;
    }

    public final boolean getAllowFontScaling() {
        return this.allowFontScaling;
    }

    public final Integer getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Integer getColor() {
        return this.color;
    }

    public final float getEffectiveLetterSpacing() {
        return getLetterSpacing();
    }

    public final float getEffectiveLineHeight() {
        return this.lineHeight;
    }

    public final String getFontFamily() {
        return this.fontFamily;
    }

    public final String getFontFeatureSettings() {
        return this.fontFeatureSettings;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final int getFontStyle() {
        return this.fontStyle;
    }

    public final int getFontWeight() {
        return this.fontWeight;
    }

    public final int getLayoutDirection() {
        return this.layoutDirection;
    }

    public final float getLetterSpacing() {
        float pixelFromSP$default = this.allowFontScaling ? PixelUtil.toPixelFromSP$default(this.letterSpacingInput, 0.0f, 2, null) : PixelUtil.toPixelFromDIP(this.letterSpacingInput);
        int i6 = this.fontSize;
        if (i6 > 0) {
            return pixelFromSP$default / i6;
        }
        throw new IllegalArgumentException(("FontSize should be a positive value. Current value: " + i6).toString());
    }

    public final float getLineHeight() {
        return this.lineHeight;
    }

    public final float getMaxFontSizeMultiplier() {
        return this.maxFontSizeMultiplier;
    }

    public final int getNumberOfLines() {
        return this.numberOfLines;
    }

    public final float getOpacity() {
        return this.opacity;
    }

    public final ReactAccessibilityDelegate.Role getRole() {
        return this.role;
    }

    public final int getTextShadowColor() {
        return this.textShadowColor;
    }

    public final float getTextShadowOffsetDx() {
        return this.textShadowOffsetDx;
    }

    public final float getTextShadowOffsetDy() {
        return this.textShadowOffsetDy;
    }

    public final float getTextShadowRadius() {
        return this.textShadowRadius;
    }

    public final TextTransform getTextTransform$ReactAndroid_release() {
        return this.textTransform;
    }

    public final boolean isBackgroundColorSet() {
        return this.isBackgroundColorSet;
    }

    public final boolean isColorSet() {
        return this.isColorSet;
    }

    public final boolean isLineThroughTextDecorationSet() {
        return this.isLineThroughTextDecorationSet;
    }

    public final boolean isUnderlineTextDecorationSet() {
        return this.isUnderlineTextDecorationSet;
    }

    public final void setTextTransform$ReactAndroid_release(TextTransform textTransform) {
        m.f(textTransform, "<set-?>");
        this.textTransform = textTransform;
    }

    private TextAttributeProps() {
        this.lineHeight = Float.NaN;
        this.allowFontScaling = true;
        this.maxFontSizeMultiplier = Float.NaN;
        this.opacity = Float.NaN;
        this.numberOfLines = -1;
        this.fontSize = -1;
        this.fontSizeInput = -1.0f;
        this.lineHeightInput = -1.0f;
        this.letterSpacingInput = Float.NaN;
        this.layoutDirection = -1;
        this.textTransform = TextTransform.NONE;
        this.includeFontPadding = true;
        this.fontStyle = -1;
        this.fontWeight = -1;
        this.backgroundColor = 0;
        this.textShadowColor = 1426063360;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public final void setFontVariant(MapBuffer mapBuffer) {
        if (mapBuffer == null || mapBuffer.getCount() == 0) {
            this.fontFeatureSettings = null;
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<MapBuffer.Entry> it = mapBuffer.iterator();
        while (it.hasNext()) {
            String stringValue = it.next().getStringValue();
            if (stringValue != null) {
                switch (stringValue.hashCode()) {
                    case -1983120972:
                        if (!stringValue.equals("stylistic-thirteen")) {
                            break;
                        } else {
                            arrayList.add("'ss13'");
                            break;
                        }
                    case -1933522176:
                        if (!stringValue.equals("stylistic-fifteen")) {
                            break;
                        } else {
                            arrayList.add("'ss15'");
                            break;
                        }
                    case -1534462052:
                        if (!stringValue.equals("stylistic-eighteen")) {
                            break;
                        } else {
                            arrayList.add("'ss18'");
                            break;
                        }
                    case -1195362251:
                        if (!stringValue.equals("proportional-nums")) {
                            break;
                        } else {
                            arrayList.add("'pnum'");
                            break;
                        }
                    case -1061392823:
                        if (!stringValue.equals("lining-nums")) {
                            break;
                        } else {
                            arrayList.add("'lnum'");
                            break;
                        }
                    case -771984547:
                        if (!stringValue.equals("tabular-nums")) {
                            break;
                        } else {
                            arrayList.add("'tnum'");
                            break;
                        }
                    case -659678800:
                        if (!stringValue.equals("oldstyle-nums")) {
                            break;
                        } else {
                            arrayList.add("'onum'");
                            break;
                        }
                    case 296506098:
                        if (!stringValue.equals("stylistic-eight")) {
                            break;
                        } else {
                            arrayList.add("'ss08'");
                            break;
                        }
                    case 309330544:
                        if (!stringValue.equals("stylistic-seven")) {
                            break;
                        } else {
                            arrayList.add("'ss07'");
                            break;
                        }
                    case 310339585:
                        if (!stringValue.equals("stylistic-three")) {
                            break;
                        } else {
                            arrayList.add("'ss03'");
                            break;
                        }
                    case 604478526:
                        if (!stringValue.equals("stylistic-eleven")) {
                            break;
                        } else {
                            arrayList.add("'ss11'");
                            break;
                        }
                    case 979426287:
                        if (!stringValue.equals("stylistic-five")) {
                            break;
                        } else {
                            arrayList.add("'ss05'");
                            break;
                        }
                    case 979432035:
                        if (!stringValue.equals("stylistic-four")) {
                            break;
                        } else {
                            arrayList.add("'ss04'");
                            break;
                        }
                    case 979664367:
                        if (!stringValue.equals("stylistic-nine")) {
                            break;
                        } else {
                            arrayList.add("'ss09'");
                            break;
                        }
                    case 1001434505:
                        if (!stringValue.equals("stylistic-one")) {
                            break;
                        } else {
                            arrayList.add("'ss01'");
                            break;
                        }
                    case 1001438213:
                        if (!stringValue.equals("stylistic-six")) {
                            break;
                        } else {
                            arrayList.add("'ss06'");
                            break;
                        }
                    case 1001439040:
                        if (!stringValue.equals("stylistic-ten")) {
                            break;
                        } else {
                            arrayList.add("'ss10'");
                            break;
                        }
                    case 1001439599:
                        if (!stringValue.equals("stylistic-two")) {
                            break;
                        } else {
                            arrayList.add("'ss02'");
                            break;
                        }
                    case 1030714463:
                        if (!stringValue.equals("stylistic-sixteen")) {
                            break;
                        } else {
                            arrayList.add("'ss16'");
                            break;
                        }
                    case 1044065430:
                        if (!stringValue.equals("stylistic-twelve")) {
                            break;
                        } else {
                            arrayList.add("'ss12'");
                            break;
                        }
                    case 1044067310:
                        if (!stringValue.equals("stylistic-twenty")) {
                            break;
                        } else {
                            arrayList.add("'ss20'");
                            break;
                        }
                    case 1183323111:
                        if (!stringValue.equals("small-caps")) {
                            break;
                        } else {
                            arrayList.add("'smcp'");
                            break;
                        }
                    case 1463562569:
                        if (!stringValue.equals("stylistic-nineteen")) {
                            break;
                        } else {
                            arrayList.add("'ss19'");
                            break;
                        }
                    case 1648446397:
                        if (!stringValue.equals("stylistic-fourteen")) {
                            break;
                        } else {
                            arrayList.add("'ss14'");
                            break;
                        }
                    case 2097122634:
                        if (!stringValue.equals("stylistic-seventeen")) {
                            break;
                        } else {
                            arrayList.add("'ss17'");
                            break;
                        }
                }
            }
        }
        this.fontFeatureSettings = TextUtils.join(", ", arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRole(ReactAccessibilityDelegate.Role role) {
        this.role = role;
    }

    public static /* synthetic */ void getEffectiveLineHeight$annotations() {
    }
}
