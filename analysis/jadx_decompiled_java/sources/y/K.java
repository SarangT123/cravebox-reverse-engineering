package y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class K {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.k implements g5.o {

        /* renamed from: m, reason: collision with root package name */
        int f17810m;

        /* renamed from: n, reason: collision with root package name */
        private /* synthetic */ Object f17811n;

        a(X4.e eVar) {
            super(3, eVar);
        }

        @Override // g5.o
        public /* bridge */ /* synthetic */ Object c(Object obj, Object obj2, Object obj3) {
            return g((InterfaceC2060B) obj, ((Boolean) obj2).booleanValue(), (X4.e) obj3);
        }

        public final Object g(InterfaceC2060B interfaceC2060B, boolean z6, X4.e eVar) {
            a aVar = new a(eVar);
            aVar.f17811n = interfaceC2060B;
            return aVar.invokeSuspend(S4.v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f17810m;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S4.l.b(obj);
                return obj;
            }
            S4.l.b(obj);
            InterfaceC2060B interfaceC2060B = (InterfaceC2060B) this.f17811n;
            this.f17810m = 1;
            Object objD = interfaceC2060B.d(this);
            return objD == objE ? objE : objD;
        }
    }

    public static final Object a(J j6, X4.e eVar) {
        return j6.a(new a(null), eVar);
    }
}
