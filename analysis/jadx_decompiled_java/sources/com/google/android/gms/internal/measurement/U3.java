package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class U3 extends AbstractC1000k {

    /* renamed from: o, reason: collision with root package name */
    private final C0928c f11755o;

    public U3(C0928c c0928c) {
        super("internal.eventLogger");
        this.f11755o = c0928c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k
    public final InterfaceC1048q a(S1 s12, List list) {
        AbstractC1074t2.a(this.f11983m, 3, list);
        String strC = s12.a((InterfaceC1048q) list.get(0)).c();
        long jI = (long) AbstractC1074t2.i(s12.a((InterfaceC1048q) list.get(1)).d().doubleValue());
        InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(2));
        this.f11755o.e(strC, jI, interfaceC1048qA instanceof C1024n ? AbstractC1074t2.k((C1024n) interfaceC1048qA) : new HashMap());
        return InterfaceC1048q.f12131b;
    }
}
