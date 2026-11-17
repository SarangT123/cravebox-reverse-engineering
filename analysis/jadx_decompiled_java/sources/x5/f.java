package x5;

import S4.v;
import androidx.appcompat.app.y;
import g5.o;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function1;
import o5.AbstractC1781p;
import o5.C1777n;
import o5.H;
import o5.InterfaceC1773l;
import o5.O;
import o5.R0;
import t5.z;
import w5.InterfaceC2034a;
import x5.f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f extends i implements InterfaceC2056a {

    /* renamed from: i, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f17749i = AtomicReferenceFieldUpdater.newUpdater(f.class, Object.class, "owner$volatile");

    /* renamed from: h, reason: collision with root package name */
    private final o f17750h;
    private volatile /* synthetic */ Object owner$volatile;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class a implements InterfaceC1773l, R0 {

        /* renamed from: m, reason: collision with root package name */
        public final C1777n f17751m;

        /* renamed from: n, reason: collision with root package name */
        public final Object f17752n;

        public a(C1777n c1777n, Object obj) {
            this.f17751m = c1777n;
            this.f17752n = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final v f(f fVar, a aVar, Throwable th) {
            fVar.d(aVar.f17752n);
            return v.f4429a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final v i(f fVar, a aVar, Throwable th, v vVar, X4.i iVar) {
            f.x().set(fVar, aVar.f17752n);
            fVar.d(aVar.f17752n);
            return v.f4429a;
        }

        @Override // o5.R0
        public void b(z zVar, int i6) {
            this.f17751m.b(zVar, i6);
        }

        @Override // o5.InterfaceC1773l
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void j(v vVar, o oVar) {
            f.x().set(f.this, this.f17752n);
            C1777n c1777n = this.f17751m;
            final f fVar = f.this;
            c1777n.P(vVar, new Function1() { // from class: x5.d
                @Override // kotlin.jvm.functions.Function1
                public final Object d(Object obj) {
                    return f.a.f(fVar, this, (Throwable) obj);
                }
            });
        }

        @Override // o5.InterfaceC1773l
        public void e(Function1 function1) {
            this.f17751m.e(function1);
        }

        @Override // o5.InterfaceC1773l
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public void o(H h6, v vVar) {
            this.f17751m.o(h6, vVar);
        }

        @Override // X4.e
        public X4.i getContext() {
            return this.f17751m.getContext();
        }

        @Override // o5.InterfaceC1773l
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Object l(v vVar, Object obj, o oVar) {
            final f fVar = f.this;
            Object objL = this.f17751m.l(vVar, obj, new o() { // from class: x5.e
                @Override // g5.o
                public final Object c(Object obj2, Object obj3, Object obj4) {
                    return f.a.i(fVar, this, (Throwable) obj2, (v) obj3, (X4.i) obj4);
                }
            });
            if (objL != null) {
                f.x().set(f.this, this.f17752n);
            }
            return objL;
        }

        @Override // o5.InterfaceC1773l
        public boolean m(Throwable th) {
            return this.f17751m.m(th);
        }

        @Override // o5.InterfaceC1773l
        public void q(Object obj) {
            this.f17751m.q(obj);
        }

        @Override // X4.e
        public void resumeWith(Object obj) {
            this.f17751m.resumeWith(obj);
        }
    }

    public f(boolean z6) {
        super(1, z6 ? 1 : 0);
        this.owner$volatile = z6 ? null : g.f17754a;
        this.f17750h = new o() { // from class: x5.b
            @Override // g5.o
            public final Object c(Object obj, Object obj2, Object obj3) {
                f fVar = this.f17742m;
                y.a(obj);
                return f.B(fVar, null, obj2, obj3);
            }
        };
    }

    private final Object A(Object obj, X4.e eVar) {
        C1777n c1777nB = AbstractC1781p.b(Y4.b.c(eVar));
        try {
            f(new a(c1777nB, obj));
            Object objY = c1777nB.y();
            if (objY == Y4.b.e()) {
                kotlin.coroutines.jvm.internal.h.c(eVar);
            }
            return objY == Y4.b.e() ? objY : v.f4429a;
        } catch (Throwable th) {
            c1777nB.N();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o B(final f fVar, InterfaceC2034a interfaceC2034a, final Object obj, Object obj2) {
        return new o() { // from class: x5.c
            @Override // g5.o
            public final Object c(Object obj3, Object obj4, Object obj5) {
                return f.C(this.f17743m, obj, (Throwable) obj3, obj4, (X4.i) obj5);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v C(f fVar, Object obj, Throwable th, Object obj2, X4.i iVar) {
        fVar.d(obj);
        return v.f4429a;
    }

    private final int D(Object obj) {
        while (!r()) {
            if (obj == null) {
                return 1;
            }
            int iY = y(obj);
            if (iY == 1) {
                return 2;
            }
            if (iY == 2) {
                return 1;
            }
        }
        f17749i.set(this, obj);
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater x() {
        return f17749i;
    }

    private final int y(Object obj) {
        while (c()) {
            Object obj2 = f17749i.get(this);
            if (obj2 != g.f17754a) {
                return obj2 == obj ? 1 : 2;
            }
        }
        return 0;
    }

    static /* synthetic */ Object z(f fVar, Object obj, X4.e eVar) {
        if (fVar.b(obj)) {
            return v.f4429a;
        }
        Object objA = fVar.A(obj, eVar);
        return objA == Y4.b.e() ? objA : v.f4429a;
    }

    @Override // x5.InterfaceC2056a
    public Object a(Object obj, X4.e eVar) {
        return z(this, obj, eVar);
    }

    @Override // x5.InterfaceC2056a
    public boolean b(Object obj) {
        int iD = D(obj);
        if (iD == 0) {
            return true;
        }
        if (iD == 1) {
            return false;
        }
        if (iD != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // x5.InterfaceC2056a
    public boolean c() {
        return j() == 0;
    }

    @Override // x5.InterfaceC2056a
    public void d(Object obj) {
        while (c()) {
            Object obj2 = f17749i.get(this);
            if (obj2 != g.f17754a) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                if (androidx.concurrent.futures.b.a(f17749i, this, obj2, g.f17754a)) {
                    q();
                    return;
                }
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public String toString() {
        return "Mutex@" + O.b(this) + "[isLocked=" + c() + ",owner=" + f17749i.get(this) + ']';
    }
}
