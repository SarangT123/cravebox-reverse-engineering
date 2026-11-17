package t5;

import X4.i;
import kotlin.jvm.functions.Function2;
import o5.M0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static final C f17375a = new C("NO_THREAD_ELEMENTS");

    /* renamed from: b, reason: collision with root package name */
    private static final Function2 f17376b = new Function2() { // from class: t5.G
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return J.d(obj, (i.b) obj2);
        }
    };

    /* renamed from: c, reason: collision with root package name */
    private static final Function2 f17377c = new Function2() { // from class: t5.H
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return J.e((M0) obj, (i.b) obj2);
        }
    };

    /* renamed from: d, reason: collision with root package name */
    private static final Function2 f17378d = new Function2() { // from class: t5.I
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return J.h((N) obj, (i.b) obj2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(Object obj, i.b bVar) {
        if (!(bVar instanceof M0)) {
            return obj;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        int iIntValue = num != null ? num.intValue() : 1;
        return iIntValue == 0 ? bVar : Integer.valueOf(iIntValue + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final M0 e(M0 m02, i.b bVar) {
        if (m02 != null) {
            return m02;
        }
        if (bVar instanceof M0) {
            return (M0) bVar;
        }
        return null;
    }

    public static final void f(X4.i iVar, Object obj) {
        if (obj == f17375a) {
            return;
        }
        if (obj instanceof N) {
            ((N) obj).b(iVar);
            return;
        }
        Object objJ0 = iVar.j0(null, f17377c);
        kotlin.jvm.internal.m.d(objJ0, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        ((M0) objJ0).i0(iVar, obj);
    }

    public static final Object g(X4.i iVar) {
        Object objJ0 = iVar.j0(0, f17376b);
        kotlin.jvm.internal.m.c(objJ0);
        return objJ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final N h(N n6, i.b bVar) {
        if (bVar instanceof M0) {
            M0 m02 = (M0) bVar;
            n6.a(m02, m02.F(n6.f17381a));
        }
        return n6;
    }

    public static final Object i(X4.i iVar, Object obj) {
        if (obj == null) {
            obj = g(iVar);
        }
        if (obj == 0) {
            return f17375a;
        }
        if (obj instanceof Integer) {
            return iVar.j0(new N(iVar, ((Number) obj).intValue()), f17378d);
        }
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        return ((M0) obj).F(iVar);
    }
}
