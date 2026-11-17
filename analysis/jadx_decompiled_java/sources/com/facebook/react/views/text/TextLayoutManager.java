package com.facebook.react.views.text;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ReactAccessibilityDelegate;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.text.TextAttributeProps;
import com.facebook.react.views.text.internal.span.CustomLetterSpacingSpan;
import com.facebook.react.views.text.internal.span.CustomLineHeightSpan;
import com.facebook.react.views.text.internal.span.CustomStyleSpan;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.react.views.text.internal.span.ReactBackgroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactClickableSpan;
import com.facebook.react.views.text.internal.span.ReactForegroundColorSpan;
import com.facebook.react.views.text.internal.span.ReactFragmentIndexSpan;
import com.facebook.react.views.text.internal.span.ReactLinkSpan;
import com.facebook.react.views.text.internal.span.ReactOpacitySpan;
import com.facebook.react.views.text.internal.span.ReactStrikethroughSpan;
import com.facebook.react.views.text.internal.span.ReactTagSpan;
import com.facebook.react.views.text.internal.span.ReactTextPaintHolderSpan;
import com.facebook.react.views.text.internal.span.ReactUnderlineSpan;
import com.facebook.react.views.text.internal.span.ShadowStyleSpan;
import com.facebook.react.views.text.internal.span.TextInlineViewPlaceholderSpan;
import com.facebook.yoga.p;
import com.facebook.yoga.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AbstractC1648c;
import kotlin.jvm.internal.m;
import p1.AbstractC1798a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TextLayoutManager {
    public static final int AS_KEY_BASE_ATTRIBUTES = 4;
    public static final int AS_KEY_CACHE_ID = 3;
    public static final int AS_KEY_FRAGMENTS = 2;
    public static final int AS_KEY_HASH = 0;
    public static final int AS_KEY_STRING = 1;
    private static final boolean DEFAULT_ADJUST_FONT_SIZE_TO_FIT = false;
    private static final boolean DEFAULT_INCLUDE_FONT_PADDING = true;
    public static final int FR_KEY_HEIGHT = 4;
    public static final int FR_KEY_IS_ATTACHMENT = 2;
    public static final int FR_KEY_REACT_TAG = 1;
    public static final int FR_KEY_STRING = 0;
    public static final int FR_KEY_TEXT_ATTRIBUTES = 5;
    public static final int FR_KEY_WIDTH = 3;
    public static final TextLayoutManager INSTANCE = new TextLayoutManager();
    public static final int PA_KEY_ADJUST_FONT_SIZE_TO_FIT = 3;
    public static final int PA_KEY_ELLIPSIZE_MODE = 1;
    public static final int PA_KEY_HYPHENATION_FREQUENCY = 5;
    public static final int PA_KEY_INCLUDE_FONT_PADDING = 4;
    public static final int PA_KEY_MAXIMUM_FONT_SIZE = 7;
    public static final int PA_KEY_MAX_NUMBER_OF_LINES = 0;
    public static final int PA_KEY_MINIMUM_FONT_SIZE = 6;
    public static final int PA_KEY_TEXT_ALIGN_VERTICAL = 8;
    public static final int PA_KEY_TEXT_BREAK_STRATEGY = 2;
    private static final String TAG;
    private static final ConcurrentHashMap<Integer, Spannable> tagToSpannableCache;
    private static final ThreadLocal<TextPaint> textPaintInstance;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class AttachmentMetrics {
        private float height;
        private float left;
        private float top;
        private boolean wasFound;
        private float width;

        public final float getHeight() {
            return this.height;
        }

        public final float getLeft() {
            return this.left;
        }

        public final float getTop() {
            return this.top;
        }

        public final boolean getWasFound() {
            return this.wasFound;
        }

        public final float getWidth() {
            return this.width;
        }

        public final void setHeight(float f6) {
            this.height = f6;
        }

        public final void setLeft(float f6) {
            this.left = f6;
        }

        public final void setTop(float f6) {
            this.top = f6;
        }

        public final void setWasFound(boolean z6) {
            this.wasFound = z6;
        }

        public final void setWidth(float f6) {
            this.width = f6;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class FragmentAttributes {
        private final double height;
        private final boolean isAttachment;
        private final int length;
        private final TextAttributeProps props;
        private final int reactTag;
        private final double width;

        public FragmentAttributes(TextAttributeProps props, int i6, int i7, boolean z6, double d6, double d7) {
            m.f(props, "props");
            this.props = props;
            this.length = i6;
            this.reactTag = i7;
            this.isAttachment = z6;
            this.width = d6;
            this.height = d7;
        }

        public final double getHeight() {
            return this.height;
        }

        public final int getLength() {
            return this.length;
        }

        public final TextAttributeProps getProps() {
            return this.props;
        }

        public final int getReactTag() {
            return this.reactTag;
        }

        public final double getWidth() {
            return this.width;
        }

        public final boolean isAttachment() {
            return this.isAttachment;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[p.values().length];
            try {
                iArr2[p.EXACTLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[p.AT_MOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static {
        String simpleName = TextLayoutManager.class.getSimpleName();
        m.e(simpleName, "getSimpleName(...)");
        TAG = simpleName;
        textPaintInstance = new ThreadLocal<TextPaint>() { // from class: com.facebook.react.views.text.TextLayoutManager$textPaintInstance$1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public TextPaint initialValue() {
                return new TextPaint(1);
            }
        };
        tagToSpannableCache = new ConcurrentHashMap<>();
    }

    private TextLayoutManager() {
    }

    public static final void adjustSpannableFontToFit(Spannable spannable, float f6, p widthYogaMeasureMode, float f7, p heightYogaMeasureMode, float f8, int i6, boolean z6, int i7, int i8, Layout.Alignment alignment, int i9, TextPaint textPaint) {
        Spannable text = spannable;
        TextPaint paint = textPaint;
        m.f(text, "text");
        m.f(widthYogaMeasureMode, "widthYogaMeasureMode");
        m.f(heightYogaMeasureMode, "heightYogaMeasureMode");
        m.f(alignment, "alignment");
        m.f(paint, "paint");
        TextLayoutManager textLayoutManager = INSTANCE;
        BoringLayout.Metrics metricsIsBoring = textLayoutManager.isBoring(text, paint);
        Layout layoutCreateLayout = textLayoutManager.createLayout(text, metricsIsBoring, f6, widthYogaMeasureMode, z6, i7, i8, alignment, i9, null, -1, paint);
        int iDpToPx = (int) (Float.isNaN(f8) ? PixelUtil.INSTANCE.dpToPx(4) : f8);
        int i10 = 0;
        Class<ReactAbsoluteSizeSpan> cls = ReactAbsoluteSizeSpan.class;
        Iterator itA = AbstractC1648c.a((ReactAbsoluteSizeSpan[]) text.getSpans(0, text.length(), cls));
        int iMax = iDpToPx;
        while (itA.hasNext()) {
            iMax = Math.max(iMax, ((ReactAbsoluteSizeSpan) itA.next()).getSize());
        }
        int i11 = iMax;
        while (i11 > iDpToPx) {
            if ((i6 == -1 || i6 == 0 || layoutCreateLayout.getLineCount() <= i6) && ((heightYogaMeasureMode == p.UNDEFINED || layoutCreateLayout.getHeight() <= f7) && (text.length() != 1 || layoutCreateLayout.getLineWidth(i10) <= f6))) {
                return;
            }
            int iMax2 = i11 - Math.max(1, (int) PixelUtil.INSTANCE.dpToPx(1));
            float f9 = iMax2 / iMax;
            paint.setTextSize(Math.max((int) (paint.getTextSize() * f9), iDpToPx));
            Iterator itA2 = AbstractC1648c.a((ReactAbsoluteSizeSpan[]) text.getSpans(i10, text.length(), cls));
            while (itA2.hasNext()) {
                ReactAbsoluteSizeSpan reactAbsoluteSizeSpan = (ReactAbsoluteSizeSpan) itA2.next();
                text.setSpan(new ReactAbsoluteSizeSpan(Math.max((int) (reactAbsoluteSizeSpan.getSize() * f9), iDpToPx)), text.getSpanStart(reactAbsoluteSizeSpan), text.getSpanEnd(reactAbsoluteSizeSpan), text.getSpanFlags(reactAbsoluteSizeSpan));
                text.removeSpan(reactAbsoluteSizeSpan);
            }
            if (metricsIsBoring != null) {
                metricsIsBoring = INSTANCE.isBoring(text, paint);
            }
            layoutCreateLayout = INSTANCE.createLayout(text, metricsIsBoring, f6, widthYogaMeasureMode, z6, i7, i8, alignment, i9, null, -1, paint);
            text = spannable;
            paint = textPaint;
            i11 = iMax2;
            iMax = iMax;
            cls = cls;
            i10 = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x009a, code lost:
    
        if (com.facebook.react.internal.featureflags.ReactNativeFeatureFlags.enablePreparedTextLayout() == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009c, code lost:
    
        r22.add(new com.facebook.react.views.text.internal.span.SetSpanOperation(r6, r8, new com.facebook.react.views.text.internal.span.ReactLinkSpan(r3)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00aa, code lost:
    
        r22.add(new com.facebook.react.views.text.internal.span.SetSpanOperation(r6, r8, new com.facebook.react.views.text.internal.span.ReactClickableSpan(r11)));
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void buildSpannableFromFragments(android.content.Context r19, com.facebook.react.common.mapbuffer.MapBuffer r20, android.text.SpannableStringBuilder r21, java.util.List<com.facebook.react.views.text.internal.span.SetSpanOperation> r22, int[] r23) {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.TextLayoutManager.buildSpannableFromFragments(android.content.Context, com.facebook.react.common.mapbuffer.MapBuffer, android.text.SpannableStringBuilder, java.util.List, int[]):void");
    }

    private final Spannable buildSpannableFromFragmentsOptimized(Context context, MapBuffer mapBuffer, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        ArrayList<FragmentAttributes> arrayList = new ArrayList(mapBuffer.getCount());
        int count = mapBuffer.getCount();
        int i6 = 0;
        int i7 = 0;
        while (true) {
            if (i7 >= count) {
                break;
            }
            MapBuffer mapBuffer2 = mapBuffer.getMapBuffer(i7);
            TextAttributeProps textAttributePropsFromMapBuffer = TextAttributeProps.Companion.fromMapBuffer(mapBuffer2.getMapBuffer(5));
            String strApply = TextTransform.Companion.apply(mapBuffer2.getString(0), textAttributePropsFromMapBuffer.getTextTransform$ReactAndroid_release());
            sb.append(strApply);
            int length = strApply.length();
            int i8 = mapBuffer2.contains(1) ? mapBuffer2.getInt(1) : -1;
            boolean z6 = mapBuffer2.contains(2) && mapBuffer2.getBoolean(2);
            double d6 = Double.NaN;
            double d7 = mapBuffer2.contains(3) ? mapBuffer2.getDouble(3) : Double.NaN;
            if (mapBuffer2.contains(4)) {
                d6 = mapBuffer2.getDouble(4);
            }
            arrayList.add(new FragmentAttributes(textAttributePropsFromMapBuffer, length, i8, z6, d7, d6));
            i7++;
        }
        SpannableString spannableString = new SpannableString(sb);
        int i9 = 0;
        for (FragmentAttributes fragmentAttributes : arrayList) {
            int i10 = i6 + 1;
            int length2 = fragmentAttributes.getLength() + i9;
            int i11 = i9 == 0 ? 18 : 34;
            if (fragmentAttributes.isAttachment()) {
                spannableString.setSpan(new TextInlineViewPlaceholderSpan(fragmentAttributes.getReactTag(), (int) PixelUtil.toPixelFromSP(fragmentAttributes.getWidth()), (int) PixelUtil.toPixelFromSP(fragmentAttributes.getHeight())), i9, length2, i11);
            } else {
                if (fragmentAttributes.getProps().getRole() == null ? fragmentAttributes.getProps().getAccessibilityRole() == ReactAccessibilityDelegate.AccessibilityRole.LINK : fragmentAttributes.getProps().getRole() == ReactAccessibilityDelegate.Role.LINK) {
                    if (ReactNativeFeatureFlags.enablePreparedTextLayout()) {
                        spannableString.setSpan(new ReactLinkSpan(i6), i9, length2, i11);
                    } else {
                        spannableString.setSpan(new ReactClickableSpan(fragmentAttributes.getReactTag()), i9, length2, i11);
                    }
                }
                if (fragmentAttributes.getProps().isColorSet()) {
                    Integer color = fragmentAttributes.getProps().getColor();
                    spannableString.setSpan(color != null ? new ReactForegroundColorSpan(color.intValue()) : null, i9, length2, i11);
                }
                if (fragmentAttributes.getProps().isBackgroundColorSet()) {
                    Integer backgroundColor = fragmentAttributes.getProps().getBackgroundColor();
                    spannableString.setSpan(backgroundColor != null ? new ReactBackgroundColorSpan(backgroundColor.intValue()) : null, i9, length2, i11);
                }
                if (!Float.isNaN(fragmentAttributes.getProps().getOpacity())) {
                    spannableString.setSpan(new ReactOpacitySpan(fragmentAttributes.getProps().getOpacity()), i9, length2, i11);
                }
                if (!Float.isNaN(fragmentAttributes.getProps().getLetterSpacing())) {
                    spannableString.setSpan(new CustomLetterSpacingSpan(fragmentAttributes.getProps().getLetterSpacing()), i9, length2, i11);
                }
                spannableString.setSpan(new ReactAbsoluteSizeSpan(fragmentAttributes.getProps().getFontSize()), i9, length2, i11);
                if (fragmentAttributes.getProps().getFontStyle() != -1 || fragmentAttributes.getProps().getFontWeight() != -1 || fragmentAttributes.getProps().getFontFamily() != null) {
                    int fontStyle = fragmentAttributes.getProps().getFontStyle();
                    int fontWeight = fragmentAttributes.getProps().getFontWeight();
                    String fontFeatureSettings = fragmentAttributes.getProps().getFontFeatureSettings();
                    String fontFamily = fragmentAttributes.getProps().getFontFamily();
                    AssetManager assets = context.getAssets();
                    m.e(assets, "getAssets(...)");
                    spannableString.setSpan(new CustomStyleSpan(fontStyle, fontWeight, fontFeatureSettings, fontFamily, assets), i9, length2, i11);
                }
                if (fragmentAttributes.getProps().isUnderlineTextDecorationSet()) {
                    spannableString.setSpan(new ReactUnderlineSpan(), i9, length2, i11);
                }
                if (fragmentAttributes.getProps().isLineThroughTextDecorationSet()) {
                    spannableString.setSpan(new ReactStrikethroughSpan(), i9, length2, i11);
                }
                if ((fragmentAttributes.getProps().getTextShadowOffsetDx() != 0.0f || fragmentAttributes.getProps().getTextShadowOffsetDy() != 0.0f || fragmentAttributes.getProps().getTextShadowRadius() != 0.0f) && Color.alpha(fragmentAttributes.getProps().getTextShadowColor()) != 0) {
                    spannableString.setSpan(new ShadowStyleSpan(fragmentAttributes.getProps().getTextShadowOffsetDx(), fragmentAttributes.getProps().getTextShadowOffsetDy(), fragmentAttributes.getProps().getTextShadowRadius(), fragmentAttributes.getProps().getTextShadowColor()), i9, length2, i11);
                }
                if (!Float.isNaN(fragmentAttributes.getProps().getLineHeight())) {
                    spannableString.setSpan(new CustomLineHeightSpan(fragmentAttributes.getProps().getLineHeight()), i9, length2, i11);
                }
                if (ReactNativeFeatureFlags.enablePreparedTextLayout()) {
                    spannableString.setSpan(new ReactFragmentIndexSpan(i6), i9, length2, i11);
                    if (iArr != null) {
                        iArr[i6] = fragmentAttributes.getReactTag();
                    }
                } else {
                    spannableString.setSpan(new ReactTagSpan(fragmentAttributes.getReactTag()), i9, length2, i11);
                }
            }
            i6 = i10;
            i9 = length2;
        }
        return spannableString;
    }

    private final float calculateHeight(Layout layout, float f6, p pVar, int i6) {
        if (pVar != p.EXACTLY) {
            float lineBottom = layout.getLineBottom(i6 - 1);
            if (pVar != p.AT_MOST || lineBottom <= f6) {
                return lineBottom;
            }
        }
        return f6;
    }

    private final int calculateLineCount(Layout layout, int i6) {
        return (i6 == -1 || i6 == 0) ? layout.getLineCount() : Math.min(i6, layout.getLineCount());
    }

    private final float calculateWidth(Layout layout, Spanned spanned, float f6, p pVar, int i6) {
        return pVar == p.EXACTLY ? f6 : layout.getWidth();
    }

    private final Layout createLayout(Spannable spannable, BoringLayout.Metrics metrics, float f6, p pVar, boolean z6, int i6, int i7, Layout.Alignment alignment, int i8, TextUtils.TruncateAt truncateAt, int i9, TextPaint textPaint) {
        if (metrics != null && (pVar == p.UNDEFINED || metrics.width <= ((float) Math.floor(f6)))) {
            BoringLayout boringLayoutMake = BoringLayout.make(spannable, textPaint, pVar == p.EXACTLY ? (int) Math.floor(f6) : metrics.width, alignment, 1.0f, 0.0f, metrics, z6);
            m.e(boringLayoutMake, "make(...)");
            return boringLayoutMake;
        }
        int iCeil = (int) Math.ceil(Layout.getDesiredWidth(spannable, textPaint));
        int i10 = WhenMappings.$EnumSwitchMapping$1[pVar.ordinal()];
        if (i10 == 1) {
            iCeil = (int) Math.floor(f6);
        } else if (i10 == 2) {
            iCeil = Math.min(iCeil, (int) Math.floor(f6));
        }
        StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, iCeil).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z6).setBreakStrategy(i6).setHyphenationFrequency(i7);
        m.e(hyphenationFrequency, "setHyphenationFrequency(...)");
        if (i9 != -1 && i9 != 0) {
            hyphenationFrequency.setEllipsize(truncateAt).setMaxLines(i9);
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 26) {
            hyphenationFrequency.setJustificationMode(i8);
        }
        if (i11 >= 28) {
            hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout staticLayoutBuild = hyphenationFrequency.build();
        m.e(staticLayoutBuild, "build(...)");
        return staticLayoutBuild;
    }

    private final Layout createLayoutForMeasurement(Context context, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f6, p pVar, float f7, p pVar2, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        Spannable orCreateSpannableForText = getOrCreateSpannableForText(context, mapBuffer, reactTextViewManagerCallback);
        return createLayout(orCreateSpannableForText, mapBuffer.contains(3) ? ((ReactTextPaintHolderSpan[]) orCreateSpannableForText.getSpans(0, 0, ReactTextPaintHolderSpan.class))[0].getTextPaint() : scratchPaintWithAttributes(TextAttributeProps.Companion.fromMapBuffer(mapBuffer.getMapBuffer(4)), context), mapBuffer, mapBuffer2, f6, pVar, f7, pVar2);
    }

    public static final PreparedLayout createPreparedLayout(Context context, ReadableMapBuffer attributedString, ReadableMapBuffer paragraphAttributes, float f6, p widthYogaMeasureMode, float f7, p heightYogaMeasureMode, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        m.f(context, "context");
        m.f(attributedString, "attributedString");
        m.f(paragraphAttributes, "paragraphAttributes");
        m.f(widthYogaMeasureMode, "widthYogaMeasureMode");
        m.f(heightYogaMeasureMode, "heightYogaMeasureMode");
        ReadableMapBuffer mapBuffer = attributedString.getMapBuffer(2);
        int[] iArr = new int[mapBuffer.getCount()];
        TextLayoutManager textLayoutManager = INSTANCE;
        Layout layoutCreateLayout = textLayoutManager.createLayout(textLayoutManager.createSpannableFromAttributedString(context, mapBuffer, reactTextViewManagerCallback, iArr), textLayoutManager.newPaintWithAttributes(TextAttributeProps.Companion.fromMapBuffer(attributedString.getMapBuffer(4)), context), attributedString, paragraphAttributes, f6, widthYogaMeasureMode, f7, heightYogaMeasureMode);
        int i6 = paragraphAttributes.contains(0) ? paragraphAttributes.getInt(0) : -1;
        return new PreparedLayout(layoutCreateLayout, i6, textLayoutManager.getVerticalOffset(layoutCreateLayout, paragraphAttributes, f7, heightYogaMeasureMode, i6), iArr);
    }

    private final Spannable createSpannableFromAttributedString(Context context, MapBuffer mapBuffer, ReactTextViewManagerCallback reactTextViewManagerCallback, int[] iArr) {
        if (ReactNativeFeatureFlags.enableAndroidTextMeasurementOptimizations()) {
            Spannable spannableBuildSpannableFromFragmentsOptimized = buildSpannableFromFragmentsOptimized(context, mapBuffer, iArr);
            if (reactTextViewManagerCallback != null) {
                reactTextViewManagerCallback.onPostProcessSpannable(spannableBuildSpannableFromFragmentsOptimized);
            }
            return spannableBuildSpannableFromFragmentsOptimized;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        buildSpannableFromFragments(context, mapBuffer, spannableStringBuilder, arrayList, iArr);
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.get((arrayList.size() - i6) - 1).execute(spannableStringBuilder, i6);
        }
        if (reactTextViewManagerCallback != null) {
            reactTextViewManagerCallback.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    private final Layout.Alignment getTextAlignment(MapBuffer mapBuffer, Spannable spannable, String str) {
        boolean z6 = isRTL(mapBuffer) != TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        Layout.Alignment alignment = z6 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        return str == null ? alignment : m.b(str, "center") ? Layout.Alignment.ALIGN_CENTER : m.b(str, ViewProps.RIGHT) ? z6 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : alignment;
    }

    private final String getTextAlignmentAttr(MapBuffer mapBuffer) {
        if (!mapBuffer.contains(2)) {
            return null;
        }
        MapBuffer mapBuffer2 = mapBuffer.getMapBuffer(2);
        if (mapBuffer2.getCount() != 0) {
            MapBuffer mapBuffer3 = mapBuffer2.getMapBuffer(0).getMapBuffer(5);
            if (mapBuffer3.contains(12)) {
                return mapBuffer3.getString(12);
            }
        }
        return null;
    }

    public static final int getTextGravity(MapBuffer attributedString, Spannable spanned) {
        m.f(attributedString, "attributedString");
        m.f(spanned, "spanned");
        TextLayoutManager textLayoutManager = INSTANCE;
        Layout.Alignment textAlignment = textLayoutManager.getTextAlignment(attributedString, spanned, textLayoutManager.getTextAlignmentAttr(attributedString));
        boolean zIsRtl = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spanned, 0, spanned.length());
        int i6 = WhenMappings.$EnumSwitchMapping$0[textAlignment.ordinal()];
        if (i6 == 1) {
            return zIsRtl ? 5 : 3;
        }
        if (i6 == 2) {
            return zIsRtl ? 3 : 5;
        }
        if (i6 == 3) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int getTextJustificationMode(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return -1;
        }
        return (str == null || !m.b(str, "justified")) ? 0 : 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (r4.equals("auto") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        if (r4.equals(com.facebook.react.uimanager.ViewProps.TOP) == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final float getVerticalOffset(android.text.Layout r3, com.facebook.react.common.mapbuffer.ReadableMapBuffer r4, float r5, com.facebook.yoga.p r6, int r7) {
        /*
            r2 = this;
            r0 = 8
            boolean r1 = r4.contains(r0)
            if (r1 == 0) goto Ld
            java.lang.String r4 = r4.getString(r0)
            goto Le
        Ld:
            r4 = 0
        Le:
            r0 = 0
            if (r4 != 0) goto L12
            return r0
        L12:
            int r1 = r3.getHeight()
            int r7 = r2.calculateLineCount(r3, r7)
            float r3 = r2.calculateHeight(r3, r5, r6, r7)
            float r5 = (float) r1
            int r6 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r6 <= 0) goto L24
            return r0
        L24:
            int r6 = r4.hashCode()
            switch(r6) {
                case -1383228885: goto L4d;
                case -1364013995: goto L3f;
                case 115029: goto L35;
                case 3005871: goto L2c;
                default: goto L2b;
            }
        L2b:
            goto L55
        L2c:
            java.lang.String r3 = "auto"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L3e
            goto L55
        L35:
            java.lang.String r3 = "top"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L3e
            goto L55
        L3e:
            return r0
        L3f:
            java.lang.String r6 = "center"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L48
            goto L55
        L48:
            float r3 = r3 - r5
            r4 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r4
            return r3
        L4d:
            java.lang.String r6 = "bottom"
            boolean r6 = r4.equals(r6)
            if (r6 != 0) goto L6c
        L55:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "Invalid textAlignVertical: "
            r3.append(r5)
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "ReactNative"
            r0.AbstractC1855a.I(r4, r3)
            return r0
        L6c:
            float r3 = r3 - r5
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.TextLayoutManager.getVerticalOffset(android.text.Layout, com.facebook.react.common.mapbuffer.ReadableMapBuffer, float, com.facebook.yoga.p, int):float");
    }

    private final BoringLayout.Metrics isBoring(Spannable spannable, TextPaint textPaint) {
        return Build.VERSION.SDK_INT < 33 ? BoringLayout.isBoring(spannable, textPaint) : BoringLayout.isBoring(spannable, textPaint, TextDirectionHeuristics.FIRSTSTRONG_LTR, true, null);
    }

    public static final WritableArray measureLines(Context context, MapBuffer attributedString, MapBuffer paragraphAttributes, float f6, float f7, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        m.f(context, "context");
        m.f(attributedString, "attributedString");
        m.f(paragraphAttributes, "paragraphAttributes");
        TextLayoutManager textLayoutManager = INSTANCE;
        p pVar = p.EXACTLY;
        Layout layoutCreateLayoutForMeasurement = textLayoutManager.createLayoutForMeasurement(context, attributedString, paragraphAttributes, f6, pVar, f7, pVar, reactTextViewManagerCallback);
        CharSequence text = layoutCreateLayoutForMeasurement.getText();
        m.e(text, "getText(...)");
        return FontMetricsUtil.getFontMetrics(text, layoutCreateLayoutForMeasurement, context);
    }

    public static final float[] measurePreparedLayout(PreparedLayout preparedLayout, float f6, p widthYogaMeasureMode, float f7, p heightYogaMeasureMode) {
        m.f(preparedLayout, "preparedLayout");
        m.f(widthYogaMeasureMode, "widthYogaMeasureMode");
        m.f(heightYogaMeasureMode, "heightYogaMeasureMode");
        Layout layout = preparedLayout.getLayout();
        CharSequence text = layout.getText();
        m.d(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int maximumNumberOfLines = preparedLayout.getMaximumNumberOfLines();
        TextLayoutManager textLayoutManager = INSTANCE;
        int iCalculateLineCount = textLayoutManager.calculateLineCount(layout, maximumNumberOfLines);
        float fCalculateWidth = textLayoutManager.calculateWidth(layout, spanned, f6, widthYogaMeasureMode, iCalculateLineCount);
        float fCalculateHeight = textLayoutManager.calculateHeight(layout, f7, heightYogaMeasureMode, iCalculateLineCount);
        ArrayList arrayList = new ArrayList();
        PixelUtil pixelUtil = PixelUtil.INSTANCE;
        arrayList.add(Float.valueOf(pixelUtil.pxToDp(fCalculateWidth)));
        arrayList.add(Float.valueOf(pixelUtil.pxToDp(fCalculateHeight)));
        AttachmentMetrics attachmentMetrics = new AttachmentMetrics();
        int iNextAttachmentMetrics = 0;
        while (iNextAttachmentMetrics < spanned.length()) {
            iNextAttachmentMetrics = textLayoutManager.nextAttachmentMetrics(layout, spanned, fCalculateWidth, iCalculateLineCount, iNextAttachmentMetrics, preparedLayout.getVerticalOffset(), attachmentMetrics);
            if (attachmentMetrics.getWasFound()) {
                PixelUtil pixelUtil2 = PixelUtil.INSTANCE;
                arrayList.add(Float.valueOf(pixelUtil2.pxToDp(attachmentMetrics.getTop())));
                arrayList.add(Float.valueOf(pixelUtil2.pxToDp(attachmentMetrics.getLeft())));
                arrayList.add(Float.valueOf(pixelUtil2.pxToDp(attachmentMetrics.getWidth())));
                arrayList.add(Float.valueOf(pixelUtil2.pxToDp(attachmentMetrics.getHeight())));
            }
        }
        float[] fArr = new float[arrayList.size()];
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            Object obj = arrayList.get(i6);
            m.e(obj, "get(...)");
            fArr[i6] = ((Number) obj).floatValue();
        }
        return fArr;
    }

    public static final long measureText(Context context, MapBuffer attributedString, MapBuffer paragraphAttributes, float f6, p widthYogaMeasureMode, float f7, p heightYogaMeasureMode, ReactTextViewManagerCallback reactTextViewManagerCallback, float[] fArr) {
        m.f(context, "context");
        m.f(attributedString, "attributedString");
        m.f(paragraphAttributes, "paragraphAttributes");
        m.f(widthYogaMeasureMode, "widthYogaMeasureMode");
        m.f(heightYogaMeasureMode, "heightYogaMeasureMode");
        TextLayoutManager textLayoutManager = INSTANCE;
        Layout layoutCreateLayoutForMeasurement = textLayoutManager.createLayoutForMeasurement(context, attributedString, paragraphAttributes, f6, widthYogaMeasureMode, f7, heightYogaMeasureMode, reactTextViewManagerCallback);
        int iNextAttachmentMetrics = 0;
        int i6 = paragraphAttributes.contains(0) ? paragraphAttributes.getInt(0) : -1;
        CharSequence text = layoutCreateLayoutForMeasurement.getText();
        m.d(text, "null cannot be cast to non-null type android.text.Spanned");
        Spanned spanned = (Spanned) text;
        int iCalculateLineCount = textLayoutManager.calculateLineCount(layoutCreateLayoutForMeasurement, i6);
        float fCalculateWidth = textLayoutManager.calculateWidth(layoutCreateLayoutForMeasurement, spanned, f6, widthYogaMeasureMode, iCalculateLineCount);
        float fCalculateHeight = textLayoutManager.calculateHeight(layoutCreateLayoutForMeasurement, f7, heightYogaMeasureMode, iCalculateLineCount);
        if (fArr != null) {
            AttachmentMetrics attachmentMetrics = new AttachmentMetrics();
            int i7 = 0;
            while (iNextAttachmentMetrics < spanned.length()) {
                iNextAttachmentMetrics = INSTANCE.nextAttachmentMetrics(layoutCreateLayoutForMeasurement, spanned, fCalculateWidth, iCalculateLineCount, iNextAttachmentMetrics, 0.0f, attachmentMetrics);
                if (attachmentMetrics.getWasFound()) {
                    PixelUtil pixelUtil = PixelUtil.INSTANCE;
                    fArr[i7] = pixelUtil.pxToDp(attachmentMetrics.getTop());
                    fArr[i7 + 1] = pixelUtil.pxToDp(attachmentMetrics.getLeft());
                    i7 += 2;
                }
            }
        }
        PixelUtil pixelUtil2 = PixelUtil.INSTANCE;
        return q.a(pixelUtil2.pxToDp(fCalculateWidth), pixelUtil2.pxToDp(fCalculateHeight));
    }

    private final TextPaint newPaintWithAttributes(TextAttributeProps textAttributeProps, Context context) {
        TextPaint textPaint = new TextPaint(1);
        updateTextPaint(textPaint, textAttributeProps, context);
        return textPaint;
    }

    private final int nextAttachmentMetrics(Layout layout, Spanned spanned, float f6, int i6, int i7, float f7, AttachmentMetrics attachmentMetrics) {
        float primaryHorizontal;
        int iNextSpanTransition = spanned.nextSpanTransition(i7, spanned.length(), TextInlineViewPlaceholderSpan.class);
        TextInlineViewPlaceholderSpan[] textInlineViewPlaceholderSpanArr = (TextInlineViewPlaceholderSpan[]) spanned.getSpans(i7, iNextSpanTransition, TextInlineViewPlaceholderSpan.class);
        if (textInlineViewPlaceholderSpanArr.length == 0) {
            attachmentMetrics.setWasFound(false);
            return iNextSpanTransition;
        }
        AbstractC1798a.a(textInlineViewPlaceholderSpanArr.length == 1);
        TextInlineViewPlaceholderSpan textInlineViewPlaceholderSpan = textInlineViewPlaceholderSpanArr[0];
        int spanStart = spanned.getSpanStart(textInlineViewPlaceholderSpan);
        int lineForOffset = layout.getLineForOffset(spanStart);
        boolean z6 = layout.getEllipsisCount(lineForOffset) > 0;
        if (lineForOffset > i6 || (z6 && spanStart >= layout.getLineStart(lineForOffset) + layout.getEllipsisStart(lineForOffset))) {
            attachmentMetrics.setTop(Float.NaN);
            attachmentMetrics.setLeft(Float.NaN);
        } else {
            float width = textInlineViewPlaceholderSpan.getWidth();
            float height = textInlineViewPlaceholderSpan.getHeight();
            boolean zIsRtlCharAt = layout.isRtlCharAt(spanStart);
            boolean z7 = layout.getParagraphDirection(lineForOffset) == -1;
            if (ReactNativeFeatureFlags.disableOldAndroidAttachmentMetricsWorkarounds() || spanStart != spanned.length() - 1) {
                primaryHorizontal = z7 == zIsRtlCharAt ? layout.getPrimaryHorizontal(spanStart) : layout.getSecondaryHorizontal(spanStart);
                if (!ReactNativeFeatureFlags.disableOldAndroidAttachmentMetricsWorkarounds() && z7 && !zIsRtlCharAt) {
                    primaryHorizontal = f6 - (layout.getLineRight(lineForOffset) - primaryHorizontal);
                }
                if (zIsRtlCharAt) {
                    primaryHorizontal -= width;
                }
                attachmentMetrics.setTop(layout.getLineBaseline(lineForOffset) - height);
                attachmentMetrics.setLeft(primaryHorizontal);
            } else {
                float lineWidth = (spanned.length() <= 0 || spanned.charAt(layout.getLineEnd(lineForOffset) - 1) != '\n') ? layout.getLineWidth(lineForOffset) : layout.getLineMax(lineForOffset);
                if (z7) {
                    primaryHorizontal = f6 - lineWidth;
                    attachmentMetrics.setTop(layout.getLineBaseline(lineForOffset) - height);
                    attachmentMetrics.setLeft(primaryHorizontal);
                } else {
                    primaryHorizontal = layout.getLineRight(lineForOffset);
                    primaryHorizontal -= width;
                    attachmentMetrics.setTop(layout.getLineBaseline(lineForOffset) - height);
                    attachmentMetrics.setLeft(primaryHorizontal);
                }
            }
        }
        attachmentMetrics.setTop(attachmentMetrics.getTop() + f7);
        attachmentMetrics.setWasFound(true);
        attachmentMetrics.setWidth(textInlineViewPlaceholderSpan.getWidth());
        attachmentMetrics.setHeight(textInlineViewPlaceholderSpan.getHeight());
        return iNextSpanTransition;
    }

    private final TextPaint scratchPaintWithAttributes(TextAttributeProps textAttributeProps, Context context) {
        TextPaint textPaint = textPaintInstance.get();
        if (textPaint == null) {
            throw new IllegalStateException("Required value was null.");
        }
        TextPaint textPaint2 = textPaint;
        textPaint2.setTypeface(null);
        textPaint2.setTextSize(12.0f);
        textPaint2.setFakeBoldText(false);
        textPaint2.setTextSkewX(0.0f);
        updateTextPaint(textPaint2, textAttributeProps, context);
        return textPaint2;
    }

    private final void updateTextPaint(TextPaint textPaint, TextAttributeProps textAttributeProps, Context context) {
        if (textAttributeProps.getFontSize() != -1) {
            textPaint.setTextSize(textAttributeProps.getFontSize());
        }
        if (textAttributeProps.getFontStyle() == -1 && textAttributeProps.getFontWeight() == -1 && textAttributeProps.getFontFamily() == null) {
            return;
        }
        int fontStyle = textAttributeProps.getFontStyle();
        int fontWeight = textAttributeProps.getFontWeight();
        String fontFamily = textAttributeProps.getFontFamily();
        AssetManager assets = context.getAssets();
        m.e(assets, "getAssets(...)");
        Typeface typefaceApplyStyles = ReactTypefaceUtils.applyStyles(null, fontStyle, fontWeight, fontFamily, assets);
        textPaint.setTypeface(typefaceApplyStyles);
        if (textAttributeProps.getFontStyle() == -1 || textAttributeProps.getFontStyle() == typefaceApplyStyles.getStyle()) {
            return;
        }
        int fontStyle2 = textAttributeProps.getFontStyle() & (~typefaceApplyStyles.getStyle());
        textPaint.setFakeBoldText((fontStyle2 & 1) != 0);
        textPaint.setTextSkewX((fontStyle2 & 2) != 0 ? -0.25f : 0.0f);
    }

    public final void deleteCachedSpannableForTag(int i6) {
        tagToSpannableCache.remove(Integer.valueOf(i6));
    }

    public final Spannable getOrCreateSpannableForText(Context context, MapBuffer attributedString, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        m.f(context, "context");
        m.f(attributedString, "attributedString");
        if (!attributedString.contains(3)) {
            return createSpannableFromAttributedString(context, attributedString.getMapBuffer(2), reactTextViewManagerCallback, null);
        }
        Spannable spannable = tagToSpannableCache.get(Integer.valueOf(attributedString.getInt(3)));
        if (spannable != null) {
            return spannable;
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final boolean isRTL(MapBuffer attributedString) {
        m.f(attributedString, "attributedString");
        if (!attributedString.contains(2)) {
            return false;
        }
        MapBuffer mapBuffer = attributedString.getMapBuffer(2);
        if (mapBuffer.getCount() == 0) {
            return false;
        }
        MapBuffer mapBuffer2 = mapBuffer.getMapBuffer(0).getMapBuffer(5);
        return mapBuffer2.contains(23) && TextAttributeProps.Companion.getLayoutDirection(mapBuffer2.getString(23)) == 1;
    }

    public final void setCachedSpannableForTag(int i6, Spannable sp) {
        m.f(sp, "sp");
        tagToSpannableCache.put(Integer.valueOf(i6), sp);
    }

    private final Layout createLayout(Spannable spannable, TextPaint textPaint, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f6, p pVar, float f7, p pVar2) {
        Spannable spannable2;
        TextPaint textPaint2;
        BoringLayout.Metrics metrics;
        TextUtils.TruncateAt truncateAt;
        boolean z6;
        int i6;
        int i7;
        BoringLayout.Metrics metricsIsBoring = isBoring(spannable, textPaint);
        TextAttributeProps.Companion companion = TextAttributeProps.Companion;
        int textBreakStrategy = companion.getTextBreakStrategy(mapBuffer2.getString(2));
        boolean z7 = mapBuffer2.contains(4) ? mapBuffer2.getBoolean(4) : true;
        int hyphenationFrequency = companion.getHyphenationFrequency(mapBuffer2.getString(5));
        boolean z8 = mapBuffer2.contains(3) ? mapBuffer2.getBoolean(3) : false;
        int i8 = mapBuffer2.contains(0) ? mapBuffer2.getInt(0) : -1;
        TextUtils.TruncateAt ellipsizeMode = mapBuffer2.contains(1) ? companion.getEllipsizeMode(mapBuffer2.getString(1)) : null;
        String textAlignmentAttr = getTextAlignmentAttr(mapBuffer);
        Layout.Alignment textAlignment = getTextAlignment(mapBuffer, spannable, textAlignmentAttr);
        int textJustificationMode = getTextJustificationMode(textAlignmentAttr);
        if (z8) {
            adjustSpannableFontToFit(spannable, f6, p.EXACTLY, f7, pVar2, mapBuffer2.contains(6) ? (float) mapBuffer2.getDouble(6) : Float.NaN, i8, z7, textBreakStrategy, hyphenationFrequency, textAlignment, textJustificationMode, textPaint);
            i8 = i8;
            textAlignment = textAlignment;
            textJustificationMode = textJustificationMode;
            spannable2 = spannable;
            metrics = metricsIsBoring;
            truncateAt = ellipsizeMode;
            z6 = z7;
            i6 = textBreakStrategy;
            i7 = hyphenationFrequency;
            textPaint2 = textPaint;
        } else {
            spannable2 = spannable;
            textPaint2 = textPaint;
            metrics = metricsIsBoring;
            truncateAt = ellipsizeMode;
            z6 = z7;
            i6 = textBreakStrategy;
            i7 = hyphenationFrequency;
        }
        return createLayout(spannable2, metrics, f6, pVar, z6, i6, i7, textAlignment, textJustificationMode, truncateAt, i8, textPaint2);
    }
}
