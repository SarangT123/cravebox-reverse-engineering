package E3;

import android.util.Log;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.AbstractC1767i;
import s3.InterfaceC1894e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class N implements M {

    /* renamed from: f, reason: collision with root package name */
    public static final a f673f = new a(null);

    /* renamed from: g, reason: collision with root package name */
    private static final double f674g = Math.random();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f675a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1894e f676b;

    /* renamed from: c, reason: collision with root package name */
    private final H3.j f677c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC0297h f678d;

    /* renamed from: e, reason: collision with root package name */
    private final X4.i f679e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        Object f680m;

        /* renamed from: n, reason: collision with root package name */
        Object f681n;

        /* renamed from: o, reason: collision with root package name */
        Object f682o;

        /* renamed from: p, reason: collision with root package name */
        Object f683p;

        /* renamed from: q, reason: collision with root package name */
        Object f684q;

        /* renamed from: r, reason: collision with root package name */
        Object f685r;

        /* renamed from: s, reason: collision with root package name */
        int f686s;

        /* renamed from: u, reason: collision with root package name */
        final /* synthetic */ J f688u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(J j6, X4.e eVar) {
            super(2, eVar);
            this.f688u = j6;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return N.this.new b(this.f688u, eVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = Y4.b.e()
                int r1 = r8.f686s
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L45
                if (r1 == r4) goto L41
                if (r1 == r3) goto L3d
                if (r1 != r2) goto L35
                java.lang.Object r0 = r8.f685r
                H3.j r0 = (H3.j) r0
                java.lang.Object r1 = r8.f684q
                E3.J r1 = (E3.J) r1
                java.lang.Object r2 = r8.f683p
                com.google.firebase.f r2 = (com.google.firebase.f) r2
                java.lang.Object r3 = r8.f682o
                E3.L r3 = (E3.L) r3
                java.lang.Object r4 = r8.f681n
                E3.N r4 = (E3.N) r4
                java.lang.Object r5 = r8.f680m
                E3.v r5 = (E3.C0310v) r5
                S4.l.b(r9)
                r7 = r3
                r3 = r0
                r0 = r7
                r7 = r2
                r2 = r1
                r1 = r7
            L32:
                r7 = r4
                goto L9d
            L35:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L3d:
                S4.l.b(r9)
                goto L6c
            L41:
                S4.l.b(r9)
                goto L53
            L45:
                S4.l.b(r9)
                E3.N r9 = E3.N.this
                r8.f686s = r4
                java.lang.Object r9 = E3.N.f(r9, r8)
                if (r9 != r0) goto L53
                goto L95
            L53:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                if (r9 == 0) goto Lb0
                E3.v$a r9 = E3.C0310v.f850c
                E3.N r1 = E3.N.this
                s3.e r1 = E3.N.d(r1)
                r8.f686s = r3
                java.lang.Object r9 = r9.a(r1, r8)
                if (r9 != r0) goto L6c
                goto L95
            L6c:
                r5 = r9
                E3.v r5 = (E3.C0310v) r5
                E3.N r4 = E3.N.this
                E3.L r3 = E3.L.f671a
                com.google.firebase.f r9 = E3.N.c(r4)
                E3.J r1 = r8.f688u
                E3.N r6 = E3.N.this
                H3.j r6 = E3.N.e(r6)
                F3.b r7 = F3.b.f1170a
                r8.f680m = r5
                r8.f681n = r4
                r8.f682o = r3
                r8.f683p = r9
                r8.f684q = r1
                r8.f685r = r6
                r8.f686s = r2
                java.lang.Object r2 = r7.c(r8)
                if (r2 != r0) goto L96
            L95:
                return r0
            L96:
                r0 = r1
                r1 = r9
                r9 = r2
                r2 = r0
                r0 = r3
                r3 = r6
                goto L32
            L9d:
                r4 = r9
                java.util.Map r4 = (java.util.Map) r4
                r9 = r5
                java.lang.String r5 = r9.b()
                java.lang.String r6 = r9.a()
                E3.K r9 = r0.a(r1, r2, r3, r4, r5, r6)
                E3.N.b(r7, r9)
            Lb0:
                S4.v r9 = S4.v.f4429a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: E3.N.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((b) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f689m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f690n;

        /* renamed from: p, reason: collision with root package name */
        int f692p;

        c(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f690n = obj;
            this.f692p |= androidx.customview.widget.a.INVALID_ID;
            return N.this.i(this);
        }
    }

    public N(com.google.firebase.f firebaseApp, InterfaceC1894e firebaseInstallations, H3.j sessionSettings, InterfaceC0297h eventGDTLogger, X4.i backgroundDispatcher) {
        kotlin.jvm.internal.m.f(firebaseApp, "firebaseApp");
        kotlin.jvm.internal.m.f(firebaseInstallations, "firebaseInstallations");
        kotlin.jvm.internal.m.f(sessionSettings, "sessionSettings");
        kotlin.jvm.internal.m.f(eventGDTLogger, "eventGDTLogger");
        kotlin.jvm.internal.m.f(backgroundDispatcher, "backgroundDispatcher");
        this.f675a = firebaseApp;
        this.f676b = firebaseInstallations;
        this.f677c = sessionSettings;
        this.f678d = eventGDTLogger;
        this.f679e = backgroundDispatcher;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(K k6) {
        try {
            this.f678d.a(k6);
            Log.d("FirebaseSessions", "Successfully logged Session Start event.");
        } catch (RuntimeException e6) {
            Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e6);
        }
    }

    private final boolean h() {
        return f674g <= this.f677c.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(X4.e r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof E3.N.c
            if (r0 == 0) goto L13
            r0 = r9
            E3.N$c r0 = (E3.N.c) r0
            int r1 = r0.f692p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f692p = r1
            goto L18
        L13:
            E3.N$c r0 = new E3.N$c
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f690n
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f692p
            r3 = 2
            r4 = 0
            java.lang.String r5 = "FirebaseSessions"
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r0 = r0.f689m
            E3.N r0 = (E3.N) r0
            S4.l.b(r9)
            goto L87
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3b:
            java.lang.Object r2 = r0.f689m
            E3.N r2 = (E3.N) r2
            S4.l.b(r9)
            goto L54
        L43:
            S4.l.b(r9)
            F3.b r9 = F3.b.f1170a
            r0.f689m = r8
            r0.f692p = r6
            java.lang.Object r9 = r9.c(r0)
            if (r9 != r1) goto L53
            goto L85
        L53:
            r2 = r8
        L54:
            java.util.Map r9 = (java.util.Map) r9
            java.util.Collection r9 = r9.values()
            if (r9 == 0) goto L63
            boolean r7 = r9.isEmpty()
            if (r7 == 0) goto L63
            goto Lae
        L63:
            java.util.Iterator r9 = r9.iterator()
        L67:
            boolean r7 = r9.hasNext()
            if (r7 == 0) goto Lae
            java.lang.Object r7 = r9.next()
            F3.c r7 = (F3.c) r7
            boolean r7 = r7.a()
            if (r7 == 0) goto L67
            H3.j r9 = r2.f677c
            r0.f689m = r2
            r0.f692p = r3
            java.lang.Object r9 = r9.f(r0)
            if (r9 != r1) goto L86
        L85:
            return r1
        L86:
            r0 = r2
        L87:
            H3.j r9 = r0.f677c
            boolean r9 = r9.c()
            if (r9 != 0) goto L99
            java.lang.String r9 = "Sessions SDK disabled through settings API. Events will not be sent."
            android.util.Log.d(r5, r9)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r9
        L99:
            boolean r9 = r0.h()
            if (r9 != 0) goto La9
            java.lang.String r9 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r5, r9)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r9
        La9:
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r9
        Lae:
            java.lang.String r9 = "Sessions SDK disabled through data collection. Events will not be sent."
            android.util.Log.d(r5, r9)
            java.lang.Boolean r9 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: E3.N.i(X4.e):java.lang.Object");
    }

    @Override // E3.M
    public void a(J sessionDetails) {
        kotlin.jvm.internal.m.f(sessionDetails, "sessionDetails");
        AbstractC1767i.d(o5.L.a(this.f679e), null, null, new b(sessionDetails, null), 3, null);
    }
}
