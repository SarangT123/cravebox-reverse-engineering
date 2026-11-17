package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import j2.InterfaceC1596a;
import q2.AbstractC1830a;
import q2.AbstractC1844o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class o extends AbstractC1830a implements IInterface {
    o(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final InterfaceC1596a e0(InterfaceC1596a interfaceC1596a, String str, int i6, InterfaceC1596a interfaceC1596a2) {
        Parcel parcelG = g();
        AbstractC1844o.d(parcelG, interfaceC1596a);
        parcelG.writeString(str);
        parcelG.writeInt(i6);
        AbstractC1844o.d(parcelG, interfaceC1596a2);
        Parcel parcelA = a(3, parcelG);
        InterfaceC1596a interfaceC1596aG = InterfaceC1596a.AbstractBinderC0234a.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return interfaceC1596aG;
    }

    public final InterfaceC1596a h(InterfaceC1596a interfaceC1596a, String str, int i6, InterfaceC1596a interfaceC1596a2) {
        Parcel parcelG = g();
        AbstractC1844o.d(parcelG, interfaceC1596a);
        parcelG.writeString(str);
        parcelG.writeInt(i6);
        AbstractC1844o.d(parcelG, interfaceC1596a2);
        Parcel parcelA = a(2, parcelG);
        InterfaceC1596a interfaceC1596aG = InterfaceC1596a.AbstractBinderC0234a.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return interfaceC1596aG;
    }
}
