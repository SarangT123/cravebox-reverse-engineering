package com.facebook.imagepipeline.producers;

import e1.C1435j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public static final u0 f10585a = new u0();

    private u0() {
    }

    public static final int a(int i6) {
        return (int) (i6 * 1.3333334f);
    }

    public static final boolean b(int i6, int i7, Y0.g gVar) {
        return gVar == null ? ((float) a(i6)) >= 2048.0f && a(i7) >= 2048 : a(i6) >= gVar.f5521a && a(i7) >= gVar.f5522b;
    }

    public static final boolean c(C1435j c1435j, Y0.g gVar) {
        if (c1435j == null) {
            return false;
        }
        int iQ = c1435j.q();
        return (iQ == 90 || iQ == 270) ? b(c1435j.b(), c1435j.e(), gVar) : b(c1435j.e(), c1435j.b(), gVar);
    }
}
