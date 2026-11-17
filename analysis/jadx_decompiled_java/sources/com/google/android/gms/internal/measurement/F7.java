package com.google.android.gms.internal.measurement;

import com.facebook.react.views.progressbar.ProgressBarContainerView;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class F7 extends AbstractC1000k {

    /* renamed from: o, reason: collision with root package name */
    private final J7 f11488o;

    public F7(J7 j7) {
        super("internal.registerCallback");
        this.f11488o = j7;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k
    public final InterfaceC1048q a(S1 s12, List list) {
        AbstractC1074t2.a(this.f11983m, 3, list);
        String strC = s12.a((InterfaceC1048q) list.get(0)).c();
        InterfaceC1048q interfaceC1048qA = s12.a((InterfaceC1048q) list.get(1));
        if (!(interfaceC1048qA instanceof C1040p)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC1048q interfaceC1048qA2 = s12.a((InterfaceC1048q) list.get(2));
        if (!(interfaceC1048qA2 instanceof C1024n)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C1024n c1024n = (C1024n) interfaceC1048qA2;
        if (!c1024n.r("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f11488o.a(strC, c1024n.r("priority") ? AbstractC1074t2.g(c1024n.l("priority").d().doubleValue()) : ProgressBarContainerView.MAX_PROGRESS, (C1040p) interfaceC1048qA, c1024n.l("type").c());
        return InterfaceC1048q.f12131b;
    }
}
