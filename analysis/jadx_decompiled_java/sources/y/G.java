package y;

import kotlin.jvm.functions.Function2;
import r5.AbstractC1874e;
import r5.InterfaceC1872c;
import r5.InterfaceC1873d;
import x5.InterfaceC2056a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class G implements s {

    /* renamed from: a, reason: collision with root package name */
    private final String f17794a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2056a f17795b;

    /* renamed from: c, reason: collision with root package name */
    private final C2066b f17796c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1872c f17797d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17798m;

        /* renamed from: n, reason: collision with root package name */
        Object f17799n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17800o;

        /* renamed from: q, reason: collision with root package name */
        int f17802q;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17800o = obj;
            this.f17802q |= androidx.customview.widget.a.INVALID_ID;
            return G.this.c(null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17803m;

        /* renamed from: n, reason: collision with root package name */
        boolean f17804n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17805o;

        /* renamed from: q, reason: collision with root package name */
        int f17807q;

        b(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17805o = obj;
            this.f17807q |= androidx.customview.widget.a.INVALID_ID;
            return G.this.d(null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f17808m;

        c(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return new c(eVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC1873d interfaceC1873d, X4.e eVar) {
            return ((c) create(interfaceC1873d, eVar)).invokeSuspend(S4.v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f17808m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S4.l.b(obj);
            return S4.v.f4429a;
        }
    }

    public G(String filePath) {
        kotlin.jvm.internal.m.f(filePath, "filePath");
        this.f17794a = filePath;
        this.f17795b = x5.g.b(false, 1, null);
        this.f17796c = new C2066b(0);
        this.f17797d = AbstractC1874e.m(new c(null));
    }

    @Override // y.s
    public Object a(X4.e eVar) {
        return kotlin.coroutines.jvm.internal.b.b(this.f17796c.d());
    }

    @Override // y.s
    public Object b(X4.e eVar) {
        return kotlin.coroutines.jvm.internal.b.b(this.f17796c.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // y.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(kotlin.jvm.functions.Function1 r8, X4.e r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof y.G.a
            if (r0 == 0) goto L13
            r0 = r9
            y.G$a r0 = (y.G.a) r0
            int r1 = r0.f17802q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17802q = r1
            goto L18
        L13:
            y.G$a r0 = new y.G$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f17800o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17802q
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.f17798m
            x5.a r8 = (x5.InterfaceC2056a) r8
            S4.l.b(r9)     // Catch: java.lang.Throwable -> L31
            goto L6b
        L31:
            r9 = move-exception
            goto L73
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.f17799n
            x5.a r8 = (x5.InterfaceC2056a) r8
            java.lang.Object r2 = r0.f17798m
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            S4.l.b(r9)
            r9 = r8
            r8 = r2
            goto L5b
        L49:
            S4.l.b(r9)
            x5.a r9 = r7.f17795b
            r0.f17798m = r8
            r0.f17799n = r9
            r0.f17802q = r4
            java.lang.Object r2 = r9.a(r5, r0)
            if (r2 != r1) goto L5b
            goto L67
        L5b:
            r0.f17798m = r9     // Catch: java.lang.Throwable -> L6f
            r0.f17799n = r5     // Catch: java.lang.Throwable -> L6f
            r0.f17802q = r3     // Catch: java.lang.Throwable -> L6f
            java.lang.Object r8 = r8.d(r0)     // Catch: java.lang.Throwable -> L6f
            if (r8 != r1) goto L68
        L67:
            return r1
        L68:
            r6 = r9
            r9 = r8
            r8 = r6
        L6b:
            r8.d(r5)
            return r9
        L6f:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
        L73:
            r8.d(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: y.G.c(kotlin.jvm.functions.Function1, X4.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // y.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(kotlin.jvm.functions.Function2 r7, X4.e r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof y.G.b
            if (r0 == 0) goto L13
            r0 = r8
            y.G$b r0 = (y.G.b) r0
            int r1 = r0.f17807q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17807q = r1
            goto L18
        L13:
            y.G$b r0 = new y.G$b
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f17805o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17807q
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            boolean r7 = r0.f17804n
            java.lang.Object r0 = r0.f17803m
            x5.a r0 = (x5.InterfaceC2056a) r0
            S4.l.b(r8)     // Catch: java.lang.Throwable -> L30
            goto L57
        L30:
            r8 = move-exception
            goto L61
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            S4.l.b(r8)
            x5.a r8 = r6.f17795b
            boolean r2 = r8.b(r4)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r2)     // Catch: java.lang.Throwable -> L5d
            r0.f17803m = r8     // Catch: java.lang.Throwable -> L5d
            r0.f17804n = r2     // Catch: java.lang.Throwable -> L5d
            r0.f17807q = r3     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r7 = r7.invoke(r5, r0)     // Catch: java.lang.Throwable -> L5d
            if (r7 != r1) goto L54
            return r1
        L54:
            r0 = r8
            r8 = r7
            r7 = r2
        L57:
            if (r7 == 0) goto L5c
            r0.d(r4)
        L5c:
            return r8
        L5d:
            r7 = move-exception
            r0 = r8
            r8 = r7
            r7 = r2
        L61:
            if (r7 == 0) goto L66
            r0.d(r4)
        L66:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: y.G.d(kotlin.jvm.functions.Function2, X4.e):java.lang.Object");
    }

    @Override // y.s
    public InterfaceC1872c e() {
        return this.f17797d;
    }
}
