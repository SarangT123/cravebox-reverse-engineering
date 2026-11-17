package com.google.firebase;

import Q2.A;
import Q2.q;
import T4.AbstractC0390o;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import java.util.List;
import java.util.concurrent.Executor;
import o5.AbstractC1776m0;
import o5.H;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@Keep
/* loaded from: classes.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements Q2.g {

        /* renamed from: a, reason: collision with root package name */
        public static final a f13506a = new a();

        @Override // Q2.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final H a(Q2.d dVar) {
            Object objE = dVar.e(A.a(H2.a.class, Executor.class));
            kotlin.jvm.internal.m.e(objE, "get(...)");
            return AbstractC1776m0.a((Executor) objE);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b implements Q2.g {

        /* renamed from: a, reason: collision with root package name */
        public static final b f13507a = new b();

        @Override // Q2.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final H a(Q2.d dVar) {
            Object objE = dVar.e(A.a(H2.c.class, Executor.class));
            kotlin.jvm.internal.m.e(objE, "get(...)");
            return AbstractC1776m0.a((Executor) objE);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c implements Q2.g {

        /* renamed from: a, reason: collision with root package name */
        public static final c f13508a = new c();

        @Override // Q2.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final H a(Q2.d dVar) {
            Object objE = dVar.e(A.a(H2.b.class, Executor.class));
            kotlin.jvm.internal.m.e(objE, "get(...)");
            return AbstractC1776m0.a((Executor) objE);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d implements Q2.g {

        /* renamed from: a, reason: collision with root package name */
        public static final d f13509a = new d();

        @Override // Q2.g
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final H a(Q2.d dVar) {
            Object objE = dVar.e(A.a(H2.d.class, Executor.class));
            kotlin.jvm.internal.m.e(objE, "get(...)");
            return AbstractC1776m0.a((Executor) objE);
        }
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Q2.c> getComponents() {
        Q2.c cVarD = Q2.c.c(A.a(H2.a.class, H.class)).b(q.k(A.a(H2.a.class, Executor.class))).f(a.f13506a).d();
        kotlin.jvm.internal.m.e(cVarD, "build(...)");
        Q2.c cVarD2 = Q2.c.c(A.a(H2.c.class, H.class)).b(q.k(A.a(H2.c.class, Executor.class))).f(b.f13507a).d();
        kotlin.jvm.internal.m.e(cVarD2, "build(...)");
        Q2.c cVarD3 = Q2.c.c(A.a(H2.b.class, H.class)).b(q.k(A.a(H2.b.class, Executor.class))).f(c.f13508a).d();
        kotlin.jvm.internal.m.e(cVarD3, "build(...)");
        Q2.c cVarD4 = Q2.c.c(A.a(H2.d.class, H.class)).b(q.k(A.a(H2.d.class, Executor.class))).f(d.f13509a).d();
        kotlin.jvm.internal.m.e(cVarD4, "build(...)");
        return AbstractC0390o.k(cVarD, cVarD2, cVarD3, cVarD4);
    }
}
