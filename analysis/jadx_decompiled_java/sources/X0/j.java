package X0;

import a0.C0493e;
import com.facebook.common.memory.PooledByteBuffer;
import e1.C1435j;
import f1.C1465a;
import j0.InterfaceC1593a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r0.AbstractC1855a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: h, reason: collision with root package name */
    public static final a f5377h = new a(null);

    /* renamed from: i, reason: collision with root package name */
    private static final Class f5378i = j.class;

    /* renamed from: a, reason: collision with root package name */
    private final l0.k f5379a;

    /* renamed from: b, reason: collision with root package name */
    private final t0.h f5380b;

    /* renamed from: c, reason: collision with root package name */
    private final t0.k f5381c;

    /* renamed from: d, reason: collision with root package name */
    private final Executor f5382d;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f5383e;

    /* renamed from: f, reason: collision with root package name */
    private final t f5384f;

    /* renamed from: g, reason: collision with root package name */
    private final C f5385g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public j(l0.k fileCache, t0.h pooledByteBufferFactory, t0.k pooledByteStreams, Executor readExecutor, Executor writeExecutor, t imageCacheStatsTracker) {
        kotlin.jvm.internal.m.f(fileCache, "fileCache");
        kotlin.jvm.internal.m.f(pooledByteBufferFactory, "pooledByteBufferFactory");
        kotlin.jvm.internal.m.f(pooledByteStreams, "pooledByteStreams");
        kotlin.jvm.internal.m.f(readExecutor, "readExecutor");
        kotlin.jvm.internal.m.f(writeExecutor, "writeExecutor");
        kotlin.jvm.internal.m.f(imageCacheStatsTracker, "imageCacheStatsTracker");
        this.f5379a = fileCache;
        this.f5380b = pooledByteBufferFactory;
        this.f5381c = pooledByteStreams;
        this.f5382d = readExecutor;
        this.f5383e = writeExecutor;
        this.f5384f = imageCacheStatsTracker;
        C cD = C.d();
        kotlin.jvm.internal.m.e(cD, "getInstance(...)");
        this.f5385g = cD;
    }

    private final boolean g(k0.d dVar) {
        C1435j c1435jC = this.f5385g.c(dVar);
        if (c1435jC != null) {
            c1435jC.close();
            AbstractC1855a.y(f5378i, "Found image for %s in staging area", dVar.c());
            this.f5384f.g(dVar);
            return true;
        }
        AbstractC1855a.y(f5378i, "Did not find image for %s in staging area", dVar.c());
        this.f5384f.j(dVar);
        try {
            return this.f5379a.e(dVar);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void i(Object obj, j this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        Object objE = C1465a.e(obj, null);
        try {
            this$0.f5385g.a();
            this$0.f5379a.a();
            return null;
        } finally {
        }
    }

    private final C0493e l(k0.d dVar, C1435j c1435j) {
        AbstractC1855a.y(f5378i, "Found image for %s in staging area", dVar.c());
        this.f5384f.g(dVar);
        C0493e c0493eH = C0493e.h(c1435j);
        kotlin.jvm.internal.m.e(c0493eH, "forResult(...)");
        return c0493eH;
    }

    private final C0493e n(final k0.d dVar, final AtomicBoolean atomicBoolean) {
        try {
            final Object objD = C1465a.d("BufferedDiskCache_getAsync");
            return C0493e.b(new Callable() { // from class: X0.f
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.o(objD, atomicBoolean, this, dVar);
                }
            }, this.f5382d);
        } catch (Exception e6) {
            AbstractC1855a.H(f5378i, e6, "Failed to schedule disk-cache read for %s", dVar.c());
            return C0493e.g(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C1435j o(Object obj, AtomicBoolean isCancelled, j this$0, k0.d key) {
        kotlin.jvm.internal.m.f(isCancelled, "$isCancelled");
        kotlin.jvm.internal.m.f(this$0, "this$0");
        kotlin.jvm.internal.m.f(key, "$key");
        Object objE = C1465a.e(obj, null);
        try {
            if (isCancelled.get()) {
                throw new CancellationException();
            }
            C1435j c1435jC = this$0.f5385g.c(key);
            if (c1435jC != null) {
                AbstractC1855a.y(f5378i, "Found image for %s in staging area", key.c());
                this$0.f5384f.g(key);
            } else {
                AbstractC1855a.y(f5378i, "Did not find image for %s in staging area", key.c());
                this$0.f5384f.j(key);
                try {
                    PooledByteBuffer pooledByteBufferR = this$0.r(key);
                    if (pooledByteBufferR == null) {
                        return null;
                    }
                    AbstractC1951a abstractC1951aE0 = AbstractC1951a.e0(pooledByteBufferR);
                    kotlin.jvm.internal.m.e(abstractC1951aE0, "of(...)");
                    try {
                        c1435jC = new C1435j(abstractC1951aE0);
                    } finally {
                        AbstractC1951a.T(abstractC1951aE0);
                    }
                } catch (Exception unused) {
                    return null;
                }
            }
            if (!Thread.interrupted()) {
                return c1435jC;
            }
            AbstractC1855a.x(f5378i, "Host thread was interrupted, decreasing reference count");
            c1435jC.close();
            throw new InterruptedException();
        } catch (Throwable th) {
            try {
                C1465a.c(obj, th);
                throw th;
            } finally {
                C1465a.f(objE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(Object obj, j this$0, k0.d key, C1435j c1435j) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        kotlin.jvm.internal.m.f(key, "$key");
        Object objE = C1465a.e(obj, null);
        try {
            this$0.u(key, c1435j);
        } finally {
        }
    }

    private final PooledByteBuffer r(k0.d dVar) throws IOException {
        try {
            Class cls = f5378i;
            AbstractC1855a.y(cls, "Disk cache read for %s", dVar.c());
            InterfaceC1593a interfaceC1593aD = this.f5379a.d(dVar);
            if (interfaceC1593aD == null) {
                AbstractC1855a.y(cls, "Disk cache miss for %s", dVar.c());
                this.f5384f.n(dVar);
                return null;
            }
            AbstractC1855a.y(cls, "Found entry in disk cache for %s", dVar.c());
            this.f5384f.l(dVar);
            InputStream inputStreamA = interfaceC1593aD.a();
            try {
                PooledByteBuffer pooledByteBufferD = this.f5380b.d(inputStreamA, (int) interfaceC1593aD.size());
                inputStreamA.close();
                AbstractC1855a.y(cls, "Successful read from disk cache for %s", dVar.c());
                return pooledByteBufferD;
            } catch (Throwable th) {
                inputStreamA.close();
                throw th;
            }
        } catch (IOException e6) {
            AbstractC1855a.H(f5378i, e6, "Exception reading from cache for %s", dVar.c());
            this.f5384f.k(dVar);
            throw e6;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void t(Object obj, j this$0, k0.d key) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        kotlin.jvm.internal.m.f(key, "$key");
        Object objE = C1465a.e(obj, null);
        try {
            this$0.f5385g.g(key);
            this$0.f5379a.f(key);
            return null;
        } finally {
        }
    }

    private final void u(k0.d dVar, final C1435j c1435j) {
        Class cls = f5378i;
        AbstractC1855a.y(cls, "About to write to disk-cache for key %s", dVar.c());
        try {
            this.f5379a.g(dVar, new k0.j() { // from class: X0.i
                @Override // k0.j
                public final void a(OutputStream outputStream) {
                    j.v(c1435j, this, outputStream);
                }
            });
            this.f5384f.h(dVar);
            AbstractC1855a.y(cls, "Successful disk-cache write for key %s", dVar.c());
        } catch (IOException e6) {
            AbstractC1855a.H(f5378i, e6, "Failed to write to disk-cache for key %s", dVar.c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(C1435j c1435j, j this$0, OutputStream os) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        kotlin.jvm.internal.m.f(os, "os");
        kotlin.jvm.internal.m.c(c1435j);
        InputStream inputStreamM = c1435j.M();
        if (inputStreamM == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this$0.f5381c.a(inputStreamM, os);
    }

    public final void f(k0.d key) {
        kotlin.jvm.internal.m.f(key, "key");
        this.f5379a.c(key);
    }

    public final C0493e h() {
        this.f5385g.a();
        final Object objD = C1465a.d("BufferedDiskCache_clearAll");
        try {
            return C0493e.b(new Callable() { // from class: X0.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.i(objD, this);
                }
            }, this.f5383e);
        } catch (Exception e6) {
            AbstractC1855a.H(f5378i, e6, "Failed to schedule disk-cache clear", new Object[0]);
            return C0493e.g(e6);
        }
    }

    public final boolean j(k0.d key) {
        kotlin.jvm.internal.m.f(key, "key");
        return this.f5385g.b(key) || this.f5379a.b(key);
    }

    public final boolean k(k0.d key) {
        kotlin.jvm.internal.m.f(key, "key");
        if (j(key)) {
            return true;
        }
        return g(key);
    }

    public final C0493e m(k0.d key, AtomicBoolean isCancelled) {
        C0493e c0493eN;
        C0493e c0493eL;
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(isCancelled, "isCancelled");
        if (!k1.b.d()) {
            C1435j c1435jC = this.f5385g.c(key);
            return (c1435jC == null || (c0493eL = l(key, c1435jC)) == null) ? n(key, isCancelled) : c0493eL;
        }
        k1.b.a("BufferedDiskCache#get");
        try {
            C1435j c1435jC2 = this.f5385g.c(key);
            if (c1435jC2 == null || (c0493eN = l(key, c1435jC2)) == null) {
                c0493eN = n(key, isCancelled);
            }
            k1.b.b();
            return c0493eN;
        } catch (Throwable th) {
            k1.b.b();
            throw th;
        }
    }

    public final void p(final k0.d key, C1435j encodedImage) {
        kotlin.jvm.internal.m.f(key, "key");
        kotlin.jvm.internal.m.f(encodedImage, "encodedImage");
        if (!k1.b.d()) {
            if (!C1435j.i0(encodedImage)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f5385g.f(key, encodedImage);
            final C1435j c1435jH = C1435j.h(encodedImage);
            try {
                final Object objD = C1465a.d("BufferedDiskCache_putAsync");
                this.f5383e.execute(new Runnable() { // from class: X0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.q(objD, this, key, c1435jH);
                    }
                });
                return;
            } catch (Exception e6) {
                AbstractC1855a.H(f5378i, e6, "Failed to schedule disk-cache write for %s", key.c());
                this.f5385g.h(key, encodedImage);
                C1435j.i(c1435jH);
                return;
            }
        }
        k1.b.a("BufferedDiskCache#put");
        try {
            if (!C1435j.i0(encodedImage)) {
                throw new IllegalStateException("Check failed.");
            }
            this.f5385g.f(key, encodedImage);
            final C1435j c1435jH2 = C1435j.h(encodedImage);
            try {
                final Object objD2 = C1465a.d("BufferedDiskCache_putAsync");
                this.f5383e.execute(new Runnable() { // from class: X0.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        j.q(objD2, this, key, c1435jH2);
                    }
                });
            } catch (Exception e7) {
                AbstractC1855a.H(f5378i, e7, "Failed to schedule disk-cache write for %s", key.c());
                this.f5385g.h(key, encodedImage);
                C1435j.i(c1435jH2);
            }
            S4.v vVar = S4.v.f4429a;
        } finally {
            k1.b.b();
        }
    }

    public final C0493e s(final k0.d key) {
        kotlin.jvm.internal.m.f(key, "key");
        this.f5385g.g(key);
        try {
            final Object objD = C1465a.d("BufferedDiskCache_remove");
            return C0493e.b(new Callable() { // from class: X0.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return j.t(objD, this, key);
                }
            }, this.f5383e);
        } catch (Exception e6) {
            AbstractC1855a.H(f5378i, e6, "Failed to schedule disk-cache remove for %s", key.c());
            return C0493e.g(e6);
        }
    }
}
