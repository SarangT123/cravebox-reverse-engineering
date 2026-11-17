package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        ArrayList arrayListI = null;
        Account account = null;
        String strF = null;
        String strF2 = null;
        ArrayList arrayListI2 = null;
        String strF3 = null;
        int iR = 0;
        boolean zL = false;
        boolean zL2 = false;
        boolean zL3 = false;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 1:
                    iR = SafeParcelReader.r(parcel, iP);
                    break;
                case 2:
                    arrayListI = SafeParcelReader.i(parcel, iP, Scope.CREATOR);
                    break;
                case 3:
                    account = (Account) SafeParcelReader.e(parcel, iP, Account.CREATOR);
                    break;
                case 4:
                    zL = SafeParcelReader.l(parcel, iP);
                    break;
                case 5:
                    zL2 = SafeParcelReader.l(parcel, iP);
                    break;
                case 6:
                    zL3 = SafeParcelReader.l(parcel, iP);
                    break;
                case 7:
                    strF = SafeParcelReader.f(parcel, iP);
                    break;
                case 8:
                    strF2 = SafeParcelReader.f(parcel, iP);
                    break;
                case 9:
                    arrayListI2 = SafeParcelReader.i(parcel, iP, W1.a.CREATOR);
                    break;
                case 10:
                    strF3 = SafeParcelReader.f(parcel, iP);
                    break;
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new GoogleSignInOptions(iR, arrayListI, account, zL, zL2, zL3, strF, strF2, arrayListI2, strF3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new GoogleSignInOptions[i6];
    }
}
