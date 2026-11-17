package com.facebook.react.views.text;

import android.text.Layout;
import kotlin.jvm.internal.m;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class PreparedLayout {
    private final Layout layout;
    private final int maximumNumberOfLines;
    private final int[] reactTags;
    private final float verticalOffset;

    public PreparedLayout(Layout layout, int i6, float f6, int[] reactTags) {
        m.f(layout, "layout");
        m.f(reactTags, "reactTags");
        this.layout = layout;
        this.maximumNumberOfLines = i6;
        this.verticalOffset = f6;
        this.reactTags = reactTags;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final int getMaximumNumberOfLines() {
        return this.maximumNumberOfLines;
    }

    public final int[] getReactTags() {
        return this.reactTags;
    }

    public final float getVerticalOffset() {
        return this.verticalOffset;
    }
}
