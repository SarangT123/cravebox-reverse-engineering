package com.facebook.react.views.text.internal.span;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class CustomLineHeightSpan implements LineHeightSpan, ReactSpan {
    private final int lineHeight;

    public CustomLineHeightSpan(float f6) {
        this.lineHeight = (int) Math.ceil(f6);
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence text, int i6, int i7, int i8, int i9, Paint.FontMetricsInt fm) {
        m.f(text, "text");
        m.f(fm, "fm");
        int i10 = this.lineHeight;
        double d6 = (i10 - ((-r9) + fm.descent)) / 2.0f;
        fm.ascent = fm.ascent - ((int) Math.ceil(d6));
        fm.descent += (int) Math.floor(d6);
        if (i6 == 0) {
            fm.top = fm.ascent;
        }
        if (i7 == text.length()) {
            fm.bottom = fm.descent;
        }
    }

    public final int getLineHeight() {
        return this.lineHeight;
    }
}
