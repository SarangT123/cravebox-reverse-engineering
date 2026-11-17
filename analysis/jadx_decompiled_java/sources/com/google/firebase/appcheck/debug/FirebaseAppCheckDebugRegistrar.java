package com.google.firebase.appcheck.debug;

import H2.a;
import H2.b;
import J2.c;
import K2.e;
import Q2.A;
import Q2.d;
import Q2.g;
import Q2.q;
import com.google.firebase.appcheck.debug.FirebaseAppCheckDebugRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseAppCheckDebugRegistrar implements ComponentRegistrar {
    public static /* synthetic */ e a(A a6, A a7, A a8, d dVar) {
        return new e((f) dVar.a(f.class), dVar.c(c.class), (Executor) dVar.e(a6), (Executor) dVar.e(a7), (Executor) dVar.e(a8));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        final A a6 = A.a(H2.c.class, Executor.class);
        final A a7 = A.a(a.class, Executor.class);
        final A a8 = A.a(b.class, Executor.class);
        return Arrays.asList(Q2.c.e(e.class).h("fire-app-check-debug").b(q.l(f.class)).b(q.j(c.class)).b(q.k(a6)).b(q.k(a7)).b(q.k(a8)).f(new g() { // from class: J2.b
            @Override // Q2.g
            public final Object a(d dVar) {
                return FirebaseAppCheckDebugRegistrar.a(a6, a7, a8, dVar);
            }
        }).d(), h.b("fire-app-check-debug", "19.0.1"));
    }
}
