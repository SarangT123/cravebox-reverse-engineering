package com.google.firebase.appcheck;

import H2.a;
import H2.b;
import H2.c;
import I2.e;
import L2.h;
import Q2.A;
import Q2.d;
import Q2.g;
import Q2.q;
import com.google.firebase.appcheck.FirebaseAppCheckRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import p3.i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseAppCheckRegistrar implements ComponentRegistrar {
    public static /* synthetic */ e a(A a6, A a7, A a8, A a9, d dVar) {
        return new h((f) dVar.a(f.class), dVar.c(i.class), (Executor) dVar.e(a6), (Executor) dVar.e(a7), (Executor) dVar.e(a8), (ScheduledExecutorService) dVar.e(a9));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        final A a6 = A.a(H2.d.class, Executor.class);
        final A a7 = A.a(c.class, Executor.class);
        final A a8 = A.a(a.class, Executor.class);
        final A a9 = A.a(b.class, ScheduledExecutorService.class);
        return Arrays.asList(Q2.c.f(e.class, N2.a.class).h("fire-app-check").b(q.l(f.class)).b(q.k(a6)).b(q.k(a7)).b(q.k(a8)).b(q.k(a9)).b(q.j(i.class)).f(new g() { // from class: I2.f
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return FirebaseAppCheckRegistrar.a(a6, a7, a8, a9, dVar);
            }
        }).c().d(), p3.h.a(), z3.h.b("fire-app-check", "19.0.1"));
    }
}
