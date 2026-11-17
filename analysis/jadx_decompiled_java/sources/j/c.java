package j;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile c f15875c;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f15876d = new Executor() { // from class: j.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.f().c(runnable);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f15877e = new Executor() { // from class: j.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.f().a(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private e f15878a;

    /* renamed from: b, reason: collision with root package name */
    private final e f15879b;

    private c() {
        d dVar = new d();
        this.f15879b = dVar;
        this.f15878a = dVar;
    }

    public static c f() {
        if (f15875c != null) {
            return f15875c;
        }
        synchronized (c.class) {
            try {
                if (f15875c == null) {
                    f15875c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f15875c;
    }

    @Override // j.e
    public void a(Runnable runnable) {
        this.f15878a.a(runnable);
    }

    @Override // j.e
    public boolean b() {
        return this.f15878a.b();
    }

    @Override // j.e
    public void c(Runnable runnable) {
        this.f15878a.c(runnable);
    }
}
