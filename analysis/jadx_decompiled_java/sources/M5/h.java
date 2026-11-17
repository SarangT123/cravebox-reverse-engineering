package M5;

import M5.e;
import S4.v;
import java.io.IOException;
import java.lang.ref.Reference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: f, reason: collision with root package name */
    public static final a f3326f = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final long f3327a;

    /* renamed from: b, reason: collision with root package name */
    private final L5.d f3328b;

    /* renamed from: c, reason: collision with root package name */
    private final b f3329c;

    /* renamed from: d, reason: collision with root package name */
    private final ConcurrentLinkedQueue f3330d;

    /* renamed from: e, reason: collision with root package name */
    private final int f3331e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b extends L5.a {
        b(String str) {
            super(str, false, 2, null);
        }

        @Override // L5.a
        public long f() {
            return h.this.b(System.nanoTime());
        }
    }

    public h(L5.e taskRunner, int i6, long j6, TimeUnit timeUnit) {
        m.f(taskRunner, "taskRunner");
        m.f(timeUnit, "timeUnit");
        this.f3331e = i6;
        this.f3327a = timeUnit.toNanos(j6);
        this.f3328b = taskRunner.i();
        this.f3329c = new b(I5.c.f2533i + " ConnectionPool");
        this.f3330d = new ConcurrentLinkedQueue();
        if (j6 > 0) {
            return;
        }
        throw new IllegalArgumentException(("keepAliveDuration <= 0: " + j6).toString());
    }

    private final int d(f fVar, long j6) {
        if (I5.c.f2532h && !Thread.holdsLock(fVar)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(fVar);
            throw new AssertionError(sb.toString());
        }
        List listN = fVar.n();
        int i6 = 0;
        while (i6 < listN.size()) {
            Reference reference = (Reference) listN.get(i6);
            if (reference.get() != null) {
                i6++;
            } else {
                R5.j.f4344c.g().m("A connection to " + fVar.A().a().l() + " was leaked. Did you forget to close a response body?", ((e.b) reference).a());
                listN.remove(i6);
                fVar.D(true);
                if (listN.isEmpty()) {
                    fVar.C(j6 - this.f3327a);
                    return 0;
                }
            }
        }
        return listN.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[Catch: all -> 0x002b, TryCatch #0 {all -> 0x002b, blocks: (B:8:0x0024, B:15:0x0033, B:13:0x002d, B:18:0x0037), top: B:26:0x0024 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(H5.C0342a r4, M5.e r5, java.util.List r6, boolean r7) {
        /*
            r3 = this;
            java.lang.String r0 = "address"
            kotlin.jvm.internal.m.f(r4, r0)
            java.lang.String r0 = "call"
            kotlin.jvm.internal.m.f(r5, r0)
            java.util.concurrent.ConcurrentLinkedQueue r0 = r3.f3330d
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3f
            java.lang.Object r1 = r0.next()
            M5.f r1 = (M5.f) r1
            java.lang.String r2 = "connection"
            kotlin.jvm.internal.m.e(r1, r2)
            monitor-enter(r1)
            if (r7 == 0) goto L2d
            boolean r2 = r1.v()     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L2d
            goto L33
        L2b:
            r4 = move-exception
            goto L3d
        L2d:
            boolean r2 = r1.t(r4, r6)     // Catch: java.lang.Throwable -> L2b
            if (r2 != 0) goto L37
        L33:
            S4.v r2 = S4.v.f4429a     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)
            goto L10
        L37:
            r5.c(r1)     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r1)
            r4 = 1
            return r4
        L3d:
            monitor-exit(r1)
            throw r4
        L3f:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: M5.h.a(H5.a, M5.e, java.util.List, boolean):boolean");
    }

    public final long b(long j6) throws IOException {
        Iterator it = this.f3330d.iterator();
        int i6 = 0;
        long j7 = Long.MIN_VALUE;
        f fVar = null;
        int i7 = 0;
        while (it.hasNext()) {
            f connection = (f) it.next();
            m.e(connection, "connection");
            synchronized (connection) {
                try {
                    if (d(connection, j6) > 0) {
                        i7++;
                    } else {
                        i6++;
                        long jO = j6 - connection.o();
                        if (jO > j7) {
                            v vVar = v.f4429a;
                            fVar = connection;
                            j7 = jO;
                        } else {
                            v vVar2 = v.f4429a;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        long j8 = this.f3327a;
        if (j7 < j8 && i6 <= this.f3331e) {
            if (i6 > 0) {
                return j8 - j7;
            }
            if (i7 > 0) {
                return j8;
            }
            return -1L;
        }
        m.c(fVar);
        synchronized (fVar) {
            if (!fVar.n().isEmpty()) {
                return 0L;
            }
            if (fVar.o() + j7 != j6) {
                return 0L;
            }
            fVar.D(true);
            this.f3330d.remove(fVar);
            I5.c.k(fVar.E());
            if (this.f3330d.isEmpty()) {
                this.f3328b.a();
            }
            return 0L;
        }
    }

    public final boolean c(f connection) {
        m.f(connection, "connection");
        if (I5.c.f2532h && !Thread.holdsLock(connection)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(connection);
            throw new AssertionError(sb.toString());
        }
        if (!connection.p() && this.f3331e != 0) {
            L5.d.j(this.f3328b, this.f3329c, 0L, 2, null);
            return false;
        }
        connection.D(true);
        this.f3330d.remove(connection);
        if (this.f3330d.isEmpty()) {
            this.f3328b.a();
        }
        return true;
    }

    public final void e(f connection) {
        m.f(connection, "connection");
        if (!I5.c.f2532h || Thread.holdsLock(connection)) {
            this.f3330d.add(connection);
            L5.d.j(this.f3328b, this.f3329c, 0L, 2, null);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Thread ");
        Thread threadCurrentThread = Thread.currentThread();
        m.e(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(" MUST hold lock on ");
        sb.append(connection);
        throw new AssertionError(sb.toString());
    }
}
