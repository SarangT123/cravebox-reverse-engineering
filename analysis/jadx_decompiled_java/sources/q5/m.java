package q5;

import java.util.concurrent.atomic.AtomicReferenceArray;
import t5.z;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m extends z {

    /* renamed from: e, reason: collision with root package name */
    private final e f17063e;

    /* renamed from: f, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f17064f;

    public m(long j6, m mVar, e eVar, int i6) {
        super(j6, mVar, i6);
        this.f17063e = eVar;
        this.f17064f = new AtomicReferenceArray(f.f17036b * 2);
    }

    private final void E(int i6, Object obj) {
        z().set(i6 * 2, obj);
    }

    private final /* synthetic */ AtomicReferenceArray z() {
        return this.f17064f;
    }

    public final Object A(int i6) {
        return z().get(i6 * 2);
    }

    public final Object B(int i6) {
        return z().get((i6 * 2) + 1);
    }

    public final void C(int i6, boolean z6) {
        if (z6) {
            y().c1((this.f17428c * f.f17036b) + i6);
        }
        t();
    }

    public final Object D(int i6) {
        Object objA = A(i6);
        w(i6);
        return objA;
    }

    public final void F(int i6, Object obj) {
        z().set((i6 * 2) + 1, obj);
    }

    public final void G(int i6, Object obj) {
        E(i6, obj);
    }

    @Override // t5.z
    public int r() {
        return f.f17036b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        w(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0065, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0067, code lost:
    
        r4 = y().f17030n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006d, code lost:
    
        if (r4 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x006f, code lost:
    
        t5.v.a(r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0072, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // t5.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s(int r4, java.lang.Throwable r5, X4.i r6) {
        /*
            r3 = this;
            int r5 = q5.f.f17036b
            if (r4 < r5) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            if (r0 == 0) goto La
            int r4 = r4 - r5
        La:
            java.lang.Object r5 = r3.A(r4)
        Le:
            java.lang.Object r1 = r3.B(r4)
            boolean r2 = r1 instanceof o5.R0
            if (r2 != 0) goto L73
            boolean r2 = r1 instanceof q5.w
            if (r2 == 0) goto L1b
            goto L73
        L1b:
            t5.C r2 = q5.f.j()
            if (r1 == r2) goto L62
            t5.C r2 = q5.f.i()
            if (r1 != r2) goto L28
            goto L62
        L28:
            t5.C r2 = q5.f.p()
            if (r1 == r2) goto Le
            t5.C r2 = q5.f.q()
            if (r1 != r2) goto L35
            goto Le
        L35:
            t5.C r4 = q5.f.f()
            if (r1 == r4) goto L99
            t5.C r4 = q5.f.f17038d
            if (r1 != r4) goto L40
            goto L99
        L40:
            t5.C r4 = q5.f.z()
            if (r1 != r4) goto L47
            goto L99
        L47:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "unexpected state: "
            r5.append(r6)
            r5.append(r1)
            java.lang.String r5 = r5.toString()
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L62:
            r3.w(r4)
            if (r0 == 0) goto L99
            q5.e r4 = r3.y()
            kotlin.jvm.functions.Function1 r4 = r4.f17030n
            if (r4 == 0) goto L99
            t5.v.a(r4, r5, r6)
            return
        L73:
            if (r0 == 0) goto L7a
            t5.C r2 = q5.f.j()
            goto L7e
        L7a:
            t5.C r2 = q5.f.i()
        L7e:
            boolean r1 = r3.v(r4, r1, r2)
            if (r1 == 0) goto Le
            r3.w(r4)
            r1 = r0 ^ 1
            r3.C(r4, r1)
            if (r0 == 0) goto L99
            q5.e r4 = r3.y()
            kotlin.jvm.functions.Function1 r4 = r4.f17030n
            if (r4 == 0) goto L99
            t5.v.a(r4, r5, r6)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.m.s(int, java.lang.Throwable, X4.i):void");
    }

    public final boolean v(int i6, Object obj, Object obj2) {
        return l.a(z(), (i6 * 2) + 1, obj, obj2);
    }

    public final void w(int i6) {
        E(i6, null);
    }

    public final Object x(int i6, Object obj) {
        return z().getAndSet((i6 * 2) + 1, obj);
    }

    public final e y() {
        e eVar = this.f17063e;
        kotlin.jvm.internal.m.c(eVar);
        return eVar;
    }
}
