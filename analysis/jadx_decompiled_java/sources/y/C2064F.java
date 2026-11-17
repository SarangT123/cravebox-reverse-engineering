package y;

import com.facebook.react.uimanager.ViewDefaults;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import o5.AbstractC1767i;
import o5.t0;
import q5.k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2064F {

    /* renamed from: a, reason: collision with root package name */
    private final o5.K f17784a;

    /* renamed from: b, reason: collision with root package name */
    private final Function2 f17785b;

    /* renamed from: c, reason: collision with root package name */
    private final q5.g f17786c;

    /* renamed from: d, reason: collision with root package name */
    private final C2066b f17787d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.F$a */
    static final class a extends kotlin.jvm.internal.n implements Function1 {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Function1 f17788n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ C2064F f17789o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ Function2 f17790p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, C2064F c2064f, Function2 function2) {
            super(1);
            this.f17788n = function1;
            this.f17789o = c2064f;
            this.f17790p = function2;
        }

        public final void b(Throwable th) {
            S4.v vVar;
            this.f17788n.d(th);
            this.f17789o.f17786c.d(th);
            do {
                Object objF = q5.k.f(this.f17789o.f17786c.c());
                if (objF != null) {
                    this.f17790p.invoke(objF, th);
                    vVar = S4.v.f4429a;
                } else {
                    vVar = null;
                }
            } while (vVar != null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object d(Object obj) {
            b((Throwable) obj);
            return S4.v.f4429a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.F$b */
    static final class b extends kotlin.coroutines.jvm.internal.k implements Function2 {

        /* renamed from: m, reason: collision with root package name */
        Object f17791m;

        /* renamed from: n, reason: collision with root package name */
        int f17792n;

        b(X4.e eVar) {
            super(2, eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final X4.e create(Object obj, X4.e eVar) {
            return C2064F.this.new b(eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r1.invoke(r6, r5) != r0) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0051 A[PHI: r1 r6
          0x0051: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v2 kotlin.jvm.functions.Function2), (r1v4 kotlin.jvm.functions.Function2) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
          0x0051: PHI (r6v5 java.lang.Object) = (r6v12 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Y4.b.e()
                int r1 = r5.f17792n
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                S4.l.b(r6)
                goto L5d
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.f17791m
                kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
                S4.l.b(r6)
                goto L51
            L22:
                S4.l.b(r6)
                y.F r6 = y.C2064F.this
                y.b r6 = y.C2064F.c(r6)
                int r6 = r6.b()
                if (r6 <= 0) goto L6c
            L31:
                y.F r6 = y.C2064F.this
                o5.K r6 = y.C2064F.d(r6)
                o5.L.c(r6)
                y.F r6 = y.C2064F.this
                kotlin.jvm.functions.Function2 r1 = y.C2064F.a(r6)
                y.F r6 = y.C2064F.this
                q5.g r6 = y.C2064F.b(r6)
                r5.f17791m = r1
                r5.f17792n = r3
                java.lang.Object r6 = r6.b(r5)
                if (r6 != r0) goto L51
                goto L5c
            L51:
                r4 = 0
                r5.f17791m = r4
                r5.f17792n = r2
                java.lang.Object r6 = r1.invoke(r6, r5)
                if (r6 != r0) goto L5d
            L5c:
                return r0
            L5d:
                y.F r6 = y.C2064F.this
                y.b r6 = y.C2064F.c(r6)
                int r6 = r6.a()
                if (r6 != 0) goto L31
                S4.v r6 = S4.v.f4429a
                return r6
            L6c:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "Check failed."
                r6.<init>(r0)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: y.C2064F.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(o5.K k6, X4.e eVar) {
            return ((b) create(k6, eVar)).invokeSuspend(S4.v.f4429a);
        }
    }

    public C2064F(o5.K scope, Function1 onComplete, Function2 onUndeliveredElement, Function2 consumeMessage) {
        kotlin.jvm.internal.m.f(scope, "scope");
        kotlin.jvm.internal.m.f(onComplete, "onComplete");
        kotlin.jvm.internal.m.f(onUndeliveredElement, "onUndeliveredElement");
        kotlin.jvm.internal.m.f(consumeMessage, "consumeMessage");
        this.f17784a = scope;
        this.f17785b = consumeMessage;
        this.f17786c = q5.j.b(ViewDefaults.NUMBER_OF_LINES, null, null, 6, null);
        this.f17787d = new C2066b(0);
        t0 t0Var = (t0) scope.g().f(t0.f16820k);
        if (t0Var != null) {
            t0Var.R(new a(onComplete, this, onUndeliveredElement));
        }
    }

    public final void e(Object obj) throws Throwable {
        Object objP = this.f17786c.p(obj);
        if (objP instanceof k.a) {
            Throwable thE = q5.k.e(objP);
            if (thE != null) {
                throw thE;
            }
            throw new ClosedSendChannelException("Channel was closed normally");
        }
        if (!q5.k.i(objP)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f17787d.c() == 0) {
            AbstractC1767i.d(this.f17784a, null, null, new b(null), 3, null);
        }
    }
}
