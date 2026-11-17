package H3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import n5.AbstractC1733c;
import n5.C1731a;
import n5.EnumC1734d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static final a f1896c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final o f1897a;

    /* renamed from: b, reason: collision with root package name */
    private final o f1898b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f1899m;

        /* renamed from: n, reason: collision with root package name */
        /* synthetic */ Object f1900n;

        /* renamed from: p, reason: collision with root package name */
        int f1902p;

        b(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f1900n = obj;
            this.f1902p |= androidx.customview.widget.a.INVALID_ID;
            return j.this.f(this);
        }
    }

    public j(o localOverrideSettings, o remoteSettings) {
        kotlin.jvm.internal.m.f(localOverrideSettings, "localOverrideSettings");
        kotlin.jvm.internal.m.f(remoteSettings, "remoteSettings");
        this.f1897a = localOverrideSettings;
        this.f1898b = remoteSettings;
    }

    private final boolean d(double d6) {
        return 0.0d <= d6 && d6 <= 1.0d;
    }

    private final boolean e(long j6) {
        return C1731a.G(j6) && C1731a.B(j6);
    }

    public final double a() {
        Double d6 = this.f1897a.d();
        if (d6 != null) {
            double dDoubleValue = d6.doubleValue();
            if (d(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double d7 = this.f1898b.d();
        if (d7 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = d7.doubleValue();
        if (d(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    public final long b() {
        C1731a c1731aB = this.f1897a.b();
        if (c1731aB != null) {
            long jK = c1731aB.K();
            if (e(jK)) {
                return jK;
            }
        }
        C1731a c1731aB2 = this.f1898b.b();
        if (c1731aB2 != null) {
            long jK2 = c1731aB2.K();
            if (e(jK2)) {
                return jK2;
            }
        }
        C1731a.C0249a c0249a = C1731a.f16709n;
        return AbstractC1733c.h(30, EnumC1734d.f16720r);
    }

    public final boolean c() {
        Boolean boolA = this.f1897a.a();
        if (boolA != null) {
            return boolA.booleanValue();
        }
        Boolean boolA2 = this.f1898b.a();
        if (boolA2 != null) {
            return boolA2.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r6.c(r0) == r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(X4.e r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof H3.j.b
            if (r0 == 0) goto L13
            r0 = r6
            H3.j$b r0 = (H3.j.b) r0
            int r1 = r0.f1902p
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1902p = r1
            goto L18
        L13:
            H3.j$b r0 = new H3.j$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f1900n
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f1902p
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            S4.l.b(r6)
            goto L5b
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            java.lang.Object r2 = r0.f1899m
            H3.j r2 = (H3.j) r2
            S4.l.b(r6)
            goto L4d
        L3c:
            S4.l.b(r6)
            H3.o r6 = r5.f1897a
            r0.f1899m = r5
            r0.f1902p = r4
            java.lang.Object r6 = r6.c(r0)
            if (r6 != r1) goto L4c
            goto L5a
        L4c:
            r2 = r5
        L4d:
            H3.o r6 = r2.f1898b
            r2 = 0
            r0.f1899m = r2
            r0.f1902p = r3
            java.lang.Object r6 = r6.c(r0)
            if (r6 != r1) goto L5b
        L5a:
            return r1
        L5b:
            S4.v r6 = S4.v.f4429a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: H3.j.f(X4.e):java.lang.Object");
    }
}
