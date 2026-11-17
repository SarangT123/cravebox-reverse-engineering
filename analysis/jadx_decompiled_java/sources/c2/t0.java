package c2;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import q2.AbstractBinderC1843n;
import q2.AbstractC1844o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class t0 extends AbstractBinderC1843n implements InterfaceC0728k {
    public t0() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // q2.AbstractBinderC1843n
    protected final boolean a(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 == 1) {
            int i8 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) AbstractC1844o.b(parcel, Bundle.CREATOR);
            AbstractC1844o.e(parcel);
            G(i8, strongBinder, bundle);
        } else if (i6 == 2) {
            int i9 = parcel.readInt();
            Bundle bundle2 = (Bundle) AbstractC1844o.b(parcel, Bundle.CREATOR);
            AbstractC1844o.e(parcel);
            x(i9, bundle2);
        } else {
            if (i6 != 3) {
                return false;
            }
            int i10 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            f0 f0Var = (f0) AbstractC1844o.b(parcel, f0.CREATOR);
            AbstractC1844o.e(parcel);
            L(i10, strongBinder2, f0Var);
        }
        parcel2.writeNoException();
        return true;
    }
}
