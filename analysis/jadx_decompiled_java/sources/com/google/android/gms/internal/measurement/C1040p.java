package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1040p extends AbstractC1000k implements InterfaceC1016m {

    /* renamed from: o, reason: collision with root package name */
    protected final List f12119o;

    /* renamed from: p, reason: collision with root package name */
    protected final List f12120p;

    /* renamed from: q, reason: collision with root package name */
    protected S1 f12121q;

    private C1040p(C1040p c1040p) {
        super(c1040p.f11983m);
        ArrayList arrayList = new ArrayList(c1040p.f12119o.size());
        this.f12119o = arrayList;
        arrayList.addAll(c1040p.f12119o);
        ArrayList arrayList2 = new ArrayList(c1040p.f12120p.size());
        this.f12120p = arrayList2;
        arrayList2.addAll(c1040p.f12120p);
        this.f12121q = c1040p.f12121q;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k
    public final InterfaceC1048q a(S1 s12, List list) {
        S1 s1C = this.f12121q.c();
        int i6 = 0;
        while (true) {
            List list2 = this.f12119o;
            if (i6 >= list2.size()) {
                break;
            }
            if (i6 < list.size()) {
                s1C.f((String) list2.get(i6), s12.a((InterfaceC1048q) list.get(i6)));
            } else {
                s1C.f((String) list2.get(i6), InterfaceC1048q.f12131b);
            }
            i6++;
        }
        for (InterfaceC1048q interfaceC1048q : this.f12120p) {
            InterfaceC1048q interfaceC1048qA = s1C.a(interfaceC1048q);
            if (interfaceC1048qA instanceof r) {
                interfaceC1048qA = s1C.a(interfaceC1048q);
            }
            if (interfaceC1048qA instanceof C0973h) {
                return ((C0973h) interfaceC1048qA).a();
            }
        }
        return InterfaceC1048q.f12131b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k, com.google.android.gms.internal.measurement.InterfaceC1048q
    public final InterfaceC1048q m() {
        return new C1040p(this);
    }

    public C1040p(String str, List list, List list2, S1 s12) {
        super(str);
        this.f12119o = new ArrayList();
        this.f12121q = s12;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f12119o.add(((InterfaceC1048q) it.next()).c());
            }
        }
        this.f12120p = new ArrayList(list2);
    }
}
