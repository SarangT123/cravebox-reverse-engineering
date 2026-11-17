package G4;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import y4.EnumC2134c;
import y4.EnumC2135d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0318b extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final u4.o[] f1580m;

    /* renamed from: n, reason: collision with root package name */
    final Iterable f1581n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.b$a */
    static final class a implements InterfaceC2005c {

        /* renamed from: m, reason: collision with root package name */
        final u4.q f1582m;

        /* renamed from: n, reason: collision with root package name */
        final C0034b[] f1583n;

        /* renamed from: o, reason: collision with root package name */
        final AtomicInteger f1584o = new AtomicInteger();

        a(u4.q qVar, int i6) {
            this.f1582m = qVar;
            this.f1583n = new C0034b[i6];
        }

        public void a(u4.o[] oVarArr) {
            C0034b[] c0034bArr = this.f1583n;
            int length = c0034bArr.length;
            int i6 = 0;
            while (i6 < length) {
                int i7 = i6 + 1;
                c0034bArr[i6] = new C0034b(this, i7, this.f1582m);
                i6 = i7;
            }
            this.f1584o.lazySet(0);
            this.f1582m.c(this);
            for (int i8 = 0; i8 < length && this.f1584o.get() == 0; i8++) {
                oVarArr[i8].a(c0034bArr[i8]);
            }
        }

        public boolean b(int i6) {
            int i7 = this.f1584o.get();
            int i8 = 0;
            if (i7 != 0) {
                return i7 == i6;
            }
            if (!this.f1584o.compareAndSet(0, i6)) {
                return false;
            }
            C0034b[] c0034bArr = this.f1583n;
            int length = c0034bArr.length;
            while (i8 < length) {
                int i9 = i8 + 1;
                if (i9 != i6) {
                    c0034bArr[i8].a();
                }
                i8 = i9;
            }
            return true;
        }

        @Override // v4.InterfaceC2005c
        public void dispose() {
            if (this.f1584o.get() != -1) {
                this.f1584o.lazySet(-1);
                for (C0034b c0034b : this.f1583n) {
                    c0034b.a();
                }
            }
        }

        @Override // v4.InterfaceC2005c
        public boolean e() {
            return this.f1584o.get() == -1;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G4.b$b, reason: collision with other inner class name */
    static final class C0034b extends AtomicReference implements u4.q {

        /* renamed from: m, reason: collision with root package name */
        final a f1585m;

        /* renamed from: n, reason: collision with root package name */
        final int f1586n;

        /* renamed from: o, reason: collision with root package name */
        final u4.q f1587o;

        /* renamed from: p, reason: collision with root package name */
        boolean f1588p;

        C0034b(a aVar, int i6, u4.q qVar) {
            this.f1585m = aVar;
            this.f1586n = i6;
            this.f1587o = qVar;
        }

        public void a() {
            EnumC2134c.i(this);
        }

        @Override // u4.q
        public void b() {
            if (this.f1588p) {
                this.f1587o.b();
            } else if (this.f1585m.b(this.f1586n)) {
                this.f1588p = true;
                this.f1587o.b();
            }
        }

        @Override // u4.q
        public void c(InterfaceC2005c interfaceC2005c) {
            EnumC2134c.p(this, interfaceC2005c);
        }

        @Override // u4.q
        public void d(Object obj) {
            if (this.f1588p) {
                this.f1587o.d(obj);
            } else if (!this.f1585m.b(this.f1586n)) {
                ((InterfaceC2005c) get()).dispose();
            } else {
                this.f1588p = true;
                this.f1587o.d(obj);
            }
        }

        @Override // u4.q
        public void onError(Throwable th) {
            if (this.f1588p) {
                this.f1587o.onError(th);
            } else if (!this.f1585m.b(this.f1586n)) {
                P4.a.q(th);
            } else {
                this.f1588p = true;
                this.f1587o.onError(th);
            }
        }
    }

    public C0318b(u4.o[] oVarArr, Iterable iterable) {
        this.f1580m = oVarArr;
        this.f1581n = iterable;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        int length;
        u4.o[] oVarArr = this.f1580m;
        if (oVarArr == null) {
            oVarArr = new u4.o[8];
            try {
                length = 0;
                for (u4.o oVar : this.f1581n) {
                    if (oVar == null) {
                        EnumC2135d.n(new NullPointerException("One of the sources is null"), qVar);
                        return;
                    }
                    if (length == oVarArr.length) {
                        u4.o[] oVarArr2 = new u4.o[(length >> 2) + length];
                        System.arraycopy(oVarArr, 0, oVarArr2, 0, length);
                        oVarArr = oVarArr2;
                    }
                    int i6 = length + 1;
                    oVarArr[length] = oVar;
                    length = i6;
                }
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                EnumC2135d.n(th, qVar);
                return;
            }
        } else {
            length = oVarArr.length;
        }
        if (length == 0) {
            EnumC2135d.i(qVar);
        } else if (length == 1) {
            oVarArr[0].a(qVar);
        } else {
            new a(qVar, length).a(oVarArr);
        }
    }
}
