package com.facebook.yoga;

import com.facebook.react.uimanager.ViewDefaults;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum k {
    NONE(0),
    STRETCH_FLEX_BASIS(1),
    ABSOLUTE_POSITION_WITHOUT_INSETS_EXCLUDES_PADDING(2),
    ABSOLUTE_PERCENT_AGAINST_INNER_SIZE(4),
    ALL(ViewDefaults.NUMBER_OF_LINES),
    CLASSIC(2147483646);


    /* renamed from: m, reason: collision with root package name */
    private final int f11176m;

    k(int i6) {
        this.f11176m = i6;
    }

    public int i() {
        return this.f11176m;
    }
}
