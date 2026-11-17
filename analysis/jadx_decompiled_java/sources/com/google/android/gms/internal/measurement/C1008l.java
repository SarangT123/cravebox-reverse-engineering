package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1008l implements Iterator {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ Iterator f12008m;

    C1008l(Iterator it) {
        this.f12008m = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12008m.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new C1079u((String) this.f12008m.next());
    }
}
