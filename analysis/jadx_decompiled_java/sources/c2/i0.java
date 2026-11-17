package c2;

import Z1.C0462d;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.react.views.text.TextAttributeProps;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import d2.AbstractC1376b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class i0 implements Parcelable.Creator {
    static void a(C0723f c0723f, Parcel parcel, int i6) {
        int iA = AbstractC1376b.a(parcel);
        AbstractC1376b.j(parcel, 1, c0723f.f9648m);
        AbstractC1376b.j(parcel, 2, c0723f.f9649n);
        AbstractC1376b.j(parcel, 3, c0723f.f9650o);
        AbstractC1376b.q(parcel, 4, c0723f.f9651p, false);
        AbstractC1376b.i(parcel, 5, c0723f.f9652q, false);
        AbstractC1376b.s(parcel, 6, c0723f.f9653r, i6, false);
        AbstractC1376b.e(parcel, 7, c0723f.f9654s, false);
        AbstractC1376b.p(parcel, 8, c0723f.f9655t, i6, false);
        AbstractC1376b.s(parcel, 10, c0723f.f9656u, i6, false);
        AbstractC1376b.s(parcel, 11, c0723f.f9657v, i6, false);
        AbstractC1376b.c(parcel, 12, c0723f.f9658w);
        AbstractC1376b.j(parcel, 13, c0723f.f9659x);
        AbstractC1376b.c(parcel, 14, c0723f.f9660y);
        AbstractC1376b.q(parcel, 15, c0723f.d(), false);
        AbstractC1376b.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iX = SafeParcelReader.x(parcel);
        Scope[] scopeArr = C0723f.f9646A;
        Bundle bundle = new Bundle();
        C0462d[] c0462dArr = C0723f.f9647B;
        C0462d[] c0462dArr2 = c0462dArr;
        String strF = null;
        IBinder iBinderQ = null;
        Account account = null;
        String strF2 = null;
        int iR = 0;
        int iR2 = 0;
        int iR3 = 0;
        boolean zL = false;
        int iR4 = 0;
        boolean zL2 = false;
        while (parcel.dataPosition() < iX) {
            int iP = SafeParcelReader.p(parcel);
            switch (SafeParcelReader.k(iP)) {
                case 1:
                    iR = SafeParcelReader.r(parcel, iP);
                    break;
                case 2:
                    iR2 = SafeParcelReader.r(parcel, iP);
                    break;
                case 3:
                    iR3 = SafeParcelReader.r(parcel, iP);
                    break;
                case 4:
                    strF = SafeParcelReader.f(parcel, iP);
                    break;
                case 5:
                    iBinderQ = SafeParcelReader.q(parcel, iP);
                    break;
                case 6:
                    scopeArr = (Scope[]) SafeParcelReader.h(parcel, iP, Scope.CREATOR);
                    break;
                case 7:
                    bundle = SafeParcelReader.a(parcel, iP);
                    break;
                case 8:
                    account = (Account) SafeParcelReader.e(parcel, iP, Account.CREATOR);
                    break;
                case 9:
                default:
                    SafeParcelReader.w(parcel, iP);
                    break;
                case 10:
                    c0462dArr = (C0462d[]) SafeParcelReader.h(parcel, iP, C0462d.CREATOR);
                    break;
                case 11:
                    c0462dArr2 = (C0462d[]) SafeParcelReader.h(parcel, iP, C0462d.CREATOR);
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    zL = SafeParcelReader.l(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    iR4 = SafeParcelReader.r(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    zL2 = SafeParcelReader.l(parcel, iP);
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    strF2 = SafeParcelReader.f(parcel, iP);
                    break;
            }
        }
        SafeParcelReader.j(parcel, iX);
        return new C0723f(iR, iR2, iR3, strF, iBinderQ, scopeArr, bundle, account, c0462dArr, c0462dArr2, zL, iR4, zL2, strF2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C0723f[i6];
    }
}
