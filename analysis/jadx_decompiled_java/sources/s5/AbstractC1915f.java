package s5;

import S4.v;
import X4.f;
import kotlin.jvm.functions.Function2;
import o5.F;
import q5.EnumC1853a;
import r5.InterfaceC1872c;
import r5.InterfaceC1873d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s5.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1915f extends AbstractC1913d {

    /* renamed from: p, reason: collision with root package name */
    protected final InterfaceC1872c f17292p;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: s5.f$a */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f17293m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f17294n;

        a(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            a aVar = AbstractC1915f.this.new a(eVar);
            aVar.f17294n = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1873d interfaceC1873d, X4.e eVar) {
            return ((a) create(interfaceC1873d, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f17293m;
            if (i6 == 0) {
                S4.l.b(obj);
                InterfaceC1873d interfaceC1873d = (InterfaceC1873d) this.f17294n;
                AbstractC1915f abstractC1915f = AbstractC1915f.this;
                this.f17293m = 1;
                if (abstractC1915f.n(interfaceC1873d, this) == objE) {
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

    public AbstractC1915f(InterfaceC1872c interfaceC1872c, X4.i iVar, int i6, EnumC1853a enumC1853a) {
        super(iVar, i6, enumC1853a);
        this.f17292p = interfaceC1872c;
    }

    static /* synthetic */ Object k(AbstractC1915f abstractC1915f, InterfaceC1873d interfaceC1873d, X4.e eVar) {
        if (abstractC1915f.f17283n == -3) {
            X4.i context = eVar.getContext();
            X4.i iVarJ = F.j(context, abstractC1915f.f17282m);
            if (kotlin.jvm.internal.m.b(iVarJ, context)) {
                Object objN = abstractC1915f.n(interfaceC1873d, eVar);
                return objN == Y4.b.e() ? objN : v.f4429a;
            }
            f.b bVar = X4.f.f5473a;
            if (kotlin.jvm.internal.m.b(iVarJ.f(bVar), context.f(bVar))) {
                Object objM = abstractC1915f.m(interfaceC1873d, iVarJ, eVar);
                return objM == Y4.b.e() ? objM : v.f4429a;
            }
        }
        Object objC = super.c(interfaceC1873d, eVar);
        return objC == Y4.b.e() ? objC : v.f4429a;
    }

    static /* synthetic */ Object l(AbstractC1915f abstractC1915f, q5.t tVar, X4.e eVar) {
        Object objN = abstractC1915f.n(new r(tVar), eVar);
        return objN == Y4.b.e() ? objN : v.f4429a;
    }

    private final Object m(InterfaceC1873d interfaceC1873d, X4.i iVar, X4.e eVar) {
        return AbstractC1914e.c(iVar, AbstractC1914e.d(interfaceC1873d, eVar.getContext()), null, new a(null), eVar, 4, null);
    }

    @Override // s5.AbstractC1913d, r5.InterfaceC1872c
    public Object c(InterfaceC1873d interfaceC1873d, X4.e eVar) {
        return k(this, interfaceC1873d, eVar);
    }

    @Override // s5.AbstractC1913d
    protected Object f(q5.t tVar, X4.e eVar) {
        return l(this, tVar, eVar);
    }

    protected abstract Object n(InterfaceC1873d interfaceC1873d, X4.e eVar);

    @Override // s5.AbstractC1913d
    public String toString() {
        return this.f17292p + " -> " + super.toString();
    }
}
