package r5;

import kotlin.jvm.internal.A;
import o5.t0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract /* synthetic */ class k {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements InterfaceC1872c {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1872c f17116m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ g5.o f17117n;

        /* renamed from: r5.k$a$a, reason: collision with other inner class name */
        public static final class C0257a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            /* synthetic */ Object f17118m;

            /* renamed from: n, reason: collision with root package name */
            int f17119n;

            /* renamed from: p, reason: collision with root package name */
            Object f17121p;

            /* renamed from: q, reason: collision with root package name */
            Object f17122q;

            public C0257a(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f17118m = obj;
                this.f17119n |= androidx.customview.widget.a.INVALID_ID;
                return a.this.c(null, this);
            }
        }

        public a(InterfaceC1872c interfaceC1872c, g5.o oVar) {
            this.f17116m = interfaceC1872c;
            this.f17117n = oVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
        
            if (r6 == r1) goto L24;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // r5.InterfaceC1872c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Object c(r5.InterfaceC1873d r6, X4.e r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof r5.k.a.C0257a
                if (r0 == 0) goto L13
                r0 = r7
                r5.k$a$a r0 = (r5.k.a.C0257a) r0
                int r1 = r0.f17119n
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f17119n = r1
                goto L18
            L13:
                r5.k$a$a r0 = new r5.k$a$a
                r0.<init>(r7)
            L18:
                java.lang.Object r7 = r0.f17118m
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f17119n
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L40
                if (r2 == r4) goto L34
                if (r2 != r3) goto L2c
                S4.l.b(r7)
                goto L6f
            L2c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L34:
                java.lang.Object r6 = r0.f17122q
                r5.d r6 = (r5.InterfaceC1873d) r6
                java.lang.Object r2 = r0.f17121p
                r5.k$a r2 = (r5.k.a) r2
                S4.l.b(r7)
                goto L53
            L40:
                S4.l.b(r7)
                r5.c r7 = r5.f17116m
                r0.f17121p = r5
                r0.f17122q = r6
                r0.f17119n = r4
                java.lang.Object r7 = r5.AbstractC1874e.d(r7, r6, r0)
                if (r7 != r1) goto L52
                goto L6e
            L52:
                r2 = r5
            L53:
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 == 0) goto L6f
                g5.o r2 = r2.f17117n
                r4 = 0
                r0.f17121p = r4
                r0.f17122q = r4
                r0.f17119n = r3
                r3 = 6
                kotlin.jvm.internal.l.a(r3)
                java.lang.Object r6 = r2.c(r6, r7, r0)
                r7 = 7
                kotlin.jvm.internal.l.a(r7)
                if (r6 != r1) goto L6f
            L6e:
                return r1
            L6f:
                S4.v r6 = S4.v.f4429a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: r5.k.a.c(r5.d, X4.e):java.lang.Object");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17123m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f17124n;

        /* renamed from: o, reason: collision with root package name */
        int f17125o;

        b(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17124n = obj;
            this.f17125o |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1874e.d(null, null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c implements InterfaceC1873d {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1873d f17126m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ A f17127n;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            Object f17128m;

            /* renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f17129n;

            /* renamed from: p, reason: collision with root package name */
            int f17131p;

            a(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f17129n = obj;
                this.f17131p |= androidx.customview.widget.a.INVALID_ID;
                return c.this.f(null, this);
            }
        }

        c(InterfaceC1873d interfaceC1873d, A a6) {
            this.f17126m = interfaceC1873d;
            this.f17127n = a6;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // r5.InterfaceC1873d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object f(java.lang.Object r5, X4.e r6) throws java.lang.Throwable {
            /*
                r4 = this;
                boolean r0 = r6 instanceof r5.k.c.a
                if (r0 == 0) goto L13
                r0 = r6
                r5.k$c$a r0 = (r5.k.c.a) r0
                int r1 = r0.f17131p
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f17131p = r1
                goto L18
            L13:
                r5.k$c$a r0 = new r5.k$c$a
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.f17129n
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f17131p
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r5 = r0.f17128m
                r5.k$c r5 = (r5.k.c) r5
                S4.l.b(r6)     // Catch: java.lang.Throwable -> L2d
                goto L47
            L2d:
                r6 = move-exception
                goto L4c
            L2f:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L37:
                S4.l.b(r6)
                r5.d r6 = r4.f17126m     // Catch: java.lang.Throwable -> L4a
                r0.f17128m = r4     // Catch: java.lang.Throwable -> L4a
                r0.f17131p = r3     // Catch: java.lang.Throwable -> L4a
                java.lang.Object r5 = r6.f(r5, r0)     // Catch: java.lang.Throwable -> L4a
                if (r5 != r1) goto L47
                return r1
            L47:
                S4.v r5 = S4.v.f4429a
                return r5
            L4a:
                r6 = move-exception
                r5 = r4
            L4c:
                kotlin.jvm.internal.A r5 = r5.f17127n
                r5.f16152m = r6
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: r5.k.c.f(java.lang.Object, X4.e):java.lang.Object");
        }
    }

    public static final InterfaceC1872c a(InterfaceC1872c interfaceC1872c, g5.o oVar) {
        return new a(interfaceC1872c, oVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(r5.InterfaceC1872c r4, r5.InterfaceC1873d r5, X4.e r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof r5.k.b
            if (r0 == 0) goto L13
            r0 = r6
            r5.k$b r0 = (r5.k.b) r0
            int r1 = r0.f17125o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17125o = r1
            goto L18
        L13:
            r5.k$b r0 = new r5.k$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f17124n
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17125o
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.f17123m
            kotlin.jvm.internal.A r4 = (kotlin.jvm.internal.A) r4
            S4.l.b(r6)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r5 = move-exception
            goto L53
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            S4.l.b(r6)
            kotlin.jvm.internal.A r6 = new kotlin.jvm.internal.A
            r6.<init>()
            r5.k$c r2 = new r5.k$c     // Catch: java.lang.Throwable -> L51
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L51
            r0.f17123m = r6     // Catch: java.lang.Throwable -> L51
            r0.f17125o = r3     // Catch: java.lang.Throwable -> L51
            java.lang.Object r4 = r4.c(r2, r0)     // Catch: java.lang.Throwable -> L51
            if (r4 != r1) goto L4f
            return r1
        L4f:
            r4 = 0
            return r4
        L51:
            r5 = move-exception
            r4 = r6
        L53:
            java.lang.Object r4 = r4.f16152m
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r6 = d(r5, r4)
            if (r6 != 0) goto L76
            X4.i r6 = r0.getContext()
            boolean r6 = c(r5, r6)
            if (r6 != 0) goto L76
            if (r4 != 0) goto L6a
            return r5
        L6a:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L72
            S4.a.a(r4, r5)
            throw r4
        L72:
            S4.a.a(r5, r4)
            throw r5
        L76:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.k.b(r5.c, r5.d, X4.e):java.lang.Object");
    }

    private static final boolean c(Throwable th, X4.i iVar) {
        t0 t0Var = (t0) iVar.f(t0.f16820k);
        if (t0Var == null || !t0Var.isCancelled()) {
            return false;
        }
        return d(th, t0Var.x());
    }

    private static final boolean d(Throwable th, Throwable th2) {
        return th2 != null && kotlin.jvm.internal.m.b(th2, th);
    }
}
