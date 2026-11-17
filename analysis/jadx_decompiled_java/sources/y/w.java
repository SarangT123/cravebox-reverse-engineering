package y;

import g5.InterfaceC1490a;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.AbstractC1763g;
import r5.InterfaceC1872c;
import x5.InterfaceC2056a;
import y.C2063E;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w implements s {

    /* renamed from: j, reason: collision with root package name */
    public static final a f18038j = new a(null);

    /* renamed from: k, reason: collision with root package name */
    private static final String f18039k = "Resource deadlock would occur";

    /* renamed from: l, reason: collision with root package name */
    private static final long f18040l = 10;

    /* renamed from: m, reason: collision with root package name */
    private static final long f18041m = 60000;

    /* renamed from: a, reason: collision with root package name */
    private final X4.i f18042a;

    /* renamed from: b, reason: collision with root package name */
    private final File f18043b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1872c f18044c;

    /* renamed from: d, reason: collision with root package name */
    private final String f18045d;

    /* renamed from: e, reason: collision with root package name */
    private final String f18046e;

    /* renamed from: f, reason: collision with root package name */
    private final String f18047f;

    /* renamed from: g, reason: collision with root package name */
    private final InterfaceC2056a f18048g;

    /* renamed from: h, reason: collision with root package name */
    private final Lazy f18049h;

    /* renamed from: i, reason: collision with root package name */
    private final Lazy f18050i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: y.w$a$a, reason: collision with other inner class name */
        static final class C0276a extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            Object f18051m;

            /* renamed from: n, reason: collision with root package name */
            long f18052n;

            /* renamed from: o, reason: collision with root package name */
            /* synthetic */ Object f18053o;

            /* renamed from: q, reason: collision with root package name */
            int f18055q;

            C0276a(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f18053o = obj;
                this.f18055q |= androidx.customview.widget.a.INVALID_ID;
                return a.this.b(null, this);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007c -> B:27:0x007f). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object b(java.io.FileOutputStream r14, X4.e r15) throws java.io.IOException {
            /*
                r13 = this;
                boolean r0 = r15 instanceof y.w.a.C0276a
                if (r0 == 0) goto L13
                r0 = r15
                y.w$a$a r0 = (y.w.a.C0276a) r0
                int r1 = r0.f18055q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f18055q = r1
                goto L18
            L13:
                y.w$a$a r0 = new y.w$a$a
                r0.<init>(r15)
            L18:
                java.lang.Object r15 = r0.f18053o
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f18055q
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L39
                if (r2 != r4) goto L31
                long r5 = r0.f18052n
                java.lang.Object r14 = r0.f18051m
                java.io.FileOutputStream r14 = (java.io.FileOutputStream) r14
                S4.l.b(r15)
                r15 = r0
                goto L7f
            L31:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r15)
                throw r14
            L39:
                S4.l.b(r15)
                long r5 = y.w.i()
                r15 = r0
            L41:
                long r7 = y.w.k()
                int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            */
            //  java.lang.String r2 = "lockFileStream.getChanne…LUE, /* shared= */ false)"
            /*
                if (r0 > 0) goto L83
                java.nio.channels.FileChannel r7 = r14.getChannel()     // Catch: java.io.IOException -> L5f
                r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r12 = 0
                r8 = 0
                java.nio.channels.FileLock r0 = r7.lock(r8, r10, r12)     // Catch: java.io.IOException -> L5f
                kotlin.jvm.internal.m.e(r0, r2)     // Catch: java.io.IOException -> L5f
                return r0
            L5f:
                r0 = move-exception
                java.lang.String r2 = r0.getMessage()
                if (r2 == 0) goto L82
                java.lang.String r7 = y.w.h()
                r8 = 0
                r9 = 0
                boolean r2 = m5.AbstractC1715h.N(r2, r7, r8, r3, r9)
                if (r2 != r4) goto L82
                r15.f18051m = r14
                r15.f18052n = r5
                r15.f18055q = r4
                java.lang.Object r0 = o5.V.a(r5, r15)
                if (r0 != r1) goto L7f
                return r1
            L7f:
                long r7 = (long) r3
                long r5 = r5 * r7
                goto L41
            L82:
                throw r0
            L83:
                java.nio.channels.FileChannel r7 = r14.getChannel()
                r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                r12 = 0
                r8 = 0
                java.nio.channels.FileLock r14 = r7.lock(r8, r10, r12)
                kotlin.jvm.internal.m.e(r14, r2)
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: y.w.a.b(java.io.FileOutputStream, X4.e):java.lang.Object");
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f18056m;

        public b(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return w.this.new b(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f18056m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S4.l.b(obj);
            return kotlin.coroutines.jvm.internal.b.b(w.this.r().b());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((b) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f18058m;

        public c(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return w.this.new c(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f18058m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S4.l.b(obj);
            return kotlin.coroutines.jvm.internal.b.b(w.this.r().c());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((c) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class d extends kotlin.jvm.internal.n implements InterfaceC1490a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class a extends kotlin.jvm.internal.n implements InterfaceC1490a {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ w f18061n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(w wVar) {
                super(0);
                this.f18061n = wVar;
            }

            @Override // g5.InterfaceC1490a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final File invoke() throws IOException {
                w wVar = this.f18061n;
                File fileP = wVar.p(wVar.f18046e);
                this.f18061n.n(fileP);
                return fileP;
            }
        }

        d() {
            super(0);
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final C2063E invoke() {
            C2063E.a aVar = C2063E.f17781b;
            aVar.d();
            return aVar.a(new a(w.this));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f18062m;

        /* renamed from: n, reason: collision with root package name */
        Object f18063n;

        /* renamed from: o, reason: collision with root package name */
        Object f18064o;

        /* renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f18065p;

        /* renamed from: r, reason: collision with root package name */
        int f18067r;

        e(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f18065p = obj;
            this.f18067r |= androidx.customview.widget.a.INVALID_ID;
            return w.this.c(null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class f extends kotlin.jvm.internal.n implements InterfaceC1490a {
        f() {
            super(0);
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final File invoke() throws IOException {
            w wVar = w.this;
            File fileP = wVar.p(wVar.f18045d);
            w.this.n(fileP);
            return fileP;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f18069m;

        /* renamed from: n, reason: collision with root package name */
        Object f18070n;

        /* renamed from: o, reason: collision with root package name */
        Object f18071o;

        /* renamed from: p, reason: collision with root package name */
        boolean f18072p;

        /* renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f18073q;

        /* renamed from: s, reason: collision with root package name */
        int f18075s;

        g(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f18073q = obj;
            this.f18075s |= androidx.customview.widget.a.INVALID_ID;
            return w.this.d(null, this);
        }
    }

    public w(X4.i context, File file) {
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(file, "file");
        this.f18042a = context;
        this.f18043b = file;
        this.f18044c = z.f18080c.e(file);
        this.f18045d = ".lock";
        this.f18046e = ".version";
        this.f18047f = "fcntl failed: EAGAIN";
        this.f18048g = x5.g.b(false, 1, null);
        this.f18049h = S4.f.b(new f());
        this.f18050i = S4.f.b(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(File file) throws IOException {
        o(file);
        if (file.exists()) {
            return;
        }
        file.createNewFile();
    }

    private final void o(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File p(String str) {
        return new File(this.f18043b.getAbsolutePath() + str);
    }

    private final File q() {
        return (File) this.f18049h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C2063E r() {
        return (C2063E) this.f18050i.getValue();
    }

    @Override // y.s
    public Object a(X4.e eVar) {
        return this.f18050i.a() ? kotlin.coroutines.jvm.internal.b.b(r().c()) : AbstractC1763g.g(this.f18042a, new c(null), eVar);
    }

    @Override // y.s
    public Object b(X4.e eVar) {
        return this.f18050i.a() ? kotlin.coroutines.jvm.internal.b.b(r().b()) : AbstractC1763g.g(this.f18042a, new b(null), eVar);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00bb A[Catch: all -> 0x00bf, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00bf, blocks: (B:42:0x00bb, B:56:0x00d9, B:57:0x00dc), top: B:78:0x0024, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9 A[Catch: all -> 0x00bf, TRY_ENTER, TryCatch #7 {all -> 0x00bf, blocks: (B:42:0x00bb, B:56:0x00d9, B:57:0x00dc), top: B:78:0x0024, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [x5.a] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.Closeable, java.lang.Object] */
    @Override // y.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(kotlin.jvm.functions.Function1 r9, X4.e r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y.w.c(kotlin.jvm.functions.Function1, X4.e):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6 A[Catch: all -> 0x00ea, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x00ea, blocks: (B:59:0x00e6, B:71:0x0101, B:72:0x0104), top: B:91:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0101 A[Catch: all -> 0x00ea, TRY_ENTER, TryCatch #7 {all -> 0x00ea, blocks: (B:59:0x00e6, B:71:0x0101, B:72:0x0104), top: B:91:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0110  */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, y.w$g] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [x5.a] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int, java.io.Closeable] */
    @Override // y.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(kotlin.jvm.functions.Function2 r19, X4.e r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y.w.d(kotlin.jvm.functions.Function2, X4.e):java.lang.Object");
    }

    @Override // y.s
    public InterfaceC1872c e() {
        return this.f18044c;
    }
}
