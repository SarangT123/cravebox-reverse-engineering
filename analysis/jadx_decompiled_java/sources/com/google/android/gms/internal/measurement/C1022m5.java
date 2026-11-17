package com.google.android.gms.internal.measurement;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.m5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1022m5 {

    /* renamed from: a, reason: collision with root package name */
    private final C1014l5 f12103a;

    private C1022m5(Z5 z52, Object obj, Z5 z53, Object obj2) {
        this.f12103a = new C1014l5(z52, PointerEventHelper.POINTER_TYPE_UNKNOWN, z53, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    public static C1022m5 a(Z5 z52, Object obj, Z5 z53, Object obj2) {
        return new C1022m5(z52, PointerEventHelper.POINTER_TYPE_UNKNOWN, z53, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    static void b(F4 f42, C1014l5 c1014l5, Object obj, Object obj2) {
        O4.c(f42, c1014l5.f12020a, 1, obj);
        O4.c(f42, c1014l5.f12022c, 2, obj2);
    }

    static int c(C1014l5 c1014l5, Object obj, Object obj2) {
        return O4.d(c1014l5.f12020a, 1, obj) + O4.d(c1014l5.f12022c, 2, obj2);
    }

    public final int d(int i6, Object obj, Object obj2) {
        C1014l5 c1014l5 = this.f12103a;
        int iE = F4.E(i6 << 3);
        int iC = c(c1014l5, obj, obj2);
        return iE + F4.E(iC) + iC;
    }

    final C1014l5 e() {
        return this.f12103a;
    }
}
