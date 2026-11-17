package com.facebook.imagepipeline.producers;

import Z0.InterfaceC0439c;
import a0.C0493e;
import a0.InterfaceC0492d;
import android.net.Uri;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import e1.C1435j;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import q0.AbstractC1825k;
import q0.C1821g;
import q0.InterfaceC1828n;
import r0.AbstractC1855a;
import t0.InterfaceC1925a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class X implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1828n f10401a;

    /* renamed from: b, reason: collision with root package name */
    private final X0.k f10402b;

    /* renamed from: c, reason: collision with root package name */
    private final t0.h f10403c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1925a f10404d;

    /* renamed from: e, reason: collision with root package name */
    private final c0 f10405e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC0492d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f0 f10406a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f10407b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ InterfaceC0791n f10408c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ k0.d f10409d;

        a(f0 f0Var, d0 d0Var, InterfaceC0791n interfaceC0791n, k0.d dVar) {
            this.f10406a = f0Var;
            this.f10407b = d0Var;
            this.f10408c = interfaceC0791n;
            this.f10409d = dVar;
        }

        @Override // a0.InterfaceC0492d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Void a(C0493e c0493e) {
            if (X.g(c0493e)) {
                this.f10406a.d(this.f10407b, "PartialDiskCacheProducer", null);
                this.f10408c.c();
            } else if (c0493e.n()) {
                this.f10406a.k(this.f10407b, "PartialDiskCacheProducer", c0493e.i(), null);
                X.this.i(this.f10408c, this.f10407b, this.f10409d, null);
            } else {
                C1435j c1435j = (C1435j) c0493e.j();
                if (c1435j != null) {
                    f0 f0Var = this.f10406a;
                    d0 d0Var = this.f10407b;
                    f0Var.j(d0Var, "PartialDiskCacheProducer", X.f(f0Var, d0Var, true, c1435j.V()));
                    Y0.b bVarG = Y0.b.g(c1435j.V() - 1);
                    c1435j.x0(bVarG);
                    int iV = c1435j.V();
                    com.facebook.imagepipeline.request.b bVarI = this.f10407b.i();
                    if (bVarG.c(bVarI.getBytesRange())) {
                        this.f10407b.x("disk", "partial");
                        this.f10406a.c(this.f10407b, "PartialDiskCacheProducer", true);
                        this.f10408c.e(c1435j, 9);
                    } else {
                        this.f10408c.e(c1435j, 8);
                        X.this.i(this.f10408c, new k0(ImageRequestBuilder.b(bVarI).z(Y0.b.d(iV - 1)).a(), this.f10407b), this.f10409d, c1435j);
                    }
                } else {
                    f0 f0Var2 = this.f10406a;
                    d0 d0Var2 = this.f10407b;
                    f0Var2.j(d0Var2, "PartialDiskCacheProducer", X.f(f0Var2, d0Var2, false, 0));
                    X.this.i(this.f10408c, this.f10407b, this.f10409d, c1435j);
                }
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends AbstractC0783f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f10411a;

        b(AtomicBoolean atomicBoolean) {
            this.f10411a = atomicBoolean;
        }

        @Override // com.facebook.imagepipeline.producers.e0
        public void a() {
            this.f10411a.set(true);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final InterfaceC1828n f10413c;

        /* renamed from: d, reason: collision with root package name */
        private final k0.d f10414d;

        /* renamed from: e, reason: collision with root package name */
        private final t0.h f10415e;

        /* renamed from: f, reason: collision with root package name */
        private final InterfaceC1925a f10416f;

        /* renamed from: g, reason: collision with root package name */
        private final C1435j f10417g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f10418h;

        private void q(InputStream inputStream, OutputStream outputStream, int i6) throws IOException {
            byte[] bArr = (byte[]) this.f10416f.get(16384);
            int i7 = i6;
            while (i7 > 0) {
                try {
                    int i8 = inputStream.read(bArr, 0, Math.min(16384, i7));
                    if (i8 < 0) {
                        break;
                    } else if (i8 > 0) {
                        outputStream.write(bArr, 0, i8);
                        i7 -= i8;
                    }
                } finally {
                    this.f10416f.release(bArr);
                }
            }
            if (i7 > 0) {
                throw new IOException(String.format(null, "Failed to read %d bytes - finished %d short", Integer.valueOf(i6), Integer.valueOf(i7)));
            }
        }

        private t0.j r(C1435j c1435j, C1435j c1435j2) throws IOException {
            int i6 = ((Y0.b) AbstractC1825k.g(c1435j2.x())).f5487a;
            t0.j jVarE = this.f10415e.e(c1435j2.V() + i6);
            q(c1435j.R(), jVarE, i6);
            q(c1435j2.R(), jVarE, c1435j2.V());
            return jVarE;
        }

        private void t(t0.j jVar) throws Throwable {
            C1435j c1435j;
            Throwable th;
            AbstractC1951a abstractC1951aE0 = AbstractC1951a.e0(jVar.f());
            try {
                c1435j = new C1435j(abstractC1951aE0);
                try {
                    c1435j.j0();
                    p().e(c1435j, 1);
                    C1435j.i(c1435j);
                    AbstractC1951a.T(abstractC1951aE0);
                } catch (Throwable th2) {
                    th = th2;
                    C1435j.i(c1435j);
                    AbstractC1951a.T(abstractC1951aE0);
                    throw th;
                }
            } catch (Throwable th3) {
                c1435j = null;
                th = th3;
            }
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            if (AbstractC0780c.f(i6)) {
                return;
            }
            if (this.f10417g != null && c1435j != null && c1435j.x() != null) {
                try {
                    try {
                        t(r(this.f10417g, c1435j));
                    } catch (IOException e6) {
                        AbstractC1855a.n("PartialDiskCacheProducer", "Error while merging image data", e6);
                        p().b(e6);
                    }
                    ((InterfaceC0439c) this.f10413c.get()).c().s(this.f10414d);
                    return;
                } finally {
                    c1435j.close();
                    this.f10417g.close();
                }
            }
            if (!this.f10418h || !AbstractC0780c.n(i6, 8) || !AbstractC0780c.a(i6) || c1435j == null || c1435j.F() == U0.c.f4639d) {
                p().e(c1435j, i6);
            } else {
                ((InterfaceC0439c) this.f10413c.get()).c().p(this.f10414d, c1435j);
                p().e(c1435j, i6);
            }
        }

        private c(InterfaceC0791n interfaceC0791n, InterfaceC1828n interfaceC1828n, k0.d dVar, t0.h hVar, InterfaceC1925a interfaceC1925a, C1435j c1435j, boolean z6) {
            super(interfaceC0791n);
            this.f10413c = interfaceC1828n;
            this.f10414d = dVar;
            this.f10415e = hVar;
            this.f10416f = interfaceC1925a;
            this.f10417g = c1435j;
            this.f10418h = z6;
        }
    }

    public X(InterfaceC1828n interfaceC1828n, X0.k kVar, t0.h hVar, InterfaceC1925a interfaceC1925a, c0 c0Var) {
        this.f10401a = interfaceC1828n;
        this.f10402b = kVar;
        this.f10403c = hVar;
        this.f10404d = interfaceC1925a;
        this.f10405e = c0Var;
    }

    private static Uri e(com.facebook.imagepipeline.request.b bVar) {
        return bVar.getSourceUri().buildUpon().appendQueryParameter("fresco_partial", "true").build();
    }

    static Map f(f0 f0Var, d0 d0Var, boolean z6, int i6) {
        if (f0Var.g(d0Var, "PartialDiskCacheProducer")) {
            return z6 ? C1821g.of("cached_value_found", String.valueOf(z6), "encodedImageSize", String.valueOf(i6)) : C1821g.of("cached_value_found", String.valueOf(z6));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean g(C0493e c0493e) {
        if (c0493e.l()) {
            return true;
        }
        return c0493e.n() && (c0493e.i() instanceof CancellationException);
    }

    private InterfaceC0492d h(InterfaceC0791n interfaceC0791n, d0 d0Var, k0.d dVar) {
        return new a(d0Var.V(), d0Var, interfaceC0791n, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(InterfaceC0791n interfaceC0791n, d0 d0Var, k0.d dVar, C1435j c1435j) {
        this.f10405e.a(new c(interfaceC0791n, this.f10401a, dVar, this.f10403c, this.f10404d, c1435j, d0Var.i().isCacheEnabled(32)), d0Var);
    }

    private void j(AtomicBoolean atomicBoolean, d0 d0Var) {
        d0Var.k(new b(atomicBoolean));
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        com.facebook.imagepipeline.request.b bVarI = d0Var.i();
        boolean zIsCacheEnabled = d0Var.i().isCacheEnabled(16);
        boolean zIsCacheEnabled2 = d0Var.i().isCacheEnabled(32);
        if (!zIsCacheEnabled && !zIsCacheEnabled2) {
            this.f10405e.a(interfaceC0791n, d0Var);
            return;
        }
        f0 f0VarV = d0Var.V();
        f0VarV.e(d0Var, "PartialDiskCacheProducer");
        k0.d dVarB = this.f10402b.b(bVarI, e(bVarI), d0Var.f());
        if (!zIsCacheEnabled) {
            f0VarV.j(d0Var, "PartialDiskCacheProducer", f(f0VarV, d0Var, false, 0));
            i(interfaceC0791n, d0Var, dVarB, null);
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ((InterfaceC0439c) this.f10401a.get()).c().m(dVarB, atomicBoolean).e(h(interfaceC0791n, d0Var, dVarB));
            j(atomicBoolean, d0Var);
        }
    }
}
