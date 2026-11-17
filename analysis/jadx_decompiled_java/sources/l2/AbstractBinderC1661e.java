package l2;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractBinderC1661e extends AbstractBinderC1658b implements InterfaceC1662f {
    public static InterfaceC1662f a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC1662f ? (InterfaceC1662f) iInterfaceQueryLocalInterface : new C1660d(iBinder);
    }
}
