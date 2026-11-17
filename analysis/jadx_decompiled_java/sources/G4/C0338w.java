package G4;

import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0338w extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final Object[] f1775m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.w$a */
    static final class a extends B4.c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1776m;

        /* renamed from: n, reason: collision with root package name */
        final Object[] f1777n;

        /* renamed from: o, reason: collision with root package name */
        int f1778o;

        /* renamed from: p, reason: collision with root package name */
        boolean f1779p;

        /* renamed from: q, reason: collision with root package name */
        volatile boolean f1780q;

        a(u4.q qVar, Object[] objArr) {
            this.f1776m = qVar;
            this.f1777n = objArr;
        }

        void a() {
            Object[] objArr = this.f1777n;
            int length = objArr.length;
            for (int i6 = 0; i6 < length && !e(); i6++) {
                Object obj = objArr[i6];
                if (obj == null) {
                    this.f1776m.onError(new NullPointerException("The element at index " + i6 + " is null"));
                    return;
                }
                this.f1776m.d(obj);
            }
            if (e()) {
                return;
            }
            this.f1776m.b();
        }

        @Override // A4.h
        public void clear() {
            this.f1778o = this.f1777n.length;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            this.f1780q = true;
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1780q;
        }

        @Override // A4.h
        public boolean isEmpty() {
            return this.f1778o == this.f1777n.length;
        }

        @Override // A4.d
        public int j(int i6) {
            if ((i6 & 1) == 0) {
                return 0;
            }
            this.f1779p = true;
            return 1;
        }

        @Override // A4.h
        public Object poll() {
            int i6 = this.f1778o;
            Object[] objArr = this.f1777n;
            if (i6 == objArr.length) {
                return null;
            }
            this.f1778o = i6 + 1;
            return AbstractC2161b.e(objArr[i6], "The array element is null");
        }
    }

    public C0338w(Object[] objArr) {
        this.f1775m = objArr;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        a aVar = new a(qVar, this.f1775m);
        qVar.c(aVar);
        if (aVar.f1779p) {
            return;
        }
        aVar.a();
    }
}
