package H4;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import u4.w;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends u4.s implements u4.u {

    /* renamed from: r, reason: collision with root package name */
    static final C0042a[] f1922r = new C0042a[0];

    /* renamed from: s, reason: collision with root package name */
    static final C0042a[] f1923s = new C0042a[0];

    /* renamed from: m, reason: collision with root package name */
    final w f1924m;

    /* renamed from: n, reason: collision with root package name */
    final AtomicInteger f1925n = new AtomicInteger();

    /* renamed from: o, reason: collision with root package name */
    final AtomicReference f1926o = new AtomicReference(f1922r);

    /* renamed from: p, reason: collision with root package name */
    Object f1927p;

    /* renamed from: q, reason: collision with root package name */
    Throwable f1928q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H4.a$a, reason: collision with other inner class name */
    static final class C0042a extends AtomicBoolean implements InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.u f1929m;

        /* renamed from: n, reason: collision with root package name */
        final a f1930n;

        C0042a(u4.u uVar, a aVar) {
            this.f1929m = uVar;
            this.f1930n = aVar;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f1930n.J(this);
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return get();
        }
    }

    public a(w wVar) {
        this.f1924m = wVar;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        C0042a c0042a = new C0042a(uVar, this);
        uVar.c(c0042a);
        if (I(c0042a)) {
            if (c0042a.e()) {
                J(c0042a);
            }
            if (this.f1925n.getAndIncrement() == 0) {
                this.f1924m.d(this);
                return;
            }
            return;
        }
        Throwable th = this.f1928q;
        if (th != null) {
            uVar.onError(th);
        } else {
            uVar.a(this.f1927p);
        }
    }

    boolean I(C0042a c0042a) {
        C0042a[] c0042aArr;
        C0042a[] c0042aArr2;
        do {
            c0042aArr = (C0042a[]) this.f1926o.get();
            if (c0042aArr == f1923s) {
                return false;
            }
            int length = c0042aArr.length;
            c0042aArr2 = new C0042a[length + 1];
            System.arraycopy(c0042aArr, 0, c0042aArr2, 0, length);
            c0042aArr2[length] = c0042a;
        } while (!com.facebook.jni.a.a(this.f1926o, c0042aArr, c0042aArr2));
        return true;
    }

    void J(C0042a c0042a) {
        C0042a[] c0042aArr;
        C0042a[] c0042aArr2;
        do {
            c0042aArr = (C0042a[]) this.f1926o.get();
            int length = c0042aArr.length;
            if (length == 0) {
                return;
            }
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    i6 = -1;
                    break;
                } else if (c0042aArr[i6] == c0042a) {
                    break;
                } else {
                    i6++;
                }
            }
            if (i6 < 0) {
                return;
            }
            if (length == 1) {
                c0042aArr2 = f1922r;
            } else {
                C0042a[] c0042aArr3 = new C0042a[length - 1];
                System.arraycopy(c0042aArr, 0, c0042aArr3, 0, i6);
                System.arraycopy(c0042aArr, i6 + 1, c0042aArr3, i6, (length - i6) - 1);
                c0042aArr2 = c0042aArr3;
            }
        } while (!com.facebook.jni.a.a(this.f1926o, c0042aArr, c0042aArr2));
    }

    @Override // u4.u
    public void a(Object obj) {
        this.f1927p = obj;
        for (C0042a c0042a : (C0042a[]) this.f1926o.getAndSet(f1923s)) {
            if (!c0042a.e()) {
                c0042a.f1929m.a(obj);
            }
        }
    }

    @Override // u4.u
    public void onError(Throwable th) {
        this.f1928q = th;
        for (C0042a c0042a : (C0042a[]) this.f1926o.getAndSet(f1923s)) {
            if (!c0042a.e()) {
                c0042a.f1929m.onError(th);
            }
        }
    }

    @Override // u4.u
    public void c(InterfaceC2005c interfaceC2005c) {
    }
}
