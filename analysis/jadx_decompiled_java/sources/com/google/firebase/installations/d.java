package com.google.firebase.installations;

import t3.AbstractC1933d;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class d implements g {

    /* renamed from: a, reason: collision with root package name */
    private final h f13678a;

    /* renamed from: b, reason: collision with root package name */
    private final C2125k f13679b;

    public d(h hVar, C2125k c2125k) {
        this.f13678a = hVar;
        this.f13679b = c2125k;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(Exception exc) {
        this.f13679b.d(exc);
        return true;
    }

    @Override // com.google.firebase.installations.g
    public boolean b(AbstractC1933d abstractC1933d) {
        if (!abstractC1933d.k() || this.f13678a.f(abstractC1933d)) {
            return false;
        }
        this.f13679b.c(f.a().b(abstractC1933d.b()).d(abstractC1933d.c()).c(abstractC1933d.h()).a());
        return true;
    }
}
