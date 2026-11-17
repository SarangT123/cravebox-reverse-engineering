package c2;

import Z1.C0462d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f0 extends AbstractC1375a {
    public static final Parcelable.Creator<f0> CREATOR = new g0();

    /* renamed from: m, reason: collision with root package name */
    Bundle f9662m;

    /* renamed from: n, reason: collision with root package name */
    C0462d[] f9663n;

    /* renamed from: o, reason: collision with root package name */
    int f9664o;

    /* renamed from: p, reason: collision with root package name */
    C0722e f9665p;

    f0(Bundle bundle, C0462d[] c0462dArr, int i6, C0722e c0722e) {
        this.f9662m = bundle;
        this.f9663n = c0462dArr;
        this.f9664o = i6;
        this.f9665p = c0722e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.e(parcel, 1, this.f9662m, false);
        AbstractC1376b.s(parcel, 2, this.f9663n, i6, false);
        AbstractC1376b.j(parcel, 3, this.f9664o);
        AbstractC1376b.p(parcel, 4, this.f9665p, i6, false);
        AbstractC1376b.b(parcel, iA);
    }
}
