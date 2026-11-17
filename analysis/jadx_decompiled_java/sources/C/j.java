package C;

import S4.l;
import S4.v;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function2;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f219m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f220n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function2 f221o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function2 function2, X4.e eVar) {
            super(2, eVar);
            this.f221o = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            a aVar = new a(this.f221o, eVar);
            aVar.f220n = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(f fVar, X4.e eVar) {
            return ((a) create(fVar, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f219m;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c cVar = (c) this.f220n;
                l.b(obj);
                return cVar;
            }
            l.b(obj);
            c cVarC = ((f) this.f220n).c();
            Function2 function2 = this.f221o;
            this.f220n = cVarC;
            this.f219m = 1;
            return function2.invoke(cVarC, this) == objE ? objE : cVarC;
        }
    }

    public static final Object a(InterfaceC2072h interfaceC2072h, Function2 function2, X4.e eVar) {
        return interfaceC2072h.a(new a(function2, null), eVar);
    }
}
