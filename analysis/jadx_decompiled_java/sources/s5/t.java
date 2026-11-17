package s5;

import S4.v;
import kotlin.jvm.functions.Function2;
import r5.InterfaceC1873d;
import t5.J;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class t implements InterfaceC1873d {

    /* renamed from: m, reason: collision with root package name */
    private final X4.i f17314m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f17315n;

    /* renamed from: o, reason: collision with root package name */
    private final Function2 f17316o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f17317m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f17318n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ InterfaceC1873d f17319o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1873d interfaceC1873d, X4.e eVar) {
            super(2, eVar);
            this.f17319o = interfaceC1873d;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            a aVar = new a(this.f17319o, eVar);
            aVar.f17318n = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object obj, X4.e eVar) {
            return ((a) create(obj, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f17317m;
            if (i6 == 0) {
                S4.l.b(obj);
                Object obj2 = this.f17318n;
                InterfaceC1873d interfaceC1873d = this.f17319o;
                this.f17317m = 1;
                if (interfaceC1873d.f(obj2, this) == objE) {
                    return objE;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S4.l.b(obj);
            }
            return v.f4429a;
        }
    }

    public t(InterfaceC1873d interfaceC1873d, X4.i iVar) {
        this.f17314m = iVar;
        this.f17315n = J.g(iVar);
        this.f17316o = new a(interfaceC1873d, null);
    }

    @Override // r5.InterfaceC1873d
    public Object f(Object obj, X4.e eVar) {
        Object objB = AbstractC1914e.b(this.f17314m, obj, this.f17315n, this.f17316o, eVar);
        return objB == Y4.b.e() ? objB : v.f4429a;
    }
}
