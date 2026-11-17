package I0;

import I0.a;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class b extends I0.a {

    /* renamed from: b, reason: collision with root package name */
    private final Object f2458b = new Object();

    /* renamed from: f, reason: collision with root package name */
    private final Runnable f2462f = new a();

    /* renamed from: d, reason: collision with root package name */
    private ArrayList f2460d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private ArrayList f2461e = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Handler f2459c = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (b.this.f2458b) {
                ArrayList arrayList = b.this.f2461e;
                b bVar = b.this;
                bVar.f2461e = bVar.f2460d;
                b.this.f2460d = arrayList;
            }
            int size = b.this.f2461e.size();
            for (int i6 = 0; i6 < size; i6++) {
                ((a.InterfaceC0053a) b.this.f2461e.get(i6)).a();
            }
            b.this.f2461e.clear();
        }
    }

    @Override // I0.a
    public void a(a.InterfaceC0053a interfaceC0053a) {
        synchronized (this.f2458b) {
            this.f2460d.remove(interfaceC0053a);
        }
    }

    @Override // I0.a
    public void d(a.InterfaceC0053a interfaceC0053a) {
        if (!I0.a.c()) {
            interfaceC0053a.a();
            return;
        }
        synchronized (this.f2458b) {
            try {
                if (this.f2460d.contains(interfaceC0053a)) {
                    return;
                }
                this.f2460d.add(interfaceC0053a);
                boolean z6 = true;
                if (this.f2460d.size() != 1) {
                    z6 = false;
                }
                if (z6) {
                    this.f2459c.post(this.f2462f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
