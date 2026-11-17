package c2;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import q2.AbstractBinderC1843n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0727j extends IInterface {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.j$a */
    public static abstract class a extends AbstractBinderC1843n implements InterfaceC0727j {
        public static InterfaceC0727j g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC0727j ? (InterfaceC0727j) iInterfaceQueryLocalInterface : new p0(iBinder);
        }
    }

    Account b();
}
