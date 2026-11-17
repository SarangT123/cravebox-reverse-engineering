package com.google.android.gms.measurement.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
enum EnumC1228n {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');


    /* renamed from: m, reason: collision with root package name */
    private final char f13084m;

    EnumC1228n(char c6) {
        this.f13084m = c6;
    }

    public static EnumC1228n e(char c6) {
        for (EnumC1228n enumC1228n : values()) {
            if (enumC1228n.f13084m == c6) {
                return enumC1228n;
            }
        }
        return UNSET;
    }

    final /* synthetic */ char i() {
        return this.f13084m;
    }
}
