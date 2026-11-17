package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1175g extends AbstractC1375a {
    public static final Parcelable.Creator<C1175g> CREATOR = new C1183h();

    /* renamed from: m, reason: collision with root package name */
    public final long f12933m;

    /* renamed from: n, reason: collision with root package name */
    public final int f12934n;

    /* renamed from: o, reason: collision with root package name */
    public final long f12935o;

    C1175g(long j6, int i6, long j7) {
        this.f12933m = j6;
        this.f12934n = i6;
        this.f12935o = j7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        long j6 = this.f12933m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.n(parcel, 1, j6);
        AbstractC1376b.j(parcel, 2, this.f12934n);
        AbstractC1376b.n(parcel, 3, this.f12935o);
        AbstractC1376b.b(parcel, iA);
    }
}
