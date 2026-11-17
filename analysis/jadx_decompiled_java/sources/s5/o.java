package s5;

import kotlin.jvm.internal.E;
import r5.InterfaceC1873d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final g5.o f17308a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* synthetic */ class a extends kotlin.jvm.internal.k implements g5.o {

        /* renamed from: m, reason: collision with root package name */
        public static final a f17309m = new a();

        a() {
            super(3, InterfaceC1873d.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // g5.o
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public final Object c(InterfaceC1873d interfaceC1873d, Object obj, X4.e eVar) {
            return interfaceC1873d.f(obj, eVar);
        }
    }

    static {
        a aVar = a.f17309m;
        kotlin.jvm.internal.m.d(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f17308a = (g5.o) E.b(aVar, 3);
    }
}
