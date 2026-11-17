package y;

import android.os.FileObserver;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import g5.InterfaceC1490a;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.InterfaceC1752a0;
import r5.AbstractC1874e;
import r5.InterfaceC1872c;
import y.z;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class z extends FileObserver {

    /* renamed from: c, reason: collision with root package name */
    public static final a f18080c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final Object f18081d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private static final Map f18082e = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final String f18083a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f18084b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: y.z$a$a, reason: collision with other inner class name */
        static final class C0277a extends kotlin.coroutines.jvm.internal.k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            Object f18085m;

            /* renamed from: n, reason: collision with root package name */
            int f18086n;

            /* renamed from: o, reason: collision with root package name */
            private /* synthetic */ Object f18087o;

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ File f18088p;

            /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
            /* renamed from: y.z$a$a$a, reason: collision with other inner class name */
            static final class C0278a extends kotlin.jvm.internal.n implements InterfaceC1490a {

                /* renamed from: n, reason: collision with root package name */
                final /* synthetic */ InterfaceC1752a0 f18089n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0278a(InterfaceC1752a0 interfaceC1752a0) {
                    super(0);
                    this.f18089n = interfaceC1752a0;
                }

                public final void b() {
                    this.f18089n.dispose();
                }

                @Override // g5.InterfaceC1490a
                public /* bridge */ /* synthetic */ Object invoke() {
                    b();
                    return S4.v.f4429a;
                }
            }

            /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
            /* renamed from: y.z$a$a$b */
            static final class b extends kotlin.jvm.internal.n implements Function1 {

                /* renamed from: n, reason: collision with root package name */
                final /* synthetic */ File f18090n;

                /* renamed from: o, reason: collision with root package name */
                final /* synthetic */ q5.t f18091o;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(File file, q5.t tVar) {
                    super(1);
                    this.f18090n = file;
                    this.f18091o = tVar;
                }

                public final void b(String str) {
                    if (kotlin.jvm.internal.m.b(str, this.f18090n.getName())) {
                        q5.n.b(this.f18091o, S4.v.f4429a);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object d(Object obj) {
                    b((String) obj);
                    return S4.v.f4429a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0277a(File file, X4.e eVar) {
                super(2, eVar);
                this.f18088p = file;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                C0277a c0277a = new C0277a(this.f18088p, eVar);
                c0277a.f18087o = obj;
                return c0277a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(q5.t tVar, X4.e eVar) {
                return ((C0277a) create(tVar, eVar)).invokeSuspend(S4.v.f4429a);
            }

            /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
            
                if (q5.r.a(r3, r7, r6) == r0) goto L16;
             */
            @Override // kotlin.coroutines.jvm.internal.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = Y4.b.e()
                    int r1 = r6.f18086n
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L26
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    S4.l.b(r7)
                    goto L66
                L12:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L1a:
                    java.lang.Object r1 = r6.f18085m
                    o5.a0 r1 = (o5.InterfaceC1752a0) r1
                    java.lang.Object r3 = r6.f18087o
                    q5.t r3 = (q5.t) r3
                    S4.l.b(r7)
                    goto L53
                L26:
                    S4.l.b(r7)
                    java.lang.Object r7 = r6.f18087o
                    q5.t r7 = (q5.t) r7
                    y.z$a$a$b r1 = new y.z$a$a$b
                    java.io.File r4 = r6.f18088p
                    r1.<init>(r4, r7)
                    y.z$a r4 = y.z.f18080c
                    java.io.File r5 = r6.f18088p
                    java.io.File r5 = r5.getParentFile()
                    kotlin.jvm.internal.m.c(r5)
                    o5.a0 r1 = y.z.a.b(r4, r5, r1)
                    S4.v r4 = S4.v.f4429a
                    r6.f18087o = r7
                    r6.f18085m = r1
                    r6.f18086n = r3
                    java.lang.Object r3 = r7.a(r4, r6)
                    if (r3 != r0) goto L52
                    goto L65
                L52:
                    r3 = r7
                L53:
                    y.z$a$a$a r7 = new y.z$a$a$a
                    r7.<init>(r1)
                    r1 = 0
                    r6.f18087o = r1
                    r6.f18085m = r1
                    r6.f18086n = r2
                    java.lang.Object r7 = q5.r.a(r3, r7, r6)
                    if (r7 != r0) goto L66
                L65:
                    return r0
                L66:
                    S4.v r7 = S4.v.f4429a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: y.z.a.C0277a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InterfaceC1752a0 d(File file, final Function1 function1) {
            final String key = file.getCanonicalFile().getPath();
            synchronized (z.f18081d) {
                try {
                    Map mapC = z.f18080c.c();
                    kotlin.jvm.internal.m.e(key, "key");
                    Object zVar = mapC.get(key);
                    if (zVar == null) {
                        zVar = new z(key, null);
                        mapC.put(key, zVar);
                    }
                    z zVar2 = (z) zVar;
                    zVar2.f18084b.add(function1);
                    if (zVar2.f18084b.size() == 1) {
                        zVar2.startWatching();
                    }
                    S4.v vVar = S4.v.f4429a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new InterfaceC1752a0() { // from class: y.y
                @Override // o5.InterfaceC1752a0
                public final void dispose() {
                    z.a.f(key, function1);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(String str, Function1 observer) {
            kotlin.jvm.internal.m.f(observer, "$observer");
            synchronized (z.f18081d) {
                try {
                    a aVar = z.f18080c;
                    z zVar = (z) aVar.c().get(str);
                    if (zVar != null) {
                        zVar.f18084b.remove(observer);
                        if (zVar.f18084b.isEmpty()) {
                            aVar.c().remove(str);
                            zVar.stopWatching();
                        }
                    }
                    S4.v vVar = S4.v.f4429a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final Map c() {
            return z.f18082e;
        }

        public final InterfaceC1872c e(File file) {
            kotlin.jvm.internal.m.f(file, "file");
            return AbstractC1874e.e(new C0277a(file, null));
        }

        private a() {
        }
    }

    public /* synthetic */ z(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @Override // android.os.FileObserver
    public void onEvent(int i6, String str) {
        Iterator it = this.f18084b.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).d(str);
        }
    }

    private z(String str) {
        super(str, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        this.f18083a = str;
        this.f18084b = new CopyOnWriteArrayList();
    }
}
