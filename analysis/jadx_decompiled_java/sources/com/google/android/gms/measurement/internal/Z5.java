package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import d2.AbstractC1375a;
import d2.AbstractC1376b;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Z5 extends AbstractC1375a {
    public static final Parcelable.Creator<Z5> CREATOR = new C1134a6();

    /* renamed from: m, reason: collision with root package name */
    public final List f12716m;

    Z5(List list) {
        this.f12716m = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        List list = this.f12716m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.t(parcel, 1, list, false);
        AbstractC1376b.b(parcel, iA);
    }
}
