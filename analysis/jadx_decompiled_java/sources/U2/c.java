package U2;

import T2.g;
import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c implements b, a {

    /* renamed from: a, reason: collision with root package name */
    private final e f4649a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4650b;

    /* renamed from: c, reason: collision with root package name */
    private final TimeUnit f4651c;

    /* renamed from: e, reason: collision with root package name */
    private CountDownLatch f4653e;

    /* renamed from: d, reason: collision with root package name */
    private final Object f4652d = new Object();

    /* renamed from: f, reason: collision with root package name */
    private boolean f4654f = false;

    public c(e eVar, int i6, TimeUnit timeUnit) {
        this.f4649a = eVar;
        this.f4650b = i6;
        this.f4651c = timeUnit;
    }

    @Override // U2.a
    public void a(String str, Bundle bundle) {
        synchronized (this.f4652d) {
            try {
                g.f().i("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f4653e = new CountDownLatch(1);
                this.f4654f = false;
                this.f4649a.a(str, bundle);
                g.f().i("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f4653e.await(this.f4650b, this.f4651c)) {
                        this.f4654f = true;
                        g.f().i("App exception callback received from Analytics listener.");
                    } else {
                        g.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    g.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f4653e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // U2.b
    public void b(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f4653e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
