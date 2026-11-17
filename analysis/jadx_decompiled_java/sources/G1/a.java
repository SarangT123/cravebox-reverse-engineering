package G1;

import androidx.appcompat.app.y;
import k3.C1626b;
import l3.InterfaceC1666a;
import l3.InterfaceC1667b;
import n3.C1724a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements InterfaceC1666a {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1666a f1282a = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G1.a$a, reason: collision with other inner class name */
    private static final class C0028a implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final C0028a f1283a = new C0028a();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f1284b = C1626b.a("window").b(C1724a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final C1626b f1285c = C1626b.a("logSourceMetrics").b(C1724a.b().c(2).a()).a();

        /* renamed from: d, reason: collision with root package name */
        private static final C1626b f1286d = C1626b.a("globalMetrics").b(C1724a.b().c(3).a()).a();

        /* renamed from: e, reason: collision with root package name */
        private static final C1626b f1287e = C1626b.a("appNamespace").b(C1724a.b().c(4).a()).a();

        private C0028a() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(J1.a aVar, k3.d dVar) {
            dVar.f(f1284b, aVar.d());
            dVar.f(f1285c, aVar.c());
            dVar.f(f1286d, aVar.b());
            dVar.f(f1287e, aVar.a());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final b f1288a = new b();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f1289b = C1626b.a("storageMetrics").b(C1724a.b().c(1).a()).a();

        private b() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(J1.b bVar, k3.d dVar) {
            dVar.f(f1289b, bVar.a());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final c f1290a = new c();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f1291b = C1626b.a("eventsDroppedCount").b(C1724a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final C1626b f1292c = C1626b.a("reason").b(C1724a.b().c(3).a()).a();

        private c() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(J1.c cVar, k3.d dVar) {
            dVar.b(f1291b, cVar.a());
            dVar.f(f1292c, cVar.b());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class d implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final d f1293a = new d();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f1294b = C1626b.a("logSource").b(C1724a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final C1626b f1295c = C1626b.a("logEventDropped").b(C1724a.b().c(2).a()).a();

        private d() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(J1.d dVar, k3.d dVar2) {
            dVar2.f(f1294b, dVar.b());
            dVar2.f(f1295c, dVar.a());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class e implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final e f1296a = new e();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f1297b = C1626b.d("clientMetrics");

        private e() {
        }

        @Override // k3.c
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            y.a(obj);
            b(null, (k3.d) obj2);
        }

        public void b(m mVar, k3.d dVar) {
            throw null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class f implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final f f1298a = new f();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f1299b = C1626b.a("currentCacheSizeBytes").b(C1724a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final C1626b f1300c = C1626b.a("maxCacheSizeBytes").b(C1724a.b().c(2).a()).a();

        private f() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(J1.e eVar, k3.d dVar) {
            dVar.b(f1299b, eVar.a());
            dVar.b(f1300c, eVar.b());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class g implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final g f1301a = new g();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f1302b = C1626b.a("startMs").b(C1724a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final C1626b f1303c = C1626b.a("endMs").b(C1724a.b().c(2).a()).a();

        private g() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(J1.f fVar, k3.d dVar) {
            dVar.b(f1302b, fVar.b());
            dVar.b(f1303c, fVar.a());
        }
    }

    private a() {
    }

    @Override // l3.InterfaceC1666a
    public void a(InterfaceC1667b interfaceC1667b) {
        interfaceC1667b.a(m.class, e.f1296a);
        interfaceC1667b.a(J1.a.class, C0028a.f1283a);
        interfaceC1667b.a(J1.f.class, g.f1301a);
        interfaceC1667b.a(J1.d.class, d.f1293a);
        interfaceC1667b.a(J1.c.class, c.f1290a);
        interfaceC1667b.a(J1.b.class, b.f1288a);
        interfaceC1667b.a(J1.e.class, f.f1298a);
    }
}
