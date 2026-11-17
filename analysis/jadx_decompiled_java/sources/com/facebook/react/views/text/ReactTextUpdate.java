package com.facebook.react.views.text;

import android.text.Spannable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactTextUpdate {
    public static final Companion Companion = new Companion(null);
    private final boolean containsImages;
    private final int jsEventCounter;
    private final int justificationMode;
    private final float paddingBottom;
    private final float paddingLeft;
    private final float paddingRight;
    private final float paddingTop;
    private final Spannable text;
    private final int textAlign;
    private final int textBreakStrategy;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ReactTextUpdate buildReactTextUpdateFromState(Spannable text, int i6, int i7, int i8, int i9) {
            m.f(text, "text");
            return new ReactTextUpdate(text, i6, false, i7, i8, i9);
        }

        private Companion() {
        }
    }

    public ReactTextUpdate(Spannable text, int i6, boolean z6, float f6, float f7, float f8, float f9, int i7, int i8, int i9) {
        m.f(text, "text");
        this.text = text;
        this.jsEventCounter = i6;
        this.containsImages = z6;
        this.paddingLeft = f6;
        this.paddingTop = f7;
        this.paddingRight = f8;
        this.paddingBottom = f9;
        this.textAlign = i7;
        this.textBreakStrategy = i8;
        this.justificationMode = i9;
    }

    public static final ReactTextUpdate buildReactTextUpdateFromState(Spannable spannable, int i6, int i7, int i8, int i9) {
        return Companion.buildReactTextUpdateFromState(spannable, i6, i7, i8, i9);
    }

    public final boolean containsImages() {
        return this.containsImages;
    }

    public final boolean getContainsImages() {
        return this.containsImages;
    }

    public final int getJsEventCounter() {
        return this.jsEventCounter;
    }

    public final int getJustificationMode() {
        return this.justificationMode;
    }

    public final float getPaddingBottom() {
        return this.paddingBottom;
    }

    public final float getPaddingLeft() {
        return this.paddingLeft;
    }

    public final float getPaddingRight() {
        return this.paddingRight;
    }

    public final float getPaddingTop() {
        return this.paddingTop;
    }

    public final Spannable getText() {
        return this.text;
    }

    public final int getTextAlign() {
        return this.textAlign;
    }

    public final int getTextBreakStrategy() {
        return this.textBreakStrategy;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReactTextUpdate(Spannable text, int i6, boolean z6, float f6, float f7, float f8, float f9, int i7) {
        this(text, i6, z6, f6, f7, f8, f9, i7, 1, 0);
        m.f(text, "text");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReactTextUpdate(Spannable text, int i6, boolean z6, int i7, int i8, int i9) {
        this(text, i6, z6, -1.0f, -1.0f, -1.0f, -1.0f, i7, i8, i9);
        m.f(text, "text");
    }
}
