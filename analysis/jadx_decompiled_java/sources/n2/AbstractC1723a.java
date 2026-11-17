package n2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1723a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    private final IBinder f16618a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16619b;

    protected AbstractC1723a(IBinder iBinder, String str) {
        this.f16618a = iBinder;
        this.f16619b = str;
    }

    protected final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f16619b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f16618a;
    }

    protected final void g(int i6, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f16618a.transact(i6, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
