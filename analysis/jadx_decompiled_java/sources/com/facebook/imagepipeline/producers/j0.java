package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.producers.F;
import e1.C1435j;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import l1.C1655b;
import l1.InterfaceC1656c;
import q0.AbstractC1825k;
import q0.C1821g;
import u0.AbstractC1951a;
import y0.EnumC2083d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class j0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f10477a;

    /* renamed from: b, reason: collision with root package name */
    private final t0.h f10478b;

    /* renamed from: c, reason: collision with root package name */
    private final c0 f10479c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f10480d;

    /* renamed from: e, reason: collision with root package name */
    private final l1.d f10481e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final boolean f10482c;

        /* renamed from: d, reason: collision with root package name */
        private final l1.d f10483d;

        /* renamed from: e, reason: collision with root package name */
        private final d0 f10484e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f10485f;

        /* renamed from: g, reason: collision with root package name */
        private final F f10486g;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.facebook.imagepipeline.producers.j0$a$a, reason: collision with other inner class name */
        class C0206a implements F.d {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ j0 f10488a;

            C0206a(j0 j0Var) {
                this.f10488a = j0Var;
            }

            @Override // com.facebook.imagepipeline.producers.F.d
            public void a(C1435j c1435j, int i6) throws Throwable {
                if (c1435j == null) {
                    a.this.p().e(null, i6);
                } else {
                    a aVar = a.this;
                    aVar.w(c1435j, i6, (InterfaceC1656c) AbstractC1825k.g(aVar.f10483d.createImageTranscoder(c1435j.F(), a.this.f10482c)));
                }
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class b extends AbstractC0783f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ j0 f10490a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ InterfaceC0791n f10491b;

            b(j0 j0Var, InterfaceC0791n interfaceC0791n) {
                this.f10490a = j0Var;
                this.f10491b = interfaceC0791n;
            }

            @Override // com.facebook.imagepipeline.producers.e0
            public void a() {
                a.this.f10486g.c();
                a.this.f10485f = true;
                this.f10491b.c();
            }

            @Override // com.facebook.imagepipeline.producers.AbstractC0783f, com.facebook.imagepipeline.producers.e0
            public void b() {
                if (a.this.f10484e.W()) {
                    a.this.f10486g.h();
                }
            }
        }

        a(InterfaceC0791n interfaceC0791n, d0 d0Var, boolean z6, l1.d dVar) {
            super(interfaceC0791n);
            this.f10485f = false;
            this.f10484e = d0Var;
            Boolean resizingAllowedOverride = d0Var.i().getResizingAllowedOverride();
            this.f10482c = resizingAllowedOverride != null ? resizingAllowedOverride.booleanValue() : z6;
            this.f10483d = dVar;
            this.f10486g = new F(j0.this.f10477a, new C0206a(j0.this), 100);
            d0Var.k(new b(j0.this, interfaceC0791n));
        }

        private C1435j A(C1435j c1435j) {
            Y0.h rotationOptions = this.f10484e.i().getRotationOptions();
            return (rotationOptions.h() || !rotationOptions.g()) ? c1435j : y(c1435j, rotationOptions.f());
        }

        private C1435j B(C1435j c1435j) {
            return (this.f10484e.i().getRotationOptions().d() || c1435j.q() == 0 || c1435j.q() == -1) ? c1435j : y(c1435j, 0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void w(C1435j c1435j, int i6, InterfaceC1656c interfaceC1656c) throws Throwable {
            this.f10484e.V().e(this.f10484e, "ResizeAndRotateProducer");
            com.facebook.imagepipeline.request.b bVarI = this.f10484e.i();
            t0.j jVarA = j0.this.f10478b.a();
            try {
                try {
                    C1655b c1655bB = interfaceC1656c.b(c1435j, jVarA, bVarI.getRotationOptions(), bVarI.getResizeOptions(), null, 85, c1435j.y());
                    if (c1655bB.a() == 2) {
                        throw new RuntimeException("Error while transcoding the image");
                    }
                    Map mapZ = z(c1435j, bVarI.getResizeOptions(), c1655bB, interfaceC1656c.a());
                    AbstractC1951a abstractC1951aE0 = AbstractC1951a.e0(jVarA.f());
                    try {
                        C1435j c1435j2 = new C1435j(abstractC1951aE0);
                        c1435j2.A0(U0.b.f4623b);
                        try {
                            c1435j2.j0();
                            this.f10484e.V().j(this.f10484e, "ResizeAndRotateProducer", mapZ);
                            if (c1655bB.a() != 1) {
                                i6 |= 16;
                            }
                            p().e(c1435j2, i6);
                            C1435j.i(c1435j2);
                            AbstractC1951a.T(abstractC1951aE0);
                            jVarA.close();
                        } catch (Throwable th) {
                            C1435j.i(c1435j2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        AbstractC1951a.T(abstractC1951aE0);
                        throw th2;
                    }
                } catch (Exception e6) {
                    this.f10484e.V().k(this.f10484e, "ResizeAndRotateProducer", e6, null);
                    if (AbstractC0780c.a(i6)) {
                        p().b(e6);
                    }
                    jVarA.close();
                }
            } catch (Throwable th3) {
                jVarA.close();
                throw th3;
            }
        }

        private void x(C1435j c1435j, int i6, U0.c cVar) {
            p().e((cVar == U0.b.f4623b || cVar == U0.b.f4633l) ? B(c1435j) : A(c1435j), i6);
        }

        private C1435j y(C1435j c1435j, int i6) {
            C1435j c1435jH = C1435j.h(c1435j);
            if (c1435jH != null) {
                c1435jH.B0(i6);
            }
            return c1435jH;
        }

        private Map z(C1435j c1435j, Y0.g gVar, C1655b c1655b, String str) {
            String str2;
            if (!this.f10484e.V().g(this.f10484e, "ResizeAndRotateProducer")) {
                return null;
            }
            String str3 = c1435j.e() + "x" + c1435j.b();
            if (gVar != null) {
                str2 = gVar.f5521a + "x" + gVar.f5522b;
            } else {
                str2 = "Unspecified";
            }
            HashMap map = new HashMap();
            map.put("Image format", String.valueOf(c1435j.F()));
            map.put("Original size", str3);
            map.put("Requested size", str2);
            map.put("queueTime", String.valueOf(this.f10486g.f()));
            map.put("Transcoder id", str);
            map.put("Transcoding result", String.valueOf(c1655b));
            return C1821g.a(map);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            if (this.f10485f) {
                return;
            }
            boolean zA = AbstractC0780c.a(i6);
            if (c1435j == null) {
                if (zA) {
                    p().e(null, 1);
                    return;
                }
                return;
            }
            U0.c cVarF = c1435j.F();
            EnumC2083d enumC2083dH = j0.h(this.f10484e.i(), c1435j, (InterfaceC1656c) AbstractC1825k.g(this.f10483d.createImageTranscoder(cVarF, this.f10482c)));
            if (zA || enumC2083dH != EnumC2083d.UNSET) {
                if (enumC2083dH != EnumC2083d.YES) {
                    x(c1435j, i6, cVarF);
                } else if (this.f10486g.k(c1435j, i6)) {
                    if (zA || this.f10484e.W()) {
                        this.f10486g.h();
                    }
                }
            }
        }
    }

    public j0(Executor executor, t0.h hVar, c0 c0Var, boolean z6, l1.d dVar) {
        this.f10477a = (Executor) AbstractC1825k.g(executor);
        this.f10478b = (t0.h) AbstractC1825k.g(hVar);
        this.f10479c = (c0) AbstractC1825k.g(c0Var);
        this.f10481e = (l1.d) AbstractC1825k.g(dVar);
        this.f10480d = z6;
    }

    private static boolean f(Y0.h hVar, C1435j c1435j) {
        if (hVar.d()) {
            return false;
        }
        return l1.e.e(hVar, c1435j) != 0 || g(hVar, c1435j);
    }

    private static boolean g(Y0.h hVar, C1435j c1435j) {
        if (hVar.g() && !hVar.d()) {
            return l1.e.f16281b.contains(Integer.valueOf(c1435j.v0()));
        }
        c1435j.y0(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static EnumC2083d h(com.facebook.imagepipeline.request.b bVar, C1435j c1435j, InterfaceC1656c interfaceC1656c) {
        if (c1435j == null || c1435j.F() == U0.c.f4639d) {
            return EnumC2083d.UNSET;
        }
        if (interfaceC1656c.d(c1435j.F())) {
            return EnumC2083d.j(f(bVar.getRotationOptions(), c1435j) || interfaceC1656c.c(c1435j, bVar.getRotationOptions(), bVar.getResizeOptions()));
        }
        return EnumC2083d.NO;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        this.f10479c.a(new a(interfaceC0791n, d0Var, this.f10480d, this.f10481e), d0Var);
    }
}
