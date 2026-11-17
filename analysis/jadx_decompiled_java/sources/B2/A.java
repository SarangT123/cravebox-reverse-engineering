package B2;

import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class A implements Runnable {

    /* renamed from: m, reason: collision with root package name */
    private final C2125k f121m;

    A() {
        this.f121m = null;
    }

    public void a(Exception exc) {
        C2125k c2125k = this.f121m;
        if (c2125k != null) {
            c2125k.d(exc);
        }
    }

    protected abstract void b();

    final C2125k c() {
        return this.f121m;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e6) {
            a(e6);
        }
    }

    public A(C2125k c2125k) {
        this.f121m = c2125k;
    }
}
