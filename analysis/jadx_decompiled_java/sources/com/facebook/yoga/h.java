package com.facebook.yoga;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum h {
    INHERIT(0),
    LTR(1),
    RTL(2);


    /* renamed from: m, reason: collision with root package name */
    private final int f11152m;

    h(int i6) {
        this.f11152m = i6;
    }

    public static h i(int i6) {
        if (i6 == 0) {
            return INHERIT;
        }
        if (i6 == 1) {
            return LTR;
        }
        if (i6 == 2) {
            return RTL;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i6);
    }

    public int j() {
        return this.f11152m;
    }
}
