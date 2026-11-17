package B2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: B2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0283b extends A {

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ IBinder f131n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0286e f132o;

    C0283b(ServiceConnectionC0286e serviceConnectionC0286e, IBinder iBinder) {
        this.f131n = iBinder;
        this.f132o = serviceConnectionC0286e;
    }

    @Override // B2.A
    public final void b() throws RemoteException {
        this.f132o.f134a.f149n = (IInterface) this.f132o.f134a.f144i.a(this.f131n);
        C0287f.r(this.f132o.f134a);
        this.f132o.f134a.f142g = false;
        Iterator it = this.f132o.f134a.f139d.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.f132o.f134a.f139d.clear();
    }
}
