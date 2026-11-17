package q5;

import S4.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import o5.F;
import o5.InterfaceC1773l;
import o5.K;
import o5.M;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17071m;

        /* renamed from: n, reason: collision with root package name */
        Object f17072n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17073o;

        /* renamed from: p, reason: collision with root package name */
        int f17074p;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17073o = obj;
            this.f17074p |= androidx.customview.widget.a.INVALID_ID;
            return r.a(null, null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements Function1 {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1773l f17075m;

        b(InterfaceC1773l interfaceC1773l) {
            this.f17075m = interfaceC1773l;
        }

        public final void b(Throwable th) {
            InterfaceC1773l interfaceC1773l = this.f17075m;
            k.a aVar = S4.k.f4417m;
            interfaceC1773l.resumeWith(S4.k.a(S4.v.f4429a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object d(Object obj) {
            b((Throwable) obj);
            return S4.v.f4429a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(q5.t r4, g5.InterfaceC1490a r5, X4.e r6) {
        /*
            boolean r0 = r6 instanceof q5.r.a
            if (r0 == 0) goto L13
            r0 = r6
            q5.r$a r0 = (q5.r.a) r0
            int r1 = r0.f17074p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17074p = r1
            goto L18
        L13:
            q5.r$a r0 = new q5.r$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f17073o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17074p
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.f17072n
            r5 = r4
            g5.a r5 = (g5.InterfaceC1490a) r5
            java.lang.Object r4 = r0.f17071m
            q5.t r4 = (q5.t) r4
            S4.l.b(r6)     // Catch: java.lang.Throwable -> L32
            goto L75
        L32:
            r4 = move-exception
            goto L7b
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            S4.l.b(r6)
            X4.i r6 = r0.getContext()
            o5.t0$b r2 = o5.t0.f16820k
            X4.i$b r6 = r6.f(r2)
            if (r6 != r4) goto L7f
            r0.f17071m = r4     // Catch: java.lang.Throwable -> L32
            r0.f17072n = r5     // Catch: java.lang.Throwable -> L32
            r0.f17074p = r3     // Catch: java.lang.Throwable -> L32
            o5.n r6 = new o5.n     // Catch: java.lang.Throwable -> L32
            X4.e r2 = Y4.b.c(r0)     // Catch: java.lang.Throwable -> L32
            r6.<init>(r2, r3)     // Catch: java.lang.Throwable -> L32
            r6.E()     // Catch: java.lang.Throwable -> L32
            q5.r$b r2 = new q5.r$b     // Catch: java.lang.Throwable -> L32
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L32
            r4.n(r2)     // Catch: java.lang.Throwable -> L32
            java.lang.Object r4 = r6.y()     // Catch: java.lang.Throwable -> L32
            java.lang.Object r6 = Y4.b.e()     // Catch: java.lang.Throwable -> L32
            if (r4 != r6) goto L72
            kotlin.coroutines.jvm.internal.h.c(r0)     // Catch: java.lang.Throwable -> L32
        L72:
            if (r4 != r1) goto L75
            return r1
        L75:
            r5.invoke()
            S4.v r4 = S4.v.f4429a
            return r4
        L7b:
            r5.invoke()
            throw r4
        L7f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "awaitClose() can only be invoked from the producer context"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.r.a(q5.t, g5.a, X4.e):java.lang.Object");
    }

    public static final u b(K k6, X4.i iVar, int i6, EnumC1853a enumC1853a, M m6, Function1 function1, Function2 function2) {
        s sVar = new s(F.k(k6, iVar), j.b(i6, enumC1853a, null, 4, null));
        if (function1 != null) {
            sVar.R(function1);
        }
        sVar.Q0(m6, sVar, function2);
        return sVar;
    }

    public static /* synthetic */ u c(K k6, X4.i iVar, int i6, EnumC1853a enumC1853a, M m6, Function1 function1, Function2 function2, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            iVar = X4.j.f5475m;
        }
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            enumC1853a = EnumC1853a.f17010m;
        }
        if ((i7 & 8) != 0) {
            m6 = M.f16758m;
        }
        if ((i7 & 16) != 0) {
            function1 = null;
        }
        Function1 function12 = function1;
        return b(k6, iVar, i6, enumC1853a, m6, function12, function2);
    }
}
