package s5;

import S4.v;
import T4.AbstractC0390o;
import java.util.ArrayList;
import kotlin.jvm.functions.Function2;
import o5.K;
import o5.L;
import o5.M;
import o5.O;
import q5.EnumC1853a;
import q5.u;
import r5.AbstractC1874e;
import r5.InterfaceC1873d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1913d implements InterfaceC1919j {

    /* renamed from: m, reason: collision with root package name */
    public final X4.i f17282m;

    /* renamed from: n, reason: collision with root package name */
    public final int f17283n;

    /* renamed from: o, reason: collision with root package name */
    public final EnumC1853a f17284o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: s5.d$a */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f17285m;

        /* renamed from: n, reason: collision with root package name */
        private /* synthetic */ Object f17286n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ InterfaceC1873d f17287o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ AbstractC1913d f17288p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1873d interfaceC1873d, AbstractC1913d abstractC1913d, X4.e eVar) {
            super(2, eVar);
            this.f17287o = interfaceC1873d;
            this.f17288p = abstractC1913d;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            a aVar = new a(this.f17287o, this.f17288p, eVar);
            aVar.f17286n = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f17285m;
            if (i6 == 0) {
                S4.l.b(obj);
                K k6 = (K) this.f17286n;
                InterfaceC1873d interfaceC1873d = this.f17287o;
                u uVarJ = this.f17288p.j(k6);
                this.f17285m = 1;
                if (AbstractC1874e.h(interfaceC1873d, uVarJ, this) == objE) {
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

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, X4.e eVar) {
            return ((a) create(k6, eVar)).invokeSuspend(v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: s5.d$b */
    static final class b extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f17289m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f17290n;

        b(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            b bVar = AbstractC1913d.this.new b(eVar);
            bVar.f17290n = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(q5.t tVar, X4.e eVar) {
            return ((b) create(tVar, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f17289m;
            if (i6 == 0) {
                S4.l.b(obj);
                q5.t tVar = (q5.t) this.f17290n;
                AbstractC1913d abstractC1913d = AbstractC1913d.this;
                this.f17289m = 1;
                if (abstractC1913d.f(tVar, this) == objE) {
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

    public AbstractC1913d(X4.i iVar, int i6, EnumC1853a enumC1853a) {
        this.f17282m = iVar;
        this.f17283n = i6;
        this.f17284o = enumC1853a;
    }

    static /* synthetic */ Object e(AbstractC1913d abstractC1913d, InterfaceC1873d interfaceC1873d, X4.e eVar) {
        Object objB = L.b(new a(interfaceC1873d, abstractC1913d, null), eVar);
        return objB == Y4.b.e() ? objB : v.f4429a;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // s5.InterfaceC1919j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public r5.InterfaceC1872c a(X4.i r2, int r3, q5.EnumC1853a r4) {
        /*
            r1 = this;
            X4.i r0 = r1.f17282m
            X4.i r2 = r2.Z(r0)
            q5.a r0 = q5.EnumC1853a.f17010m
            if (r4 == r0) goto Lb
            goto L25
        Lb:
            int r4 = r1.f17283n
            r0 = -3
            if (r4 != r0) goto L11
            goto L23
        L11:
            if (r3 != r0) goto L15
        L13:
            r3 = r4
            goto L23
        L15:
            r0 = -2
            if (r4 != r0) goto L19
            goto L23
        L19:
            if (r3 != r0) goto L1c
            goto L13
        L1c:
            int r3 = r3 + r4
            if (r3 < 0) goto L20
            goto L23
        L20:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L23:
            q5.a r4 = r1.f17284o
        L25:
            X4.i r0 = r1.f17282m
            boolean r0 = kotlin.jvm.internal.m.b(r2, r0)
            if (r0 == 0) goto L36
            int r0 = r1.f17283n
            if (r3 != r0) goto L36
            q5.a r0 = r1.f17284o
            if (r4 != r0) goto L36
            return r1
        L36:
            s5.d r2 = r1.g(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: s5.AbstractC1913d.a(X4.i, int, q5.a):r5.c");
    }

    @Override // r5.InterfaceC1872c
    public Object c(InterfaceC1873d interfaceC1873d, X4.e eVar) {
        return e(this, interfaceC1873d, eVar);
    }

    protected String d() {
        return null;
    }

    protected abstract Object f(q5.t tVar, X4.e eVar);

    protected abstract AbstractC1913d g(X4.i iVar, int i6, EnumC1853a enumC1853a);

    public final Function2 h() {
        return new b(null);
    }

    public final int i() {
        int i6 = this.f17283n;
        if (i6 == -3) {
            return -2;
        }
        return i6;
    }

    public u j(K k6) {
        return q5.r.c(k6, this.f17282m, i(), this.f17284o, M.f16760o, null, h(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        if (this.f17282m != X4.j.f5475m) {
            arrayList.add("context=" + this.f17282m);
        }
        if (this.f17283n != -3) {
            arrayList.add("capacity=" + this.f17283n);
        }
        if (this.f17284o != EnumC1853a.f17010m) {
            arrayList.add("onBufferOverflow=" + this.f17284o);
        }
        return O.a(this) + '[' + AbstractC0390o.T(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
