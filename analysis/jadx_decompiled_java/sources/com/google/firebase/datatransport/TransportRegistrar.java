package com.google.firebase.datatransport;

import E1.j;
import G1.u;
import Q2.A;
import Q2.c;
import Q2.d;
import Q2.g;
import Q2.q;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.a;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.datatransport.TransportRegistrar;
import i3.InterfaceC1583a;
import i3.InterfaceC1584b;
import java.util.Arrays;
import java.util.List;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Keep
/* loaded from: classes.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    public static /* synthetic */ j a(d dVar) {
        u.f((Context) dVar.a(Context.class));
        return u.c().g(a.f11231g);
    }

    public static /* synthetic */ j b(d dVar) {
        u.f((Context) dVar.a(Context.class));
        return u.c().g(a.f11232h);
    }

    public static /* synthetic */ j c(d dVar) {
        u.f((Context) dVar.a(Context.class));
        return u.c().g(a.f11232h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c> getComponents() {
        return Arrays.asList(c.e(j.class).h(LIBRARY_NAME).b(q.l(Context.class)).f(new g() { // from class: i3.c
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return TransportRegistrar.c(dVar);
            }
        }).d(), c.c(A.a(InterfaceC1583a.class, j.class)).b(q.l(Context.class)).f(new g() { // from class: i3.d
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return TransportRegistrar.b(dVar);
            }
        }).d(), c.c(A.a(InterfaceC1584b.class, j.class)).b(q.l(Context.class)).f(new g() { // from class: i3.e
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return TransportRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "19.0.0"));
    }
}
