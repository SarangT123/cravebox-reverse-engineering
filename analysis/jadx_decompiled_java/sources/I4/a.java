package I4;

import A4.g;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements g {

    /* renamed from: m, reason: collision with root package name */
    private final AtomicReference f2506m = new AtomicReference();

    /* renamed from: n, reason: collision with root package name */
    private final AtomicReference f2507n = new AtomicReference();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: I4.a$a, reason: collision with other inner class name */
    static final class C0054a extends AtomicReference {

        /* renamed from: m, reason: collision with root package name */
        private Object f2508m;

        C0054a() {
        }

        public Object a() {
            Object objB = b();
            e(null);
            return objB;
        }

        public Object b() {
            return this.f2508m;
        }

        public C0054a c() {
            return (C0054a) get();
        }

        public void d(C0054a c0054a) {
            lazySet(c0054a);
        }

        public void e(Object obj) {
            this.f2508m = obj;
        }

        C0054a(Object obj) {
            e(obj);
        }
    }

    public a() {
        C0054a c0054a = new C0054a();
        d(c0054a);
        e(c0054a);
    }

    C0054a a() {
        return (C0054a) this.f2507n.get();
    }

    C0054a b() {
        return (C0054a) this.f2507n.get();
    }

    C0054a c() {
        return (C0054a) this.f2506m.get();
    }

    @Override // A4.h
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    void d(C0054a c0054a) {
        this.f2507n.lazySet(c0054a);
    }

    C0054a e(C0054a c0054a) {
        return (C0054a) this.f2506m.getAndSet(c0054a);
    }

    @Override // A4.h
    public boolean isEmpty() {
        return b() == c();
    }

    @Override // A4.h
    public boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        C0054a c0054a = new C0054a(obj);
        e(c0054a).d(c0054a);
        return true;
    }

    @Override // A4.g, A4.h
    public Object poll() {
        C0054a c0054aC;
        C0054a c0054aA = a();
        C0054a c0054aC2 = c0054aA.c();
        if (c0054aC2 != null) {
            Object objA = c0054aC2.a();
            d(c0054aC2);
            return objA;
        }
        if (c0054aA == c()) {
            return null;
        }
        do {
            c0054aC = c0054aA.c();
        } while (c0054aC == null);
        Object objA2 = c0054aC.a();
        d(c0054aC);
        return objA2;
    }
}
