package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0937d implements Iterator {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ Iterator f11873m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ Iterator f11874n;

    C0937d(C0955f c0955f, Iterator it, Iterator it2) {
        this.f11873m = it;
        this.f11874n = it2;
        Objects.requireNonNull(c0955f);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f11873m.hasNext()) {
            return true;
        }
        return this.f11874n.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.f11873m;
        if (it.hasNext()) {
            return new C1079u(((Integer) it.next()).toString());
        }
        Iterator it2 = this.f11874n;
        if (it2.hasNext()) {
            return new C1079u((String) it2.next());
        }
        throw new NoSuchElementException();
    }
}
