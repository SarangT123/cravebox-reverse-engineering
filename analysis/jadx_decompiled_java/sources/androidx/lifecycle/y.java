package androidx.lifecycle;

import K.a;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.E;
import androidx.savedstate.a;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: a, reason: collision with root package name */
    public static final a.b f9205a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final a.b f9206b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static final a.b f9207c = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements a.b {
        a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b implements a.b {
        b() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c implements a.b {
        c() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class d extends kotlin.jvm.internal.n implements Function1 {

        /* renamed from: n, reason: collision with root package name */
        public static final d f9208n = new d();

        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final A d(K.a initializer) {
            kotlin.jvm.internal.m.f(initializer, "$this$initializer");
            return new A();
        }
    }

    public static final x a(K.a aVar) {
        kotlin.jvm.internal.m.f(aVar, "<this>");
        P.d dVar = (P.d) aVar.a(f9205a);
        if (dVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        H h6 = (H) aVar.a(f9206b);
        if (h6 == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f9207c);
        String str = (String) aVar.a(E.c.f9116d);
        if (str != null) {
            return b(dVar, h6, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    private static final x b(P.d dVar, H h6, String str, Bundle bundle) {
        z zVarD = d(dVar);
        A aE = e(h6);
        x xVar = (x) aE.f().get(str);
        if (xVar != null) {
            return xVar;
        }
        x xVarA = x.f9198f.a(zVarD.b(str), bundle);
        aE.f().put(str, xVarA);
        return xVarA;
    }

    public static final void c(P.d dVar) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        AbstractC0631g.b bVarB = dVar.getLifecycle().b();
        if (bVarB != AbstractC0631g.b.INITIALIZED && bVarB != AbstractC0631g.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            z zVar = new z(dVar.getSavedStateRegistry(), (H) dVar);
            dVar.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", zVar);
            dVar.getLifecycle().a(new SavedStateHandleAttacher(zVar));
        }
    }

    public static final z d(P.d dVar) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        a.c cVarC = dVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        z zVar = cVarC instanceof z ? (z) cVarC : null;
        if (zVar != null) {
            return zVar;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final A e(H h6) {
        kotlin.jvm.internal.m.f(h6, "<this>");
        K.c cVar = new K.c();
        cVar.a(kotlin.jvm.internal.B.b(A.class), d.f9208n);
        return (A) new E(h6, cVar.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", A.class);
    }
}
