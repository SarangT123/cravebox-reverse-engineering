package m5;

import h5.InterfaceC1569a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;
import l5.InterfaceC1677d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1712e implements InterfaceC1677d {

    /* renamed from: a, reason: collision with root package name */
    private final CharSequence f16512a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16513b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16514c;

    /* renamed from: d, reason: collision with root package name */
    private final Function2 f16515d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: m5.e$a */
    public static final class a implements Iterator, InterfaceC1569a {

        /* renamed from: m, reason: collision with root package name */
        private int f16516m = -1;

        /* renamed from: n, reason: collision with root package name */
        private int f16517n;

        /* renamed from: o, reason: collision with root package name */
        private int f16518o;

        /* renamed from: p, reason: collision with root package name */
        private j5.c f16519p;

        /* renamed from: q, reason: collision with root package name */
        private int f16520q;

        a() {
            int iH = j5.d.h(C1712e.this.f16513b, 0, C1712e.this.f16512a.length());
            this.f16517n = iH;
            this.f16518o = iH;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final void c() {
            /*
                r6 = this;
                int r0 = r6.f16518o
                r1 = 0
                if (r0 >= 0) goto Lb
                r6.f16516m = r1
                r0 = 0
                r6.f16519p = r0
                return
            Lb:
                m5.e r0 = m5.C1712e.this
                int r0 = m5.C1712e.d(r0)
                r2 = -1
                r3 = 1
                if (r0 <= 0) goto L22
                int r0 = r6.f16520q
                int r0 = r0 + r3
                r6.f16520q = r0
                m5.e r4 = m5.C1712e.this
                int r4 = m5.C1712e.d(r4)
                if (r0 >= r4) goto L30
            L22:
                int r0 = r6.f16518o
                m5.e r4 = m5.C1712e.this
                java.lang.CharSequence r4 = m5.C1712e.c(r4)
                int r4 = r4.length()
                if (r0 <= r4) goto L46
            L30:
                j5.c r0 = new j5.c
                int r1 = r6.f16517n
                m5.e r4 = m5.C1712e.this
                java.lang.CharSequence r4 = m5.C1712e.c(r4)
                int r4 = m5.v.R(r4)
                r0.<init>(r1, r4)
                r6.f16519p = r0
                r6.f16518o = r2
                goto L9b
            L46:
                m5.e r0 = m5.C1712e.this
                kotlin.jvm.functions.Function2 r0 = m5.C1712e.b(r0)
                m5.e r4 = m5.C1712e.this
                java.lang.CharSequence r4 = m5.C1712e.c(r4)
                int r5 = r6.f16518o
                java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
                java.lang.Object r0 = r0.invoke(r4, r5)
                S4.j r0 = (S4.j) r0
                if (r0 != 0) goto L76
                j5.c r0 = new j5.c
                int r1 = r6.f16517n
                m5.e r4 = m5.C1712e.this
                java.lang.CharSequence r4 = m5.C1712e.c(r4)
                int r4 = m5.v.R(r4)
                r0.<init>(r1, r4)
                r6.f16519p = r0
                r6.f16518o = r2
                goto L9b
            L76:
                java.lang.Object r2 = r0.a()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.b()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r4 = r6.f16517n
                j5.c r4 = j5.d.l(r4, r2)
                r6.f16519p = r4
                int r2 = r2 + r0
                r6.f16517n = r2
                if (r0 != 0) goto L98
                r1 = r3
            L98:
                int r2 = r2 + r1
                r6.f16518o = r2
            L9b:
                r6.f16516m = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: m5.C1712e.a.c():void");
        }

        @Override // java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public j5.c next() {
            if (this.f16516m == -1) {
                c();
            }
            if (this.f16516m == 0) {
                throw new NoSuchElementException();
            }
            j5.c cVar = this.f16519p;
            kotlin.jvm.internal.m.d(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f16519p = null;
            this.f16516m = -1;
            return cVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f16516m == -1) {
                c();
            }
            return this.f16516m == 1;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1712e(CharSequence input, int i6, int i7, Function2 getNextMatch) {
        kotlin.jvm.internal.m.f(input, "input");
        kotlin.jvm.internal.m.f(getNextMatch, "getNextMatch");
        this.f16512a = input;
        this.f16513b = i6;
        this.f16514c = i7;
        this.f16515d = getNextMatch;
    }

    @Override // l5.InterfaceC1677d
    public Iterator iterator() {
        return new a();
    }
}
