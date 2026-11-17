package a0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0494f {

    /* renamed from: a, reason: collision with root package name */
    private final C0493e f6551a = new C0493e();

    public C0493e a() {
        return this.f6551a;
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Cannot cancel a completed task.");
        }
    }

    public void c(Exception exc) {
        if (!f(exc)) {
            throw new IllegalStateException("Cannot set the error on a completed task.");
        }
    }

    public void d(Object obj) {
        if (!g(obj)) {
            throw new IllegalStateException("Cannot set the result of a completed task.");
        }
    }

    public boolean e() {
        return this.f6551a.p();
    }

    public boolean f(Exception exc) {
        return this.f6551a.q(exc);
    }

    public boolean g(Object obj) {
        return this.f6551a.r(obj);
    }
}
