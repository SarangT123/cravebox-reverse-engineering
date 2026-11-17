package L2;

import M2.a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class n {

    /* renamed from: b, reason: collision with root package name */
    private long f2998b = 0;

    /* renamed from: c, reason: collision with root package name */
    private long f2999c = -1;

    /* renamed from: a, reason: collision with root package name */
    private final M2.a f2997a = new a.C0067a();

    private static int b(int i6) {
        return (i6 == 400 || i6 == 404) ? 1 : 0;
    }

    public boolean a() {
        return this.f2999c <= this.f2997a.a();
    }

    public void c() {
        this.f2998b = 0L;
        this.f2999c = -1L;
    }

    public void d(int i6) {
        this.f2998b++;
        if (b(i6) == 1) {
            this.f2999c = this.f2997a.a() + 86400000;
            return;
        }
        this.f2999c = this.f2997a.a() + Math.min((long) (Math.pow(2.0d, this.f2998b * ((Math.random() * 0.5d) + 1.0d)) * 1000.0d), 14400000L);
    }
}
