package h3;

import B.i;
import C.f;
import C.g;
import S4.l;
import T4.AbstractC0390o;
import T4.E;
import X4.e;
import android.content.Context;
import android.os.Process;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import java.util.List;
import java.util.Map;
import k5.j;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.v;
import o5.AbstractC1765h;
import o5.K;
import r5.AbstractC1874e;
import r5.InterfaceC1872c;
import y.InterfaceC2072h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1521c {

    /* renamed from: f, reason: collision with root package name */
    static final /* synthetic */ j[] f15517f = {B.f(new v(C1521c.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* renamed from: a, reason: collision with root package name */
    private final Context f15518a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15519b;

    /* renamed from: c, reason: collision with root package name */
    private final ThreadLocal f15520c;

    /* renamed from: d, reason: collision with root package name */
    private final kotlin.properties.b f15521d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC2072h f15522e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h3.c$a */
    static final class a extends k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f15523m;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function1 f15525o;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: h3.c$a$a, reason: collision with other inner class name */
        static final class C0228a extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f15526m;

            /* renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f15527n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ Function1 f15528o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0228a(Function1 function1, e eVar) {
                super(2, eVar);
                this.f15528o = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final e create(Object obj, e eVar) {
                C0228a c0228a = new C0228a(this.f15528o, eVar);
                c0228a.f15527n = obj;
                return c0228a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C.c cVar, e eVar) {
                return ((C0228a) create(cVar, eVar)).invokeSuspend(S4.v.f4429a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Y4.b.e();
                if (this.f15526m != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
                this.f15528o.d((C.c) this.f15527n);
                return S4.v.f4429a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, e eVar) {
            super(2, eVar);
            this.f15525o = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final e create(Object obj, e eVar) {
            return C1521c.this.new a(this.f15525o, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f15523m;
            try {
                if (i6 == 0) {
                    l.b(obj);
                    if (m.b(C1521c.this.f15520c.get(), kotlin.coroutines.jvm.internal.b.a(true))) {
                        throw new IllegalStateException("Don't call JavaDataStorage.edit() from within an existing edit() callback.\nThis causes deadlocks, and is generally indicative of a code smell.\nInstead, either pass around the initial `MutablePreferences` instance, or don't do everything in a single callback. ");
                    }
                    C1521c.this.f15520c.set(kotlin.coroutines.jvm.internal.b.a(true));
                    InterfaceC2072h interfaceC2072h = C1521c.this.f15522e;
                    C0228a c0228a = new C0228a(this.f15525o, null);
                    this.f15523m = 1;
                    obj = C.j.a(interfaceC2072h, c0228a, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                }
                return (f) obj;
            } finally {
                C1521c.this.f15520c.set(kotlin.coroutines.jvm.internal.b.a(false));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, e eVar) {
            return ((a) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h3.c$b */
    static final class b extends k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f15529m;

        b(e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final e create(Object obj, e eVar) {
            return C1521c.this.new b(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Map mapA;
            Object objE = Y4.b.e();
            int i6 = this.f15529m;
            if (i6 == 0) {
                l.b(obj);
                InterfaceC1872c data = C1521c.this.f15522e.getData();
                this.f15529m = 1;
                obj = AbstractC1874e.l(data, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            f fVar = (f) obj;
            return (fVar == null || (mapA = fVar.a()) == null) ? E.g() : mapA;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, e eVar) {
            return ((b) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h3.c$c, reason: collision with other inner class name */
    static final class C0229c extends k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f15531m;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ f.a f15533o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ Object f15534p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0229c(f.a aVar, Object obj, e eVar) {
            super(2, eVar);
            this.f15533o = aVar;
            this.f15534p = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final e create(Object obj, e eVar) {
            return C1521c.this.new C0229c(this.f15533o, this.f15534p, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objB;
            Object objE = Y4.b.e();
            int i6 = this.f15531m;
            if (i6 == 0) {
                l.b(obj);
                InterfaceC1872c data = C1521c.this.f15522e.getData();
                this.f15531m = 1;
                obj = AbstractC1874e.l(data, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            f fVar = (f) obj;
            return (fVar == null || (objB = fVar.b(this.f15533o)) == null) ? this.f15534p : objB;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, e eVar) {
            return ((C0229c) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h3.c$d */
    static final class d extends k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f15535m;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ f.a f15537o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ Object f15538p;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: h3.c$d$a */
        static final class a extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f15539m;

            /* renamed from: n, reason: collision with root package name */
            /* synthetic */ Object f15540n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ f.a f15541o;

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ Object f15542p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(f.a aVar, Object obj, e eVar) {
                super(2, eVar);
                this.f15541o = aVar;
                this.f15542p = obj;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final e create(Object obj, e eVar) {
                a aVar = new a(this.f15541o, this.f15542p, eVar);
                aVar.f15540n = obj;
                return aVar;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(C.c cVar, e eVar) {
                return ((a) create(cVar, eVar)).invokeSuspend(S4.v.f4429a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Y4.b.e();
                if (this.f15539m != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
                ((C.c) this.f15540n).i(this.f15541o, this.f15542p);
                return S4.v.f4429a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(f.a aVar, Object obj, e eVar) {
            super(2, eVar);
            this.f15537o = aVar;
            this.f15538p = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final e create(Object obj, e eVar) {
            return C1521c.this.new d(this.f15537o, this.f15538p, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Y4.b.e();
            int i6 = this.f15535m;
            if (i6 != 0) {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
                return obj;
            }
            l.b(obj);
            InterfaceC2072h interfaceC2072h = C1521c.this.f15522e;
            a aVar = new a(this.f15537o, this.f15538p, null);
            this.f15535m = 1;
            Object objA = C.j.a(interfaceC2072h, aVar, this);
            return objA == objE ? objE : objA;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(K k6, e eVar) {
            return ((d) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    public C1521c(Context context, String name) {
        m.f(context, "context");
        m.f(name, "name");
        this.f15518a = context;
        this.f15519b = name;
        this.f15520c = new ThreadLocal();
        this.f15521d = B.a.b(name, new z.b(new Function1() { // from class: h3.a
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return C1521c.e(this.f15515m, (CorruptionException) obj);
            }
        }), new Function1() { // from class: h3.b
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return C1521c.f(this.f15516m, (Context) obj);
            }
        }, null, 8, null);
        this.f15522e = i(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f e(C1521c c1521c, CorruptionException ex) {
        m.f(ex, "ex");
        Log.w(B.b(C1521c.class).b(), "CorruptionException in " + c1521c.f15519b + " DataStore running in process " + Process.myPid(), ex);
        return g.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List f(C1521c c1521c, Context it) {
        m.f(it, "it");
        return AbstractC0390o.d(i.b(it, c1521c.f15519b, null, 4, null));
    }

    private final InterfaceC2072h i(Context context) {
        return (InterfaceC2072h) this.f15521d.getValue(context, f15517f[0]);
    }

    public final f g(Function1 transform) {
        m.f(transform, "transform");
        return (f) AbstractC1765h.b(null, new a(transform, null), 1, null);
    }

    public final Map h() {
        return (Map) AbstractC1765h.b(null, new b(null), 1, null);
    }

    public final Object j(f.a key, Object obj) {
        m.f(key, "key");
        return AbstractC1765h.b(null, new C0229c(key, obj, null), 1, null);
    }

    public final f k(f.a key, Object obj) {
        m.f(key, "key");
        return (f) AbstractC1765h.b(null, new d(key, obj, null), 1, null);
    }
}
