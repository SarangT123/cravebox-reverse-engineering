package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1111y {

    /* renamed from: a, reason: collision with root package name */
    final Map f12218a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    final L f12219b = new L();

    public C1111y() {
        a(new C1095w());
        a(new C1119z());
        a(new A());
        a(new E());
        a(new J());
        a(new K());
        a(new M());
    }

    final void a(AbstractC1103x abstractC1103x) {
        Iterator it = abstractC1103x.f12212a.iterator();
        while (it.hasNext()) {
            this.f12218a.put(((N) it.next()).i().toString(), abstractC1103x);
        }
    }

    public final InterfaceC1048q b(S1 s12, InterfaceC1048q interfaceC1048q) {
        AbstractC1074t2.l(s12);
        if (!(interfaceC1048q instanceof r)) {
            return interfaceC1048q;
        }
        r rVar = (r) interfaceC1048q;
        ArrayList arrayListB = rVar.b();
        String strA = rVar.a();
        Map map = this.f12218a;
        return (map.containsKey(strA) ? (AbstractC1103x) map.get(strA) : this.f12219b).a(strA, s12, arrayListB);
    }
}
