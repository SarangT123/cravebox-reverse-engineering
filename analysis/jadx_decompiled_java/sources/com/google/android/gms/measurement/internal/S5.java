package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class S5 extends AbstractC1375a {
    public static final Parcelable.Creator<S5> CREATOR = new T5();

    /* renamed from: m, reason: collision with root package name */
    public final String f12594m;

    /* renamed from: n, reason: collision with root package name */
    public final long f12595n;

    /* renamed from: o, reason: collision with root package name */
    public final int f12596o;

    S5(String str, long j6, int i6) {
        this.f12594m = str;
        this.f12595n = j6;
        this.f12596o = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        String str = this.f12594m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 1, str, false);
        AbstractC1376b.n(parcel, 2, this.f12595n);
        AbstractC1376b.j(parcel, 3, this.f12596o);
        AbstractC1376b.b(parcel, iA);
    }
}
