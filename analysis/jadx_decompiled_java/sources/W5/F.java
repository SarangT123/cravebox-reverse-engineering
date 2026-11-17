package W5;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class F {

    /* renamed from: d, reason: collision with root package name */
    public static final b f5267d = new b(null);

    /* renamed from: e, reason: collision with root package name */
    public static final F f5268e = new a();

    /* renamed from: a, reason: collision with root package name */
    private boolean f5269a;

    /* renamed from: b, reason: collision with root package name */
    private long f5270b;

    /* renamed from: c, reason: collision with root package name */
    private long f5271c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public F a() {
        this.f5269a = false;
        return this;
    }

    public F b() {
        this.f5271c = 0L;
        return this;
    }

    public long c() {
        if (this.f5269a) {
            return this.f5270b;
        }
        throw new IllegalStateException("No deadline");
    }

    public F d(long j6) {
        this.f5269a = true;
        this.f5270b = j6;
        return this;
    }

    public boolean e() {
        return this.f5269a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f5269a && this.f5270b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public F g(long j6, TimeUnit unit) {
        kotlin.jvm.internal.m.f(unit, "unit");
        if (j6 >= 0) {
            this.f5271c = unit.toNanos(j6);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j6).toString());
    }

    public long h() {
        return this.f5271c;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends F {
        a() {
        }

        @Override // W5.F
        public F g(long j6, TimeUnit unit) {
            kotlin.jvm.internal.m.f(unit, "unit");
            return this;
        }

        @Override // W5.F
        public void f() {
        }

        @Override // W5.F
        public F d(long j6) {
            return this;
        }
    }
}
