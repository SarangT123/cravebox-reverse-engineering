package m4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import x4.InterfaceC2051c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    final Context f16488a;

    /* renamed from: b, reason: collision with root package name */
    final w f16489b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements u4.n {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: m4.u$a$a, reason: collision with other inner class name */
        class C0247a extends BroadcastReceiver {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ u4.m f16491a;

            C0247a(u4.m mVar) {
                this.f16491a = mVar;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                this.f16491a.d(Boolean.valueOf(u.this.f16489b.a()));
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class b implements InterfaceC2051c {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ BroadcastReceiver f16493m;

            b(BroadcastReceiver broadcastReceiver) {
                this.f16493m = broadcastReceiver;
            }

            @Override // x4.InterfaceC2051c
            public void cancel() {
                u.this.f16488a.unregisterReceiver(this.f16493m);
            }
        }

        a() {
        }

        @Override // u4.n
        public void a(u4.m mVar) {
            boolean zA = u.this.f16489b.a();
            C0247a c0247a = new C0247a(mVar);
            mVar.d(Boolean.valueOf(zA));
            u.this.f16488a.registerReceiver(c0247a, new IntentFilter("android.location.MODE_CHANGED"));
            mVar.g(new b(c0247a));
        }
    }

    u(Context context, w wVar) {
        this.f16488a = context;
        this.f16489b = wVar;
    }

    public u4.l a() {
        return u4.l.n(new a()).t().o0(Q4.a.d()).C0(Q4.a.d());
    }
}
