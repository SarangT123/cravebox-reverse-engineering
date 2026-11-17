package y;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2077m implements InterfaceC2060B {

    /* renamed from: a, reason: collision with root package name */
    private final File f17993a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2062D f17994b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f17995c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.m$a */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17996m;

        /* renamed from: n, reason: collision with root package name */
        Object f17997n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17998o;

        /* renamed from: q, reason: collision with root package name */
        int f18000q;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17998o = obj;
            this.f18000q |= androidx.customview.widget.a.INVALID_ID;
            return C2077m.i(C2077m.this, this);
        }
    }

    public C2077m(File file, InterfaceC2062D serializer) {
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(serializer, "serializer");
        this.f17993a = file;
        this.f17994b = serializer;
        this.f17995c = new AtomicBoolean(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [y.m] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object i(y.C2077m r7, X4.e r8) throws java.io.IOException {
        /*
            boolean r0 = r8 instanceof y.C2077m.a
            if (r0 == 0) goto L13
            r0 = r8
            y.m$a r0 = (y.C2077m.a) r0
            int r1 = r0.f18000q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18000q = r1
            goto L18
        L13:
            y.m$a r0 = new y.m$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f17998o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f18000q
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r7 = r0.f17996m
            java.io.Closeable r7 = (java.io.Closeable) r7
            S4.l.b(r8)     // Catch: java.lang.Throwable -> L32
            goto L9d
        L32:
            r8 = move-exception
            goto La5
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            java.lang.Object r7 = r0.f17997n
            java.io.Closeable r7 = (java.io.Closeable) r7
            java.lang.Object r2 = r0.f17996m
            y.m r2 = (y.C2077m) r2
            S4.l.b(r8)     // Catch: java.lang.Throwable -> L49
            goto L6b
        L49:
            r8 = move-exception
            goto L76
        L4b:
            S4.l.b(r8)
            r7.f()
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L7c
            java.io.File r2 = r7.f17993a     // Catch: java.io.FileNotFoundException -> L7c
            r8.<init>(r2)     // Catch: java.io.FileNotFoundException -> L7c
            y.D r2 = r7.f17994b     // Catch: java.lang.Throwable -> L71
            r0.f17996m = r7     // Catch: java.lang.Throwable -> L71
            r0.f17997n = r8     // Catch: java.lang.Throwable -> L71
            r0.f18000q = r4     // Catch: java.lang.Throwable -> L71
            java.lang.Object r2 = r2.c(r8, r0)     // Catch: java.lang.Throwable -> L71
            if (r2 != r1) goto L67
            goto L99
        L67:
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L6b:
            d5.AbstractC1418b.a(r7, r5)     // Catch: java.io.FileNotFoundException -> L6f
            return r8
        L6f:
            r7 = r2
            goto L7c
        L71:
            r2 = move-exception
            r6 = r2
            r2 = r7
            r7 = r8
            r8 = r6
        L76:
            throw r8     // Catch: java.lang.Throwable -> L77
        L77:
            r4 = move-exception
            d5.AbstractC1418b.a(r7, r8)     // Catch: java.io.FileNotFoundException -> L6f
            throw r4     // Catch: java.io.FileNotFoundException -> L6f
        L7c:
            java.io.File r8 = r7.f17993a
            boolean r8 = r8.exists()
            if (r8 == 0) goto Lab
            java.io.FileInputStream r8 = new java.io.FileInputStream
            java.io.File r2 = r7.f17993a
            r8.<init>(r2)
            y.D r7 = r7.f17994b     // Catch: java.lang.Throwable -> La1
            r0.f17996m = r8     // Catch: java.lang.Throwable -> La1
            r0.f17997n = r5     // Catch: java.lang.Throwable -> La1
            r0.f18000q = r3     // Catch: java.lang.Throwable -> La1
            java.lang.Object r7 = r7.c(r8, r0)     // Catch: java.lang.Throwable -> La1
            if (r7 != r1) goto L9a
        L99:
            return r1
        L9a:
            r6 = r8
            r8 = r7
            r7 = r6
        L9d:
            d5.AbstractC1418b.a(r7, r5)
            return r8
        La1:
            r7 = move-exception
            r6 = r8
            r8 = r7
            r7 = r6
        La5:
            throw r8     // Catch: java.lang.Throwable -> La6
        La6:
            r0 = move-exception
            d5.AbstractC1418b.a(r7, r8)
            throw r0
        Lab:
            y.D r7 = r7.f17994b
            java.lang.Object r7 = r7.b()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C2077m.i(y.m, X4.e):java.lang.Object");
    }

    @Override // y.InterfaceC2067c
    public void close() {
        this.f17995c.set(true);
    }

    @Override // y.InterfaceC2060B
    public Object d(X4.e eVar) {
        return i(this, eVar);
    }

    protected final void f() {
        if (this.f17995c.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    protected final File g() {
        return this.f17993a;
    }

    protected final InterfaceC2062D h() {
        return this.f17994b;
    }
}
