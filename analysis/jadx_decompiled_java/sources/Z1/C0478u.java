package Z1;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0478u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        PendingIntent pendingIntent = null;
        String strF = null;
        Integer numS = null;
        int iR = 0;
        int iR2 = 0;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                iR = SafeParcelReader.r(parcel, iP);
            } else if (iK == 2) {
                iR2 = SafeParcelReader.r(parcel, iP);
            } else if (iK == 3) {
                pendingIntent = (PendingIntent) SafeParcelReader.e(parcel, iP, PendingIntent.CREATOR);
            } else if (iK == 4) {
                strF = SafeParcelReader.f(parcel, iP);
            } else if (iK != 5) {
                SafeParcelReader.w(parcel, iP);
            } else {
                numS = SafeParcelReader.s(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C0460b(iR, iR2, pendingIntent, strF, numS);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C0460b[i6];
    }
}
