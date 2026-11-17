package r5;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: r5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract /* synthetic */ class AbstractC1879j {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: r5.j$a */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17098m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f17099n;

        /* renamed from: o, reason: collision with root package name */
        int f17100o;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17099n = obj;
            this.f17100o |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1879j.c(null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: r5.j$b */
    public static final class b implements InterfaceC1872c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1872c f17101m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ g5.o f17102n;

        /* renamed from: r5.j$b$a */
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            /* synthetic */ Object f17103m;

            /* renamed from: n, reason: collision with root package name */
            int f17104n;

            /* renamed from: p, reason: collision with root package name */
            Object f17106p;

            /* renamed from: q, reason: collision with root package name */
            Object f17107q;

            public a(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f17103m = obj;
                this.f17104n |= androidx.customview.widget.a.INVALID_ID;
                return b.this.c(null, this);
            }
        }

        public b(InterfaceC1872c interfaceC1872c, g5.o oVar) {
            this.f17101m = interfaceC1872c;
            this.f17102n = oVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00ac A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // r5.InterfaceC1872c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object c(r5.InterfaceC1873d r9, X4.e r10) throws java.lang.Throwable {
            /*
                r8 = this;
                boolean r0 = r10 instanceof r5.AbstractC1879j.b.a
                if (r0 == 0) goto L13
                r0 = r10
                r5.j$b$a r0 = (r5.AbstractC1879j.b.a) r0
                int r1 = r0.f17104n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f17104n = r1
                goto L18
            L13:
                r5.j$b$a r0 = new r5.j$b$a
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.f17103m
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f17104n
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L55
                if (r2 == r5) goto L47
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r9 = r0.f17106p
                s5.n r9 = (s5.C1923n) r9
                S4.l.b(r10)     // Catch: java.lang.Throwable -> L34
                goto L89
            L34:
                r10 = move-exception
                goto L93
            L36:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3e:
                java.lang.Object r9 = r0.f17106p
                java.lang.Throwable r9 = (java.lang.Throwable) r9
                S4.l.b(r10)
                goto Lad
            L47:
                java.lang.Object r9 = r0.f17107q
                r5.d r9 = (r5.InterfaceC1873d) r9
                java.lang.Object r2 = r0.f17106p
                r5.j$b r2 = (r5.AbstractC1879j.b) r2
                S4.l.b(r10)     // Catch: java.lang.Throwable -> L53
                goto L68
            L53:
                r9 = move-exception
                goto L99
            L55:
                S4.l.b(r10)
                r5.c r10 = r8.f17101m     // Catch: java.lang.Throwable -> L97
                r0.f17106p = r8     // Catch: java.lang.Throwable -> L97
                r0.f17107q = r9     // Catch: java.lang.Throwable -> L97
                r0.f17104n = r5     // Catch: java.lang.Throwable -> L97
                java.lang.Object r10 = r10.c(r9, r0)     // Catch: java.lang.Throwable -> L97
                if (r10 != r1) goto L67
                goto Lac
            L67:
                r2 = r8
            L68:
                s5.n r10 = new s5.n
                X4.i r4 = r0.getContext()
                r10.<init>(r9, r4)
                g5.o r9 = r2.f17102n     // Catch: java.lang.Throwable -> L8f
                r0.f17106p = r10     // Catch: java.lang.Throwable -> L8f
                r0.f17107q = r6     // Catch: java.lang.Throwable -> L8f
                r0.f17104n = r3     // Catch: java.lang.Throwable -> L8f
                r2 = 6
                kotlin.jvm.internal.l.a(r2)     // Catch: java.lang.Throwable -> L8f
                java.lang.Object r9 = r9.c(r10, r6, r0)     // Catch: java.lang.Throwable -> L8f
                r0 = 7
                kotlin.jvm.internal.l.a(r0)     // Catch: java.lang.Throwable -> L8f
                if (r9 != r1) goto L88
                goto Lac
            L88:
                r9 = r10
            L89:
                r9.releaseIntercepted()
                S4.v r9 = S4.v.f4429a
                return r9
            L8f:
                r9 = move-exception
                r7 = r10
                r10 = r9
                r9 = r7
            L93:
                r9.releaseIntercepted()
                throw r10
            L97:
                r9 = move-exception
                r2 = r8
            L99:
                r5.v r10 = new r5.v
                r10.<init>(r9)
                g5.o r2 = r2.f17102n
                r0.f17106p = r9
                r0.f17107q = r6
                r0.f17104n = r4
                java.lang.Object r10 = r5.AbstractC1879j.a(r10, r2, r9, r0)
                if (r10 != r1) goto Lad
            Lac:
                return r1
            Lad:
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: r5.AbstractC1879j.b.c(r5.d, X4.e):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: r5.j$c */
    public static final class c implements InterfaceC1872c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ Function2 f17108m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ InterfaceC1872c f17109n;

        /* renamed from: r5.j$c$a */
        public static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            /* synthetic */ Object f17110m;

            /* renamed from: n, reason: collision with root package name */
            int f17111n;

            /* renamed from: p, reason: collision with root package name */
            Object f17113p;

            /* renamed from: q, reason: collision with root package name */
            Object f17114q;

            /* renamed from: r, reason: collision with root package name */
            Object f17115r;

            public a(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f17110m = obj;
                this.f17111n |= androidx.customview.widget.a.INVALID_ID;
                return c.this.c(null, this);
            }
        }

        public c(Function2 function2, InterfaceC1872c interfaceC1872c) {
            this.f17108m = function2;
            this.f17109n = interfaceC1872c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r7.c(r2, r0) != r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // r5.InterfaceC1872c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object c(r5.InterfaceC1873d r7, X4.e r8) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r8 instanceof r5.AbstractC1879j.c.a
                if (r0 == 0) goto L13
                r0 = r8
                r5.j$c$a r0 = (r5.AbstractC1879j.c.a) r0
                int r1 = r0.f17111n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f17111n = r1
                goto L18
            L13:
                r5.j$c$a r0 = new r5.j$c$a
                r0.<init>(r8)
            L18:
                java.lang.Object r8 = r0.f17110m
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f17111n
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                S4.l.b(r8)
                goto L83
            L2c:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L34:
                java.lang.Object r7 = r0.f17115r
                s5.n r7 = (s5.C1923n) r7
                java.lang.Object r2 = r0.f17114q
                r5.d r2 = (r5.InterfaceC1873d) r2
                java.lang.Object r4 = r0.f17113p
                r5.j$c r4 = (r5.AbstractC1879j.c) r4
                S4.l.b(r8)     // Catch: java.lang.Throwable -> L44
                goto L6e
            L44:
                r8 = move-exception
                goto L8a
            L46:
                S4.l.b(r8)
                s5.n r8 = new s5.n
                X4.i r2 = r0.getContext()
                r8.<init>(r7, r2)
                kotlin.jvm.functions.Function2 r2 = r6.f17108m     // Catch: java.lang.Throwable -> L86
                r0.f17113p = r6     // Catch: java.lang.Throwable -> L86
                r0.f17114q = r7     // Catch: java.lang.Throwable -> L86
                r0.f17115r = r8     // Catch: java.lang.Throwable -> L86
                r0.f17111n = r4     // Catch: java.lang.Throwable -> L86
                r4 = 6
                kotlin.jvm.internal.l.a(r4)     // Catch: java.lang.Throwable -> L86
                java.lang.Object r2 = r2.invoke(r8, r0)     // Catch: java.lang.Throwable -> L86
                r4 = 7
                kotlin.jvm.internal.l.a(r4)     // Catch: java.lang.Throwable -> L86
                if (r2 != r1) goto L6b
                goto L82
            L6b:
                r4 = r6
                r2 = r7
                r7 = r8
            L6e:
                r7.releaseIntercepted()
                r5.c r7 = r4.f17109n
                r8 = 0
                r0.f17113p = r8
                r0.f17114q = r8
                r0.f17115r = r8
                r0.f17111n = r3
                java.lang.Object r7 = r7.c(r2, r0)
                if (r7 != r1) goto L83
            L82:
                return r1
            L83:
                S4.v r7 = S4.v.f4429a
                return r7
            L86:
                r7 = move-exception
                r5 = r8
                r8 = r7
                r7 = r5
            L8a:
                r7.releaseIntercepted()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: r5.AbstractC1879j.c.c(r5.d, X4.e):java.lang.Object");
        }
    }

    public static final void b(InterfaceC1873d interfaceC1873d) throws Throwable {
        if (interfaceC1873d instanceof v) {
            throw ((v) interfaceC1873d).f17180m;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(r5.InterfaceC1873d r4, g5.o r5, java.lang.Throwable r6, X4.e r7) {
        /*
            boolean r0 = r7 instanceof r5.AbstractC1879j.a
            if (r0 == 0) goto L13
            r0 = r7
            r5.j$a r0 = (r5.AbstractC1879j.a) r0
            int r1 = r0.f17100o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17100o = r1
            goto L18
        L13:
            r5.j$a r0 = new r5.j$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f17099n
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17100o
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r4 = r0.f17098m
            r6 = r4
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            S4.l.b(r7)     // Catch: java.lang.Throwable -> L2e
            goto L46
        L2e:
            r4 = move-exception
            goto L49
        L30:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L38:
            S4.l.b(r7)
            r0.f17098m = r6     // Catch: java.lang.Throwable -> L2e
            r0.f17100o = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r4 = r5.c(r4, r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r4 != r1) goto L46
            return r1
        L46:
            S4.v r4 = S4.v.f4429a
            return r4
        L49:
            if (r6 == 0) goto L50
            if (r6 == r4) goto L50
            S4.a.a(r4, r6)
        L50:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.AbstractC1879j.c(r5.d, g5.o, java.lang.Throwable, X4.e):java.lang.Object");
    }

    public static final InterfaceC1872c d(InterfaceC1872c interfaceC1872c, g5.o oVar) {
        return new b(interfaceC1872c, oVar);
    }

    public static final InterfaceC1872c e(InterfaceC1872c interfaceC1872c, Function2 function2) {
        return new c(function2, interfaceC1872c);
    }
}
