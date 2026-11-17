package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.views.text.TextAttributeProps;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1199j implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strF = null;
        String strF2 = null;
        v6 v6Var = null;
        String strF3 = null;
        G g6 = null;
        G g7 = null;
        G g8 = null;
        long jT = 0;
        long jT2 = 0;
        long jT3 = 0;
        boolean zL = false;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 2:
                    strF = SafeParcelReader.f(parcel, iP);
                    break;
                case 3:
                    strF2 = SafeParcelReader.f(parcel, iP);
                    break;
                case 4:
                    v6Var = (v6) SafeParcelReader.e(parcel, iP, v6.CREATOR);
                    break;
                case 5:
                    jT = SafeParcelReader.t(parcel, iP);
                    break;
                case 6:
                    zL = SafeParcelReader.l(parcel, iP);
                    break;
                case 7:
                    strF3 = SafeParcelReader.f(parcel, iP);
                    break;
                case 8:
                    g6 = (G) SafeParcelReader.e(parcel, iP, G.CREATOR);
                    break;
                case 9:
                    jT2 = SafeParcelReader.t(parcel, iP);
                    break;
                case 10:
                    g7 = (G) SafeParcelReader.e(parcel, iP, G.CREATOR);
                    break;
                case 11:
                    jT3 = SafeParcelReader.t(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    g8 = (G) SafeParcelReader.e(parcel, iP, G.CREATOR);
                    break;
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C1191i(strF, strF2, v6Var, jT, zL, strF3, g6, jT2, g7, jT3, g8);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C1191i[i6];
    }
}
