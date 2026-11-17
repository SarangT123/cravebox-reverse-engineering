package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w6 implements Parcelable.Creator {
    static void a(v6 v6Var, Parcel parcel, int i6) {
        int i7 = v6Var.f13300m;
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, i7);
        AbstractC1376b.q(parcel, 2, v6Var.f13301n, false);
        AbstractC1376b.n(parcel, 3, v6Var.f13302o);
        AbstractC1376b.o(parcel, 4, v6Var.f13303p, false);
        AbstractC1376b.h(parcel, 5, null, false);
        AbstractC1376b.q(parcel, 6, v6Var.f13304q, false);
        AbstractC1376b.q(parcel, 7, v6Var.f13305r, false);
        AbstractC1376b.g(parcel, 8, v6Var.f13306s, false);
        AbstractC1376b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strF = null;
        Long lU = null;
        Float fO = null;
        String strF2 = null;
        String strF3 = null;
        Double dN = null;
        long jT = 0;
        int iR = 0;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 1:
                    iR = SafeParcelReader.r(parcel, iP);
                    break;
                case 2:
                    strF = SafeParcelReader.f(parcel, iP);
                    break;
                case 3:
                    jT = SafeParcelReader.t(parcel, iP);
                    break;
                case 4:
                    lU = SafeParcelReader.u(parcel, iP);
                    break;
                case 5:
                    fO = SafeParcelReader.o(parcel, iP);
                    break;
                case 6:
                    strF2 = SafeParcelReader.f(parcel, iP);
                    break;
                case 7:
                    strF3 = SafeParcelReader.f(parcel, iP);
                    break;
                case 8:
                    dN = SafeParcelReader.n(parcel, iP);
                    break;
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new v6(iR, strF, jT, lU, fO, strF2, strF3, dN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new v6[i6];
    }
}
