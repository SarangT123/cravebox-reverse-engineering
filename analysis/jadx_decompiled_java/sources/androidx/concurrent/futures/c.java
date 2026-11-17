package androidx.concurrent.futures;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        Object f7811a;

        /* renamed from: b, reason: collision with root package name */
        d f7812b;

        /* renamed from: c, reason: collision with root package name */
        private androidx.concurrent.futures.d f7813c = androidx.concurrent.futures.d.B();

        /* renamed from: d, reason: collision with root package name */
        private boolean f7814d;

        a() {
        }

        private void d() {
            this.f7811a = null;
            this.f7812b = null;
            this.f7813c = null;
        }

        void a() {
            this.f7811a = null;
            this.f7812b = null;
            this.f7813c.x(null);
        }

        public boolean b(Object obj) {
            this.f7814d = true;
            d dVar = this.f7812b;
            boolean z6 = dVar != null && dVar.b(obj);
            if (z6) {
                d();
            }
            return z6;
        }

        public boolean c() {
            this.f7814d = true;
            d dVar = this.f7812b;
            boolean z6 = dVar != null && dVar.a(true);
            if (z6) {
                d();
            }
            return z6;
        }

        public boolean e(Throwable th) {
            this.f7814d = true;
            d dVar = this.f7812b;
            boolean z6 = dVar != null && dVar.c(th);
            if (z6) {
                d();
            }
            return z6;
        }

        protected void finalize() {
            androidx.concurrent.futures.d dVar;
            d dVar2 = this.f7812b;
            if (dVar2 != null && !dVar2.isDone()) {
                dVar2.c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f7811a));
            }
            if (this.f7814d || (dVar = this.f7813c) == null) {
                return;
            }
            dVar.x(null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.concurrent.futures.c$c, reason: collision with other inner class name */
    public interface InterfaceC0147c {
        Object a(a aVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class d implements com.google.common.util.concurrent.d {

        /* renamed from: m, reason: collision with root package name */
        final WeakReference f7815m;

        /* renamed from: n, reason: collision with root package name */
        private final androidx.concurrent.futures.a f7816n = new a();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends androidx.concurrent.futures.a {
            a() {
            }

            @Override // androidx.concurrent.futures.a
            protected String u() {
                a aVar = (a) d.this.f7815m.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f7811a + "]";
            }
        }

        d(a aVar) {
            this.f7815m = new WeakReference(aVar);
        }

        boolean a(boolean z6) {
            return this.f7816n.cancel(z6);
        }

        boolean b(Object obj) {
            return this.f7816n.x(obj);
        }

        boolean c(Throwable th) {
            return this.f7816n.y(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z6) {
            a aVar = (a) this.f7815m.get();
            boolean zCancel = this.f7816n.cancel(z6);
            if (zCancel && aVar != null) {
                aVar.a();
            }
            return zCancel;
        }

        @Override // com.google.common.util.concurrent.d
        public void e(Runnable runnable, Executor executor) {
            this.f7816n.e(runnable, executor);
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f7816n.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f7816n.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f7816n.isDone();
        }

        public String toString() {
            return this.f7816n.toString();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j6, TimeUnit timeUnit) {
            return this.f7816n.get(j6, timeUnit);
        }
    }

    public static com.google.common.util.concurrent.d a(InterfaceC0147c interfaceC0147c) {
        a aVar = new a();
        d dVar = new d(aVar);
        aVar.f7812b = dVar;
        aVar.f7811a = interfaceC0147c.getClass();
        try {
            Object objA = interfaceC0147c.a(aVar);
            if (objA == null) {
                return dVar;
            }
            aVar.f7811a = objA;
            return dVar;
        } catch (Exception e6) {
            dVar.c(e6);
            return dVar;
        }
    }
}
