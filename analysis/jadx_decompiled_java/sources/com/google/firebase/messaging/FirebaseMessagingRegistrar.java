package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import i3.InterfaceC1584b;
import java.util.Arrays;
import java.util.List;
import q3.InterfaceC1851a;
import s3.InterfaceC1894e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Keep
/* loaded from: classes.dex */
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    public static /* synthetic */ FirebaseMessaging a(Q2.A a6, Q2.d dVar) {
        com.google.firebase.f fVar = (com.google.firebase.f) dVar.a(com.google.firebase.f.class);
        androidx.appcompat.app.y.a(dVar.a(InterfaceC1851a.class));
        return new FirebaseMessaging(fVar, null, dVar.c(z3.i.class), dVar.c(p3.j.class), (InterfaceC1894e) dVar.a(InterfaceC1894e.class), dVar.f(a6), (o3.d) dVar.a(o3.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<Q2.c> getComponents() {
        final Q2.A a6 = Q2.A.a(InterfaceC1584b.class, E1.j.class);
        return Arrays.asList(Q2.c.e(FirebaseMessaging.class).h(LIBRARY_NAME).b(Q2.q.l(com.google.firebase.f.class)).b(Q2.q.h(InterfaceC1851a.class)).b(Q2.q.j(z3.i.class)).b(Q2.q.j(p3.j.class)).b(Q2.q.l(InterfaceC1894e.class)).b(Q2.q.i(a6)).b(Q2.q.l(o3.d.class)).f(new Q2.g() { // from class: com.google.firebase.messaging.F
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return FirebaseMessagingRegistrar.a(a6, dVar);
            }
        }).c().d(), z3.h.b(LIBRARY_NAME, "25.0.1"));
    }
}
