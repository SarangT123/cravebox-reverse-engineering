package com.facebook.react.views.text;

import T4.AbstractC0390o;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Build;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.core.view.C0546a;
import androidx.core.view.X;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.ReactCompoundView;
import com.facebook.react.uimanager.style.Overflow;
import com.facebook.react.views.text.internal.span.ReactFragmentIndexSpan;
import i5.AbstractC1589a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AbstractC1648c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class PreparedLayoutTextView extends ViewGroup implements ReactCompoundView {
    private static final Companion Companion = new Companion(null);
    private static final Paint selectionPaint = new Paint();
    private List<? extends ClickableSpan> clickableSpans;
    private Overflow overflow;
    private PreparedLayout preparedLayout;
    private TextSelection selection;
    private Integer selectionColor;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Api34Utils {
        public static final Api34Utils INSTANCE = new Api34Utils();
        private static List<? extends Paint> highlightPaints;
        private static List<? extends Path> highlightPaths;

        private Api34Utils() {
        }

        public final void draw(Layout layout, Canvas canvas, Path path, Paint paint) {
            m.f(layout, "layout");
            m.f(canvas, "canvas");
            if (path != null) {
                if (highlightPaths == null) {
                    highlightPaths = new ArrayList();
                }
                if (highlightPaints == null) {
                    highlightPaints = new ArrayList();
                }
            }
            layout.draw(canvas, highlightPaths, highlightPaints, path, paint, 0);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<ClickableSpan> filterClickableSpans(CharSequence charSequence) {
            if (!(charSequence instanceof Spanned)) {
                return AbstractC0390o.i();
            }
            ArrayList arrayList = new ArrayList();
            int i6 = 0;
            while (i6 < charSequence.length()) {
                Spanned spanned = (Spanned) charSequence;
                int iNextSpanTransition = spanned.nextSpanTransition(i6, charSequence.length(), ClickableSpan.class);
                Object[] spans = spanned.getSpans(i6, iNextSpanTransition, ClickableSpan.class);
                m.e(spans, "getSpans(...)");
                AbstractC0390o.u(arrayList, spans);
                i6 = iNextSpanTransition;
            }
            return arrayList;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class TextSelection {
        private int end;
        private Path path;
        private int start;

        public TextSelection(int i6, int i7, Path path) {
            m.f(path, "path");
            this.start = i6;
            this.end = i7;
            this.path = path;
        }

        public final int getEnd() {
            return this.end;
        }

        public final Path getPath() {
            return this.path;
        }

        public final int getStart() {
            return this.start;
        }

        public final void setEnd(int i6) {
            this.end = i6;
        }

        public final void setPath(Path path) {
            m.f(path, "<set-?>");
            this.path = path;
        }

        public final void setStart(int i6) {
            this.start = i6;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreparedLayoutTextView(Context context) {
        super(context);
        m.f(context, "context");
        this.clickableSpans = AbstractC0390o.i();
        this.overflow = Overflow.HIDDEN;
        initView();
        setWillNotDraw(false);
    }

    private final <T> T getSpanInCoords(int i6, int i7, Class<T> cls) {
        int textOffsetAt = getTextOffsetAt(i6, i7);
        if (textOffsetAt < 0) {
            return null;
        }
        CharSequence text = getText();
        Spanned spanned = text instanceof Spanned ? (Spanned) text : null;
        if (spanned == null) {
            return null;
        }
        Object[] spans = spanned.getSpans(textOffsetAt, textOffsetAt, cls);
        m.c(spans);
        if (spans.length == 0) {
            return null;
        }
        if (spans.length > 2) {
            throw new IllegalStateException("Check failed.");
        }
        Iterator itA = AbstractC1648c.a(spans);
        while (itA.hasNext()) {
            T t6 = (T) itA.next();
            int spanFlags = spanned.getSpanFlags(t6);
            int i8 = spanFlags & 18;
            int spanStart = (i8 == 0 && (spanFlags & 17) == 0) ? spanned.getSpanStart(t6) + 1 : spanned.getSpanStart(t6);
            int spanEnd = (i8 == 0 && (spanFlags & 34) == 0) ? spanned.getSpanEnd(t6) - 1 : spanned.getSpanEnd(t6);
            if (textOffsetAt >= spanStart && textOffsetAt <= spanEnd) {
                return t6;
            }
        }
        return null;
    }

    private final int getTextOffsetAt(int i6, int i7) {
        Layout layout;
        float paragraphRight;
        float lineLeft;
        int paddingLeft = i6 - getPaddingLeft();
        int paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        int iC = i7 - (paddingTop + (preparedLayout != null ? AbstractC1589a.c(preparedLayout.getVerticalOffset()) : 0));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        if (preparedLayout2 != null && (layout = preparedLayout2.getLayout()) != null) {
            int lineForVertical = layout.getLineForVertical(iC);
            if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
                lineLeft = layout.getLineLeft(lineForVertical);
                paragraphRight = layout.getLineRight(lineForVertical);
            } else {
                boolean z6 = layout.getParagraphDirection(lineForVertical) == -1;
                float width = z6 ? layout.getWidth() - layout.getLineMax(lineForVertical) : layout.getParagraphLeft(lineForVertical);
                paragraphRight = z6 ? layout.getParagraphRight(lineForVertical) : layout.getLineMax(lineForVertical);
                lineLeft = width;
            }
            float f6 = paddingLeft;
            if (f6 >= lineLeft && f6 <= paragraphRight) {
                try {
                    return layout.getOffsetForHorizontal(lineForVertical, f6);
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
        }
        return -1;
    }

    private final void initView() {
        this.clickableSpans = AbstractC0390o.i();
        this.selection = null;
        setPreparedLayout(null);
    }

    public final void clearSelection() {
        this.selection = null;
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent event) {
        m.f(event, "event");
        return super.dispatchHoverEvent(event);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent event) {
        m.f(event, "event");
        C0546a c0546aI = X.i(this);
        return ((c0546aI instanceof ReactTextViewAccessibilityDelegate) && ((ReactTextViewAccessibilityDelegate) c0546aI).dispatchKeyEvent(event)) || super.dispatchKeyEvent(event);
    }

    public final Overflow getOverflow() {
        return this.overflow;
    }

    public final PreparedLayout getPreparedLayout() {
        return this.preparedLayout;
    }

    public final Integer getSelectionColor() {
        return this.selectionColor;
    }

    @InterfaceC1858a
    public final CharSequence getText() {
        Layout layout;
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null || (layout = preparedLayout.getLayout()) == null) {
            return null;
        }
        return layout.getText();
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        int defaultTextColorHighlight;
        m.f(canvas, "canvas");
        if (this.overflow != Overflow.VISIBLE) {
            BackgroundStyleApplicator.clipToPaddingBox(this, canvas);
        }
        super.onDraw(canvas);
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        PreparedLayout preparedLayout = this.preparedLayout;
        canvas.translate(paddingLeft, paddingTop + (preparedLayout != null ? preparedLayout.getVerticalOffset() : 0.0f));
        PreparedLayout preparedLayout2 = this.preparedLayout;
        Layout layout = preparedLayout2 != null ? preparedLayout2.getLayout() : null;
        if (layout != null) {
            if (this.selection != null) {
                Paint paint = selectionPaint;
                Integer num = this.selectionColor;
                if (num != null) {
                    defaultTextColorHighlight = num.intValue();
                } else {
                    Context context = getContext();
                    m.e(context, "getContext(...)");
                    defaultTextColorHighlight = DefaultStyleValuesUtil.getDefaultTextColorHighlight(context);
                }
                paint.setColor(defaultTextColorHighlight);
            }
            if (Build.VERSION.SDK_INT < 34) {
                TextSelection textSelection = this.selection;
                layout.draw(canvas, textSelection != null ? textSelection.getPath() : null, selectionPaint, 0);
            } else {
                Api34Utils api34Utils = Api34Utils.INSTANCE;
                TextSelection textSelection2 = this.selection;
                api34Utils.draw(layout, canvas, textSelection2 != null ? textSelection2.getPath() : null, selectionPaint);
            }
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z6, int i6, Rect rect) {
        if (!this.clickableSpans.isEmpty() && !z6) {
            clearSelection();
        }
        super.onFocusChanged(z6, i6, rect);
        C0546a c0546aI = X.i(this);
        if (c0546aI == null || !(c0546aI instanceof ReactTextViewAccessibilityDelegate)) {
            return;
        }
        ((ReactTextViewAccessibilityDelegate) c0546aI).onFocusChanged(z6, i6, rect);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        m.f(event, "event");
        if (!isEnabled() || this.clickableSpans.isEmpty()) {
            return super.onTouchEvent(event);
        }
        int actionMasked = event.getActionMasked();
        if (actionMasked == 3) {
            clearSelection();
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) getSpanInCoords((int) event.getX(), (int) event.getY(), ClickableSpan.class);
        if (clickableSpan == null) {
            clearSelection();
            return super.onTouchEvent(event);
        }
        if (actionMasked == 0) {
            PreparedLayout preparedLayout = this.preparedLayout;
            if (preparedLayout == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Layout layout = preparedLayout.getLayout();
            CharSequence text = layout.getText();
            m.d(text, "null cannot be cast to non-null type android.text.Spanned");
            int spanStart = ((Spanned) text).getSpanStart(clickableSpan);
            CharSequence text2 = layout.getText();
            m.d(text2, "null cannot be cast to non-null type android.text.Spanned");
            setSelection(spanStart, ((Spanned) text2).getSpanEnd(clickableSpan));
        } else if (actionMasked == 1) {
            clearSelection();
            clickableSpan.onClick(this);
        }
        return true;
    }

    @Override // com.facebook.react.uimanager.ReactCompoundView
    public int reactTagForTouch(float f6, float f7) {
        ReactFragmentIndexSpan reactFragmentIndexSpan = (ReactFragmentIndexSpan) getSpanInCoords(AbstractC1589a.c(f6), AbstractC1589a.c(f7), ReactFragmentIndexSpan.class);
        if (reactFragmentIndexSpan != null) {
            int fragmentIndex = reactFragmentIndexSpan.getFragmentIndex();
            PreparedLayout preparedLayout = this.preparedLayout;
            Integer numValueOf = preparedLayout != null ? Integer.valueOf(preparedLayout.getReactTags()[fragmentIndex]) : null;
            if (numValueOf != null) {
                return numValueOf.intValue();
            }
        }
        return getId();
    }

    public final void recycleView() {
        initView();
        BackgroundStyleApplicator.reset(this);
        setOverflow(Overflow.HIDDEN);
    }

    public final void setOverflow(Overflow value) {
        m.f(value, "value");
        if (this.overflow != value) {
            this.overflow = value;
            invalidate();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPreparedLayout(com.facebook.react.views.text.PreparedLayout r5) {
        /*
            r4 = this;
            com.facebook.react.views.text.PreparedLayout r0 = r4.preparedLayout
            boolean r0 = kotlin.jvm.internal.m.b(r0, r5)
            if (r0 != 0) goto L6c
            com.facebook.react.views.text.PreparedLayoutTextView$TextSelection r0 = r4.selection
            if (r0 == 0) goto L4b
            if (r5 == 0) goto L48
            com.facebook.react.views.text.PreparedLayout r1 = r4.preparedLayout
            if (r1 == 0) goto L1d
            android.text.Layout r1 = r1.getLayout()
            if (r1 == 0) goto L1d
            java.lang.CharSequence r1 = r1.getText()
            goto L1e
        L1d:
            r1 = 0
        L1e:
            java.lang.String r1 = java.lang.String.valueOf(r1)
            android.text.Layout r2 = r5.getLayout()
            java.lang.CharSequence r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            boolean r1 = kotlin.jvm.internal.m.b(r1, r2)
            if (r1 == 0) goto L48
            android.text.Layout r1 = r5.getLayout()
            int r2 = r0.getStart()
            int r3 = r0.getEnd()
            android.graphics.Path r0 = r0.getPath()
            r1.getSelectionPath(r2, r3, r0)
            goto L4b
        L48:
            r4.clearSelection()
        L4b:
            if (r5 == 0) goto L61
            android.text.Layout r0 = r5.getLayout()
            if (r0 == 0) goto L61
            java.lang.CharSequence r0 = r0.getText()
            if (r0 == 0) goto L61
            com.facebook.react.views.text.PreparedLayoutTextView$Companion r1 = com.facebook.react.views.text.PreparedLayoutTextView.Companion
            java.util.List r0 = com.facebook.react.views.text.PreparedLayoutTextView.Companion.access$filterClickableSpans(r1, r0)
            if (r0 != 0) goto L65
        L61:
            java.util.List r0 = T4.AbstractC0390o.i()
        L65:
            r4.clickableSpans = r0
            r4.preparedLayout = r5
            r4.invalidate()
        L6c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.PreparedLayoutTextView.setPreparedLayout(com.facebook.react.views.text.PreparedLayout):void");
    }

    public final void setSelection(int i6, int i7) {
        PreparedLayout preparedLayout = this.preparedLayout;
        if (preparedLayout == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Layout layout = preparedLayout.getLayout();
        if (i6 < 0 || i7 > layout.getText().length() || i6 >= i7) {
            throw new IllegalArgumentException("setSelection start and end are not in valid range. start: " + i6 + ", end: " + i7 + ", text length: " + layout.getText().length());
        }
        TextSelection textSelection = this.selection;
        if (textSelection == null) {
            Path path = new Path();
            layout.getSelectionPath(i6, i7, path);
            this.selection = new TextSelection(i6, i7, path);
        } else {
            textSelection.setStart(i6);
            textSelection.setEnd(i7);
            layout.getSelectionPath(i6, i7, textSelection.getPath());
        }
        invalidate();
    }

    public final void setSelectionColor(Integer num) {
        this.selectionColor = num;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
    }
}
