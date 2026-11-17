package t3;

import t3.C1930a;
import t3.C1932c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1933d {

    /* renamed from: a, reason: collision with root package name */
    public static AbstractC1933d f17369a = a().a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: t3.d$a */
    public static abstract class a {
        public abstract AbstractC1933d a();

        public abstract a b(String str);

        public abstract a c(long j6);

        public abstract a d(String str);

        public abstract a e(String str);

        public abstract a f(String str);

        public abstract a g(C1932c.a aVar);

        public abstract a h(long j6);
    }

    public static a a() {
        return new C1930a.b().h(0L).g(C1932c.a.ATTEMPT_MIGRATION).c(0L);
    }

    public abstract String b();

    public abstract long c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract C1932c.a g();

    public abstract long h();

    public boolean i() {
        return g() == C1932c.a.REGISTER_ERROR;
    }

    public boolean j() {
        return g() == C1932c.a.NOT_GENERATED || g() == C1932c.a.ATTEMPT_MIGRATION;
    }

    public boolean k() {
        return g() == C1932c.a.REGISTERED;
    }

    public boolean l() {
        return g() == C1932c.a.UNREGISTERED;
    }

    public boolean m() {
        return g() == C1932c.a.ATTEMPT_MIGRATION;
    }

    public abstract a n();

    public AbstractC1933d o(String str, long j6, long j7) {
        return n().b(str).c(j6).h(j7).a();
    }

    public AbstractC1933d p() {
        return n().b(null).a();
    }

    public AbstractC1933d q(String str) {
        return n().e(str).g(C1932c.a.REGISTER_ERROR).a();
    }

    public AbstractC1933d r() {
        return n().g(C1932c.a.NOT_GENERATED).a();
    }

    public AbstractC1933d s(String str, String str2, long j6, String str3, long j7) {
        return n().d(str).g(C1932c.a.REGISTERED).b(str3).f(str2).c(j7).h(j6).a();
    }

    public AbstractC1933d t(String str) {
        return n().d(str).g(C1932c.a.UNREGISTERED).a();
    }
}
