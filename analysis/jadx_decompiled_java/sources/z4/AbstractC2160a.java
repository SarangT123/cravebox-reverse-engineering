package z4;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.Comparator;
import java.util.concurrent.Callable;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;
import x4.InterfaceC2053e;
import x4.InterfaceC2054f;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: z4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2160a {

    /* renamed from: a, reason: collision with root package name */
    static final InterfaceC2053e f18205a = new i();

    /* renamed from: b, reason: collision with root package name */
    public static final Runnable f18206b = new f();

    /* renamed from: c, reason: collision with root package name */
    public static final InterfaceC2049a f18207c = new c();

    /* renamed from: d, reason: collision with root package name */
    static final InterfaceC2052d f18208d = new d();

    /* renamed from: e, reason: collision with root package name */
    public static final InterfaceC2052d f18209e = new g();

    /* renamed from: f, reason: collision with root package name */
    public static final InterfaceC2052d f18210f = new n();

    /* renamed from: g, reason: collision with root package name */
    public static final InterfaceC2054f f18211g = new e();

    /* renamed from: h, reason: collision with root package name */
    static final InterfaceC2055g f18212h = new o();

    /* renamed from: i, reason: collision with root package name */
    static final InterfaceC2055g f18213i = new h();

    /* renamed from: j, reason: collision with root package name */
    static final Callable f18214j = new m();

    /* renamed from: k, reason: collision with root package name */
    static final Comparator f18215k = new l();

    /* renamed from: l, reason: collision with root package name */
    public static final InterfaceC2052d f18216l = new k();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$a, reason: collision with other inner class name */
    static final class C0281a implements InterfaceC2052d {

        /* renamed from: m, reason: collision with root package name */
        final InterfaceC2049a f18217m;

        C0281a(InterfaceC2049a interfaceC2049a) {
            this.f18217m = interfaceC2049a;
        }

        @Override // x4.InterfaceC2052d
        public void accept(Object obj) {
            this.f18217m.run();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$b */
    static final class b implements InterfaceC2053e {

        /* renamed from: m, reason: collision with root package name */
        final Class f18218m;

        b(Class cls) {
            this.f18218m = cls;
        }

        @Override // x4.InterfaceC2053e
        public Object apply(Object obj) {
            return this.f18218m.cast(obj);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$g */
    static final class g implements InterfaceC2052d {
        g() {
        }

        @Override // x4.InterfaceC2052d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            P4.a.q(th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$h */
    static final class h implements InterfaceC2055g {
        h() {
        }

        @Override // x4.InterfaceC2055g
        public boolean test(Object obj) {
            return false;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$j */
    static final class j implements Callable, InterfaceC2053e {

        /* renamed from: m, reason: collision with root package name */
        final Object f18219m;

        j(Object obj) {
            this.f18219m = obj;
        }

        @Override // x4.InterfaceC2053e
        public Object apply(Object obj) {
            return this.f18219m;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return this.f18219m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$k */
    static final class k implements InterfaceC2052d {
        k() {
        }

        @Override // x4.InterfaceC2052d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Z5.c cVar) {
            cVar.i(Long.MAX_VALUE);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$l */
    static final class l implements Comparator {
        l() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$m */
    static final class m implements Callable {
        m() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$n */
    static final class n implements InterfaceC2052d {
        n() {
        }

        @Override // x4.InterfaceC2052d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            P4.a.q(new OnErrorNotImplementedException(th));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$o */
    static final class o implements InterfaceC2055g {
        o() {
        }

        @Override // x4.InterfaceC2055g
        public boolean test(Object obj) {
            return true;
        }
    }

    public static InterfaceC2052d a(InterfaceC2049a interfaceC2049a) {
        return new C0281a(interfaceC2049a);
    }

    public static InterfaceC2055g b() {
        return f18212h;
    }

    public static InterfaceC2053e c(Class cls) {
        return new b(cls);
    }

    public static InterfaceC2052d d() {
        return f18208d;
    }

    public static InterfaceC2053e e() {
        return f18205a;
    }

    public static Callable f(Object obj) {
        return new j(obj);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$c */
    static final class c implements InterfaceC2049a {
        c() {
        }

        public String toString() {
            return "EmptyAction";
        }

        @Override // x4.InterfaceC2049a
        public void run() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$f */
    static final class f implements Runnable {
        f() {
        }

        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$d */
    static final class d implements InterfaceC2052d {
        d() {
        }

        public String toString() {
            return "EmptyConsumer";
        }

        @Override // x4.InterfaceC2052d
        public void accept(Object obj) {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$e */
    static final class e implements InterfaceC2054f {
        e() {
        }

        @Override // x4.InterfaceC2054f
        public void accept(long j6) {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: z4.a$i */
    static final class i implements InterfaceC2053e {
        i() {
        }

        public String toString() {
            return "IdentityFunction";
        }

        @Override // x4.InterfaceC2053e
        public Object apply(Object obj) {
            return obj;
        }
    }
}
