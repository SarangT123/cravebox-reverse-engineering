package c2;

import Z1.C0460b;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import c2.AbstractC0720c;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d0 extends Q {

    /* renamed from: g, reason: collision with root package name */
    public final IBinder f9637g;

    /* renamed from: h, reason: collision with root package name */
    final /* synthetic */ AbstractC0720c f9638h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(AbstractC0720c abstractC0720c, int i6, IBinder iBinder, Bundle bundle) {
        super(abstractC0720c, i6, bundle);
        Objects.requireNonNull(abstractC0720c);
        this.f9638h = abstractC0720c;
        this.f9637g = iBinder;
    }

    @Override // c2.Q
    protected final boolean e() throws RemoteException {
        try {
            IBinder iBinder = this.f9637g;
            AbstractC0733p.l(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            AbstractC0720c abstractC0720c = this.f9638h;
            if (!abstractC0720c.E().equals(interfaceDescriptor)) {
                String strE = abstractC0720c.E();
                StringBuilder sb = new StringBuilder(String.valueOf(strE).length() + 34 + String.valueOf(interfaceDescriptor).length());
                sb.append("service descriptor mismatch: ");
                sb.append(strE);
                sb.append(" vs. ");
                sb.append(interfaceDescriptor);
                Log.w("GmsClient", sb.toString());
                return false;
            }
            IInterface iInterfaceS = abstractC0720c.s(this.f9637g);
            if (iInterfaceS == null || !(abstractC0720c.X(2, 4, iInterfaceS) || abstractC0720c.X(3, 4, iInterfaceS))) {
                return false;
            }
            abstractC0720c.g0(null);
            AbstractC0720c.a aVarD0 = abstractC0720c.d0();
            Bundle bundleX = abstractC0720c.x();
            if (aVarD0 == null) {
                return true;
            }
            abstractC0720c.d0().h(bundleX);
            return true;
        } catch (RemoteException unused) {
            Log.w("GmsClient", "service probably died");
            return false;
        }
    }

    @Override // c2.Q
    protected final void f(C0460b c0460b) {
        AbstractC0720c abstractC0720c = this.f9638h;
        if (abstractC0720c.e0() != null) {
            abstractC0720c.e0().a(c0460b);
        }
        abstractC0720c.L(c0460b);
    }
}
