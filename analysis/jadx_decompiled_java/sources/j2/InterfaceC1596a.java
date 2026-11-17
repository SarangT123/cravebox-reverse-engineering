package j2;

import android.os.IBinder;
import android.os.IInterface;
import q2.AbstractBinderC1843n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1596a extends IInterface {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j2.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0234a extends AbstractBinderC1843n implements InterfaceC1596a {
        public AbstractBinderC0234a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static InterfaceC1596a g(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            return iInterfaceQueryLocalInterface instanceof InterfaceC1596a ? (InterfaceC1596a) iInterfaceQueryLocalInterface : new C1598c(iBinder);
        }
    }
}
