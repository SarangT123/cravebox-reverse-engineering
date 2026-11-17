package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1063s implements Iterator {

    /* renamed from: m, reason: collision with root package name */
    private int f12161m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1079u f12162n;

    C1063s(C1079u c1079u) {
        Objects.requireNonNull(c1079u);
        this.f12162n = c1079u;
        this.f12161m = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12161m < this.f12162n.i().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String strI = this.f12162n.i();
        int i6 = this.f12161m;
        if (i6 >= strI.length()) {
            throw new NoSuchElementException();
        }
        this.f12161m = i6 + 1;
        return new C1079u(String.valueOf(i6));
    }
}
