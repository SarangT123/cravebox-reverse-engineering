package r5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: r5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1870a implements InterfaceC1872c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: r5.a$a, reason: collision with other inner class name */
    static final class C0256a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17087m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f17088n;

        /* renamed from: p, reason: collision with root package name */
        int f17090p;

        C0256a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17088n = obj;
            this.f17090p |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC1870a.this.c(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // r5.InterfaceC1872c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(r5.InterfaceC1873d r6, X4.e r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof r5.AbstractC1870a.C0256a
            if (r0 == 0) goto L13
            r0 = r7
            r5.a$a r0 = (r5.AbstractC1870a.C0256a) r0
            int r1 = r0.f17090p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17090p = r1
            goto L18
        L13:
            r5.a$a r0 = new r5.a$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f17088n
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17090p
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r6 = r0.f17087m
            s5.n r6 = (s5.C1923n) r6
            S4.l.b(r7)     // Catch: java.lang.Throwable -> L2d
            goto L4f
        L2d:
            r7 = move-exception
            goto L59
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            S4.l.b(r7)
            s5.n r7 = new s5.n
            X4.i r2 = r0.getContext()
            r7.<init>(r6, r2)
            r0.f17087m = r7     // Catch: java.lang.Throwable -> L55
            r0.f17090p = r3     // Catch: java.lang.Throwable -> L55
            java.lang.Object r6 = r5.d(r7, r0)     // Catch: java.lang.Throwable -> L55
            if (r6 != r1) goto L4e
            return r1
        L4e:
            r6 = r7
        L4f:
            r6.releaseIntercepted()
            S4.v r6 = S4.v.f4429a
            return r6
        L55:
            r6 = move-exception
            r4 = r7
            r7 = r6
            r6 = r4
        L59:
            r6.releaseIntercepted()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: r5.AbstractC1870a.c(r5.d, X4.e):java.lang.Object");
    }

    public abstract Object d(InterfaceC1873d interfaceC1873d, X4.e eVar);
}
