package com.google.firebase.crashlytics.ndk;

import Q2.d;
import Q2.q;
import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class CrashlyticsNdkRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public T2.a b(Q2.d dVar) {
        return c.f((Context) dVar.a(Context.class), !T2.f.g(r2));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(Q2.c.e(T2.a.class).h("fire-cls-ndk").b(q.l(Context.class)).f(new Q2.g() { // from class: g3.a
            @Override // Q2.g
            public final Object a(d dVar) {
                return this.f15420a.b(dVar);
            }
        }).e().d(), z3.h.b("fire-cls-ndk", "20.0.4"));
    }
}
