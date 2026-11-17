package w2;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2027i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        ArrayList arrayListG = null;
        String strF = null;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            int iK = SafeParcelReader.k(iP);
            if (iK == 1) {
                arrayListG = SafeParcelReader.g(parcel, iP);
            } else if (iK != 2) {
                SafeParcelReader.w(parcel, iP);
            } else {
                strF = SafeParcelReader.f(parcel, iP);
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C2026h(arrayListG, strF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C2026h[i6];
    }
}
