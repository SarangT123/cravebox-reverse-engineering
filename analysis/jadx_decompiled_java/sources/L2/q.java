package L2;

import M2.a;
import android.app.Application;
import android.content.Context;
import b2.ComponentCallbacks2C0667c;
import c2.AbstractC0733p;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private final k f3008a;

    /* renamed from: b, reason: collision with root package name */
    private final M2.a f3009b;

    /* renamed from: c, reason: collision with root package name */
    private volatile boolean f3010c;

    /* renamed from: d, reason: collision with root package name */
    private volatile int f3011d;

    /* renamed from: e, reason: collision with root package name */
    private volatile long f3012e;

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f3013f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements ComponentCallbacks2C0667c.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f3014a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ M2.a f3015b;

        a(k kVar, M2.a aVar) {
            this.f3014a = kVar;
            this.f3015b = aVar;
        }

        @Override // b2.ComponentCallbacks2C0667c.a
        public void a(boolean z6) {
            q.this.f3010c = z6;
            if (z6) {
                this.f3014a.c();
            } else if (q.this.g()) {
                this.f3014a.f(q.this.f3012e - this.f3015b.a());
            }
        }
    }

    q(Context context, h hVar, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this((Context) AbstractC0733p.l(context), new k((h) AbstractC0733p.l(hVar), executor, scheduledExecutorService), new a.C0067a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g() {
        return this.f3013f && !this.f3010c && this.f3011d > 0 && this.f3012e != -1;
    }

    public void d(I2.c cVar) {
        b bVarD = cVar instanceof b ? (b) cVar : b.d(cVar.b());
        this.f3012e = bVarD.h() + ((long) (bVarD.f() * 0.5d)) + 300000;
        if (this.f3012e > bVarD.a()) {
            this.f3012e = bVarD.a() - 60000;
        }
        if (g()) {
            this.f3008a.f(this.f3012e - this.f3009b.a());
        }
    }

    public void e(int i6) {
        if (this.f3011d == 0 && i6 > 0) {
            this.f3011d = i6;
            if (g()) {
                this.f3008a.f(this.f3012e - this.f3009b.a());
            }
        } else if (this.f3011d > 0 && i6 == 0) {
            this.f3008a.c();
        }
        this.f3011d = i6;
    }

    public void f(boolean z6) {
        this.f3013f = z6;
    }

    q(Context context, k kVar, M2.a aVar) {
        this.f3008a = kVar;
        this.f3009b = aVar;
        this.f3012e = -1L;
        ComponentCallbacks2C0667c.c((Application) context.getApplicationContext());
        ComponentCallbacks2C0667c.b().a(new a(kVar, aVar));
    }
}
