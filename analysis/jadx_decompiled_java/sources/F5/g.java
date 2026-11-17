package F5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final l f1216a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1217b;

    public g(l writer) {
        kotlin.jvm.internal.m.f(writer, "writer");
        this.f1216a = writer;
        this.f1217b = true;
    }

    public final boolean a() {
        return this.f1217b;
    }

    public void b() {
        this.f1217b = true;
    }

    public void c() {
        this.f1217b = false;
    }

    public void d() {
        this.f1217b = false;
    }

    public final void e(char c6) {
        this.f1216a.a(c6);
    }

    public void f(double d6) {
        this.f1216a.c(String.valueOf(d6));
    }

    public void g(int i6) {
        this.f1216a.writeLong(i6);
    }

    public void h(long j6) {
        this.f1216a.writeLong(j6);
    }

    public final void i(String v6) {
        kotlin.jvm.internal.m.f(v6, "v");
        this.f1216a.c(v6);
    }

    public void j(boolean z6) {
        this.f1216a.c(String.valueOf(z6));
    }

    public void k(String value) {
        kotlin.jvm.internal.m.f(value, "value");
        this.f1216a.b(value);
    }

    protected final void l(boolean z6) {
        this.f1217b = z6;
    }

    public void m() {
    }

    public void n() {
    }
}
