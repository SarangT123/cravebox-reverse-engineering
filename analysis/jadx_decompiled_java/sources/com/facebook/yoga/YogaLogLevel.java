package com.facebook.yoga;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@D1.a
/* loaded from: classes.dex */
public enum YogaLogLevel {
    ERROR(0),
    WARN(1),
    INFO(2),
    DEBUG(3),
    VERBOSE(4),
    FATAL(5);


    /* renamed from: m, reason: collision with root package name */
    private final int f11113m;

    YogaLogLevel(int i6) {
        this.f11113m = i6;
    }

    @D1.a
    public static YogaLogLevel fromInt(int i6) {
        if (i6 == 0) {
            return ERROR;
        }
        if (i6 == 1) {
            return WARN;
        }
        if (i6 == 2) {
            return INFO;
        }
        if (i6 == 3) {
            return DEBUG;
        }
        if (i6 == 4) {
            return VERBOSE;
        }
        if (i6 == 5) {
            return FATAL;
        }
        throw new IllegalArgumentException("Unknown enum value: " + i6);
    }
}
