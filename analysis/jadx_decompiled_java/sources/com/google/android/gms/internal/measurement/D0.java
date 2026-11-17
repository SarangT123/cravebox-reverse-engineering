package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class D0 extends P implements E0 {
    public D0() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.P
    protected final boolean a(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 == 1) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            Bundle bundle = (Bundle) Q.b(parcel, Bundle.CREATOR);
            long j6 = parcel.readLong();
            Q.f(parcel);
            k(string, string2, bundle, j6);
            parcel2.writeNoException();
        } else {
            if (i6 != 2) {
                return false;
            }
            int iF = f();
            parcel2.writeNoException();
            parcel2.writeInt(iF);
        }
        return true;
    }
}
