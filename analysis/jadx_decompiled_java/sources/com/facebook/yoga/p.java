package com.facebook.yoga;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum p {
    UNDEFINED(0),
    EXACTLY(1),
    AT_MOST(2);


    /* renamed from: m, reason: collision with root package name */
    private final int f11200m;

    p(int i6) {
        this.f11200m = i6;
    }

    public static p i(int i6) {
        if (i6 == 0) {
            return UNDEFINED;
        }
        if (i6 == 1) {
            return EXACTLY;
        }
        if (i6 == 2) {
            return AT_MOST;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i6);
    }
}
