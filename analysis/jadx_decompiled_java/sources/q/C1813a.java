package q;

import android.graphics.Typeface;
import android.os.Handler;
import q.f;
import q.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1813a {

    /* renamed from: a, reason: collision with root package name */
    private final g.c f16926a;

    /* renamed from: b, reason: collision with root package name */
    private final Handler f16927b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: q.a$a, reason: collision with other inner class name */
    class RunnableC0251a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ g.c f16928m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Typeface f16929n;

        RunnableC0251a(g.c cVar, Typeface typeface) {
            this.f16928m = cVar;
            this.f16929n = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16928m.b(this.f16929n);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: q.a$b */
    class b implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ g.c f16931m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f16932n;

        b(g.c cVar, int i6) {
            this.f16931m = cVar;
            this.f16932n = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f16931m.a(this.f16932n);
        }
    }

    C1813a(g.c cVar, Handler handler) {
        this.f16926a = cVar;
        this.f16927b = handler;
    }

    private void a(int i6) {
        this.f16927b.post(new b(this.f16926a, i6));
    }

    private void c(Typeface typeface) {
        this.f16927b.post(new RunnableC0251a(this.f16926a, typeface));
    }

    void b(f.e eVar) {
        if (eVar.a()) {
            c(eVar.f16956a);
        } else {
            a(eVar.f16957b);
        }
    }
}
