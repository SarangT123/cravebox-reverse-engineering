package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class G7 extends AbstractC1000k {

    /* renamed from: o, reason: collision with root package name */
    private final C1091v3 f11505o;

    /* renamed from: p, reason: collision with root package name */
    final Map f11506p;

    public G7(C1091v3 c1091v3) {
        super("require");
        this.f11506p = new HashMap();
        this.f11505o = c1091v3;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k
    public final InterfaceC1048q a(S1 s12, List list) {
        InterfaceC1048q interfaceC1048q;
        AbstractC1074t2.a("require", 1, list);
        String strC = s12.a((InterfaceC1048q) list.get(0)).c();
        Map map = this.f11506p;
        if (map.containsKey(strC)) {
            return (InterfaceC1048q) map.get(strC);
        }
        Map map2 = this.f11505o.f12191a;
        if (map2.containsKey(strC)) {
            try {
                interfaceC1048q = (InterfaceC1048q) ((Callable) map2.get(strC)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strC)));
            }
        } else {
            interfaceC1048q = InterfaceC1048q.f12131b;
        }
        if (interfaceC1048q instanceof AbstractC1000k) {
            this.f11506p.put(strC, (AbstractC1000k) interfaceC1048q);
        }
        return interfaceC1048q;
    }
}
