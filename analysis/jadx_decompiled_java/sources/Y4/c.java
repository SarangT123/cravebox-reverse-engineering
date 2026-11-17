package Y4;

import S4.l;
import X4.e;
import X4.i;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.E;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends j {

        /* renamed from: m, reason: collision with root package name */
        private int f5649m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2 f5650n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Object f5651o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, Function2 function2, Object obj) {
            super(eVar);
            this.f5650n = function2;
            this.f5651o = obj;
            m.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i6 = this.f5649m;
            if (i6 == 0) {
                this.f5649m = 1;
                l.b(obj);
                m.d(this.f5650n, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((Function2) E.b(this.f5650n, 2)).invoke(this.f5651o, this);
            }
            if (i6 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f5649m = 2;
            l.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        private int f5652m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2 f5653n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Object f5654o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, i iVar, Function2 function2, Object obj) {
            super(eVar, iVar);
            this.f5653n = function2;
            this.f5654o = obj;
            m.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            int i6 = this.f5652m;
            if (i6 == 0) {
                this.f5652m = 1;
                l.b(obj);
                m.d(this.f5653n, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((Function2) E.b(this.f5653n, 2)).invoke(this.f5654o, this);
            }
            if (i6 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f5652m = 2;
            l.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Y4.c$c, reason: collision with other inner class name */
    public static final class C0109c extends j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0109c(e eVar) {
            super(eVar);
            m.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            l.b(obj);
            return obj;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d extends kotlin.coroutines.jvm.internal.d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e eVar, i iVar) {
            super(eVar, iVar);
            m.d(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.a
        protected Object invokeSuspend(Object obj) {
            l.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e a(Function2 function2, Object obj, e completion) {
        m.f(function2, "<this>");
        m.f(completion, "completion");
        e eVarA = h.a(completion);
        if (function2 instanceof kotlin.coroutines.jvm.internal.a) {
            return ((kotlin.coroutines.jvm.internal.a) function2).create(obj, eVarA);
        }
        i context = eVarA.getContext();
        return context == X4.j.f5475m ? new a(eVarA, function2, obj) : new b(eVarA, context, function2, obj);
    }

    private static final e b(e eVar) {
        i context = eVar.getContext();
        return context == X4.j.f5475m ? new C0109c(eVar) : new d(eVar, context);
    }

    public static e c(e eVar) {
        e eVarIntercepted;
        m.f(eVar, "<this>");
        kotlin.coroutines.jvm.internal.d dVar = eVar instanceof kotlin.coroutines.jvm.internal.d ? (kotlin.coroutines.jvm.internal.d) eVar : null;
        return (dVar == null || (eVarIntercepted = dVar.intercepted()) == null) ? eVar : eVarIntercepted;
    }

    public static Object d(Function2 function2, Object obj, e completion) {
        m.f(function2, "<this>");
        m.f(completion, "completion");
        return ((Function2) E.b(function2, 2)).invoke(obj, b(h.a(completion)));
    }
}
