package G4;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class H extends N4.a implements J {

    /* renamed from: m, reason: collision with root package name */
    final u4.o f1429m;

    /* renamed from: n, reason: collision with root package name */
    final AtomicReference f1430n;

    /* renamed from: o, reason: collision with root package name */
    final u4.o f1431o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1432m;

        a(u4.q qVar) {
            this.f1432m = qVar;
        }

        void a(b bVar) {
            if (compareAndSet(null, bVar)) {
                return;
            }
            bVar.f(this);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((b) andSet).f(this);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get() == this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements u4.q, InterfaceC2005c {

        /* renamed from: q, reason: collision with root package name */
        static final a[] f1433q = new a[0];

        /* renamed from: r, reason: collision with root package name */
        static final a[] f1434r = new a[0];

        /* renamed from: m, reason: collision with root package name */
        final AtomicReference f1435m;

        /* renamed from: p, reason: collision with root package name */
        final AtomicReference f1438p = new AtomicReference();

        /* renamed from: n, reason: collision with root package name */
        final AtomicReference f1436n = new AtomicReference(f1433q);

        /* renamed from: o, reason: collision with root package name */
        final AtomicBoolean f1437o = new AtomicBoolean();

        b(AtomicReference atomicReference) {
            this.f1435m = atomicReference;
        }

        boolean a(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f1436n.get();
                if (aVarArr == f1434r) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!com.facebook.jni.a.a(this.f1436n, aVarArr, aVarArr2));
            return true;
        }

        @Override // u4.q
        public void b() {
            com.facebook.jni.a.a(this.f1435m, this, null);
            for (a aVar : (a[]) this.f1436n.getAndSet(f1434r)) {
                aVar.f1432m.b();
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1438p, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            for (a aVar : (a[]) this.f1436n.get()) {
                aVar.f1432m.d(obj);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            AtomicReference atomicReference = this.f1436n;
            a[] aVarArr = f1434r;
            if (((a[]) atomicReference.getAndSet(aVarArr)) != aVarArr) {
                com.facebook.jni.a.a(this.f1435m, this, null);
                EnumC2134c.i(this.f1438p);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1436n.get() == f1434r;
        }

        void f(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) this.f1436n.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        i6 = -1;
                        break;
                    } else if (aVarArr[i6].equals(aVar)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = f1433q;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i6);
                    System.arraycopy(aVarArr, i6 + 1, aVarArr3, i6, (length - i6) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!com.facebook.jni.a.a(this.f1436n, aVarArr, aVarArr2));
        }

        @Override // u4.q
        public void onError(Throwable th) {
            com.facebook.jni.a.a(this.f1435m, this, null);
            a[] aVarArr = (a[]) this.f1436n.getAndSet(f1434r);
            if (aVarArr.length == 0) {
                P4.a.q(th);
                return;
            }
            for (a aVar : aVarArr) {
                aVar.f1432m.onError(th);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c implements u4.o {

        /* renamed from: m, reason: collision with root package name */
        private final AtomicReference f1439m;

        c(AtomicReference atomicReference) {
            this.f1439m = atomicReference;
        }

        @Override // u4.o
        public void a(u4.q qVar) {
            a aVar = new a(qVar);
            qVar.c(aVar);
            while (true) {
                b bVar = (b) this.f1439m.get();
                if (bVar == null || bVar.e()) {
                    b bVar2 = new b(this.f1439m);
                    if (com.facebook.jni.a.a(this.f1439m, bVar, bVar2)) {
                        bVar = bVar2;
                    } else {
                        continue;
                    }
                }
                if (bVar.a(aVar)) {
                    aVar.a(bVar);
                    return;
                }
            }
        }
    }

    private H(u4.o oVar, u4.o oVar2, AtomicReference atomicReference) {
        this.f1431o = oVar;
        this.f1429m = oVar2;
        this.f1430n = atomicReference;
    }

    public static N4.a L0(u4.o oVar) {
        AtomicReference atomicReference = new AtomicReference();
        return P4.a.j(new H(new c(atomicReference), oVar, atomicReference));
    }

    @Override // N4.a
    public void I0(InterfaceC2052d interfaceC2052d) {
        b bVar;
        while (true) {
            bVar = (b) this.f1430n.get();
            if (bVar != null && !bVar.e()) {
                break;
            }
            b bVar2 = new b(this.f1430n);
            if (com.facebook.jni.a.a(this.f1430n, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z6 = false;
        if (!bVar.f1437o.get() && bVar.f1437o.compareAndSet(false, true)) {
            z6 = true;
        }
        try {
            interfaceC2052d.accept(bVar);
            if (z6) {
                this.f1429m.a(bVar);
            }
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            throw M4.f.e(th);
        }
    }

    @Override // G4.J
    public u4.o e() {
        return this.f1429m;
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        this.f1431o.a(qVar);
    }
}
