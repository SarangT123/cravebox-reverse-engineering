package Q2;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final String f4010a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f4011b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f4012c;

    /* renamed from: d, reason: collision with root package name */
    private final int f4013d;

    /* renamed from: e, reason: collision with root package name */
    private final int f4014e;

    /* renamed from: f, reason: collision with root package name */
    private final g f4015f;

    /* renamed from: g, reason: collision with root package name */
    private final Set f4016g;

    public static b c(A a6) {
        return new b(a6, new A[0]);
    }

    public static b d(A a6, A... aArr) {
        return new b(a6, aArr);
    }

    public static b e(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b f(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static c l(final Object obj, Class cls) {
        return m(cls).f(new g() { // from class: Q2.a
            @Override // Q2.g
            public final Object a(d dVar) {
                return c.b(obj, dVar);
            }
        }).d();
    }

    public static b m(Class cls) {
        return e(cls).g();
    }

    public static c q(final Object obj, Class cls, Class... clsArr) {
        return f(cls, clsArr).f(new g() { // from class: Q2.b
            @Override // Q2.g
            public final Object a(d dVar) {
                return c.a(obj, dVar);
            }
        }).d();
    }

    public Set g() {
        return this.f4012c;
    }

    public g h() {
        return this.f4015f;
    }

    public String i() {
        return this.f4010a;
    }

    public Set j() {
        return this.f4011b;
    }

    public Set k() {
        return this.f4016g;
    }

    public boolean n() {
        return this.f4013d == 1;
    }

    public boolean o() {
        return this.f4013d == 2;
    }

    public boolean p() {
        return this.f4014e == 0;
    }

    public c r(g gVar) {
        return new c(this.f4010a, this.f4011b, this.f4012c, this.f4013d, this.f4014e, gVar, this.f4016g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f4011b.toArray()) + ">{" + this.f4013d + ", type=" + this.f4014e + ", deps=" + Arrays.toString(this.f4012c.toArray()) + "}";
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private String f4017a;

        /* renamed from: b, reason: collision with root package name */
        private final Set f4018b;

        /* renamed from: c, reason: collision with root package name */
        private final Set f4019c;

        /* renamed from: d, reason: collision with root package name */
        private int f4020d;

        /* renamed from: e, reason: collision with root package name */
        private int f4021e;

        /* renamed from: f, reason: collision with root package name */
        private g f4022f;

        /* renamed from: g, reason: collision with root package name */
        private final Set f4023g;

        /* JADX INFO: Access modifiers changed from: private */
        public b g() {
            this.f4021e = 1;
            return this;
        }

        private b i(int i6) {
            z.d(this.f4020d == 0, "Instantiation type has already been set.");
            this.f4020d = i6;
            return this;
        }

        private void j(A a6) {
            z.a(!this.f4018b.contains(a6), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b b(q qVar) {
            z.c(qVar, "Null dependency");
            j(qVar.c());
            this.f4019c.add(qVar);
            return this;
        }

        public b c() {
            return i(1);
        }

        public c d() {
            z.d(this.f4022f != null, "Missing required property: factory.");
            return new c(this.f4017a, new HashSet(this.f4018b), new HashSet(this.f4019c), this.f4020d, this.f4021e, this.f4022f, this.f4023g);
        }

        public b e() {
            return i(2);
        }

        public b f(g gVar) {
            this.f4022f = (g) z.c(gVar, "Null factory");
            return this;
        }

        public b h(String str) {
            this.f4017a = str;
            return this;
        }

        private b(Class cls, Class... clsArr) {
            this.f4017a = null;
            HashSet hashSet = new HashSet();
            this.f4018b = hashSet;
            this.f4019c = new HashSet();
            this.f4020d = 0;
            this.f4021e = 0;
            this.f4023g = new HashSet();
            z.c(cls, "Null interface");
            hashSet.add(A.b(cls));
            for (Class cls2 : clsArr) {
                z.c(cls2, "Null interface");
                this.f4018b.add(A.b(cls2));
            }
        }

        private b(A a6, A... aArr) {
            this.f4017a = null;
            HashSet hashSet = new HashSet();
            this.f4018b = hashSet;
            this.f4019c = new HashSet();
            this.f4020d = 0;
            this.f4021e = 0;
            this.f4023g = new HashSet();
            z.c(a6, "Null interface");
            hashSet.add(a6);
            for (A a7 : aArr) {
                z.c(a7, "Null interface");
            }
            Collections.addAll(this.f4018b, aArr);
        }
    }

    private c(String str, Set set, Set set2, int i6, int i7, g gVar, Set set3) {
        this.f4010a = str;
        this.f4011b = Collections.unmodifiableSet(set);
        this.f4012c = Collections.unmodifiableSet(set2);
        this.f4013d = i6;
        this.f4014e = i7;
        this.f4015f = gVar;
        this.f4016g = Collections.unmodifiableSet(set3);
    }

    public static /* synthetic */ Object a(Object obj, d dVar) {
        return obj;
    }

    public static /* synthetic */ Object b(Object obj, d dVar) {
        return obj;
    }
}
