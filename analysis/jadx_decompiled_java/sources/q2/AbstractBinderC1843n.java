package q2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1843n extends Binder implements IInterface {
    protected AbstractBinderC1843n(String str) {
        attachInterface(this, str);
    }

    protected boolean a(int i6, Parcel parcel, Parcel parcel2, int i7) {
        return false;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i6, parcel, parcel2, i7)) {
            return true;
        }
        return a(i6, parcel, parcel2, i7);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
