package com.google.firebase.installations;

import t3.AbstractC1933d;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class e implements g {

    /* renamed from: a, reason: collision with root package name */
    final C2125k f13680a;

    public e(C2125k c2125k) {
        this.f13680a = c2125k;
    }

    @Override // com.google.firebase.installations.g
    public boolean a(Exception exc) {
        return false;
    }

    @Override // com.google.firebase.installations.g
    public boolean b(AbstractC1933d abstractC1933d) {
        if (!abstractC1933d.l() && !abstractC1933d.k() && !abstractC1933d.i()) {
            return false;
        }
        this.f13680a.e(abstractC1933d.d());
        return true;
    }
}
