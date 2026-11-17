package com.facebook.react.views.text;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.facebook.react.uimanager.NativeViewHierarchyOptimizer;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.UIViewOperationQueue;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.views.text.internal.span.TextInlineViewPlaceholderSpan;
import com.facebook.yoga.o;
import com.facebook.yoga.p;
import com.facebook.yoga.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.AbstractC1648c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactTextShadowNode extends ReactBaseTextShadowNode {
    private static final Companion Companion = new Companion(null);
    private static final TextPaint textPaintInstance = new TextPaint(1);
    private Spannable preparedSpannableText;
    private boolean shouldNotifyOnTextLayout;
    private final com.facebook.yoga.b textBaselineFunction;
    private final o textMeasureFunction;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactTextShadowNode() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final int get_textAlign() {
        int textAlign = super.getTextAlign();
        if (getLayoutDirection() == com.facebook.yoga.h.RTL) {
            if (textAlign == 3) {
                return 5;
            }
            if (textAlign == 5) {
                return 3;
            }
        }
        return textAlign;
    }

    private final void initMeasureFunction() {
        if (isVirtual()) {
            return;
        }
        setMeasureFunction(this.textMeasureFunction);
        setBaselineFunction(this.textBaselineFunction);
    }

    private final Layout measureSpannedText(Spannable spannable, float f6, p pVar) {
        float fCeil = f6;
        TextPaint textPaint = textPaintInstance;
        textPaint.setTextSize(getTextAttributes().getEffectiveFontSize());
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(spannable, textPaint);
        float desiredWidth = metricsIsBoring == null ? Layout.getDesiredWidth(spannable, textPaint) : Float.NaN;
        boolean z6 = pVar == p.UNDEFINED || fCeil < 0.0f;
        int i6 = get_textAlign();
        Layout.Alignment alignment = i6 != 1 ? (i6 == 3 || i6 != 5) ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_CENTER;
        if (metricsIsBoring == null && (z6 || (!com.facebook.yoga.g.a(desiredWidth) && desiredWidth <= fCeil))) {
            StaticLayout.Builder hyphenationFrequency = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, (int) Math.ceil(desiredWidth)).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getTextBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency());
            m.e(hyphenationFrequency, "setHyphenationFrequency(...)");
            int i7 = Build.VERSION.SDK_INT;
            if (i7 >= 26) {
                hyphenationFrequency.setJustificationMode(getJustificationMode());
            }
            if (i7 >= 28) {
                hyphenationFrequency.setUseLineSpacingFromFallbacks(true);
            }
            StaticLayout staticLayoutBuild = hyphenationFrequency.build();
            m.e(staticLayoutBuild, "build(...)");
            return staticLayoutBuild;
        }
        if (metricsIsBoring != null && (z6 || metricsIsBoring.width <= fCeil)) {
            BoringLayout boringLayoutMake = BoringLayout.make(spannable, textPaint, (int) Math.max(metricsIsBoring.width, 0.0d), alignment, 1.0f, 0.0f, metricsIsBoring, getIncludeFontPadding());
            m.e(boringLayoutMake, "make(...)");
            return boringLayoutMake;
        }
        Layout.Alignment alignment2 = alignment;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 > 29) {
            fCeil = (float) Math.ceil(fCeil);
        }
        StaticLayout.Builder hyphenationFrequency2 = StaticLayout.Builder.obtain(spannable, 0, spannable.length(), textPaint, (int) fCeil).setAlignment(alignment2).setLineSpacing(0.0f, 1.0f).setIncludePad(getIncludeFontPadding()).setBreakStrategy(getTextBreakStrategy()).setHyphenationFrequency(getHyphenationFrequency());
        m.e(hyphenationFrequency2, "setHyphenationFrequency(...)");
        if (i8 >= 26) {
            hyphenationFrequency2.setJustificationMode(getJustificationMode());
        }
        if (i8 >= 28) {
            hyphenationFrequency2.setUseLineSpacingFromFallbacks(true);
        }
        StaticLayout staticLayoutBuild2 = hyphenationFrequency2.build();
        m.e(staticLayoutBuild2, "build(...)");
        return staticLayoutBuild2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float textBaselineFunction$lambda$4(ReactTextShadowNode reactTextShadowNode, r node, float f6, float f7) {
        m.f(node, "node");
        Spannable spannable = reactTextShadowNode.preparedSpannableText;
        if (spannable == null) {
            throw new IllegalStateException("Spannable element has not been prepared in onBeforeLayout");
        }
        Layout layoutMeasureSpannedText = reactTextShadowNode.measureSpannedText(spannable, f6, p.EXACTLY);
        return layoutMeasureSpannedText.getLineBaseline(layoutMeasureSpannedText.getLineCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long textMeasureFunction$lambda$2(com.facebook.react.views.text.ReactTextShadowNode r17, com.facebook.yoga.r r18, float r19, com.facebook.yoga.p r20, float r21, com.facebook.yoga.p r22) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.ReactTextShadowNode.textMeasureFunction$lambda$2(com.facebook.react.views.text.ReactTextShadowNode, com.facebook.yoga.r, float, com.facebook.yoga.p, float, com.facebook.yoga.p):long");
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public Iterable<ReactShadowNode<?>> calculateLayoutOnChildren() {
        Map<Integer, ReactShadowNode<?>> inlineViews = getInlineViews();
        if (inlineViews == null || inlineViews.isEmpty()) {
            return null;
        }
        Spannable spannable = this.preparedSpannableText;
        if (spannable == null) {
            throw new IllegalStateException("Spannable element has not been prepared in onBeforeLayout");
        }
        TextInlineViewPlaceholderSpan[] textInlineViewPlaceholderSpanArr = (TextInlineViewPlaceholderSpan[]) spannable.getSpans(0, spannable.length(), TextInlineViewPlaceholderSpan.class);
        ArrayList arrayList = new ArrayList();
        Iterator itA = AbstractC1648c.a(textInlineViewPlaceholderSpanArr);
        while (itA.hasNext()) {
            TextInlineViewPlaceholderSpan textInlineViewPlaceholderSpan = (TextInlineViewPlaceholderSpan) itA.next();
            Map<Integer, ReactShadowNode<?>> inlineViews2 = getInlineViews();
            ReactShadowNode<?> reactShadowNode = inlineViews2 != null ? inlineViews2.get(Integer.valueOf(textInlineViewPlaceholderSpan.getReactTag())) : null;
            if (reactShadowNode == null) {
                throw new IllegalStateException("Child is null");
            }
            reactShadowNode.calculateLayout();
            arrayList.add(reactShadowNode);
        }
        return arrayList;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean hoistNativeChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public boolean isVirtualAnchor() {
        return false;
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void markUpdated() {
        super.markUpdated();
        super.dirty();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void onBeforeLayout(NativeViewHierarchyOptimizer nativeViewHierarchyOptimizer) {
        m.f(nativeViewHierarchyOptimizer, "nativeViewHierarchyOptimizer");
        this.preparedSpannableText = spannedFromShadowNode(this, null, true, nativeViewHierarchyOptimizer);
        markUpdated();
    }

    @Override // com.facebook.react.uimanager.ReactShadowNodeImpl, com.facebook.react.uimanager.ReactShadowNode
    public void onCollectExtraUpdates(UIViewOperationQueue uiViewOperationQueue) {
        m.f(uiViewOperationQueue, "uiViewOperationQueue");
        super.onCollectExtraUpdates(uiViewOperationQueue);
        Spannable spannable = this.preparedSpannableText;
        if (spannable == null) {
            return;
        }
        uiViewOperationQueue.enqueueUpdateExtraData(getReactTag(), new ReactTextUpdate(spannable, -1, getContainsImages(), getPadding(4), getPadding(1), getPadding(5), getPadding(3), get_textAlign(), getTextBreakStrategy(), getJustificationMode()));
    }

    @ReactProp(name = "onTextLayout")
    public final void setShouldNotifyOnTextLayout(boolean z6) {
        this.shouldNotifyOnTextLayout = z6;
    }

    public /* synthetic */ ReactTextShadowNode(ReactTextViewManagerCallback reactTextViewManagerCallback, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : reactTextViewManagerCallback);
    }

    public ReactTextShadowNode(ReactTextViewManagerCallback reactTextViewManagerCallback) {
        super(reactTextViewManagerCallback);
        this.textMeasureFunction = new o() { // from class: com.facebook.react.views.text.d
            @Override // com.facebook.yoga.o
            public final long measure(r rVar, float f6, p pVar, float f7, p pVar2) {
                return ReactTextShadowNode.textMeasureFunction$lambda$2(this.f11009a, rVar, f6, pVar, f7, pVar2);
            }
        };
        this.textBaselineFunction = new com.facebook.yoga.b() { // from class: com.facebook.react.views.text.e
            @Override // com.facebook.yoga.b
            public final float a(r rVar, float f6, float f7) {
                return ReactTextShadowNode.textBaselineFunction$lambda$4(this.f11010a, rVar, f6, f7);
            }
        };
        initMeasureFunction();
    }
}
