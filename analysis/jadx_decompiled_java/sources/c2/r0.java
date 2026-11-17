package c2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import j2.InterfaceC1596a;
import q2.AbstractBinderC1843n;
import q2.AbstractC1844o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r0 extends AbstractBinderC1843n implements s0 {
    public r0() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static s0 g(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        return iInterfaceQueryLocalInterface instanceof s0 ? (s0) iInterfaceQueryLocalInterface : new q0(iBinder);
    }

    @Override // q2.AbstractBinderC1843n
    protected final boolean a(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 == 1) {
            InterfaceC1596a interfaceC1596aD = d();
            parcel2.writeNoException();
            AbstractC1844o.d(parcel2, interfaceC1596aD);
        } else {
            if (i6 != 2) {
                return false;
            }
            int iE = e();
            parcel2.writeNoException();
            parcel2.writeInt(iE);
        }
        return true;
    }
}
