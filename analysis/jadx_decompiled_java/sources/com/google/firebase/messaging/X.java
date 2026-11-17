package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class X implements Parcelable.Creator {
    static void c(W w6, Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.e(parcel, 2, w6.f13752m, false);
        AbstractC1376b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public W createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            if (SafeParcelReader.k(iP) != 2) {
                SafeParcelReader.w(parcel, iP);
            } else {
                bundleA = SafeParcelReader.a(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new W(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public W[] newArray(int i6) {
        return new W[i6];
    }
}
