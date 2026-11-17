package com.google.firebase.crashlytics;

import F3.c;
import H2.a;
import H2.b;
import H2.c;
import Q2.A;
import Q2.d;
import Q2.q;
import T2.g;
import X2.i;
import android.content.res.Resources;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import s3.InterfaceC1894e;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {

    /* renamed from: a, reason: collision with root package name */
    private final A f13592a = A.a(a.class, ExecutorService.class);

    /* renamed from: b, reason: collision with root package name */
    private final A f13593b = A.a(b.class, ExecutorService.class);

    /* renamed from: c, reason: collision with root package name */
    private final A f13594c = A.a(c.class, ExecutorService.class);

    static {
        F3.b.a(c.a.f1183m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FirebaseCrashlytics b(d dVar) throws Resources.NotFoundException {
        i.f(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FirebaseCrashlytics firebaseCrashlyticsB = FirebaseCrashlytics.b((f) dVar.a(f.class), (InterfaceC1894e) dVar.a(InterfaceC1894e.class), dVar.g(T2.a.class), dVar.g(G2.a.class), dVar.g(C3.a.class), (ExecutorService) dVar.e(this.f13592a), (ExecutorService) dVar.e(this.f13593b), (ExecutorService) dVar.e(this.f13594c));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            g.f().b("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return firebaseCrashlyticsB;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(Q2.c.e(FirebaseCrashlytics.class).h("fire-cls").b(q.l(f.class)).b(q.l(InterfaceC1894e.class)).b(q.k(this.f13592a)).b(q.k(this.f13593b)).b(q.k(this.f13594c)).b(q.a(T2.a.class)).b(q.a(G2.a.class)).b(q.a(C3.a.class)).f(new Q2.g() { // from class: S2.f
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return this.f4401a.b(dVar);
            }
        }).e().d(), h.b("fire-cls", "20.0.4"));
    }
}
