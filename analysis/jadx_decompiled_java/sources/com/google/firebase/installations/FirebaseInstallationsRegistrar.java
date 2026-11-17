package com.google.firebase.installations;

import Q2.A;
import Q2.q;
import R2.j;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import p3.i;
import s3.InterfaceC1894e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Keep
/* loaded from: classes.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    public static /* synthetic */ InterfaceC1894e a(Q2.d dVar) {
        return new c((com.google.firebase.f) dVar.a(com.google.firebase.f.class), dVar.c(i.class), (ExecutorService) dVar.e(A.a(H2.a.class, ExecutorService.class)), j.b((Executor) dVar.e(A.a(H2.b.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Q2.c> getComponents() {
        return Arrays.asList(Q2.c.e(InterfaceC1894e.class).h(LIBRARY_NAME).b(q.l(com.google.firebase.f.class)).b(q.j(i.class)).b(q.k(A.a(H2.a.class, ExecutorService.class))).b(q.k(A.a(H2.b.class, Executor.class))).f(new Q2.g() { // from class: s3.f
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return FirebaseInstallationsRegistrar.a(dVar);
            }
        }).d(), p3.h.a(), z3.h.b(LIBRARY_NAME, "19.0.1"));
    }
}
