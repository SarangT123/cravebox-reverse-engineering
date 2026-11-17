package y;

import X4.i;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class N implements i.b {

    /* renamed from: o, reason: collision with root package name */
    public static final a f17814o = new a(null);

    /* renamed from: p, reason: collision with root package name */
    private static final String f17815p = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* renamed from: m, reason: collision with root package name */
    private final N f17816m;

    /* renamed from: n, reason: collision with root package name */
    private final C2074j f17817n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: y.N$a$a, reason: collision with other inner class name */
        public static final class C0268a implements i.c {

            /* renamed from: m, reason: collision with root package name */
            public static final C0268a f17818m = new C0268a();

            private C0268a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public N(N n6, C2074j instance) {
        kotlin.jvm.internal.m.f(instance, "instance");
        this.f17816m = n6;
        this.f17817n = instance;
    }

    @Override // X4.i
    public X4.i Z(X4.i iVar) {
        return i.b.a.d(this, iVar);
    }

    public final void a(InterfaceC2072h candidate) {
        kotlin.jvm.internal.m.f(candidate, "candidate");
        if (this.f17817n == candidate) {
            throw new IllegalStateException(f17815p.toString());
        }
        N n6 = this.f17816m;
        if (n6 != null) {
            n6.a(candidate);
        }
    }

    @Override // X4.i.b, X4.i
    public i.b f(i.c cVar) {
        return i.b.a.b(this, cVar);
    }

    @Override // X4.i
    public X4.i g0(i.c cVar) {
        return i.b.a.c(this, cVar);
    }

    @Override // X4.i.b
    public i.c getKey() {
        return a.C0268a.f17818m;
    }

    @Override // X4.i
    public Object j0(Object obj, Function2 function2) {
        return i.b.a.a(this, obj, function2);
    }
}
