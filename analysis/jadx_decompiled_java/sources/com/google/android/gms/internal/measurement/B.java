package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class B implements Comparator {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ AbstractC1000k f11436m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ S1 f11437n;

    B(AbstractC1000k abstractC1000k, S1 s12) {
        this.f11436m = abstractC1000k;
        this.f11437n = s12;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        InterfaceC1048q interfaceC1048q = (InterfaceC1048q) obj;
        InterfaceC1048q interfaceC1048q2 = (InterfaceC1048q) obj2;
        if (interfaceC1048q instanceof C1087v) {
            return !(interfaceC1048q2 instanceof C1087v) ? 1 : 0;
        }
        if (interfaceC1048q2 instanceof C1087v) {
            return -1;
        }
        AbstractC1000k abstractC1000k = this.f11436m;
        return abstractC1000k == null ? interfaceC1048q.c().compareTo(interfaceC1048q2.c()) : (int) AbstractC1074t2.i(abstractC1000k.a(this.f11437n, Arrays.asList(interfaceC1048q, interfaceC1048q2)).d().doubleValue());
    }
}
