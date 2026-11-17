package Y2;

import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f {

    /* renamed from: c, reason: collision with root package name */
    private static final b f5588c = new b();

    /* renamed from: a, reason: collision with root package name */
    private final c3.g f5589a;

    /* renamed from: b, reason: collision with root package name */
    private d f5590b;

    public f(c3.g gVar) {
        this.f5589a = gVar;
        this.f5590b = f5588c;
    }

    private File d(String str) {
        return this.f5589a.q(str, "userlog");
    }

    public void a() {
        this.f5590b.d();
    }

    public byte[] b() {
        return this.f5590b.c();
    }

    public String c() {
        return this.f5590b.b();
    }

    public final void e(String str) {
        this.f5590b.a();
        this.f5590b = f5588c;
        if (str == null) {
            return;
        }
        f(d(str), 65536);
    }

    void f(File file, int i6) {
        this.f5590b = new i(file, i6);
    }

    public void g(long j6, String str) {
        this.f5590b.e(j6, str);
    }

    public f(c3.g gVar, String str) {
        this(gVar);
        e(str);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b implements d {
        private b() {
        }

        @Override // Y2.d
        public String b() {
            return null;
        }

        @Override // Y2.d
        public byte[] c() {
            return null;
        }

        @Override // Y2.d
        public void a() {
        }

        @Override // Y2.d
        public void d() {
        }

        @Override // Y2.d
        public void e(long j6, String str) {
        }
    }
}
