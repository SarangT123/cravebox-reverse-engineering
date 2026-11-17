package F3;

import F3.c;
import X4.e;
import android.util.Log;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import x5.InterfaceC2056a;
import x5.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f1170a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f1171b = Collections.synchronizedMap(new LinkedHashMap());

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final InterfaceC2056a f1172a;

        /* renamed from: b, reason: collision with root package name */
        private c f1173b;

        public a(InterfaceC2056a mutex, c cVar) {
            m.f(mutex, "mutex");
            this.f1172a = mutex;
            this.f1173b = cVar;
        }

        public final InterfaceC2056a a() {
            return this.f1172a;
        }

        public final c b() {
            return this.f1173b;
        }

        public final void c(c cVar) {
            this.f1173b = cVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m.b(this.f1172a, aVar.f1172a) && m.b(this.f1173b, aVar.f1173b);
        }

        public int hashCode() {
            int iHashCode = this.f1172a.hashCode() * 31;
            c cVar = this.f1173b;
            return iHashCode + (cVar == null ? 0 : cVar.hashCode());
        }

        public String toString() {
            return "Dependency(mutex=" + this.f1172a + ", subscriber=" + this.f1173b + ')';
        }

        public /* synthetic */ a(InterfaceC2056a interfaceC2056a, c cVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC2056a, (i6 & 2) != 0 ? null : cVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: F3.b$b, reason: collision with other inner class name */
    static final class C0025b extends d {

        /* renamed from: m, reason: collision with root package name */
        Object f1174m;

        /* renamed from: n, reason: collision with root package name */
        Object f1175n;

        /* renamed from: o, reason: collision with root package name */
        Object f1176o;

        /* renamed from: p, reason: collision with root package name */
        Object f1177p;

        /* renamed from: q, reason: collision with root package name */
        Object f1178q;

        /* renamed from: r, reason: collision with root package name */
        Object f1179r;

        /* renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f1180s;

        /* renamed from: u, reason: collision with root package name */
        int f1182u;

        C0025b(e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1180s = obj;
            this.f1182u |= androidx.customview.widget.a.INVALID_ID;
            return b.this.c(this);
        }
    }

    private b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(c.a subscriberName) {
        m.f(subscriberName, "subscriberName");
        Map dependencies = f1171b;
        if (dependencies.containsKey(subscriberName)) {
            Log.d("FirebaseSessions", "Dependency " + subscriberName + " already added.");
            return;
        }
        m.e(dependencies, "dependencies");
        dependencies.put(subscriberName, new a(g.a(true), null, 2, 0 == true ? 1 : 0));
        Log.d("FirebaseSessions", "Dependency to " + subscriberName + " added.");
    }

    private final a b(c.a aVar) {
        Map dependencies = f1171b;
        m.e(dependencies, "dependencies");
        Object obj = dependencies.get(aVar);
        if (obj != null) {
            m.e(obj, "getOrElse(...)");
            return (a) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + aVar + ". Dependencies should be added at class load time.");
    }

    public static final void e(c subscriber) {
        m.f(subscriber, "subscriber");
        c.a aVarB = subscriber.b();
        a aVarB2 = f1170a.b(aVarB);
        if (aVarB2.b() != null) {
            Log.d("FirebaseSessions", "Subscriber " + aVarB + " already registered.");
            return;
        }
        aVarB2.c(subscriber);
        Log.d("FirebaseSessions", "Subscriber " + aVarB + " registered.");
        InterfaceC2056a.C0267a.b(aVarB2.a(), null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x009f -> B:27:0x00a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(X4.e r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof F3.b.C0025b
            if (r0 == 0) goto L13
            r0 = r11
            F3.b$b r0 = (F3.b.C0025b) r0
            int r1 = r0.f1182u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1182u = r1
            goto L18
        L13:
            F3.b$b r0 = new F3.b$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f1180s
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f1182u
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            if (r2 != r3) goto L40
            java.lang.Object r2 = r0.f1179r
            java.lang.Object r5 = r0.f1178q
            java.util.Map r5 = (java.util.Map) r5
            java.lang.Object r6 = r0.f1177p
            x5.a r6 = (x5.InterfaceC2056a) r6
            java.lang.Object r7 = r0.f1176o
            F3.c$a r7 = (F3.c.a) r7
            java.lang.Object r8 = r0.f1175n
            java.util.Iterator r8 = (java.util.Iterator) r8
            java.lang.Object r9 = r0.f1174m
            java.util.Map r9 = (java.util.Map) r9
            S4.l.b(r11)
            goto La0
        L40:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L48:
            S4.l.b(r11)
            java.util.Map r11 = F3.b.f1171b
            java.lang.String r2 = "dependencies"
            kotlin.jvm.internal.m.e(r11, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r5 = r11.size()
            int r5 = T4.E.d(r5)
            r2.<init>(r5)
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
            r8 = r11
            r5 = r2
        L69:
            boolean r11 = r8.hasNext()
            if (r11 == 0) goto Lb3
            java.lang.Object r11 = r8.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r6 = r11.getKey()
            r7 = r6
            F3.c$a r7 = (F3.c.a) r7
            java.lang.Object r11 = r11.getValue()
            F3.b$a r11 = (F3.b.a) r11
            x5.a r6 = r11.a()
            r0.f1174m = r5
            r0.f1175n = r8
            r0.f1176o = r7
            r0.f1177p = r6
            r0.f1178q = r5
            r0.f1179r = r2
            r0.f1182u = r3
            java.lang.Object r11 = r6.a(r4, r0)
            if (r11 != r1) goto L9f
            return r1
        L9f:
            r9 = r5
        La0:
            F3.b r11 = F3.b.f1170a     // Catch: java.lang.Throwable -> Lae
            F3.c r11 = r11.d(r7)     // Catch: java.lang.Throwable -> Lae
            r6.d(r4)
            r5.put(r2, r11)
            r5 = r9
            goto L69
        Lae:
            r11 = move-exception
            r6.d(r4)
            throw r11
        Lb3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: F3.b.c(X4.e):java.lang.Object");
    }

    public final c d(c.a subscriberName) {
        m.f(subscriberName, "subscriberName");
        c cVarB = b(subscriberName).b();
        if (cVarB != null) {
            return cVarB;
        }
        throw new IllegalStateException("Subscriber " + subscriberName + " has not been registered.");
    }
}
