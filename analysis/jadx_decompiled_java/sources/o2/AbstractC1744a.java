package o2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1744a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    private final IBinder f16732a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16733b;

    protected AbstractC1744a(IBinder iBinder, String str) {
        this.f16732a = iBinder;
        this.f16733b = str;
    }

    protected final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f16733b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f16732a;
    }

    protected final void g(int i6, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f16732a.transact(i6, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    protected final void h(int i6, Parcel parcel) {
        try {
            this.f16732a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
