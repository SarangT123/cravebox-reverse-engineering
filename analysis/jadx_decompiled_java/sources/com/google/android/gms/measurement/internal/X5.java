package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class X5 extends AbstractC1375a {
    public static final Parcelable.Creator<X5> CREATOR = new Y5();

    /* renamed from: m, reason: collision with root package name */
    public final long f12681m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f12682n;

    /* renamed from: o, reason: collision with root package name */
    public final String f12683o;

    /* renamed from: p, reason: collision with root package name */
    public final Bundle f12684p;

    /* renamed from: q, reason: collision with root package name */
    public final int f12685q;

    /* renamed from: r, reason: collision with root package name */
    public final long f12686r;

    /* renamed from: s, reason: collision with root package name */
    public String f12687s;

    X5(long j6, byte[] bArr, String str, Bundle bundle, int i6, long j7, String str2) {
        this.f12681m = j6;
        this.f12682n = bArr;
        this.f12683o = str;
        this.f12684p = bundle;
        this.f12685q = i6;
        this.f12686r = j7;
        this.f12687s = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        long j6 = this.f12681m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.n(parcel, 1, j6);
        AbstractC1376b.f(parcel, 2, this.f12682n, false);
        AbstractC1376b.q(parcel, 3, this.f12683o, false);
        AbstractC1376b.e(parcel, 4, this.f12684p, false);
        AbstractC1376b.j(parcel, 5, this.f12685q);
        AbstractC1376b.n(parcel, 6, this.f12686r);
        AbstractC1376b.q(parcel, 7, this.f12687s, false);
        AbstractC1376b.b(parcel, iA);
    }
}
