package E3;

import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n5.C1731a;
import o5.AbstractC1767i;
import r5.AbstractC1874e;
import r5.InterfaceC1872c;
import r5.InterfaceC1873d;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class W implements V {

    /* renamed from: b, reason: collision with root package name */
    private final H3.j f714b;

    /* renamed from: c, reason: collision with root package name */
    private final P f715c;

    /* renamed from: d, reason: collision with root package name */
    private final M f716d;

    /* renamed from: e, reason: collision with root package name */
    private final Z f717e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC2072h f718f;

    /* renamed from: g, reason: collision with root package name */
    private final InterfaceC0313y f719g;

    /* renamed from: h, reason: collision with root package name */
    private final X4.i f720h;

    /* renamed from: i, reason: collision with root package name */
    public G f721i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f722j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f723k;

    /* renamed from: l, reason: collision with root package name */
    private b f724l;

    /* renamed from: m, reason: collision with root package name */
    private String f725m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f726m;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: E3.W$a$a, reason: collision with other inner class name */
        static final class C0018a extends kotlin.coroutines.jvm.internal.k implements g5.o {

            /* renamed from: m, reason: collision with root package name */
            int f728m;

            /* renamed from: n, reason: collision with root package name */
            private /* synthetic */ Object f729n;

            /* renamed from: o, reason: collision with root package name */
            /* synthetic */ Object f730o;

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ W f731p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0018a(W w6, X4.e eVar) {
                super(3, eVar);
                this.f731p = w6;
            }

            @Override // g5.o
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object c(InterfaceC1873d interfaceC1873d, Throwable th, X4.e eVar) {
                C0018a c0018a = new C0018a(this.f731p, eVar);
                c0018a.f729n = interfaceC1873d;
                c0018a.f730o = th;
                return c0018a.invokeSuspend(S4.v.f4429a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f728m;
                if (i6 == 0) {
                    S4.l.b(obj);
                    InterfaceC1873d interfaceC1873d = (InterfaceC1873d) this.f729n;
                    Throwable th = (Throwable) this.f730o;
                    G g6 = new G(this.f731p.f715c.a(null), (Y) null, (Map) null, 4, (DefaultConstructorMarker) null);
                    Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + g6.f().b());
                    this.f729n = null;
                    this.f728m = 1;
                    if (interfaceC1873d.f(g6, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    S4.l.b(obj);
                }
                return S4.v.f4429a;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class b implements InterfaceC1873d {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ W f732m;

            b(W w6) {
                this.f732m = w6;
            }

            @Override // r5.InterfaceC1873d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object f(G g6, X4.e eVar) {
                this.f732m.t(g6);
                if (this.f732m.f723k) {
                    this.f732m.f723k = false;
                    this.f732m.c();
                }
                Object objS = this.f732m.s(g6.f().b(), b.f733m, eVar);
                return objS == Y4.b.e() ? objS : S4.v.f4429a;
            }
        }

        a(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return W.this.new a(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f726m;
            if (i6 == 0) {
                S4.l.b(obj);
                InterfaceC1872c interfaceC1872cC = AbstractC1874e.c(W.this.f718f.getData(), new C0018a(W.this, null));
                b bVar = new b(W.this);
                this.f726m = 1;
                if (interfaceC1872cC.c(bVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S4.l.b(obj);
            }
            return S4.v.f4429a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((a) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: m, reason: collision with root package name */
        public static final b f733m = new b("GENERAL", 0);

        /* renamed from: n, reason: collision with root package name */
        public static final b f734n = new b("FALLBACK", 1);

        /* renamed from: o, reason: collision with root package name */
        private static final /* synthetic */ b[] f735o;

        /* renamed from: p, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f736p;

        static {
            b[] bVarArrE = e();
            f735o = bVarArrE;
            f736p = Z4.a.a(bVarArrE);
        }

        private b(String str, int i6) {
        }

        private static final /* synthetic */ b[] e() {
            return new b[]{f733m, f734n};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f735o.clone();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class c {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f737a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.f733m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.f734n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f737a = iArr;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class d extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f738m;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f740m;

            /* renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f741n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ W f742o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(W w6, X4.e eVar) {
                super(2, eVar);
                this.f742o = w6;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                a aVar = new a(this.f742o, eVar);
                aVar.f741n = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(G g6, X4.e eVar) {
                return ((a) create(g6, eVar)).invokeSuspend(S4.v.f4429a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Y4.b.e();
                if (this.f740m != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S4.l.b(obj);
                return G.c((G) this.f741n, null, this.f742o.f717e.a(), null, 5, null);
            }
        }

        d(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return W.this.new d(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f738m;
            try {
                if (i6 == 0) {
                    S4.l.b(obj);
                    InterfaceC2072h interfaceC2072h = W.this.f718f;
                    a aVar = new a(W.this, null);
                    this.f738m = 1;
                    if (interfaceC2072h.a(aVar, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    S4.l.b(obj);
                }
            } catch (Exception e6) {
                Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e6.getMessage());
                W w6 = W.this;
                w6.t(G.c(w6.o(), null, W.this.f717e.a(), null, 5, null));
            }
            return S4.v.f4429a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((d) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class e extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f743m;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ G f745o;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f746m;

            /* renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f747n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ W f748o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(W w6, X4.e eVar) {
                super(2, eVar);
                this.f748o = w6;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                a aVar = new a(this.f748o, eVar);
                aVar.f747n = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(G g6, X4.e eVar) {
                return ((a) create(g6, eVar)).invokeSuspend(S4.v.f4429a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Y4.b.e();
                if (this.f746m != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S4.l.b(obj);
                G g6 = (G) this.f747n;
                boolean zR = this.f748o.r(g6);
                boolean zP = this.f748o.p(g6);
                boolean zQ = this.f748o.q(g6);
                Map mapE = zP ? this.f748o.f719g.e() : zQ ? this.f748o.f719g.f(g6.e()) : g6.e();
                J jF = zP ? null : g6.f();
                if (!zR && !zP) {
                    return zQ ? G.c(g6, null, null, this.f748o.f719g.f(mapE), 3, null) : g6;
                }
                J jA = this.f748o.f715c.a(jF);
                this.f748o.f716d.a(jA);
                this.f748o.f719g.a();
                return g6.b(jA, null, mapE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(G g6, X4.e eVar) {
            super(2, eVar);
            this.f745o = g6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return W.this.new e(this.f745o, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003a, code lost:
        
            if (r10.a(r0, r9) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0097, code lost:
        
            if (r10.s(r0, r3, r9) == r1) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
        
            return r1;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r1 = Y4.b.e()
                int r0 = r9.f743m
                r2 = 2
                r3 = 1
                if (r0 == 0) goto L23
                if (r0 == r3) goto L1b
                if (r0 != r2) goto L13
                S4.l.b(r10)
                goto L9a
            L13:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1b:
                S4.l.b(r10)     // Catch: java.lang.Exception -> L20
                goto L9a
            L20:
                r0 = move-exception
                r10 = r0
                goto L3d
            L23:
                S4.l.b(r10)
                E3.W r10 = E3.W.this     // Catch: java.lang.Exception -> L20
                y.h r10 = E3.W.f(r10)     // Catch: java.lang.Exception -> L20
                E3.W$e$a r0 = new E3.W$e$a     // Catch: java.lang.Exception -> L20
                E3.W r4 = E3.W.this     // Catch: java.lang.Exception -> L20
                r5 = 0
                r0.<init>(r4, r5)     // Catch: java.lang.Exception -> L20
                r9.f743m = r3     // Catch: java.lang.Exception -> L20
                java.lang.Object r10 = r10.a(r0, r9)     // Catch: java.lang.Exception -> L20
                if (r10 != r1) goto L9a
                goto L99
            L3d:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r3 = "App foregrounded, failed to update data. Message: "
                r0.append(r3)
                java.lang.String r10 = r10.getMessage()
                r0.append(r10)
                java.lang.String r10 = r0.toString()
                java.lang.String r0 = "FirebaseSessions"
                android.util.Log.d(r0, r10)
                E3.W r10 = E3.W.this
                E3.G r0 = r9.f745o
                boolean r10 = E3.W.l(r10, r0)
                if (r10 == 0) goto L9a
                E3.W r10 = E3.W.this
                E3.P r10 = E3.W.h(r10)
                E3.G r0 = r9.f745o
                E3.J r0 = r0.f()
                E3.J r4 = r10.a(r0)
                E3.W r10 = E3.W.this
                E3.G r3 = r9.f745o
                r7 = 4
                r8 = 0
                r5 = 0
                r6 = 0
                E3.G r0 = E3.G.c(r3, r4, r5, r6, r7, r8)
                r10.t(r0)
                E3.W r10 = E3.W.this
                E3.M r10 = E3.W.g(r10)
                r10.a(r4)
                E3.W r10 = E3.W.this
                java.lang.String r0 = r4.b()
                E3.W$b r3 = E3.W.b.f734n
                r9.f743m = r2
                java.lang.Object r10 = E3.W.m(r10, r0, r3, r9)
                if (r10 != r1) goto L9a
            L99:
                return r1
            L9a:
                S4.v r10 = S4.v.f4429a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: E3.W.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((e) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f749m;

        /* renamed from: n, reason: collision with root package name */
        Object f750n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f751o;

        /* renamed from: q, reason: collision with root package name */
        int f753q;

        f(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f751o = obj;
            this.f753q |= androidx.customview.widget.a.INVALID_ID;
            return W.this.s(null, null, this);
        }
    }

    public W(H3.j sessionsSettings, P sessionGenerator, M sessionFirelogPublisher, Z timeProvider, InterfaceC2072h sessionDataStore, InterfaceC0313y processDataManager, X4.i backgroundDispatcher) {
        kotlin.jvm.internal.m.f(sessionsSettings, "sessionsSettings");
        kotlin.jvm.internal.m.f(sessionGenerator, "sessionGenerator");
        kotlin.jvm.internal.m.f(sessionFirelogPublisher, "sessionFirelogPublisher");
        kotlin.jvm.internal.m.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.m.f(sessionDataStore, "sessionDataStore");
        kotlin.jvm.internal.m.f(processDataManager, "processDataManager");
        kotlin.jvm.internal.m.f(backgroundDispatcher, "backgroundDispatcher");
        this.f714b = sessionsSettings;
        this.f715c = sessionGenerator;
        this.f716d = sessionFirelogPublisher;
        this.f717e = timeProvider;
        this.f718f = sessionDataStore;
        this.f719g = processDataManager;
        this.f720h = backgroundDispatcher;
        this.f724l = b.f733m;
        this.f725m = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        AbstractC1767i.d(o5.L.a(backgroundDispatcher), null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean p(G g6) {
        Map mapE = g6.e();
        if (mapE == null) {
            Log.d("FirebaseSessions", "No process data map");
            return true;
        }
        boolean zB = this.f719g.b(mapE);
        if (zB) {
            Log.d("FirebaseSessions", "Cold app start detected");
        }
        return zB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(G g6) {
        Map mapE = g6.e();
        if (mapE == null) {
            Log.d("FirebaseSessions", "No process data for " + this.f719g.c());
            return true;
        }
        boolean zD = this.f719g.d(mapE);
        if (zD) {
            Log.d("FirebaseSessions", "Process " + this.f719g.c() + " is stale");
        }
        return zD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(G g6) {
        Y yD = g6.d();
        if (yD == null) {
            Log.d("FirebaseSessions", "Session " + g6.f().b() + " has not backgrounded yet");
            return false;
        }
        boolean z6 = C1731a.m(this.f717e.a().c(yD), this.f714b.b()) > 0;
        if (z6) {
            Log.d("FirebaseSessions", "Session " + g6.f().b() + " is expired");
        }
        return z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.String r6, E3.W.b r7, X4.e r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof E3.W.f
            if (r0 == 0) goto L13
            r0 = r8
            E3.W$f r0 = (E3.W.f) r0
            int r1 = r0.f753q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f753q = r1
            goto L18
        L13:
            E3.W$f r0 = new E3.W$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f751o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f753q
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.f750n
            r7 = r6
            E3.W$b r7 = (E3.W.b) r7
            java.lang.Object r6 = r0.f749m
            java.lang.String r6 = (java.lang.String) r6
            S4.l.b(r8)
            goto L5b
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            S4.l.b(r8)
            r5.f724l = r7
            java.lang.String r8 = r5.f725m
            boolean r8 = kotlin.jvm.internal.m.b(r8, r6)
            if (r8 == 0) goto L4a
            S4.v r6 = S4.v.f4429a
            return r6
        L4a:
            r5.f725m = r6
            F3.b r8 = F3.b.f1170a
            r0.f749m = r6
            r0.f750n = r7
            r0.f753q = r3
            java.lang.Object r8 = r8.c(r0)
            if (r8 != r1) goto L5b
            return r1
        L5b:
            java.util.Map r8 = (java.util.Map) r8
            java.util.Collection r8 = r8.values()
            java.util.Iterator r8 = r8.iterator()
        L65:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r8.next()
            F3.c r0 = (F3.c) r0
            F3.c$b r1 = new F3.c$b
            r1.<init>(r6)
            r0.c(r1)
            int[] r1 = E3.W.c.f737a
            int r2 = r7.ordinal()
            r1 = r1[r2]
            java.lang.String r2 = "Notified "
            if (r1 == r3) goto Laa
            r4 = 2
            if (r1 != r4) goto La4
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            F3.c$a r0 = r0.b()
            r1.append(r0)
            java.lang.String r0 = " of new fallback session "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
            goto Lc5
        La4:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        Laa:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            F3.c$a r0 = r0.b()
            r1.append(r0)
            java.lang.String r0 = " of new session "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        Lc5:
            java.lang.String r1 = "FirebaseSessions"
            android.util.Log.d(r1, r0)
            goto L65
        Lcb:
            S4.v r6 = S4.v.f4429a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.W.s(java.lang.String, E3.W$b, X4.e):java.lang.Object");
    }

    @Override // E3.V
    public boolean a() {
        return this.f722j;
    }

    @Override // E3.V
    public void b() {
        this.f722j = false;
        if (this.f721i == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f719g.c());
        AbstractC1767i.d(o5.L.a(this.f720h), null, null, new d(null), 3, null);
    }

    @Override // E3.V
    public void c() {
        this.f722j = true;
        if (this.f721i == null) {
            this.f723k = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        G gO = o();
        Log.d("FirebaseSessions", "App foregrounded on " + this.f719g.c());
        if (r(gO) || q(gO)) {
            AbstractC1767i.d(o5.L.a(this.f720h), null, null, new e(gO, null), 3, null);
        }
    }

    public final G o() {
        G g6 = this.f721i;
        if (g6 != null) {
            return g6;
        }
        kotlin.jvm.internal.m.t("localSessionData");
        return null;
    }

    public final void t(G g6) {
        kotlin.jvm.internal.m.f(g6, "<set-?>");
        this.f721i = g6;
    }
}
