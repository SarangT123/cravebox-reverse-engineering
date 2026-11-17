package J3;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u4.q;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends d {

    /* renamed from: n, reason: collision with root package name */
    static final a[] f2661n = new a[0];

    /* renamed from: m, reason: collision with root package name */
    final AtomicReference f2662m = new AtomicReference(f2661n);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicBoolean implements InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final q f2663m;

        /* renamed from: n, reason: collision with root package name */
        final c f2664n;

        a(q qVar, c cVar) {
            this.f2663m = qVar;
            this.f2664n = cVar;
        }

        public void a(Object obj) {
            if (get()) {
                return;
            }
            this.f2663m.d(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f2664n.K0(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get();
        }
    }

    c() {
    }

    public static c J0() {
        return new c();
    }

    @Override // J3.d
    public boolean G0() {
        return ((a[]) this.f2662m.get()).length != 0;
    }

    void I0(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.f2662m.get();
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!com.facebook.jni.a.a(this.f2662m, aVarArr, aVarArr2));
    }

    void K0(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.f2662m.get();
            if (aVarArr == f2661n) {
                return;
            }
            int length = aVarArr.length;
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
            if (length == 1) {
                aVarArr2 = f2661n;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i6);
                System.arraycopy(aVarArr, i6 + 1, aVarArr3, i6, (length - i6) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!com.facebook.jni.a.a(this.f2662m, aVarArr, aVarArr2));
    }

    @Override // J3.d, x4.InterfaceC2052d
    public void accept(Object obj) {
        if (obj == null) {
            throw new NullPointerException("value == null");
        }
        for (a aVar : (a[]) this.f2662m.get()) {
            aVar.a(obj);
        }
    }

    @Override // u4.l
    protected void n0(q qVar) {
        a aVar = new a(qVar, this);
        qVar.c(aVar);
        I0(aVar);
        if (aVar.e()) {
            K0(aVar);
        }
    }
}
