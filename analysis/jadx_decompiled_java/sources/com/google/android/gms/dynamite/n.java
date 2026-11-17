package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import j2.InterfaceC1596a;
import q2.AbstractC1830a;
import q2.AbstractC1844o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class n extends AbstractC1830a implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int e0(InterfaceC1596a interfaceC1596a, String str, boolean z6) {
        Parcel parcelG = g();
        AbstractC1844o.d(parcelG, interfaceC1596a);
        parcelG.writeString(str);
        parcelG.writeInt(z6 ? 1 : 0);
        Parcel parcelA = a(3, parcelG);
        int i6 = parcelA.readInt();
        parcelA.recycle();
        return i6;
    }

    public final InterfaceC1596a f0(InterfaceC1596a interfaceC1596a, String str, int i6) {
        Parcel parcelG = g();
        AbstractC1844o.d(parcelG, interfaceC1596a);
        parcelG.writeString(str);
        parcelG.writeInt(i6);
        Parcel parcelA = a(4, parcelG);
        InterfaceC1596a interfaceC1596aG = InterfaceC1596a.AbstractBinderC0234a.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return interfaceC1596aG;
    }

    public final int g0(InterfaceC1596a interfaceC1596a, String str, boolean z6) {
        Parcel parcelG = g();
        AbstractC1844o.d(parcelG, interfaceC1596a);
        parcelG.writeString(str);
        parcelG.writeInt(z6 ? 1 : 0);
        Parcel parcelA = a(5, parcelG);
        int i6 = parcelA.readInt();
        parcelA.recycle();
        return i6;
    }

    public final InterfaceC1596a h(InterfaceC1596a interfaceC1596a, String str, int i6) {
        Parcel parcelG = g();
        AbstractC1844o.d(parcelG, interfaceC1596a);
        parcelG.writeString(str);
        parcelG.writeInt(i6);
        Parcel parcelA = a(2, parcelG);
        InterfaceC1596a interfaceC1596aG = InterfaceC1596a.AbstractBinderC0234a.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return interfaceC1596aG;
    }

    public final int h0() {
        Parcel parcelA = a(6, g());
        int i6 = parcelA.readInt();
        parcelA.recycle();
        return i6;
    }

    public final InterfaceC1596a i0(InterfaceC1596a interfaceC1596a, String str, boolean z6, long j6) {
        Parcel parcelG = g();
        AbstractC1844o.d(parcelG, interfaceC1596a);
        parcelG.writeString(str);
        parcelG.writeInt(z6 ? 1 : 0);
        parcelG.writeLong(j6);
        Parcel parcelA = a(7, parcelG);
        InterfaceC1596a interfaceC1596aG = InterfaceC1596a.AbstractBinderC0234a.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return interfaceC1596aG;
    }

    public final InterfaceC1596a j0(InterfaceC1596a interfaceC1596a, String str, int i6, InterfaceC1596a interfaceC1596a2) {
        Parcel parcelG = g();
        AbstractC1844o.d(parcelG, interfaceC1596a);
        parcelG.writeString(str);
        parcelG.writeInt(i6);
        AbstractC1844o.d(parcelG, interfaceC1596a2);
        Parcel parcelA = a(8, parcelG);
        InterfaceC1596a interfaceC1596aG = InterfaceC1596a.AbstractBinderC0234a.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return interfaceC1596aG;
    }
}
