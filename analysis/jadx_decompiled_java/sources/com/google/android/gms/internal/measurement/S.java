package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class S extends O implements U {
    S(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.internal.measurement.U
    public final Bundle y(Bundle bundle) {
        Parcel parcelG = g();
        Q.c(parcelG, bundle);
        Parcel parcelA = a(1, parcelG);
        Bundle bundle2 = (Bundle) Q.b(parcelA, Bundle.CREATOR);
        parcelA.recycle();
        return bundle2;
    }
}
