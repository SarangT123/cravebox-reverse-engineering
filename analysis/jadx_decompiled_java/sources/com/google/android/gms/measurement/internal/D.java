package com.google.android.gms.measurement.internal;

import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class D implements Iterator {

    /* renamed from: m, reason: collision with root package name */
    final Iterator f12328m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ E f12329n;

    D(E e6) {
        Objects.requireNonNull(e6);
        this.f12329n = e6;
        this.f12328m = e6.n().keySet().iterator();
    }

    @Override // java.util.Iterator
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f12328m.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12328m.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
