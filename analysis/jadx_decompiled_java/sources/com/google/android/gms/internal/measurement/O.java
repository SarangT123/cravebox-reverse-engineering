package com.google.android.gms.internal.measurement;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class O implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    private final IBinder f11646a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11647b;

    protected O(IBinder iBinder, String str) {
        this.f11646a = iBinder;
        this.f11647b = str;
    }

    protected final Parcel a(int i6, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f11646a.transact(i6, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e6) {
                parcelObtain.recycle();
                throw e6;
            }
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f11646a;
    }

    protected final void e0(int i6, Parcel parcel) {
        try {
            this.f11646a.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    protected final Parcel g() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f11647b);
        return parcelObtain;
    }

    protected final void h(int i6, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f11646a.transact(i6, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
