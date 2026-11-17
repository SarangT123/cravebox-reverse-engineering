package w2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import o2.AbstractC1744a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2025g extends AbstractC1744a implements IInterface {
    C2025g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void e0(C2028j c2028j, InterfaceC2024f interfaceC2024f) {
        Parcel parcelA = a();
        o2.c.c(parcelA, c2028j);
        o2.c.d(parcelA, interfaceC2024f);
        g(12, parcelA);
    }
}
