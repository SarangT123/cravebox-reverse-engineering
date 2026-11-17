package c2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0734q {

    /* renamed from: b, reason: collision with root package name */
    private static C0734q f9713b;

    /* renamed from: c, reason: collision with root package name */
    private static final r f9714c = new r(0, false, false, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    private r f9715a;

    private C0734q() {
    }

    public static synchronized C0734q b() {
        try {
            if (f9713b == null) {
                f9713b = new C0734q();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9713b;
    }

    public r a() {
        return this.f9715a;
    }

    public final synchronized void c(r rVar) {
        if (rVar == null) {
            this.f9715a = f9714c;
            return;
        }
        r rVar2 = this.f9715a;
        if (rVar2 == null || rVar2.l() < rVar.l()) {
            this.f9715a = rVar;
        }
    }
}
