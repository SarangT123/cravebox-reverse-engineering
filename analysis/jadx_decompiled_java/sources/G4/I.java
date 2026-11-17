package G4;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import x4.InterfaceC2052d;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class I extends N4.a implements y4.f {

    /* renamed from: m, reason: collision with root package name */
    final u4.o f1440m;

    /* renamed from: n, reason: collision with root package name */
    final AtomicReference f1441n = new AtomicReference();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicReference implements InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1442m;

        a(u4.q qVar, b bVar) {
            this.f1442m = qVar;
            lazySet(bVar);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            b bVar = (b) getAndSet(null);
            if (bVar != null) {
                bVar.f(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get() == null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends AtomicReference implements u4.q, InterfaceC2005c {

        /* renamed from: q, reason: collision with root package name */
        static final a[] f1443q = new a[0];

        /* renamed from: r, reason: collision with root package name */
        static final a[] f1444r = new a[0];

        /* renamed from: n, reason: collision with root package name */
        final AtomicReference f1446n;

        /* renamed from: p, reason: collision with root package name */
        Throwable f1448p;

        /* renamed from: m, reason: collision with root package name */
        final AtomicBoolean f1445m = new AtomicBoolean();

        /* renamed from: o, reason: collision with root package name */
        final AtomicReference f1447o = new AtomicReference();

        b(AtomicReference atomicReference) {
            this.f1446n = atomicReference;
            lazySet(f1443q);
        }

        public boolean a(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) get();
                if (aVarArr == f1444r) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!compareAndSet(aVarArr, aVarArr2));
            return true;
        }

        @Override // u4.q
        public void b() {
            this.f1447o.lazySet(EnumC2134c.DISPOSED);
            for (a aVar : (a[]) getAndSet(f1444r)) {
                aVar.f1442m.b();
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this.f1447o, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            for (a aVar : (a[]) get()) {
                aVar.f1442m.d(obj);
            }
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            getAndSet(f1444r);
            com.facebook.jni.a.a(this.f1446n, this, null);
            EnumC2134c.i(this.f1447o);
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get() == f1444r;
        }

        public void f(a aVar) {
            a[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = (a[]) get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        i6 = -1;
                        break;
                    } else if (aVarArr[i6] == aVar) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 < 0) {
                    return;
                }
                aVarArr2 = f1443q;
                if (length != 1) {
                    aVarArr2 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, i6);
                    System.arraycopy(aVarArr, i6 + 1, aVarArr2, i6, (length - i6) - 1);
                }
            } while (!compareAndSet(aVarArr, aVarArr2));
        }

        @Override // u4.q
        public void onError(Throwable th) {
            this.f1448p = th;
            this.f1447o.lazySet(EnumC2134c.DISPOSED);
            for (a aVar : (a[]) getAndSet(f1444r)) {
                aVar.f1442m.onError(th);
            }
        }
    }

    public I(u4.o oVar) {
        this.f1440m = oVar;
    }

    @Override // N4.a
    public void I0(InterfaceC2052d interfaceC2052d) {
        b bVar;
        while (true) {
            bVar = (b) this.f1441n.get();
            if (bVar != null && !bVar.e()) {
                break;
            }
            b bVar2 = new b(this.f1441n);
            if (com.facebook.jni.a.a(this.f1441n, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z6 = false;
        if (!bVar.f1445m.get() && bVar.f1445m.compareAndSet(false, true)) {
            z6 = true;
        }
        try {
            interfaceC2052d.accept(bVar);
            if (z6) {
                this.f1440m.a(bVar);
            }
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            throw M4.f.e(th);
        }
    }

    @Override // y4.f
    public void f(InterfaceC2005c interfaceC2005c) {
        com.facebook.jni.a.a(this.f1441n, (b) interfaceC2005c, null);
    }

    @Override // u4.l
    protected void n0(u4.q qVar) {
        b bVar;
        while (true) {
            bVar = (b) this.f1441n.get();
            if (bVar != null) {
                break;
            }
            b bVar2 = new b(this.f1441n);
            if (com.facebook.jni.a.a(this.f1441n, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        a aVar = new a(qVar, bVar);
        qVar.c(aVar);
        if (bVar.a(aVar)) {
            if (aVar.e()) {
                bVar.f(aVar);
            }
        } else {
            Throwable th = bVar.f1448p;
            if (th != null) {
                qVar.onError(th);
            } else {
                qVar.b();
            }
        }
    }
}
