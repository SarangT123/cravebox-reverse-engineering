package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import s3.InterfaceC1894e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final Set f14062a;

    /* renamed from: b, reason: collision with root package name */
    private final s f14063b;

    /* renamed from: c, reason: collision with root package name */
    private final m f14064c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.firebase.f f14065d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1894e f14066e;

    /* renamed from: f, reason: collision with root package name */
    private final f f14067f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f14068g;

    /* renamed from: h, reason: collision with root package name */
    private final String f14069h;

    /* renamed from: i, reason: collision with root package name */
    private final t f14070i;

    /* renamed from: j, reason: collision with root package name */
    private final ScheduledExecutorService f14071j;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public class a implements A3.d {

        /* renamed from: a, reason: collision with root package name */
        private final A3.c f14072a;

        public a(A3.c cVar) {
            this.f14072a = cVar;
        }

        @Override // A3.d
        public void remove() {
            p.this.d(this.f14072a);
        }
    }

    public p(com.google.firebase.f fVar, InterfaceC1894e interfaceC1894e, m mVar, f fVar2, Context context, String str, t tVar, ScheduledExecutorService scheduledExecutorService) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f14062a = linkedHashSet;
        this.f14063b = new s(fVar, interfaceC1894e, mVar, fVar2, context, str, linkedHashSet, tVar, scheduledExecutorService);
        this.f14065d = fVar;
        this.f14064c = mVar;
        this.f14066e = interfaceC1894e;
        this.f14067f = fVar2;
        this.f14068g = context;
        this.f14069h = str;
        this.f14070i = tVar;
        this.f14071j = scheduledExecutorService;
    }

    private synchronized void c() {
        if (!this.f14062a.isEmpty()) {
            this.f14063b.C();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void d(A3.c cVar) {
        this.f14062a.remove(cVar);
    }

    public synchronized A3.d b(A3.c cVar) {
        this.f14062a.add(cVar);
        c();
        return new a(cVar);
    }

    public synchronized void e(boolean z6) {
        this.f14063b.z(z6);
        if (!z6) {
            c();
        }
    }
}
