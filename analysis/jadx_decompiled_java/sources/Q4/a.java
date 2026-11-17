package Q4;

import J4.n;
import J4.o;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import u4.r;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    static final r f4149a = P4.a.h(new h());

    /* renamed from: b, reason: collision with root package name */
    static final r f4150b = P4.a.e(new b());

    /* renamed from: c, reason: collision with root package name */
    static final r f4151c = P4.a.f(new c());

    /* renamed from: d, reason: collision with root package name */
    static final r f4152d = o.g();

    /* renamed from: e, reason: collision with root package name */
    static final r f4153e = P4.a.g(new f());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Q4.a$a, reason: collision with other inner class name */
    static final class C0081a {

        /* renamed from: a, reason: collision with root package name */
        static final r f4154a = new J4.b();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements Callable {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r call() {
            return C0081a.f4154a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c implements Callable {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r call() {
            return d.f4155a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class d {

        /* renamed from: a, reason: collision with root package name */
        static final r f4155a = new J4.f();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class e {

        /* renamed from: a, reason: collision with root package name */
        static final r f4156a = new J4.g();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class f implements Callable {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r call() {
            return e.f4156a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class g {

        /* renamed from: a, reason: collision with root package name */
        static final r f4157a = new n();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class h implements Callable {
        h() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public r call() {
            return g.f4157a;
        }
    }

    public static r a() {
        return P4.a.p(f4150b);
    }

    public static r b(Executor executor) {
        return new J4.d(executor, false);
    }

    public static r c() {
        return P4.a.s(f4149a);
    }

    public static r d() {
        return f4152d;
    }
}
