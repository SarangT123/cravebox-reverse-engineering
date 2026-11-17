package B2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: B2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class ServiceConnectionC0286e implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0287f f134a;

    /* synthetic */ ServiceConnectionC0286e(C0287f c0287f, AbstractC0285d abstractC0285d) {
        this.f134a = c0287f;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.f134a.f137b.c("ServiceConnectionImpl.onServiceConnected(%s)", componentName);
        this.f134a.c().post(new C0283b(this, iBinder));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f134a.f137b.c("ServiceConnectionImpl.onServiceDisconnected(%s)", componentName);
        this.f134a.c().post(new C0284c(this));
    }
}
