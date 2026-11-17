package q5;

import S4.k;
import kotlin.jvm.functions.Function2;
import o5.AbstractC1765h;
import o5.K;
import q5.k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract /* synthetic */ class o {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f17065m;

        /* renamed from: n, reason: collision with root package name */
        private /* synthetic */ Object f17066n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ v f17067o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ Object f17068p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(v vVar, Object obj, X4.e eVar) {
            super(2, eVar);
            this.f17067o = vVar;
            this.f17068p = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            a aVar = new a(this.f17067o, this.f17068p, eVar);
            aVar.f17066n = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objA;
            Object objE = Y4.b.e();
            int i6 = this.f17065m;
            try {
                if (i6 == 0) {
                    S4.l.b(obj);
                    v vVar = this.f17067o;
                    Object obj2 = this.f17068p;
                    k.a aVar = S4.k.f4417m;
                    this.f17065m = 1;
                    if (vVar.a(obj2, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    S4.l.b(obj);
                }
                objA = S4.k.a(S4.v.f4429a);
            } catch (Throwable th) {
                k.a aVar2 = S4.k.f4417m;
                objA = S4.k.a(S4.l.a(th));
            }
            return k.b(S4.k.d(objA) ? k.f17059b.c(S4.v.f4429a) : k.f17059b.a(S4.k.b(objA)));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, X4.e eVar) {
            return ((a) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    public static final Object a(v vVar, Object obj) {
        Object objP = vVar.p(obj);
        if (objP instanceof k.c) {
            return ((k) AbstractC1765h.b(null, new a(vVar, obj, null), 1, null)).k();
        }
        return k.f17059b.c(S4.v.f4429a);
    }
}
