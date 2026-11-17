package r5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: r5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract /* synthetic */ class AbstractC1876g {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: r5.g$a */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17092m;

        /* renamed from: n, reason: collision with root package name */
        Object f17093n;

        /* renamed from: o, reason: collision with root package name */
        Object f17094o;

        /* renamed from: p, reason: collision with root package name */
        boolean f17095p;

        /* renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f17096q;

        /* renamed from: r, reason: collision with root package name */
        int f17097r;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17096q = obj;
            this.f17097r |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1876g.c(null, null, false, this);
        }
    }

    public static final Object b(InterfaceC1873d interfaceC1873d, q5.u uVar, X4.e eVar) {
        Object objC = c(interfaceC1873d, uVar, true, eVar);
        return objC == Y4.b.e() ? objC : S4.v.f4429a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.f(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(r5.InterfaceC1873d r6, q5.u r7, boolean r8, X4.e r9) {
        /*
            boolean r0 = r9 instanceof r5.AbstractC1876g.a
            if (r0 == 0) goto L13
            r0 = r9
            r5.g$a r0 = (r5.AbstractC1876g.a) r0
            int r1 = r0.f17097r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17097r = r1
            goto L18
        L13:
            r5.g$a r0 = new r5.g$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f17096q
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17097r
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L58
            if (r2 == r4) goto L46
            if (r2 != r3) goto L3e
            boolean r8 = r0.f17095p
            java.lang.Object r6 = r0.f17094o
            q5.i r6 = (q5.i) r6
            java.lang.Object r7 = r0.f17093n
            q5.u r7 = (q5.u) r7
            java.lang.Object r2 = r0.f17092m
            r5.d r2 = (r5.InterfaceC1873d) r2
            S4.l.b(r9)     // Catch: java.lang.Throwable -> L3c
        L39:
            r9 = r6
            r6 = r2
            goto L62
        L3c:
            r6 = move-exception
            goto L9d
        L3e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L46:
            boolean r8 = r0.f17095p
            java.lang.Object r6 = r0.f17094o
            q5.i r6 = (q5.i) r6
            java.lang.Object r7 = r0.f17093n
            q5.u r7 = (q5.u) r7
            java.lang.Object r2 = r0.f17092m
            r5.d r2 = (r5.InterfaceC1873d) r2
            S4.l.b(r9)     // Catch: java.lang.Throwable -> L3c
            goto L77
        L58:
            S4.l.b(r9)
            r5.AbstractC1874e.j(r6)
            q5.i r9 = r7.iterator()     // Catch: java.lang.Throwable -> L3c
        L62:
            r0.f17092m = r6     // Catch: java.lang.Throwable -> L3c
            r0.f17093n = r7     // Catch: java.lang.Throwable -> L3c
            r0.f17094o = r9     // Catch: java.lang.Throwable -> L3c
            r0.f17095p = r8     // Catch: java.lang.Throwable -> L3c
            r0.f17097r = r4     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r2 = r9.a(r0)     // Catch: java.lang.Throwable -> L3c
            if (r2 != r1) goto L73
            goto L93
        L73:
            r5 = r2
            r2 = r6
            r6 = r9
            r9 = r5
        L77:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3c
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3c
            if (r9 == 0) goto L94
            java.lang.Object r9 = r6.next()     // Catch: java.lang.Throwable -> L3c
            r0.f17092m = r2     // Catch: java.lang.Throwable -> L3c
            r0.f17093n = r7     // Catch: java.lang.Throwable -> L3c
            r0.f17094o = r6     // Catch: java.lang.Throwable -> L3c
            r0.f17095p = r8     // Catch: java.lang.Throwable -> L3c
            r0.f17097r = r3     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r9 = r2.f(r9, r0)     // Catch: java.lang.Throwable -> L3c
            if (r9 != r1) goto L39
        L93:
            return r1
        L94:
            if (r8 == 0) goto L9a
            r6 = 0
            q5.n.a(r7, r6)
        L9a:
            S4.v r6 = S4.v.f4429a
            return r6
        L9d:
            throw r6     // Catch: java.lang.Throwable -> L9e
        L9e:
            r9 = move-exception
            if (r8 == 0) goto La4
            q5.n.a(r7, r6)
        La4:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.AbstractC1876g.c(r5.d, q5.u, boolean, X4.e):java.lang.Object");
    }
}
