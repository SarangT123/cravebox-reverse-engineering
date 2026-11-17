package com.google.firebase.analytics.connector.internal;

import Q2.q;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Keep
/* loaded from: classes.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ G2.a lambda$getComponents$0(Q2.d dVar) {
        return G2.b.h((com.google.firebase.f) dVar.a(com.google.firebase.f.class), (Context) dVar.a(Context.class), (o3.d) dVar.a(o3.d.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<Q2.c> getComponents() {
        return Arrays.asList(Q2.c.e(G2.a.class).b(q.l(com.google.firebase.f.class)).b(q.l(Context.class)).b(q.l(o3.d.class)).f(a.f13519a).e().d(), h.b("fire-analytics", "23.0.0"));
    }
}
