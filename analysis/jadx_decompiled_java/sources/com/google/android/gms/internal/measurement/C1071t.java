package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1071t implements Iterator {

    /* renamed from: m, reason: collision with root package name */
    private int f12170m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C1079u f12171n;

    C1071t(C1079u c1079u) {
        Objects.requireNonNull(c1079u);
        this.f12171n = c1079u;
        this.f12170m = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12170m < this.f12171n.i().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C1079u c1079u = this.f12171n;
        String strI = c1079u.i();
        int i6 = this.f12170m;
        if (i6 >= strI.length()) {
            throw new NoSuchElementException();
        }
        this.f12170m = i6 + 1;
        return new C1079u(String.valueOf(c1079u.i().charAt(i6)));
    }
}
