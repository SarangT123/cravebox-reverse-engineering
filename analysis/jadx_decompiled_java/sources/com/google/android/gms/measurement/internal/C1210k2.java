package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import c2.AbstractC0720c;
import u2.InterfaceC1967d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.measurement.internal.k2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1210k2 extends AbstractC0720c {
    public C1210k2(Context context, Looper looper, AbstractC0720c.a aVar, AbstractC0720c.b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // c2.AbstractC0720c
    protected final String E() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // c2.AbstractC0720c
    protected final String F() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // c2.AbstractC0720c, com.google.android.gms.common.api.a.f
    public final int l() {
        return 12451000;
    }

    @Override // c2.AbstractC0720c
    public final /* synthetic */ IInterface s(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC1967d ? (InterfaceC1967d) iInterfaceQueryLocalInterface : new C1162e2(iBinder);
    }
}
