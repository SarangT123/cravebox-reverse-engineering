package y;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2071g {

    /* renamed from: a, reason: collision with root package name */
    public static final a f17823a = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.g$a */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: y.g$a$a, reason: collision with other inner class name */
        static final class C0269a extends kotlin.coroutines.jvm.internal.k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f17824m;

            /* renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f17825n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ List f17826o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0269a(List list, X4.e eVar) {
                super(2, eVar);
                this.f17826o = list;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                C0269a c0269a = new C0269a(this.f17826o, eVar);
                c0269a.f17825n = obj;
                return c0269a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r rVar, X4.e eVar) {
                return ((C0269a) create(rVar, eVar)).invokeSuspend(S4.v.f4429a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f17824m;
                if (i6 == 0) {
                    S4.l.b(obj);
                    r rVar = (r) this.f17825n;
                    a aVar = AbstractC2071g.f17823a;
                    List list = this.f17826o;
                    this.f17824m = 1;
                    if (aVar.c(list, rVar, this) == objE) {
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
        /* renamed from: y.g$a$b */
        static final class b extends kotlin.coroutines.jvm.internal.d {

            /* renamed from: m, reason: collision with root package name */
            Object f17827m;

            /* renamed from: n, reason: collision with root package name */
            Object f17828n;

            /* renamed from: o, reason: collision with root package name */
            /* synthetic */ Object f17829o;

            /* renamed from: q, reason: collision with root package name */
            int f17831q;

            b(X4.e eVar) {
                super(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                this.f17829o = obj;
                this.f17831q |= androidx.customview.widget.a.INVALID_ID;
                return a.this.c(null, null, this);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: y.g$a$c */
        static final class c extends kotlin.coroutines.jvm.internal.k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            Object f17832m;

            /* renamed from: n, reason: collision with root package name */
            Object f17833n;

            /* renamed from: o, reason: collision with root package name */
            Object f17834o;

            /* renamed from: p, reason: collision with root package name */
            int f17835p;

            /* renamed from: q, reason: collision with root package name */
            /* synthetic */ Object f17836q;

            /* renamed from: r, reason: collision with root package name */
            final /* synthetic */ List f17837r;

            /* renamed from: s, reason: collision with root package name */
            final /* synthetic */ List f17838s;

            /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
            /* renamed from: y.g$a$c$a, reason: collision with other inner class name */
            static final class C0270a extends kotlin.coroutines.jvm.internal.k implements Function1 {

                /* renamed from: m, reason: collision with root package name */
                int f17839m;

                /* renamed from: n, reason: collision with root package name */
                final /* synthetic */ InterfaceC2070f f17840n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0270a(InterfaceC2070f interfaceC2070f, X4.e eVar) {
                    super(1, eVar);
                    this.f17840n = interfaceC2070f;
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final X4.e create(X4.e eVar) {
                    return new C0270a(this.f17840n, eVar);
                }

                @Override // kotlin.jvm.functions.Function1
                /* renamed from: g, reason: merged with bridge method [inline-methods] */
                public final Object d(X4.e eVar) {
                    return ((C0270a) create(eVar)).invokeSuspend(S4.v.f4429a);
                }

                @Override // kotlin.coroutines.jvm.internal.a
                public final Object invokeSuspend(Object obj) {
                    Object objE = Y4.b.e();
                    int i6 = this.f17839m;
                    if (i6 == 0) {
                        S4.l.b(obj);
                        InterfaceC2070f interfaceC2070f = this.f17840n;
                        this.f17839m = 1;
                        if (interfaceC2070f.a(this) == objE) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(List list, List list2, X4.e eVar) {
                super(2, eVar);
                this.f17837r = list;
                this.f17838s = list2;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                c cVar = new c(this.f17837r, this.f17838s, eVar);
                cVar.f17836q = obj;
                return cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Object obj, X4.e eVar) {
                return ((c) create(obj, eVar)).invokeSuspend(S4.v.f4429a);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x008c A[RETURN] */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = Y4.b.e()
                    int r1 = r9.f17835p
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f17832m
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f17836q
                    java.util.List r4 = (java.util.List) r4
                    S4.l.b(r10)
                    goto L44
                L1a:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r0)
                    throw r10
                L22:
                    java.lang.Object r1 = r9.f17834o
                    java.lang.Object r4 = r9.f17833n
                    y.f r4 = (y.InterfaceC2070f) r4
                    java.lang.Object r5 = r9.f17832m
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f17836q
                    java.util.List r6 = (java.util.List) r6
                    S4.l.b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L66
                L37:
                    S4.l.b(r10)
                    java.lang.Object r10 = r9.f17836q
                    java.util.List r1 = r9.f17837r
                    java.util.List r4 = r9.f17838s
                    java.util.Iterator r1 = r1.iterator()
                L44:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8c
                    java.lang.Object r5 = r1.next()
                    y.f r5 = (y.InterfaceC2070f) r5
                    r9.f17836q = r4
                    r9.f17832m = r1
                    r9.f17833n = r5
                    r9.f17834o = r10
                    r9.f17835p = r3
                    java.lang.Object r6 = r5.c(r10, r9)
                    if (r6 != r0) goto L61
                    goto L87
                L61:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L66:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8a
                    y.g$a$c$a r10 = new y.g$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f17836q = r4
                    r9.f17832m = r5
                    r9.f17833n = r7
                    r9.f17834o = r7
                    r9.f17835p = r2
                    java.lang.Object r10 = r6.b(r1, r9)
                    if (r10 != r0) goto L88
                L87:
                    return r0
                L88:
                    r1 = r5
                    goto L44
                L8a:
                    r10 = r1
                    goto L88
                L8c:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: y.AbstractC2071g.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0098  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x009b  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object c(java.util.List r7, y.r r8, X4.e r9) throws java.lang.Throwable {
            /*
                r6 = this;
                boolean r0 = r9 instanceof y.AbstractC2071g.a.b
                if (r0 == 0) goto L13
                r0 = r9
                y.g$a$b r0 = (y.AbstractC2071g.a.b) r0
                int r1 = r0.f17831q
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f17831q = r1
                goto L18
            L13:
                y.g$a$b r0 = new y.g$a$b
                r0.<init>(r9)
            L18:
                java.lang.Object r9 = r0.f17829o
                java.lang.Object r1 = Y4.b.e()
                int r2 = r0.f17831q
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L46
                if (r2 == r4) goto L3e
                if (r2 != r3) goto L36
                java.lang.Object r7 = r0.f17828n
                java.util.Iterator r7 = (java.util.Iterator) r7
                java.lang.Object r8 = r0.f17827m
                kotlin.jvm.internal.A r8 = (kotlin.jvm.internal.A) r8
                S4.l.b(r9)     // Catch: java.lang.Throwable -> L34
                goto L69
            L34:
                r9 = move-exception
                goto L82
            L36:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L3e:
                java.lang.Object r7 = r0.f17827m
                java.util.List r7 = (java.util.List) r7
                S4.l.b(r9)
                goto L60
            L46:
                S4.l.b(r9)
                java.util.ArrayList r9 = new java.util.ArrayList
                r9.<init>()
                y.g$a$c r2 = new y.g$a$c
                r5 = 0
                r2.<init>(r7, r9, r5)
                r0.f17827m = r9
                r0.f17831q = r4
                java.lang.Object r7 = r8.a(r2, r0)
                if (r7 != r1) goto L5f
                goto L81
            L5f:
                r7 = r9
            L60:
                kotlin.jvm.internal.A r8 = new kotlin.jvm.internal.A
                r8.<init>()
                java.util.Iterator r7 = r7.iterator()
            L69:
                boolean r9 = r7.hasNext()
                if (r9 == 0) goto L92
                java.lang.Object r9 = r7.next()
                kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                r0.f17827m = r8     // Catch: java.lang.Throwable -> L34
                r0.f17828n = r7     // Catch: java.lang.Throwable -> L34
                r0.f17831q = r3     // Catch: java.lang.Throwable -> L34
                java.lang.Object r9 = r9.d(r0)     // Catch: java.lang.Throwable -> L34
                if (r9 != r1) goto L69
            L81:
                return r1
            L82:
                java.lang.Object r2 = r8.f16152m
                if (r2 != 0) goto L89
                r8.f16152m = r9
                goto L69
            L89:
                kotlin.jvm.internal.m.c(r2)
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                S4.a.a(r2, r9)
                goto L69
            L92:
                java.lang.Object r7 = r8.f16152m
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                if (r7 != 0) goto L9b
                S4.v r7 = S4.v.f4429a
                return r7
            L9b:
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: y.AbstractC2071g.a.c(java.util.List, y.r, X4.e):java.lang.Object");
        }

        public final Function2 b(List migrations) {
            kotlin.jvm.internal.m.f(migrations, "migrations");
            return new C0269a(migrations, null);
        }

        private a() {
        }
    }
}
