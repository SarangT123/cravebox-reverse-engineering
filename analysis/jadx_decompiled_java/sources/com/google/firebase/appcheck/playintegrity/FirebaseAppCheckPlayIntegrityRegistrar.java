package com.google.firebase.appcheck.playintegrity;

import H2.b;
import H2.c;
import P2.i;
import Q2.A;
import Q2.d;
import Q2.g;
import Q2.q;
import com.google.firebase.appcheck.playintegrity.FirebaseAppCheckPlayIntegrityRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseAppCheckPlayIntegrityRegistrar implements ComponentRegistrar {
    public static /* synthetic */ i a(A a6, A a7, d dVar) {
        return new i((f) dVar.a(f.class), (Executor) dVar.e(a6), (Executor) dVar.e(a7));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        final A a6 = A.a(c.class, Executor.class);
        final A a7 = A.a(b.class, Executor.class);
        return Arrays.asList(Q2.c.e(i.class).h("fire-app-check-play-integrity").b(q.l(f.class)).b(q.k(a6)).b(q.k(a7)).f(new g() { // from class: O2.a
            @Override // Q2.g
            public final Object a(d dVar) {
                return FirebaseAppCheckPlayIntegrityRegistrar.a(a6, a7, dVar);
            }
        }).d(), h.b("fire-app-check-play-integrity", "19.0.1"));
    }
}
