package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.u4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1084u4 extends AbstractC1092v4 {

    /* renamed from: m, reason: collision with root package name */
    private int f12186m;

    /* renamed from: n, reason: collision with root package name */
    private final int f12187n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ B4 f12188o;

    C1084u4(B4 b42) {
        Objects.requireNonNull(b42);
        this.f12188o = b42;
        this.f12186m = 0;
        this.f12187n = b42.e();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1108x4
    public final byte a() {
        int i6 = this.f12186m;
        if (i6 >= this.f12187n) {
            throw new NoSuchElementException();
        }
        this.f12186m = i6 + 1;
        return this.f12188o.d(i6);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f12186m < this.f12187n;
    }
}
