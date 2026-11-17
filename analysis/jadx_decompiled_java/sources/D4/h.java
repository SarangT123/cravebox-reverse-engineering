package D4;

import u4.AbstractC1988g;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends AbstractC1988g {

    /* renamed from: n, reason: collision with root package name */
    final Object[] f452n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends c {

        /* renamed from: p, reason: collision with root package name */
        final A4.a f453p;

        a(A4.a aVar, Object[] objArr) {
            super(objArr);
            this.f453p = aVar;
        }

        @Override // D4.h.c
        void a() {
            Object[] objArr = this.f455m;
            int length = objArr.length;
            A4.a aVar = this.f453p;
            for (int i6 = this.f456n; i6 != length; i6++) {
                if (this.f457o) {
                    return;
                }
                Object obj = objArr[i6];
                if (obj == null) {
                    aVar.onError(new NullPointerException("The element at index " + i6 + " is null"));
                    return;
                }
                aVar.g(obj);
            }
            if (this.f457o) {
                return;
            }
            aVar.b();
        }

        /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
        
            r10.f456n = r2;
            r11 = addAndGet(-r6);
         */
        @Override // D4.h.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void b(long r11) {
            /*
                r10 = this;
                java.lang.Object[] r0 = r10.f455m
                int r1 = r0.length
                int r2 = r10.f456n
                A4.a r3 = r10.f453p
                r4 = 0
            L9:
                r6 = r4
            La:
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 == 0) goto L44
                if (r2 == r1) goto L44
                boolean r8 = r10.f457o
                if (r8 == 0) goto L15
                goto L61
            L15:
                r8 = r0[r2]
                if (r8 != 0) goto L38
                java.lang.NullPointerException r11 = new java.lang.NullPointerException
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>()
                java.lang.String r0 = "The element at index "
                r12.append(r0)
                r12.append(r2)
                java.lang.String r0 = " is null"
                r12.append(r0)
                java.lang.String r12 = r12.toString()
                r11.<init>(r12)
                r3.onError(r11)
                return
            L38:
                boolean r8 = r3.g(r8)
                if (r8 == 0) goto L41
                r8 = 1
                long r6 = r6 + r8
            L41:
                int r2 = r2 + 1
                goto La
            L44:
                if (r2 != r1) goto L4e
                boolean r11 = r10.f457o
                if (r11 != 0) goto L61
                r3.b()
                return
            L4e:
                long r11 = r10.get()
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 != 0) goto La
                r10.f456n = r2
                long r11 = -r6
                long r11 = r10.addAndGet(r11)
                int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r6 != 0) goto L9
            L61:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: D4.h.a.b(long):void");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends c {

        /* renamed from: p, reason: collision with root package name */
        final Z5.b f454p;

        b(Z5.b bVar, Object[] objArr) {
            super(objArr);
            this.f454p = bVar;
        }

        @Override // D4.h.c
        void a() {
            Object[] objArr = this.f455m;
            int length = objArr.length;
            Z5.b bVar = this.f454p;
            for (int i6 = this.f456n; i6 != length; i6++) {
                if (this.f457o) {
                    return;
                }
                Object obj = objArr[i6];
                if (obj == null) {
                    bVar.onError(new NullPointerException("The element at index " + i6 + " is null"));
                    return;
                }
                bVar.d(obj);
            }
            if (this.f457o) {
                return;
            }
            bVar.b();
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
        
            r10.f456n = r2;
            r11 = addAndGet(-r6);
         */
        @Override // D4.h.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void b(long r11) {
            /*
                r10 = this;
                java.lang.Object[] r0 = r10.f455m
                int r1 = r0.length
                int r2 = r10.f456n
                Z5.b r3 = r10.f454p
                r4 = 0
            L9:
                r6 = r4
            La:
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 == 0) goto L41
                if (r2 == r1) goto L41
                boolean r8 = r10.f457o
                if (r8 == 0) goto L15
                goto L5e
            L15:
                r8 = r0[r2]
                if (r8 != 0) goto L38
                java.lang.NullPointerException r11 = new java.lang.NullPointerException
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>()
                java.lang.String r0 = "The element at index "
                r12.append(r0)
                r12.append(r2)
                java.lang.String r0 = " is null"
                r12.append(r0)
                java.lang.String r12 = r12.toString()
                r11.<init>(r12)
                r3.onError(r11)
                return
            L38:
                r3.d(r8)
                r8 = 1
                long r6 = r6 + r8
                int r2 = r2 + 1
                goto La
            L41:
                if (r2 != r1) goto L4b
                boolean r11 = r10.f457o
                if (r11 != 0) goto L5e
                r3.b()
                return
            L4b:
                long r11 = r10.get()
                int r8 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
                if (r8 != 0) goto La
                r10.f456n = r2
                long r11 = -r6
                long r11 = r10.addAndGet(r11)
                int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
                if (r6 != 0) goto L9
            L5e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: D4.h.b.b(long):void");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static abstract class c extends L4.b {

        /* renamed from: m, reason: collision with root package name */
        final Object[] f455m;

        /* renamed from: n, reason: collision with root package name */
        int f456n;

        /* renamed from: o, reason: collision with root package name */
        volatile boolean f457o;

        c(Object[] objArr) {
            this.f455m = objArr;
        }

        abstract void a();

        abstract void b(long j6);

        @Override // Z5.c
        public final void cancel() {
            this.f457o = true;
        }

        @Override // A4.h
        public final void clear() {
            this.f456n = this.f455m.length;
        }

        @Override // Z5.c
        public final void i(long j6) {
            if (L4.f.p(j6) && M4.c.a(this, j6) == 0) {
                if (j6 == Long.MAX_VALUE) {
                    a();
                } else {
                    b(j6);
                }
            }
        }

        @Override // A4.h
        public final boolean isEmpty() {
            return this.f456n == this.f455m.length;
        }

        @Override // A4.d
        public final int j(int i6) {
            return i6 & 1;
        }

        @Override // A4.h
        public final Object poll() {
            int i6 = this.f456n;
            Object[] objArr = this.f455m;
            if (i6 == objArr.length) {
                return null;
            }
            this.f456n = i6 + 1;
            return AbstractC2161b.e(objArr[i6], "array element is null");
        }
    }

    public h(Object[] objArr) {
        this.f452n = objArr;
    }

    @Override // u4.AbstractC1988g
    public void u(Z5.b bVar) {
        if (bVar instanceof A4.a) {
            bVar.f(new a((A4.a) bVar, this.f452n));
        } else {
            bVar.f(new b(bVar, this.f452n));
        }
    }
}
