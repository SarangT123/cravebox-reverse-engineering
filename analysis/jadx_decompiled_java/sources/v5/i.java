package v5;

import o5.O;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i extends AbstractRunnableC2013h {

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f17623o;

    public i(Runnable runnable, long j6, boolean z6) {
        super(j6, z6);
        this.f17623o = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f17623o.run();
    }

    public String toString() {
        return "Task[" + O.a(this.f17623o) + '@' + O.b(this.f17623o) + ", " + this.f17621m + ", " + j.c(this.f17622n) + ']';
    }
}
