package com.google.firebase.remoteconfig;

import Q2.A;
import Q2.g;
import Q2.q;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.f;
import com.google.firebase.remoteconfig.RemoteConfigRegistrar;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import s3.InterfaceC1894e;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Keep
/* loaded from: classes.dex */
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    public static /* synthetic */ d a(A a6, Q2.d dVar) {
        return new d((Context) dVar.a(Context.class), (ScheduledExecutorService) dVar.e(a6), (f) dVar.a(f.class), (InterfaceC1894e) dVar.a(InterfaceC1894e.class), ((com.google.firebase.abt.component.a) dVar.a(com.google.firebase.abt.component.a.class)).b("frc"), dVar.c(G2.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Q2.c> getComponents() {
        final A a6 = A.a(H2.b.class, ScheduledExecutorService.class);
        return Arrays.asList(Q2.c.f(d.class, C3.a.class).h(LIBRARY_NAME).b(q.l(Context.class)).b(q.k(a6)).b(q.l(f.class)).b(q.l(InterfaceC1894e.class)).b(q.l(com.google.firebase.abt.component.a.class)).b(q.j(G2.a.class)).f(new g() { // from class: A3.u
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return RemoteConfigRegistrar.a(a6, dVar);
            }
        }).e().d(), h.b(LIBRARY_NAME, "23.0.1"));
    }
}
