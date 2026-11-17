package com.facebook.react.views.text.internal.span;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class SetSpanOperation {
    public static final Companion Companion = new Companion(null);
    public static final int SPAN_MAX_PRIORITY = 255;
    private static final String TAG = "SetSpanOperation";
    private final int end;
    private final int start;
    public final ReactSpan what;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SetSpanOperation(int i6, int i7, ReactSpan what) {
        m.f(what, "what");
        this.start = i6;
        this.end = i7;
        this.what = what;
    }

    public final void execute(SpannableStringBuilder builder, int i6) {
        m.f(builder, "builder");
        if (i6 < 0) {
            throw new IllegalStateException("Check failed.");
        }
        int i7 = this.start == 0 ? 18 : 34;
        int i8 = 255 - i6;
        if (i8 < 0) {
            AbstractC1855a.I(TAG, "Text tree size exceeded the limit, styling may become unpredictable");
        }
        builder.setSpan(this.what, this.start, this.end, ((Math.max(i8, 0) << 16) & 16711680) | (i7 & (-16711681)));
    }
}
