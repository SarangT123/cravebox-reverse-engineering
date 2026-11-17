package H3;

import E3.Z;
import S4.v;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C1646a;
import o5.AbstractC1765h;
import o5.AbstractC1767i;
import o5.K;
import o5.L;
import r5.AbstractC1874e;
import r5.InterfaceC1872c;
import r5.InterfaceC1873d;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m implements l {

    /* renamed from: a, reason: collision with root package name */
    private final X4.i f1905a;

    /* renamed from: b, reason: collision with root package name */
    private final Z f1906b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC2072h f1907c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicReference f1908d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f1909m;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H3.m$a$a, reason: collision with other inner class name */
        /* synthetic */ class C0041a implements InterfaceC1873d, kotlin.jvm.internal.h {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ AtomicReference f1911m;

            C0041a(AtomicReference atomicReference) {
                this.f1911m = atomicReference;
            }

            @Override // r5.InterfaceC1873d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object f(h hVar, X4.e eVar) {
                Object objH = a.h(this.f1911m, hVar, eVar);
                return objH == Y4.b.e() ? objH : v.f4429a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC1873d) && (obj instanceof kotlin.jvm.internal.h)) {
                    return kotlin.jvm.internal.m.b(getFunctionDelegate(), ((kotlin.jvm.internal.h) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.h
            public final S4.c getFunctionDelegate() {
                return new C1646a(2, this.f1911m, AtomicReference.class, "set", "set(Ljava/lang/Object;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        a(X4.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ Object h(AtomicReference atomicReference, h hVar, X4.e eVar) {
            atomicReference.set(hVar);
            return v.f4429a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return m.this.new a(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f1909m;
            if (i6 == 0) {
                S4.l.b(obj);
                InterfaceC1872c data = m.this.f1907c.getData();
                C0041a c0041a = new C0041a(m.this.f1908d);
                this.f1909m = 1;
                if (data.c(c0041a, this) == objE) {
                    return objE;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S4.l.b(obj);
            }
            return v.f4429a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, X4.e eVar) {
            return ((a) create(k6, eVar)).invokeSuspend(v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f1912m;

        b(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return m.this.new b(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f1912m;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                S4.l.b(obj);
                return obj;
            }
            S4.l.b(obj);
            InterfaceC1872c data = m.this.f1907c.getData();
            this.f1912m = 1;
            Object objK = AbstractC1874e.k(data, this);
            return objK == objE ? objE : objK;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, X4.e eVar) {
            return ((b) create(k6, eVar)).invokeSuspend(v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        /* synthetic */ Object f1914m;

        /* renamed from: o, reason: collision with root package name */
        int f1916o;

        c(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1914m = obj;
            this.f1916o |= androidx.customview.widget.a.INVALID_ID;
            return m.this.b(null, this);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class d extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f1917m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ h f1918n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(h hVar, X4.e eVar) {
            super(2, eVar);
            this.f1918n = hVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return new d(this.f1918n, eVar);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(h hVar, X4.e eVar) {
            return ((d) create(hVar, eVar)).invokeSuspend(v.f4429a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Y4.b.e();
            if (this.f1917m != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            S4.l.b(obj);
            return this.f1918n;
        }
    }

    public m(X4.i backgroundDispatcher, Z timeProvider, InterfaceC2072h sessionConfigsDataStore) {
        kotlin.jvm.internal.m.f(backgroundDispatcher, "backgroundDispatcher");
        kotlin.jvm.internal.m.f(timeProvider, "timeProvider");
        kotlin.jvm.internal.m.f(sessionConfigsDataStore, "sessionConfigsDataStore");
        this.f1905a = backgroundDispatcher;
        this.f1906b = timeProvider;
        this.f1907c = sessionConfigsDataStore;
        this.f1908d = new AtomicReference();
        AbstractC1767i.d(L.a(backgroundDispatcher), null, null, new a(null), 3, null);
    }

    private final h h() {
        if (this.f1908d.get() == null) {
            com.facebook.jni.a.a(this.f1908d, null, AbstractC1765h.b(null, new b(null), 1, null));
        }
        Object obj = this.f1908d.get();
        kotlin.jvm.internal.m.e(obj, "get(...)");
        return (h) obj;
    }

    @Override // H3.l
    public Double a() {
        return h().c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // H3.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(H3.h r6, X4.e r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof H3.m.c
            if (r0 == 0) goto L13
            r0 = r7
            H3.m$c r0 = (H3.m.c) r0
            int r1 = r0.f1916o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1916o = r1
            goto L18
        L13:
            H3.m$c r0 = new H3.m$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f1914m
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f1916o
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            S4.l.b(r7)     // Catch: java.io.IOException -> L29
            goto L5d
        L29:
            r6 = move-exception
            goto L47
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            S4.l.b(r7)
            y.h r7 = r5.f1907c     // Catch: java.io.IOException -> L29
            H3.m$d r2 = new H3.m$d     // Catch: java.io.IOException -> L29
            r4 = 0
            r2.<init>(r6, r4)     // Catch: java.io.IOException -> L29
            r0.f1916o = r3     // Catch: java.io.IOException -> L29
            java.lang.Object r6 = r7.a(r2, r0)     // Catch: java.io.IOException -> L29
            if (r6 != r1) goto L5d
            return r1
        L47:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Failed to update config values: "
            r7.append(r0)
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.lang.String r7 = "FirebaseSessions"
            android.util.Log.w(r7, r6)
        L5d:
            S4.v r6 = S4.v.f4429a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: H3.m.b(H3.h, X4.e):java.lang.Object");
    }

    @Override // H3.l
    public Integer c() {
        return h().d();
    }

    @Override // H3.l
    public boolean d() {
        Long lB = h().b();
        Integer numA = h().a();
        return lB == null || numA == null || this.f1906b.a().a() - lB.longValue() >= ((long) numA.intValue());
    }

    @Override // H3.l
    public Boolean e() {
        return h().e();
    }
}
