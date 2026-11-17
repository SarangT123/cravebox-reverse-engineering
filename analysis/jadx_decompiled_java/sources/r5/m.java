package r5;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract /* synthetic */ class m {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements InterfaceC1873d {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ A f17155m;

        public a(A a6) {
            this.f17155m = a6;
        }

        @Override // r5.InterfaceC1873d
        public Object f(Object obj, X4.e eVar) {
            this.f17155m.f16152m = obj;
            throw new AbortFlowException(this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17156m;

        /* renamed from: n, reason: collision with root package name */
        Object f17157n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17158o;

        /* renamed from: p, reason: collision with root package name */
        int f17159p;

        b(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17158o = obj;
            this.f17159p |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1874e.k(null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c implements InterfaceC1873d {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ A f17160m;

        public c(A a6) {
            this.f17160m = a6;
        }

        @Override // r5.InterfaceC1873d
        public Object f(Object obj, X4.e eVar) {
            this.f17160m.f16152m = obj;
            throw new AbortFlowException(this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17161m;

        /* renamed from: n, reason: collision with root package name */
        Object f17162n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17163o;

        /* renamed from: p, reason: collision with root package name */
        int f17164p;

        d(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17163o = obj;
            this.f17164p |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1874e.l(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0068 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(r5.InterfaceC1872c r4, X4.e r5) {
        /*
            boolean r0 = r5 instanceof r5.m.b
            if (r0 == 0) goto L13
            r0 = r5
            r5.m$b r0 = (r5.m.b) r0
            int r1 = r0.f17159p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17159p = r1
            goto L18
        L13:
            r5.m$b r0 = new r5.m$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f17158o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17159p
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f17157n
            r5.m$a r4 = (r5.m.a) r4
            java.lang.Object r0 = r0.f17156m
            kotlin.jvm.internal.A r0 = (kotlin.jvm.internal.A) r0
            S4.l.b(r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L62
        L31:
            r5 = move-exception
            goto L5f
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            S4.l.b(r5)
            kotlin.jvm.internal.A r5 = new kotlin.jvm.internal.A
            r5.<init>()
            t5.C r2 = s5.AbstractC1921l.f17300a
            r5.f16152m = r2
            r5.m$a r2 = new r5.m$a
            r2.<init>(r5)
            r0.f17156m = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.f17157n = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            r0.f17159p = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            java.lang.Object r4 = r4.c(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L5b
            if (r4 != r1) goto L59
            return r1
        L59:
            r0 = r5
            goto L62
        L5b:
            r4 = move-exception
            r0 = r5
            r5 = r4
            r4 = r2
        L5f:
            s5.AbstractC1918i.a(r5, r4)
        L62:
            java.lang.Object r4 = r0.f16152m
            t5.C r5 = s5.AbstractC1921l.f17300a
            if (r4 == r5) goto L69
            return r4
        L69:
            java.util.NoSuchElementException r4 = new java.util.NoSuchElementException
            java.lang.String r5 = "Expected at least one element"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.m.a(r5.c, X4.e):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(r5.InterfaceC1872c r4, X4.e r5) {
        /*
            boolean r0 = r5 instanceof r5.m.d
            if (r0 == 0) goto L13
            r0 = r5
            r5.m$d r0 = (r5.m.d) r0
            int r1 = r0.f17164p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17164p = r1
            goto L18
        L13:
            r5.m$d r0 = new r5.m$d
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f17163o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17164p
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r4 = r0.f17162n
            r5.m$c r4 = (r5.m.c) r4
            java.lang.Object r0 = r0.f17161m
            kotlin.jvm.internal.A r0 = (kotlin.jvm.internal.A) r0
            S4.l.b(r5)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L31
            goto L5e
        L31:
            r5 = move-exception
            goto L5b
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3b:
            S4.l.b(r5)
            kotlin.jvm.internal.A r5 = new kotlin.jvm.internal.A
            r5.<init>()
            r5.m$c r2 = new r5.m$c
            r2.<init>(r5)
            r0.f17161m = r5     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f17162n = r2     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            r0.f17164p = r3     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            java.lang.Object r4 = r4.c(r2, r0)     // Catch: kotlinx.coroutines.flow.internal.AbortFlowException -> L57
            if (r4 != r1) goto L55
            return r1
        L55:
            r0 = r5
            goto L5e
        L57:
            r4 = move-exception
            r0 = r5
            r5 = r4
            r4 = r2
        L5b:
            s5.AbstractC1918i.a(r5, r4)
        L5e:
            java.lang.Object r4 = r0.f16152m
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.m.b(r5.c, X4.e):java.lang.Object");
    }
}
