package e2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import c2.C0736t;
import o2.AbstractC1744a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1437a extends AbstractC1744a implements IInterface {
    C1437a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void e0(C0736t c0736t) {
        Parcel parcelA = a();
        o2.c.c(parcelA, c0736t);
        h(1, parcelA);
    }
}
