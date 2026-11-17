package c2;

import android.os.IBinder;
import android.os.Parcel;
import j2.InterfaceC1596a;
import q2.AbstractC1830a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q0 extends AbstractC1830a implements s0 {
    q0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // c2.s0
    public final InterfaceC1596a d() {
        Parcel parcelA = a(1, g());
        InterfaceC1596a interfaceC1596aG = InterfaceC1596a.AbstractBinderC0234a.g(parcelA.readStrongBinder());
        parcelA.recycle();
        return interfaceC1596aG;
    }

    @Override // c2.s0
    public final int e() {
        Parcel parcelA = a(2, g());
        int i6 = parcelA.readInt();
        parcelA.recycle();
        return i6;
    }
}
