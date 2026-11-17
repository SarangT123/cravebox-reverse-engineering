package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class C0 extends O implements E0 {
    C0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.E0
    public final int f() {
        Parcel parcelA = a(2, g());
        int i6 = parcelA.readInt();
        parcelA.recycle();
        return i6;
    }

    @Override // com.google.android.gms.internal.measurement.E0
    public final void k(String str, String str2, Bundle bundle, long j6) {
        Parcel parcelG = g();
        parcelG.writeString(str);
        parcelG.writeString(str2);
        Q.c(parcelG, bundle);
        parcelG.writeLong(j6);
        h(1, parcelG);
    }
}
