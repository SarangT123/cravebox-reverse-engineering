package R4;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import u4.q;
import v4.InterfaceC2005c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b extends d {

    /* renamed from: o, reason: collision with root package name */
    static final a[] f4291o = new a[0];

    /* renamed from: p, reason: collision with root package name */
    static final a[] f4292p = new a[0];

    /* renamed from: m, reason: collision with root package name */
    final AtomicReference f4293m = new AtomicReference(f4292p);

    /* renamed from: n, reason: collision with root package name */
    Throwable f4294n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends AtomicBoolean implements InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final q f4295m;

        /* renamed from: n, reason: collision with root package name */
        final b f4296n;

        a(q qVar, b bVar) {
            this.f4295m = qVar;
            this.f4296n = bVar;
        }

        public void a() {
            if (get()) {
                return;
            }
            this.f4295m.b();
        }

        public void b(Throwable th) {
            if (get()) {
                P4.a.q(th);
            } else {
                this.f4295m.onError(th);
            }
        }

        public void c(Object obj) {
            if (get()) {
                return;
            }
            this.f4295m.d(obj);
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f4296n.J0(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get();
        }
    }

    b() {
    }

    public static b I0() {
        return new b();
    }

    boolean H0(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.f4293m.get();
            if (aVarArr == f4291o) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!com.facebook.jni.a.a(this.f4293m, aVarArr, aVarArr2));
        return true;
    }

    void J0(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = (a[]) this.f4293m.get();
            if (aVarArr == f4291o || aVarArr == f4292p) {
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
                aVarArr2 = f4292p;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i6);
                System.arraycopy(aVarArr, i6 + 1, aVarArr3, i6, (length - i6) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!com.facebook.jni.a.a(this.f4293m, aVarArr, aVarArr2));
    }

    @Override // u4.q
    public void b() {
        Object obj = this.f4293m.get();
        Object obj2 = f4291o;
        if (obj == obj2) {
            return;
        }
        for (a aVar : (a[]) this.f4293m.getAndSet(obj2)) {
            aVar.a();
        }
    }

    @Override // u4.q
    public void c(InterfaceC2005c interfaceC2005c) {
        if (this.f4293m.get() == f4291o) {
            interfaceC2005c.dispose();
        }
    }

    @Override // u4.q
    public void d(Object obj) {
        AbstractC2161b.e(obj, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (a aVar : (a[]) this.f4293m.get()) {
            aVar.c(obj);
        }
    }

    @Override // u4.l
    protected void n0(q qVar) {
        a aVar = new a(qVar, this);
        qVar.c(aVar);
        if (H0(aVar)) {
            if (aVar.e()) {
                J0(aVar);
            }
        } else {
            Throwable th = this.f4294n;
            if (th != null) {
                qVar.onError(th);
            } else {
                qVar.b();
            }
        }
    }

    @Override // u4.q
    public void onError(Throwable th) {
        AbstractC2161b.e(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        Object obj = this.f4293m.get();
        Object obj2 = f4291o;
        if (obj == obj2) {
            P4.a.q(th);
            return;
        }
        this.f4294n = th;
        for (a aVar : (a[]) this.f4293m.getAndSet(obj2)) {
            aVar.b(th);
        }
    }
}
