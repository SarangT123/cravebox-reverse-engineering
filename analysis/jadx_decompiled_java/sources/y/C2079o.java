package y;

import g5.InterfaceC1490a;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import x5.InterfaceC2056a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2079o implements J {

    /* renamed from: a, reason: collision with root package name */
    private final File f18009a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2062D f18010b;

    /* renamed from: c, reason: collision with root package name */
    private final s f18011c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1490a f18012d;

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f18013e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC2056a f18014f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.o$a */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f18015m;

        /* renamed from: n, reason: collision with root package name */
        Object f18016n;

        /* renamed from: o, reason: collision with root package name */
        boolean f18017o;

        /* renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f18018p;

        /* renamed from: r, reason: collision with root package name */
        int f18020r;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f18018p = obj;
            this.f18020r |= androidx.customview.widget.a.INVALID_ID;
            return C2079o.this.a(null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.o$b */
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f18021m;

        /* renamed from: n, reason: collision with root package name */
        Object f18022n;

        /* renamed from: o, reason: collision with root package name */
        Object f18023o;

        /* renamed from: p, reason: collision with root package name */
        Object f18024p;

        /* renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f18025q;

        /* renamed from: s, reason: collision with root package name */
        int f18027s;

        b(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f18025q = obj;
            this.f18027s |= androidx.customview.widget.a.INVALID_ID;
            return C2079o.this.e(null, this);
        }
    }

    public C2079o(File file, InterfaceC2062D serializer, s coordinator, InterfaceC1490a onClose) {
        kotlin.jvm.internal.m.f(file, "file");
        kotlin.jvm.internal.m.f(serializer, "serializer");
        kotlin.jvm.internal.m.f(coordinator, "coordinator");
        kotlin.jvm.internal.m.f(onClose, "onClose");
        this.f18009a = file;
        this.f18010b = serializer;
        this.f18011c = coordinator;
        this.f18012d = onClose;
        this.f18013e = new AtomicBoolean(false);
        this.f18014f = x5.g.b(false, 1, null);
    }

    private final void f() {
        if (this.f18013e.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    private final void g(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x007c, blocks: (B:31:0x007b, B:40:0x008c, B:39:0x0089, B:36:0x0084), top: B:52:0x0022, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14, types: [y.o] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, y.o$a] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [y.o] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [g5.o] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // y.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(g5.o r8, X4.e r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof y.C2079o.a
            if (r0 == 0) goto L13
            r0 = r9
            y.o$a r0 = (y.C2079o.a) r0
            int r1 = r0.f18020r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18020r = r1
            goto L18
        L13:
            y.o$a r0 = new y.o$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f18018p
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f18020r
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            boolean r8 = r0.f18017o
            java.lang.Object r1 = r0.f18016n
            y.c r1 = (y.InterfaceC2067c) r1
            java.lang.Object r0 = r0.f18015m
            y.o r0 = (y.C2079o) r0
            S4.l.b(r9)     // Catch: java.lang.Throwable -> L34
            goto L6b
        L34:
            r9 = move-exception
            goto L84
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            S4.l.b(r9)
            r7.f()
            x5.a r9 = r7.f18014f
            boolean r9 = x5.InterfaceC2056a.C0267a.a(r9, r4, r3, r4)
            y.m r2 = new y.m     // Catch: java.lang.Throwable -> L8d
            java.io.File r5 = r7.f18009a     // Catch: java.lang.Throwable -> L8d
            y.D r6 = r7.f18010b     // Catch: java.lang.Throwable -> L8d
            r2.<init>(r5, r6)     // Catch: java.lang.Throwable -> L8d
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.b.a(r9)     // Catch: java.lang.Throwable -> L7e
            r0.f18015m = r7     // Catch: java.lang.Throwable -> L7e
            r0.f18016n = r2     // Catch: java.lang.Throwable -> L7e
            r0.f18017o = r9     // Catch: java.lang.Throwable -> L7e
            r0.f18020r = r3     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r8 = r8.c(r2, r5, r0)     // Catch: java.lang.Throwable -> L7e
            if (r8 != r1) goto L66
            return r1
        L66:
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            r1 = r2
        L6b:
            r1.close()     // Catch: java.lang.Throwable -> L70
            r1 = r4
            goto L71
        L70:
            r1 = move-exception
        L71:
            if (r1 != 0) goto L7b
            if (r8 == 0) goto L7a
            x5.a r8 = r0.f18014f
            x5.InterfaceC2056a.C0267a.b(r8, r4, r3, r4)
        L7a:
            return r9
        L7b:
            throw r1     // Catch: java.lang.Throwable -> L7c
        L7c:
            r9 = move-exception
            goto L92
        L7e:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
            r1 = r2
        L84:
            r1.close()     // Catch: java.lang.Throwable -> L88
            goto L8c
        L88:
            r1 = move-exception
            S4.a.a(r9, r1)     // Catch: java.lang.Throwable -> L7c
        L8c:
            throw r9     // Catch: java.lang.Throwable -> L7c
        L8d:
            r8 = move-exception
            r0 = r9
            r9 = r8
            r8 = r0
            r0 = r7
        L92:
            if (r8 == 0) goto L99
            x5.a r8 = r0.f18014f
            x5.InterfaceC2056a.C0267a.b(r8, r4, r3, r4)
        L99:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C2079o.a(g5.o, X4.e):java.lang.Object");
    }

    @Override // y.J
    public s b() {
        return this.f18011c;
    }

    @Override // y.InterfaceC2067c
    public void close() {
        this.f18013e.set(true);
        this.f18012d.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bb A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fd A[Catch: all -> 0x00f0, IOException -> 0x00f2, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00f0, blocks: (B:35:0x00bb, B:37:0x00c1, B:40:0x00ca, B:41:0x00ef, B:46:0x00f5, B:49:0x00fd, B:58:0x010c, B:60:0x0112, B:61:0x0115, B:56:0x010a, B:55:0x0107, B:24:0x007a, B:25:0x0096), top: B:64:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int, x5.a] */
    @Override // y.J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object e(kotlin.jvm.functions.Function2 r10, X4.e r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C2079o.e(kotlin.jvm.functions.Function2, X4.e):java.lang.Object");
    }
}
