package c2;

import android.os.IBinder;
import android.os.IInterface;
import q2.AbstractBinderC1843n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class U extends AbstractBinderC1843n implements V {
    public static V g(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
        return iInterfaceQueryLocalInterface instanceof V ? (V) iInterfaceQueryLocalInterface : new T(iBinder);
    }
}
