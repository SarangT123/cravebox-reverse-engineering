package androidx.core.os;

import android.os.CancellationSignal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f8043a;

    /* renamed from: b, reason: collision with root package name */
    private a f8044b;

    /* renamed from: c, reason: collision with root package name */
    private Object f8045c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8046d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        void onCancel();
    }

    private void c() throws InterruptedException {
        while (this.f8046d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f8043a) {
                    return;
                }
                this.f8043a = true;
                this.f8046d = true;
                a aVar = this.f8044b;
                Object obj = this.f8045c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f8046d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f8046d = false;
                    notifyAll();
                }
            } finally {
            }
        }
    }

    public void b(a aVar) {
        synchronized (this) {
            try {
                c();
                if (this.f8044b == aVar) {
                    return;
                }
                this.f8044b = aVar;
                if (this.f8043a && aVar != null) {
                    aVar.onCancel();
                }
            } finally {
            }
        }
    }
}
