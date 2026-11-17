package c2;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import q2.AbstractC1830a;
import q2.AbstractC1844o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p0 extends AbstractC1830a implements InterfaceC0727j {
    p0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // c2.InterfaceC0727j
    public final Account b() {
        Parcel parcelA = a(2, g());
        Account account = (Account) AbstractC1844o.b(parcelA, Account.CREATOR);
        parcelA.recycle();
        return account;
    }
}
