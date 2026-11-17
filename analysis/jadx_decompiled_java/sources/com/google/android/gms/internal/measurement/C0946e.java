package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0946e implements Iterator {

    /* renamed from: m, reason: collision with root package name */
    private int f11891m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0955f f11892n;

    C0946e(C0955f c0955f) {
        Objects.requireNonNull(c0955f);
        this.f11892n = c0955f;
        this.f11891m = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11891m < this.f11892n.w();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        C0955f c0955f = this.f11892n;
        if (this.f11891m < c0955f.w()) {
            int i6 = this.f11891m;
            this.f11891m = i6 + 1;
            return c0955f.y(i6);
        }
        int i7 = this.f11891m;
        StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i7);
        throw new NoSuchElementException(sb.toString());
    }
}
