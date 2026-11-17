package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class R4 extends AbstractC1000k {

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ H5 f11734o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    R4(C0970g5 c0970g5, String str, H5 h52) {
        super("getValue");
        this.f11734o = h52;
        Objects.requireNonNull(c0970g5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k
    public final InterfaceC1048q a(S1 s12, List list) {
        AbstractC1074t2.a("getValue", 2, list);
        InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(0));
        InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(1));
        String strA = this.f11734o.a(interfaceC1048qA.c());
        return strA != null ? new C1079u(strA) : interfaceC1048qA2;
    }
}
