package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class H0 extends AbstractC1375a {
    public static final Parcelable.Creator<H0> CREATOR = new I0();

    /* renamed from: m, reason: collision with root package name */
    public final long f11507m;

    /* renamed from: n, reason: collision with root package name */
    public final long f11508n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f11509o;

    /* renamed from: p, reason: collision with root package name */
    public final Bundle f11510p;

    /* renamed from: q, reason: collision with root package name */
    public final String f11511q;

    public H0(long j6, long j7, boolean z6, Bundle bundle, String str) {
        this.f11507m = j6;
        this.f11508n = j7;
        this.f11509o = z6;
        this.f11510p = bundle;
        this.f11511q = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        long j6 = this.f11507m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.n(parcel, 1, j6);
        AbstractC1376b.n(parcel, 2, this.f11508n);
        AbstractC1376b.c(parcel, 3, this.f11509o);
        AbstractC1376b.e(parcel, 7, this.f11510p, false);
        AbstractC1376b.q(parcel, 8, this.f11511q, false);
        AbstractC1376b.b(parcel, iA);
    }
}
