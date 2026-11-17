package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0990i7;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class J2 implements InterfaceC0990i7 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ P2 f12447a;

    J2(P2 p22) {
        Objects.requireNonNull(p22);
        this.f12447a = p22;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0990i7
    public final void a(int i6, String str, List list, boolean z6, boolean z7) {
        int i7 = i6 - 1;
        C1238o2 c1238o2U = i7 != 0 ? i7 != 1 ? i7 != 3 ? i7 != 4 ? this.f12447a.f12243a.a().u() : z6 ? this.f12447a.f12243a.a().s() : !z7 ? this.f12447a.f12243a.a().t() : this.f12447a.f12243a.a().r() : this.f12447a.f12243a.a().w() : z6 ? this.f12447a.f12243a.a().p() : !z7 ? this.f12447a.f12243a.a().q() : this.f12447a.f12243a.a().o() : this.f12447a.f12243a.a().v();
        int size = list.size();
        if (size == 1) {
            c1238o2U.b(str, list.get(0));
            return;
        }
        if (size == 2) {
            c1238o2U.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            c1238o2U.a(str);
        } else {
            c1238o2U.d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
