package y;

import java.io.File;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class p extends C2077m implements O {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f18028m;

        /* renamed from: n, reason: collision with root package name */
        Object f18029n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f18030o;

        /* renamed from: q, reason: collision with root package name */
        int f18032q;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f18030o = obj;
            this.f18032q |= androidx.customview.widget.a.INVALID_ID;
            return p.this.c(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(File file, InterfaceC2062D serializer) {
        super(file, serializer);
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(serializer, "serializer");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // y.O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.Object r6, X4.e r7) throws java.io.IOException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof y.p.a
            if (r0 == 0) goto L13
            r0 = r7
            y.p$a r0 = (y.p.a) r0
            int r1 = r0.f18032q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18032q = r1
            goto L18
        L13:
            y.p$a r0 = new y.p$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f18030o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f18032q
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.f18029n
            java.io.FileOutputStream r6 = (java.io.FileOutputStream) r6
            java.lang.Object r0 = r0.f18028m
            java.io.Closeable r0 = (java.io.Closeable) r0
            S4.l.b(r7)     // Catch: java.lang.Throwable -> L31
            goto L62
        L31:
            r6 = move-exception
            goto L74
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            S4.l.b(r7)
            r5.f()
            java.io.FileOutputStream r7 = new java.io.FileOutputStream
            java.io.File r2 = r5.g()
            r7.<init>(r2)
            y.D r2 = r5.h()     // Catch: java.lang.Throwable -> L72
            y.M r4 = new y.M     // Catch: java.lang.Throwable -> L72
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L72
            r0.f18028m = r7     // Catch: java.lang.Throwable -> L72
            r0.f18029n = r7     // Catch: java.lang.Throwable -> L72
            r0.f18032q = r3     // Catch: java.lang.Throwable -> L72
            java.lang.Object r6 = r2.a(r6, r4, r0)     // Catch: java.lang.Throwable -> L72
            if (r6 != r1) goto L60
            return r1
        L60:
            r6 = r7
            r0 = r6
        L62:
            java.io.FileDescriptor r6 = r6.getFD()     // Catch: java.lang.Throwable -> L31
            r6.sync()     // Catch: java.lang.Throwable -> L31
            S4.v r6 = S4.v.f4429a     // Catch: java.lang.Throwable -> L31
            r6 = 0
            d5.AbstractC1418b.a(r0, r6)
            S4.v r6 = S4.v.f4429a
            return r6
        L72:
            r6 = move-exception
            r0 = r7
        L74:
            throw r6     // Catch: java.lang.Throwable -> L75
        L75:
            r7 = move-exception
            d5.AbstractC1418b.a(r0, r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y.p.c(java.lang.Object, X4.e):java.lang.Object");
    }
}
