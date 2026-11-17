package W2;

import e3.InterfaceC1448j;
import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class F implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    private final a f5095a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1448j f5096b;

    /* renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f5097c;

    /* renamed from: d, reason: collision with root package name */
    private final T2.a f5098d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f5099e = new AtomicBoolean(false);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface a {
        void a(InterfaceC1448j interfaceC1448j, Thread thread, Throwable th);
    }

    public F(a aVar, InterfaceC1448j interfaceC1448j, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, T2.a aVar2) {
        this.f5095a = aVar;
        this.f5096b = interfaceC1448j;
        this.f5097c = uncaughtExceptionHandler;
        this.f5098d = aVar2;
    }

    private boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            T2.g.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            T2.g.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f5098d.b()) {
            return true;
        }
        T2.g.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    boolean a() {
        return this.f5099e.get();
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f5099e.set(true);
        try {
            try {
                if (b(thread, th)) {
                    this.f5095a.a(this.f5096b, thread, th);
                } else {
                    T2.g.f().b("Uncaught exception will not be recorded by Crashlytics.");
                }
            } catch (Exception e6) {
                T2.g.f().e("An error occurred in the uncaught exception handler", e6);
                if (this.f5097c != null) {
                }
            }
            if (this.f5097c != null) {
                T2.g.f().b("Completed exception processing. Invoking default exception handler.");
                this.f5097c.uncaughtException(thread, th);
            } else {
                T2.g.f().b("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f5099e.set(false);
        } catch (Throwable th2) {
            if (this.f5097c != null) {
                T2.g.f().b("Completed exception processing. Invoking default exception handler.");
                this.f5097c.uncaughtException(thread, th);
            } else {
                T2.g.f().b("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f5099e.set(false);
            throw th2;
        }
    }
}
