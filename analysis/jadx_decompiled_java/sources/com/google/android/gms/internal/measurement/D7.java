package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class D7 extends AbstractC1000k {

    /* renamed from: o, reason: collision with root package name */
    private final InterfaceC0990i7 f11473o;

    public D7(InterfaceC0990i7 interfaceC0990i7) {
        super("internal.logger");
        this.f11473o = interfaceC0990i7;
        this.f11984n.put("log", new C7(this, false, true));
        this.f11984n.put("silent", new C0971g6(this, "silent"));
        ((AbstractC1000k) this.f11984n.get("silent")).n("log", new C7(this, true, true));
        this.f11984n.put("unmonitored", new H6(this, "unmonitored"));
        ((AbstractC1000k) this.f11984n.get("unmonitored")).n("log", new C7(this, false, false));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k
    public final InterfaceC1048q a(S1 s12, List list) {
        return InterfaceC1048q.f12131b;
    }

    final /* synthetic */ InterfaceC0990i7 g() {
        return this.f11473o;
    }
}
