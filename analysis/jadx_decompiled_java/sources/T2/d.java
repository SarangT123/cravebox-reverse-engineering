package T2;

import Z2.F;
import Z2.G;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import r3.InterfaceC1867a;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements T2.a {

    /* renamed from: c, reason: collision with root package name */
    private static final h f4486c = new b();

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1867a f4487a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicReference f4488b = new AtomicReference(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b implements h {
        private b() {
        }

        @Override // T2.h
        public File a() {
            return null;
        }

        @Override // T2.h
        public File b() {
            return null;
        }

        @Override // T2.h
        public File c() {
            return null;
        }

        @Override // T2.h
        public F.a d() {
            return null;
        }

        @Override // T2.h
        public File e() {
            return null;
        }

        @Override // T2.h
        public File f() {
            return null;
        }

        @Override // T2.h
        public File g() {
            return null;
        }
    }

    public d(InterfaceC1867a interfaceC1867a) {
        this.f4487a = interfaceC1867a;
        interfaceC1867a.a(new InterfaceC1867a.InterfaceC0255a() { // from class: T2.b
            @Override // r3.InterfaceC1867a.InterfaceC0255a
            public final void a(InterfaceC1868b interfaceC1868b) {
                d.f(this.f4481a, interfaceC1868b);
            }
        });
    }

    public static /* synthetic */ void f(d dVar, InterfaceC1868b interfaceC1868b) {
        dVar.getClass();
        g.f().b("Crashlytics native component now available.");
        dVar.f4488b.set((T2.a) interfaceC1868b.get());
    }

    @Override // T2.a
    public h a(String str) {
        T2.a aVar = (T2.a) this.f4488b.get();
        return aVar == null ? f4486c : aVar.a(str);
    }

    @Override // T2.a
    public boolean b() {
        T2.a aVar = (T2.a) this.f4488b.get();
        return aVar != null && aVar.b();
    }

    @Override // T2.a
    public boolean c(String str) {
        T2.a aVar = (T2.a) this.f4488b.get();
        return aVar != null && aVar.c(str);
    }

    @Override // T2.a
    public void d(final String str, final String str2, final long j6, final G g6) {
        g.f().i("Deferring native open session: " + str);
        this.f4487a.a(new InterfaceC1867a.InterfaceC0255a() { // from class: T2.c
            @Override // r3.InterfaceC1867a.InterfaceC0255a
            public final void a(InterfaceC1868b interfaceC1868b) {
                ((a) interfaceC1868b.get()).d(str, str2, j6, g6);
            }
        });
    }
}
