package E3;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.AbstractC1767i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0301l {

    /* renamed from: c, reason: collision with root package name */
    public static final b f837c = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f838a;

    /* renamed from: b, reason: collision with root package name */
    private final H3.j f839b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: E3.l$a */
    static final class a extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        int f840m;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ T f842o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(T t6, X4.e eVar) {
            super(2, eVar);
            this.f842o = t6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(T t6, String str, com.google.firebase.m mVar) {
            Log.w("FirebaseSessions", "FirebaseApp instance deleted. Sessions library will stop collecting data.");
            t6.a();
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return C0301l.this.new a(this.f842o, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
        
            if (r6.f(r5) == r0) goto L25;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Y4.b.e()
                int r1 = r5.f840m
                java.lang.String r2 = "FirebaseSessions"
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                S4.l.b(r6)
                goto L62
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1c:
                S4.l.b(r6)
                goto L2e
            L20:
                S4.l.b(r6)
                F3.b r6 = F3.b.f1170a
                r5.f840m = r4
                java.lang.Object r6 = r6.c(r5)
                if (r6 != r0) goto L2e
                goto L61
            L2e:
                java.util.Map r6 = (java.util.Map) r6
                java.util.Collection r6 = r6.values()
                if (r6 == 0) goto L3d
                boolean r1 = r6.isEmpty()
                if (r1 == 0) goto L3d
                goto L8b
            L3d:
                java.util.Iterator r6 = r6.iterator()
            L41:
                boolean r1 = r6.hasNext()
                if (r1 == 0) goto L8b
                java.lang.Object r1 = r6.next()
                F3.c r1 = (F3.c) r1
                boolean r1 = r1.a()
                if (r1 == 0) goto L41
                E3.l r6 = E3.C0301l.this
                H3.j r6 = E3.C0301l.b(r6)
                r5.f840m = r3
                java.lang.Object r6 = r6.f(r5)
                if (r6 != r0) goto L62
            L61:
                return r0
            L62:
                E3.l r6 = E3.C0301l.this
                H3.j r6 = E3.C0301l.b(r6)
                boolean r6 = r6.c()
                if (r6 != 0) goto L78
                java.lang.String r6 = "Sessions SDK disabled. Not listening to lifecycle events."
                int r6 = android.util.Log.d(r2, r6)
                kotlin.coroutines.jvm.internal.b.b(r6)
                goto L94
            L78:
                E3.l r6 = E3.C0301l.this
                com.google.firebase.f r6 = E3.C0301l.a(r6)
                E3.T r0 = r5.f842o
                E3.k r1 = new E3.k
                r1.<init>()
                r6.h(r1)
                S4.v r6 = S4.v.f4429a
                goto L94
            L8b:
                java.lang.String r6 = "No Sessions subscribers. Not listening to lifecycle events."
                int r6 = android.util.Log.d(r2, r6)
                kotlin.coroutines.jvm.internal.b.b(r6)
            L94:
                S4.v r6 = S4.v.f4429a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: E3.C0301l.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((a) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: E3.l$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public C0301l(com.google.firebase.f firebaseApp, H3.j settings, X4.i backgroundDispatcher, T sessionsActivityLifecycleCallbacks) {
        kotlin.jvm.internal.m.f(firebaseApp, "firebaseApp");
        kotlin.jvm.internal.m.f(settings, "settings");
        kotlin.jvm.internal.m.f(backgroundDispatcher, "backgroundDispatcher");
        kotlin.jvm.internal.m.f(sessionsActivityLifecycleCallbacks, "sessionsActivityLifecycleCallbacks");
        this.f838a = firebaseApp;
        this.f839b = settings;
        Log.d("FirebaseSessions", "Initializing Firebase Sessions 3.0.4.");
        Context applicationContext = firebaseApp.m().getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(sessionsActivityLifecycleCallbacks);
            AbstractC1767i.d(o5.L.a(backgroundDispatcher), null, null, new a(sessionsActivityLifecycleCallbacks, null), 3, null);
            return;
        }
        Log.e("FirebaseSessions", "Failed to register lifecycle callbacks, unexpected context " + applicationContext.getClass() + '.');
    }
}
