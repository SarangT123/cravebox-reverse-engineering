package com.google.firebase.abt.component;

import Q2.c;
import Q2.d;
import Q2.g;
import Q2.q;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.abt.component.AbtRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Keep
/* loaded from: classes.dex */
public class AbtRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-abt";

    public static /* synthetic */ a a(d dVar) {
        return new a((Context) dVar.a(Context.class), dVar.c(G2.a.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<c> getComponents() {
        return Arrays.asList(c.e(a.class).h(LIBRARY_NAME).b(q.l(Context.class)).b(q.j(G2.a.class)).f(new g() { // from class: F2.a
            @Override // Q2.g
            public final Object a(d dVar) {
                return AbtRegistrar.a(dVar);
            }
        }).d(), h.b(LIBRARY_NAME, "21.1.1"));
    }
}
