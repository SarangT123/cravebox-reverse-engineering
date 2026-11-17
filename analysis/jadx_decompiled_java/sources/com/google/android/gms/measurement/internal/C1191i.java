package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import c2.AbstractC0733p;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1191i extends AbstractC1375a {
    public static final Parcelable.Creator<C1191i> CREATOR = new C1199j();

    /* renamed from: m, reason: collision with root package name */
    public String f12983m;

    /* renamed from: n, reason: collision with root package name */
    public String f12984n;

    /* renamed from: o, reason: collision with root package name */
    public v6 f12985o;

    /* renamed from: p, reason: collision with root package name */
    public long f12986p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f12987q;

    /* renamed from: r, reason: collision with root package name */
    public String f12988r;

    /* renamed from: s, reason: collision with root package name */
    public final G f12989s;

    /* renamed from: t, reason: collision with root package name */
    public long f12990t;

    /* renamed from: u, reason: collision with root package name */
    public G f12991u;

    /* renamed from: v, reason: collision with root package name */
    public final long f12992v;

    /* renamed from: w, reason: collision with root package name */
    public final G f12993w;

    C1191i(C1191i c1191i) {
        AbstractC0733p.l(c1191i);
        this.f12983m = c1191i.f12983m;
        this.f12984n = c1191i.f12984n;
        this.f12985o = c1191i.f12985o;
        this.f12986p = c1191i.f12986p;
        this.f12987q = c1191i.f12987q;
        this.f12988r = c1191i.f12988r;
        this.f12989s = c1191i.f12989s;
        this.f12990t = c1191i.f12990t;
        this.f12991u = c1191i.f12991u;
        this.f12992v = c1191i.f12992v;
        this.f12993w = c1191i.f12993w;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.q(parcel, 2, this.f12983m, false);
        AbstractC1376b.q(parcel, 3, this.f12984n, false);
        AbstractC1376b.p(parcel, 4, this.f12985o, i6, false);
        AbstractC1376b.n(parcel, 5, this.f12986p);
        AbstractC1376b.c(parcel, 6, this.f12987q);
        AbstractC1376b.q(parcel, 7, this.f12988r, false);
        AbstractC1376b.p(parcel, 8, this.f12989s, i6, false);
        AbstractC1376b.n(parcel, 9, this.f12990t);
        AbstractC1376b.p(parcel, 10, this.f12991u, i6, false);
        AbstractC1376b.n(parcel, 11, this.f12992v);
        AbstractC1376b.p(parcel, 12, this.f12993w, i6, false);
        AbstractC1376b.b(parcel, iA);
    }

    C1191i(String str, String str2, v6 v6Var, long j6, boolean z6, String str3, G g6, long j7, G g7, long j8, G g8) {
        this.f12983m = str;
        this.f12984n = str2;
        this.f12985o = v6Var;
        this.f12986p = j6;
        this.f12987q = z6;
        this.f12988r = str3;
        this.f12989s = g6;
        this.f12990t = j7;
        this.f12991u = g7;
        this.f12992v = j8;
        this.f12993w = g8;
    }
}
