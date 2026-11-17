package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        String strF = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        GoogleSignInAccount googleSignInAccount = null;
        String strF2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 4) {
                strF = SafeParcelReader.f(parcel, iP);
            } else if (iK == 7) {
                googleSignInAccount = (GoogleSignInAccount) SafeParcelReader.e(parcel, iP, GoogleSignInAccount.CREATOR);
            } else if (iK != 8) {
                SafeParcelReader.w(parcel, iP);
            } else {
                strF2 = SafeParcelReader.f(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new SignInAccount(strF, googleSignInAccount, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new SignInAccount[i6];
    }
}
