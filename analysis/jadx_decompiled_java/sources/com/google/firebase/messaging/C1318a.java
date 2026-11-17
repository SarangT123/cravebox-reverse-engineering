package com.google.firebase.messaging;

import k3.C1626b;
import l3.InterfaceC1666a;
import l3.InterfaceC1667b;
import n3.C1724a;
import x3.C2047a;
import x3.C2048b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.firebase.messaging.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1318a implements InterfaceC1666a {

    /* renamed from: a, reason: collision with root package name */
    public static final InterfaceC1666a f13787a = new C1318a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0214a implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final C0214a f13788a = new C0214a();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f13789b = C1626b.a("projectNumber").b(C1724a.b().c(1).a()).a();

        /* renamed from: c, reason: collision with root package name */
        private static final C1626b f13790c = C1626b.a("messageId").b(C1724a.b().c(2).a()).a();

        /* renamed from: d, reason: collision with root package name */
        private static final C1626b f13791d = C1626b.a("instanceId").b(C1724a.b().c(3).a()).a();

        /* renamed from: e, reason: collision with root package name */
        private static final C1626b f13792e = C1626b.a("messageType").b(C1724a.b().c(4).a()).a();

        /* renamed from: f, reason: collision with root package name */
        private static final C1626b f13793f = C1626b.a("sdkPlatform").b(C1724a.b().c(5).a()).a();

        /* renamed from: g, reason: collision with root package name */
        private static final C1626b f13794g = C1626b.a("packageName").b(C1724a.b().c(6).a()).a();

        /* renamed from: h, reason: collision with root package name */
        private static final C1626b f13795h = C1626b.a("collapseKey").b(C1724a.b().c(7).a()).a();

        /* renamed from: i, reason: collision with root package name */
        private static final C1626b f13796i = C1626b.a("priority").b(C1724a.b().c(8).a()).a();

        /* renamed from: j, reason: collision with root package name */
        private static final C1626b f13797j = C1626b.a("ttl").b(C1724a.b().c(9).a()).a();

        /* renamed from: k, reason: collision with root package name */
        private static final C1626b f13798k = C1626b.a("topic").b(C1724a.b().c(10).a()).a();

        /* renamed from: l, reason: collision with root package name */
        private static final C1626b f13799l = C1626b.a("bulkId").b(C1724a.b().c(11).a()).a();

        /* renamed from: m, reason: collision with root package name */
        private static final C1626b f13800m = C1626b.a("event").b(C1724a.b().c(12).a()).a();

        /* renamed from: n, reason: collision with root package name */
        private static final C1626b f13801n = C1626b.a("analyticsLabel").b(C1724a.b().c(13).a()).a();

        /* renamed from: o, reason: collision with root package name */
        private static final C1626b f13802o = C1626b.a("campaignId").b(C1724a.b().c(14).a()).a();

        /* renamed from: p, reason: collision with root package name */
        private static final C1626b f13803p = C1626b.a("composerLabel").b(C1724a.b().c(15).a()).a();

        private C0214a() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C2047a c2047a, k3.d dVar) {
            dVar.b(f13789b, c2047a.l());
            dVar.f(f13790c, c2047a.h());
            dVar.f(f13791d, c2047a.g());
            dVar.f(f13792e, c2047a.i());
            dVar.f(f13793f, c2047a.m());
            dVar.f(f13794g, c2047a.j());
            dVar.f(f13795h, c2047a.d());
            dVar.c(f13796i, c2047a.k());
            dVar.c(f13797j, c2047a.o());
            dVar.f(f13798k, c2047a.n());
            dVar.b(f13799l, c2047a.b());
            dVar.f(f13800m, c2047a.f());
            dVar.f(f13801n, c2047a.a());
            dVar.b(f13802o, c2047a.c());
            dVar.f(f13803p, c2047a.e());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.firebase.messaging.a$b */
    private static final class b implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final b f13804a = new b();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f13805b = C1626b.a("messagingClientEvent").b(C1724a.b().c(1).a()).a();

        private b() {
        }

        @Override // k3.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(C2048b c2048b, k3.d dVar) {
            dVar.f(f13805b, c2048b.a());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.firebase.messaging.a$c */
    private static final class c implements k3.c {

        /* renamed from: a, reason: collision with root package name */
        static final c f13806a = new c();

        /* renamed from: b, reason: collision with root package name */
        private static final C1626b f13807b = C1626b.d("messagingClientEventExtension");

        private c() {
        }

        @Override // k3.c
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            androidx.appcompat.app.y.a(obj);
            b(null, (k3.d) obj2);
        }

        public void b(O o6, k3.d dVar) {
            throw null;
        }
    }

    private C1318a() {
    }

    @Override // l3.InterfaceC1666a
    public void a(InterfaceC1667b interfaceC1667b) {
        interfaceC1667b.a(O.class, c.f13806a);
        interfaceC1667b.a(C2048b.class, b.f13804a);
        interfaceC1667b.a(C2047a.class, C0214a.f13788a);
    }
}
