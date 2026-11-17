package I0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private boolean f2492a;

    /* renamed from: b, reason: collision with root package name */
    private int f2493b;

    /* renamed from: c, reason: collision with root package name */
    private int f2494c;

    public d() {
        a();
    }

    public void a() {
        this.f2492a = false;
        this.f2493b = 4;
        c();
    }

    public void b() {
        this.f2494c++;
    }

    public void c() {
        this.f2494c = 0;
    }

    public void d(boolean z6) {
        this.f2492a = z6;
    }

    public boolean e() {
        return this.f2492a && this.f2494c < this.f2493b;
    }
}
