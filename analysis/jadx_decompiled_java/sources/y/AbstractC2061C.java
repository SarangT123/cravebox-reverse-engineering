package y;

import o5.AbstractC1792x;
import o5.InterfaceC1790v;
import x5.InterfaceC2056a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2061C {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2056a f17774a = x5.g.b(false, 1, null);

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1790v f17775b = AbstractC1792x.b(null, 1, null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.C$a */
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: m, reason: collision with root package name */
        Object f17776m;

        /* renamed from: n, reason: collision with root package name */
        Object f17777n;

        /* renamed from: o, reason: collision with root package name */
        /* synthetic */ Object f17778o;

        /* renamed from: q, reason: collision with root package name */
        int f17780q;

        a(X4.e eVar) {
            super(eVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f17778o = obj;
            this.f17780q |= androidx.customview.widget.a.INVALID_ID;
            return AbstractC2061C.this.c(this);
        }
    }

    public final Object a(X4.e eVar) {
        Object objV = this.f17775b.V(eVar);
        return objV == Y4.b.e() ? objV : S4.v.f4429a;
    }

    protected abstract Object b(X4.e eVar);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(X4.e r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof y.AbstractC2061C.a
            if (r0 == 0) goto L13
            r0 = r7
            y.C$a r0 = (y.AbstractC2061C.a) r0
            int r1 = r0.f17780q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f17780q = r1
            goto L18
        L13:
            y.C$a r0 = new y.C$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f17778o
            java.lang.Object r1 = Y4.b.e()
            int r2 = r0.f17780q
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r1 = r0.f17777n
            x5.a r1 = (x5.InterfaceC2056a) r1
            java.lang.Object r0 = r0.f17776m
            y.C r0 = (y.AbstractC2061C) r0
            S4.l.b(r7)     // Catch: java.lang.Throwable -> L35
            goto L8b
        L35:
            r7 = move-exception
            goto L96
        L37:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L3f:
            java.lang.Object r2 = r0.f17777n
            x5.a r2 = (x5.InterfaceC2056a) r2
            java.lang.Object r4 = r0.f17776m
            y.C r4 = (y.AbstractC2061C) r4
            S4.l.b(r7)
            r7 = r2
            goto L6a
        L4c:
            S4.l.b(r7)
            o5.v r7 = r6.f17775b
            boolean r7 = r7.isCompleted()
            if (r7 == 0) goto L5a
            S4.v r7 = S4.v.f4429a
            return r7
        L5a:
            x5.a r7 = r6.f17774a
            r0.f17776m = r6
            r0.f17777n = r7
            r0.f17780q = r4
            java.lang.Object r2 = r7.a(r5, r0)
            if (r2 != r1) goto L69
            goto L88
        L69:
            r4 = r6
        L6a:
            o5.v r2 = r4.f17775b     // Catch: java.lang.Throwable -> L78
            boolean r2 = r2.isCompleted()     // Catch: java.lang.Throwable -> L78
            if (r2 == 0) goto L7c
            S4.v r0 = S4.v.f4429a     // Catch: java.lang.Throwable -> L78
            r7.d(r5)
            return r0
        L78:
            r0 = move-exception
            r1 = r7
            r7 = r0
            goto L96
        L7c:
            r0.f17776m = r4     // Catch: java.lang.Throwable -> L78
            r0.f17777n = r7     // Catch: java.lang.Throwable -> L78
            r0.f17780q = r3     // Catch: java.lang.Throwable -> L78
            java.lang.Object r0 = r4.b(r0)     // Catch: java.lang.Throwable -> L78
            if (r0 != r1) goto L89
        L88:
            return r1
        L89:
            r1 = r7
            r0 = r4
        L8b:
            o5.v r7 = r0.f17775b     // Catch: java.lang.Throwable -> L35
            S4.v r0 = S4.v.f4429a     // Catch: java.lang.Throwable -> L35
            r7.Y(r0)     // Catch: java.lang.Throwable -> L35
            r1.d(r5)
            return r0
        L96:
            r1.d(r5)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y.AbstractC2061C.c(X4.e):java.lang.Object");
    }
}
