package Z0;

import Z0.C0447k;
import g5.InterfaceC1490a;
import h1.C1501E;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import q0.C1821g;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z0.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0447k implements InterfaceC1828n {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0453q f5761a;

    /* renamed from: b, reason: collision with root package name */
    private final C1501E f5762b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC0452p f5763c;

    /* renamed from: d, reason: collision with root package name */
    private final X0.t f5764d;

    /* renamed from: e, reason: collision with root package name */
    private final int f5765e;

    /* renamed from: f, reason: collision with root package name */
    private final l0.d f5766f;

    /* renamed from: g, reason: collision with root package name */
    private final l0.d f5767g;

    /* renamed from: h, reason: collision with root package name */
    private final Map f5768h;

    /* renamed from: i, reason: collision with root package name */
    private final Lazy f5769i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z0.k$a */
    public static final class a implements InterfaceC0439c {

        /* renamed from: a, reason: collision with root package name */
        private final Lazy f5770a;

        /* renamed from: b, reason: collision with root package name */
        private final Lazy f5771b;

        /* renamed from: c, reason: collision with root package name */
        private final Lazy f5772c;

        /* renamed from: d, reason: collision with root package name */
        private final Lazy f5773d;

        /* renamed from: e, reason: collision with root package name */
        private final Lazy f5774e;

        /* renamed from: f, reason: collision with root package name */
        private final Lazy f5775f;

        a(final C0447k c0447k) {
            S4.i iVar = S4.i.f4410m;
            this.f5770a = S4.f.a(iVar, new InterfaceC1490a() { // from class: Z0.e
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return C0447k.a.p(c0447k);
                }
            });
            this.f5771b = S4.f.a(iVar, new InterfaceC1490a() { // from class: Z0.f
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return C0447k.a.o(this.f5752m, c0447k);
                }
            });
            this.f5772c = S4.f.a(iVar, new InterfaceC1490a() { // from class: Z0.g
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return C0447k.a.r(c0447k);
                }
            });
            this.f5773d = S4.f.a(iVar, new InterfaceC1490a() { // from class: Z0.h
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return C0447k.a.q(this.f5755m, c0447k);
                }
            });
            this.f5774e = S4.f.a(iVar, new InterfaceC1490a() { // from class: Z0.i
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return C0447k.a.k(c0447k, this);
                }
            });
            this.f5775f = S4.f.a(iVar, new InterfaceC1490a() { // from class: Z0.j
                @Override // g5.InterfaceC1490a
                public final Object invoke() {
                    return C0447k.a.j(this.f5759m, c0447k);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final C1821g j(a this$0, C0447k this$1) {
            kotlin.jvm.internal.m.f(this$0, "this$0");
            kotlin.jvm.internal.m.f(this$1, "this$1");
            Map mapL = this$0.l();
            LinkedHashMap linkedHashMap = new LinkedHashMap(T4.E.d(mapL.size()));
            for (Map.Entry entry : mapL.entrySet()) {
                Object key = entry.getKey();
                l0.k kVar = (l0.k) entry.getValue();
                t0.h hVarG = this$1.f5762b.g(this$1.f5765e);
                kotlin.jvm.internal.m.e(hVarG, "getPooledByteBufferFactory(...)");
                t0.k kVarH = this$1.f5762b.h();
                kotlin.jvm.internal.m.e(kVarH, "getPooledByteStreams(...)");
                Executor executorE = this$1.f5763c.e();
                kotlin.jvm.internal.m.e(executorE, "forLocalStorageRead(...)");
                Executor executorD = this$1.f5763c.d();
                kotlin.jvm.internal.m.e(executorD, "forLocalStorageWrite(...)");
                linkedHashMap.put(key, new X0.j(kVar, hVarG, kVarH, executorE, executorD, this$1.f5764d));
            }
            return C1821g.a(linkedHashMap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Map k(C0447k this$0, a this$1) {
            kotlin.jvm.internal.m.f(this$0, "this$0");
            kotlin.jvm.internal.m.f(this$1, "this$1");
            Map map = this$0.f5768h;
            if (map == null) {
                return T4.E.g();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(T4.E.d(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), this$0.f5761a.a((l0.d) entry.getValue()));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final X0.j o(a this$0, C0447k this$1) {
            kotlin.jvm.internal.m.f(this$0, "this$0");
            kotlin.jvm.internal.m.f(this$1, "this$1");
            l0.k kVarM = this$0.m();
            t0.h hVarG = this$1.f5762b.g(this$1.f5765e);
            kotlin.jvm.internal.m.e(hVarG, "getPooledByteBufferFactory(...)");
            t0.k kVarH = this$1.f5762b.h();
            kotlin.jvm.internal.m.e(kVarH, "getPooledByteStreams(...)");
            Executor executorE = this$1.f5763c.e();
            kotlin.jvm.internal.m.e(executorE, "forLocalStorageRead(...)");
            Executor executorD = this$1.f5763c.d();
            kotlin.jvm.internal.m.e(executorD, "forLocalStorageWrite(...)");
            return new X0.j(kVarM, hVarG, kVarH, executorE, executorD, this$1.f5764d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l0.k p(C0447k this$0) {
            kotlin.jvm.internal.m.f(this$0, "this$0");
            return this$0.f5761a.a(this$0.f5766f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final X0.j q(a this$0, C0447k this$1) {
            kotlin.jvm.internal.m.f(this$0, "this$0");
            kotlin.jvm.internal.m.f(this$1, "this$1");
            l0.k kVarN = this$0.n();
            t0.h hVarG = this$1.f5762b.g(this$1.f5765e);
            kotlin.jvm.internal.m.e(hVarG, "getPooledByteBufferFactory(...)");
            t0.k kVarH = this$1.f5762b.h();
            kotlin.jvm.internal.m.e(kVarH, "getPooledByteStreams(...)");
            Executor executorE = this$1.f5763c.e();
            kotlin.jvm.internal.m.e(executorE, "forLocalStorageRead(...)");
            Executor executorD = this$1.f5763c.d();
            kotlin.jvm.internal.m.e(executorD, "forLocalStorageWrite(...)");
            return new X0.j(kVarN, hVarG, kVarH, executorE, executorD, this$1.f5764d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final l0.k r(C0447k this$0) {
            kotlin.jvm.internal.m.f(this$0, "this$0");
            return this$0.f5761a.a(this$0.f5767g);
        }

        @Override // Z0.InterfaceC0439c
        public C1821g a() {
            Object value = this.f5775f.getValue();
            kotlin.jvm.internal.m.e(value, "getValue(...)");
            return (C1821g) value;
        }

        @Override // Z0.InterfaceC0439c
        public X0.j b() {
            return (X0.j) this.f5773d.getValue();
        }

        @Override // Z0.InterfaceC0439c
        public X0.j c() {
            return (X0.j) this.f5771b.getValue();
        }

        public Map l() {
            return (Map) this.f5774e.getValue();
        }

        public l0.k m() {
            return (l0.k) this.f5770a.getValue();
        }

        public l0.k n() {
            return (l0.k) this.f5772c.getValue();
        }
    }

    public C0447k(InterfaceC0453q fileCacheFactory, C1501E poolFactory, InterfaceC0452p executorSupplier, X0.t imageCacheStatsTracker, int i6, l0.d mainDiskCacheConfig, l0.d smallImageDiskCacheConfig, Map map) {
        kotlin.jvm.internal.m.f(fileCacheFactory, "fileCacheFactory");
        kotlin.jvm.internal.m.f(poolFactory, "poolFactory");
        kotlin.jvm.internal.m.f(executorSupplier, "executorSupplier");
        kotlin.jvm.internal.m.f(imageCacheStatsTracker, "imageCacheStatsTracker");
        kotlin.jvm.internal.m.f(mainDiskCacheConfig, "mainDiskCacheConfig");
        kotlin.jvm.internal.m.f(smallImageDiskCacheConfig, "smallImageDiskCacheConfig");
        this.f5761a = fileCacheFactory;
        this.f5762b = poolFactory;
        this.f5763c = executorSupplier;
        this.f5764d = imageCacheStatsTracker;
        this.f5765e = i6;
        this.f5766f = mainDiskCacheConfig;
        this.f5767g = smallImageDiskCacheConfig;
        this.f5768h = map;
        this.f5769i = S4.f.a(S4.i.f4410m, new InterfaceC1490a() { // from class: Z0.d
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return C0447k.j(this.f5750m);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a j(C0447k this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        return new a(this$0);
    }

    private final InterfaceC0439c l() {
        return (InterfaceC0439c) this.f5769i.getValue();
    }

    @Override // q0.InterfaceC1828n
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public InterfaceC0439c get() {
        return l();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0447k(InterfaceC0453q fileCacheFactory, InterfaceC0457v config) {
        this(fileCacheFactory, config.a(), config.H(), config.s(), config.c(), config.i(), config.r(), config.q());
        kotlin.jvm.internal.m.f(fileCacheFactory, "fileCacheFactory");
        kotlin.jvm.internal.m.f(config, "config");
    }
}
