package t5;

import o5.M0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class N {

    /* renamed from: a, reason: collision with root package name */
    public final X4.i f17381a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f17382b;

    /* renamed from: c, reason: collision with root package name */
    private final M0[] f17383c;

    /* renamed from: d, reason: collision with root package name */
    private int f17384d;

    public N(X4.i iVar, int i6) {
        this.f17381a = iVar;
        this.f17382b = new Object[i6];
        this.f17383c = new M0[i6];
    }

    public final void a(M0 m02, Object obj) {
        Object[] objArr = this.f17382b;
        int i6 = this.f17384d;
        objArr[i6] = obj;
        M0[] m0Arr = this.f17383c;
        this.f17384d = i6 + 1;
        kotlin.jvm.internal.m.d(m02, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        m0Arr[i6] = m02;
    }

    public final void b(X4.i iVar) {
        int length = this.f17383c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i6 = length - 1;
            M0 m02 = this.f17383c[length];
            kotlin.jvm.internal.m.c(m02);
            m02.i0(iVar, this.f17382b[length]);
            if (i6 < 0) {
                return;
            } else {
                length = i6;
            }
        }
    }
}
