package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2118d;
import y2.InterfaceC2120f;
import y2.InterfaceC2121g;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f {

    /* renamed from: d, reason: collision with root package name */
    private static final Map f14000d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f14001e = new androidx.privacysandbox.ads.adservices.measurement.k();

    /* renamed from: a, reason: collision with root package name */
    private final Executor f14002a;

    /* renamed from: b, reason: collision with root package name */
    private final u f14003b;

    /* renamed from: c, reason: collision with root package name */
    private AbstractC2124j f14004c = null;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b implements InterfaceC2121g, InterfaceC2120f, InterfaceC2118d {

        /* renamed from: a, reason: collision with root package name */
        private final CountDownLatch f14005a;

        private b() {
            this.f14005a = new CountDownLatch(1);
        }

        @Override // y2.InterfaceC2121g
        public void a(Object obj) {
            this.f14005a.countDown();
        }

        @Override // y2.InterfaceC2118d
        public void b() {
            this.f14005a.countDown();
        }

        public boolean c(long j6, TimeUnit timeUnit) {
            return this.f14005a.await(j6, timeUnit);
        }

        @Override // y2.InterfaceC2120f
        public void onFailure(Exception exc) {
            this.f14005a.countDown();
        }
    }

    private f(Executor executor, u uVar) {
        this.f14002a = executor;
        this.f14003b = uVar;
    }

    public static /* synthetic */ AbstractC2124j a(f fVar, boolean z6, g gVar, Void r32) {
        if (z6) {
            fVar.k(gVar);
        } else {
            fVar.getClass();
        }
        return AbstractC2127m.e(gVar);
    }

    private static Object c(AbstractC2124j abstractC2124j, long j6, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        b bVar = new b();
        Executor executor = f14001e;
        abstractC2124j.f(executor, bVar);
        abstractC2124j.d(executor, bVar);
        abstractC2124j.a(executor, bVar);
        if (!bVar.c(j6, timeUnit)) {
            throw new TimeoutException("Task await timed out.");
        }
        if (abstractC2124j.n()) {
            return abstractC2124j.j();
        }
        throw new ExecutionException(abstractC2124j.i());
    }

    public static synchronized f h(Executor executor, u uVar) {
        String strB;
        Map map;
        try {
            strB = uVar.b();
            map = f14000d;
            if (!map.containsKey(strB)) {
                map.put(strB, new f(executor, uVar));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (f) map.get(strB);
    }

    private synchronized void k(g gVar) {
        this.f14004c = AbstractC2127m.e(gVar);
    }

    public void d() {
        synchronized (this) {
            this.f14004c = AbstractC2127m.e(null);
        }
        this.f14003b.a();
    }

    public synchronized AbstractC2124j e() {
        try {
            AbstractC2124j abstractC2124j = this.f14004c;
            if (abstractC2124j == null || (abstractC2124j.m() && !this.f14004c.n())) {
                Executor executor = this.f14002a;
                final u uVar = this.f14003b;
                Objects.requireNonNull(uVar);
                this.f14004c = AbstractC2127m.c(executor, new Callable() { // from class: com.google.firebase.remoteconfig.internal.c
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return uVar.d();
                    }
                });
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f14004c;
    }

    public g f() {
        return g(5L);
    }

    g g(long j6) {
        synchronized (this) {
            try {
                AbstractC2124j abstractC2124j = this.f14004c;
                if (abstractC2124j != null && abstractC2124j.n()) {
                    return (g) this.f14004c.j();
                }
                try {
                    return (g) c(e(), j6, TimeUnit.SECONDS);
                } catch (InterruptedException | ExecutionException | TimeoutException e6) {
                    Log.d("FirebaseRemoteConfig", "Reading from storage file failed.", e6);
                    return null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AbstractC2124j i(g gVar) {
        return j(gVar, true);
    }

    public AbstractC2124j j(final g gVar, final boolean z6) {
        return AbstractC2127m.c(this.f14002a, new Callable() { // from class: com.google.firebase.remoteconfig.internal.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f13995m.f14003b.e(gVar);
            }
        }).o(this.f14002a, new InterfaceC2123i() { // from class: com.google.firebase.remoteconfig.internal.e
            @Override // y2.InterfaceC2123i
            public final AbstractC2124j a(Object obj) {
                return f.a(this.f13997a, z6, gVar, (Void) obj);
            }
        });
    }
}
