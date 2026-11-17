package c2;

import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class S implements InterfaceC0729l {

    /* renamed from: a, reason: collision with root package name */
    private final IBinder f9576a;

    S(IBinder iBinder) {
        this.f9576a = iBinder;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9576a;
    }

    @Override // c2.InterfaceC0729l
    public final void z(InterfaceC0728k interfaceC0728k, C0723f c0723f) {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(interfaceC0728k != null ? interfaceC0728k.asBinder() : null);
            if (c0723f != null) {
                parcelObtain.writeInt(1);
                i0.a(c0723f, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f9576a.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            parcelObtain2.recycle();
            parcelObtain.recycle();
        } catch (Throwable th) {
            parcelObtain2.recycle();
            parcelObtain.recycle();
            throw th;
        }
    }
}
