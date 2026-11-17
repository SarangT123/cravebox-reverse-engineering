package s5;

import S4.v;
import X4.i;
import kotlin.jvm.functions.Function2;
import m5.AbstractC1715h;
import o5.v0;
import r5.InterfaceC1873d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1923n extends kotlin.coroutines.jvm.internal.d implements InterfaceC1873d, kotlin.coroutines.jvm.internal.e {

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1873d f17303m;

    /* renamed from: n, reason: collision with root package name */
    public final X4.i f17304n;

    /* renamed from: o, reason: collision with root package name */
    public final int f17305o;

    /* renamed from: p, reason: collision with root package name */
    private X4.i f17306p;

    /* renamed from: q, reason: collision with root package name */
    private X4.e f17307q;

    public C1923n(InterfaceC1873d interfaceC1873d, X4.i iVar) {
        super(C1920k.f17298m, X4.j.f5475m);
        this.f17303m = interfaceC1873d;
        this.f17304n = iVar;
        this.f17305o = ((Number) iVar.j0(0, new Function2() { // from class: s5.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(C1923n.i(((Integer) obj).intValue(), (i.b) obj2));
            }
        })).intValue();
    }

    private final void h(X4.i iVar, X4.i iVar2, Object obj) {
        if (iVar2 instanceof C1917h) {
            p((C1917h) iVar2, obj);
        }
        q.b(this, iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(int i6, i.b bVar) {
        return i6 + 1;
    }

    private final Object k(X4.e eVar, Object obj) {
        X4.i context = eVar.getContext();
        v0.e(context);
        X4.i iVar = this.f17306p;
        if (iVar != context) {
            h(context, iVar, obj);
            this.f17306p = context;
        }
        this.f17307q = eVar;
        g5.o oVar = o.f17308a;
        InterfaceC1873d interfaceC1873d = this.f17303m;
        kotlin.jvm.internal.m.d(interfaceC1873d, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        kotlin.jvm.internal.m.d(this, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Unit>");
        Object objC = oVar.c(interfaceC1873d, obj, this);
        if (!kotlin.jvm.internal.m.b(objC, Y4.b.e())) {
            this.f17307q = null;
        }
        return objC;
    }

    private final void p(C1917h c1917h, Object obj) {
        throw new IllegalStateException(AbstractC1715h.j("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + c1917h.f17297n + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // r5.InterfaceC1873d
    public Object f(Object obj, X4.e eVar) {
        try {
            Object objK = k(eVar, obj);
            if (objK == Y4.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            return objK == Y4.b.e() ? objK : v.f4429a;
        } catch (Throwable th) {
            this.f17306p = new C1917h(th, eVar.getContext());
            throw th;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.a, kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        X4.e eVar = this.f17307q;
        if (eVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) eVar;
        }
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.d, X4.e
    public X4.i getContext() {
        X4.i iVar = this.f17306p;
        return iVar == null ? X4.j.f5475m : iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.coroutines.jvm.internal.a
    protected Object invokeSuspend(Object obj) {
        Throwable thB = S4.k.b(obj);
        if (thB != null) {
            this.f17306p = new C1917h(thB, getContext());
        }
        X4.e eVar = this.f17307q;
        if (eVar != null) {
            eVar.resumeWith(obj);
        }
        return Y4.b.e();
    }

    @Override // kotlin.coroutines.jvm.internal.d, kotlin.coroutines.jvm.internal.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
