package B2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: B2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0282a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    private final IBinder f129a;

    /* renamed from: b, reason: collision with root package name */
    private final String f130b;

    protected AbstractC0282a(IBinder iBinder, String str) {
        this.f129a = iBinder;
        this.f130b = str;
    }

    protected final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f130b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f129a;
    }

    protected final void g(int i6, Parcel parcel) {
        try {
            this.f129a.transact(i6, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
