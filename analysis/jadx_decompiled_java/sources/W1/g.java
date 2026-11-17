package W1;

import android.content.Context;
import android.util.Log;
import b2.InterfaceC0677m;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends L.a implements InterfaceC0677m {

    /* renamed from: o, reason: collision with root package name */
    private final Semaphore f5054o;

    /* renamed from: p, reason: collision with root package name */
    private final Set f5055p;

    public g(Context context, Set set) {
        super(context);
        this.f5054o = new Semaphore(0);
        this.f5055p = set;
    }

    @Override // L.a
    public final /* bridge */ /* synthetic */ Object C() throws InterruptedException {
        Iterator it = this.f5055p.iterator();
        int i6 = 0;
        while (it.hasNext()) {
            if (((com.google.android.gms.common.api.c) it.next()).d(this)) {
                i6++;
            }
        }
        try {
            this.f5054o.tryAcquire(i6, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException e6) {
            Log.i("GACSignInLoader", "Unexpected InterruptedException", e6);
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // L.b
    protected final void p() {
        this.f5054o.drainPermits();
        h();
    }
}
