package c2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c0 implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    private final int f9620a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0720c f9621b;

    public c0(AbstractC0720c abstractC0720c, int i6) {
        Objects.requireNonNull(abstractC0720c);
        this.f9621b = abstractC0720c;
        this.f9620a = i6;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC0720c abstractC0720c = this.f9621b;
        if (iBinder == null) {
            abstractC0720c.Y(16);
            return;
        }
        synchronized (abstractC0720c.a0()) {
            try {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                abstractC0720c.b0((iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC0729l)) ? new S(iBinder) : (InterfaceC0729l) iInterfaceQueryLocalInterface);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f9621b.U(0, null, this.f9620a);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0720c abstractC0720c = this.f9621b;
        synchronized (abstractC0720c.a0()) {
            abstractC0720c.b0(null);
        }
        AbstractC0720c abstractC0720c2 = this.f9621b;
        int i6 = this.f9620a;
        Handler handler = abstractC0720c2.f9604l;
        handler.sendMessage(handler.obtainMessage(6, i6, 1));
    }
}
