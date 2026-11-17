package r5;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.x;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract /* synthetic */ class l {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements InterfaceC1872c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1872c f17132m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2 f17133n;

        public a(InterfaceC1872c interfaceC1872c, Function2 function2) {
            this.f17132m = interfaceC1872c;
            this.f17133n = function2;
        }

        @Override // r5.InterfaceC1872c
        public Object c(InterfaceC1873d interfaceC1873d, X4.e eVar) {
            Object objC = this.f17132m.c(new b(new x(), interfaceC1873d, this.f17133n), eVar);
            return objC == Y4.b.e() ? objC : S4.v.f4429a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements InterfaceC1873d {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ x f17134m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ InterfaceC1873d f17135n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function2 f17136o;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            Object f17137m;

            /* renamed from: n, reason: collision with root package name */
            Object f17138n;

            /* renamed from: o, reason: collision with root package name */
            /* synthetic */ Object f17139o;

            /* renamed from: q, reason: collision with root package name */
            int f17141q;

            a(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f17139o = obj;
                this.f17141q |= androidx.customview.widget.a.INVALID_ID;
                return b.this.f(null, this);
            }
        }

        b(x xVar, InterfaceC1873d interfaceC1873d, Function2 function2) {
            this.f17134m = xVar;
            this.f17135n = interfaceC1873d;
            this.f17136o = function2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.f(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.f(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // r5.InterfaceC1873d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object f(java.lang.Object r7, X4.e r8) {
            /*
                r6 = this;
                boolean r0 = r8 instanceof r5.l.b.a
                if (r0 == 0) goto L13
                r0 = r8
                r5.l$b$a r0 = (r5.l.b.a) r0
                int r1 = r0.f17141q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f17141q = r1
                goto L18
            L13:
                r5.l$b$a r0 = new r5.l$b$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f17139o
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f17141q
                r3 = 3
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L45
                if (r2 == r5) goto L41
                if (r2 == r4) goto L37
                if (r2 != r3) goto L2f
                S4.l.b(r8)
                goto L88
            L2f:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L37:
                java.lang.Object r7 = r0.f17138n
                java.lang.Object r2 = r0.f17137m
                r5.l$b r2 = (r5.l.b) r2
                S4.l.b(r8)
                goto L6c
            L41:
                S4.l.b(r8)
                goto L59
            L45:
                S4.l.b(r8)
                kotlin.jvm.internal.x r8 = r6.f17134m
                boolean r8 = r8.f16178m
                if (r8 == 0) goto L5c
                r5.d r8 = r6.f17135n
                r0.f17141q = r5
                java.lang.Object r7 = r8.f(r7, r0)
                if (r7 != r1) goto L59
                goto L87
            L59:
                S4.v r7 = S4.v.f4429a
                return r7
            L5c:
                kotlin.jvm.functions.Function2 r8 = r6.f17136o
                r0.f17137m = r6
                r0.f17138n = r7
                r0.f17141q = r4
                java.lang.Object r8 = r8.invoke(r7, r0)
                if (r8 != r1) goto L6b
                goto L87
            L6b:
                r2 = r6
            L6c:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L8b
                kotlin.jvm.internal.x r8 = r2.f17134m
                r8.f16178m = r5
                r5.d r8 = r2.f17135n
                r2 = 0
                r0.f17137m = r2
                r0.f17138n = r2
                r0.f17141q = r3
                java.lang.Object r7 = r8.f(r7, r0)
                if (r7 != r1) goto L88
            L87:
                return r1
            L88:
                S4.v r7 = S4.v.f4429a
                return r7
            L8b:
                S4.v r7 = S4.v.f4429a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: r5.l.b.f(java.lang.Object, X4.e):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c implements InterfaceC1872c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1872c f17142m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function2 f17143n;

        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            /* synthetic */ Object f17144m;

            /* renamed from: n, reason: collision with root package name */
            int f17145n;

            /* renamed from: p, reason: collision with root package name */
            Object f17147p;

            public a(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f17144m = obj;
                this.f17145n |= androidx.customview.widget.a.INVALID_ID;
                return c.this.c(null, this);
            }
        }

        public c(InterfaceC1872c interfaceC1872c, Function2 function2) {
            this.f17142m = interfaceC1872c;
            this.f17143n = function2;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // r5.InterfaceC1872c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object c(r5.InterfaceC1873d r6, X4.e r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof r5.l.c.a
                if (r0 == 0) goto L13
                r0 = r7
                r5.l$c$a r0 = (r5.l.c.a) r0
                int r1 = r0.f17145n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f17145n = r1
                goto L18
            L13:
                r5.l$c$a r0 = new r5.l$c$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f17144m
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f17145n
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r6 = r0.f17147p
                r5.l$d r6 = (r5.l.d) r6
                S4.l.b(r7)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L2d
                goto L53
            L2d:
                r7 = move-exception
                goto L50
            L2f:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L37:
                S4.l.b(r7)
                r5.c r7 = r5.f17142m
                r5.l$d r2 = new r5.l$d
                kotlin.jvm.functions.Function2 r4 = r5.f17143n
                r2.<init>(r4, r6)
                r0.f17147p = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                r0.f17145n = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                java.lang.Object r6 = r7.c(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L4e
                if (r6 != r1) goto L53
                return r1
            L4e:
                r7 = move-exception
                r6 = r2
            L50:
                s5.AbstractC1918i.a(r7, r6)
            L53:
                S4.v r6 = S4.v.f4429a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: r5.l.c.c(r5.d, X4.e):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class d implements InterfaceC1873d {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2 f17148m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ InterfaceC1873d f17149n;

        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            Object f17150m;

            /* renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f17151n;

            /* renamed from: o, reason: collision with root package name */
            int f17152o;

            /* renamed from: q, reason: collision with root package name */
            Object f17154q;

            public a(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f17151n = obj;
                this.f17152o |= androidx.customview.widget.a.INVALID_ID;
                return d.this.f(null, this);
            }
        }

        public d(Function2 function2, InterfaceC1873d interfaceC1873d) {
            this.f17148m = function2;
            this.f17149n = interfaceC1873d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.f(r9, r0) == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x007e  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // r5.InterfaceC1873d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object f(java.lang.Object r8, X4.e r9) {
            /*
                r7 = this;
                boolean r0 = r9 instanceof r5.l.d.a
                if (r0 == 0) goto L13
                r0 = r9
                r5.l$d$a r0 = (r5.l.d.a) r0
                int r1 = r0.f17152o
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f17152o = r1
                goto L18
            L13:
                r5.l$d$a r0 = new r5.l$d$a
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f17151n
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f17152o
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r8 = r0.f17150m
                r5.l$d r8 = (r5.l.d) r8
                S4.l.b(r9)
                goto L7c
            L30:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L38:
                java.lang.Object r8 = r0.f17154q
                java.lang.Object r2 = r0.f17150m
                r5.l$d r2 = (r5.l.d) r2
                S4.l.b(r9)
                r6 = r9
                r9 = r8
                r8 = r2
                r2 = r6
                goto L63
            L46:
                S4.l.b(r9)
                kotlin.jvm.functions.Function2 r9 = r7.f17148m
                r0.f17150m = r7
                r0.f17154q = r8
                r0.f17152o = r4
                r2 = 6
                kotlin.jvm.internal.l.a(r2)
                java.lang.Object r9 = r9.invoke(r8, r0)
                r2 = 7
                kotlin.jvm.internal.l.a(r2)
                if (r9 != r1) goto L60
                goto L7a
            L60:
                r2 = r9
                r9 = r8
                r8 = r7
            L63:
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L7b
                r5.d r2 = r8.f17149n
                r0.f17150m = r8
                r5 = 0
                r0.f17154q = r5
                r0.f17152o = r3
                java.lang.Object r9 = r2.f(r9, r0)
                if (r9 != r1) goto L7c
            L7a:
                return r1
            L7b:
                r4 = 0
            L7c:
                if (r4 == 0) goto L81
                S4.v r8 = S4.v.f4429a
                return r8
            L81:
                kotlinx.coroutines.flow.internal.AbortFlowException r9 = new kotlinx.coroutines.flow.internal.AbortFlowException
                r9.<init>(r8)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: r5.l.d.f(java.lang.Object, X4.e):java.lang.Object");
        }
    }

    public static final InterfaceC1872c a(InterfaceC1872c interfaceC1872c, Function2 function2) {
        return new a(interfaceC1872c, function2);
    }

    public static final InterfaceC1872c b(InterfaceC1872c interfaceC1872c, Function2 function2) {
        return new c(interfaceC1872c, function2);
    }
}
