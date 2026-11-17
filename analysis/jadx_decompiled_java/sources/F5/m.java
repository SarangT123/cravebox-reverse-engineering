package F5;

import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final D5.e f1221a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1222b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* synthetic */ class a extends kotlin.jvm.internal.k implements Function2 {
        a(Object obj) {
            super(2, obj, m.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
        }

        public final Boolean e(B5.d p02, int i6) {
            kotlin.jvm.internal.m.f(p02, "p0");
            return Boolean.valueOf(((m) this.receiver).e(p02, i6));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return e((B5.d) obj, ((Number) obj2).intValue());
        }
    }

    public m(B5.d descriptor) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        this.f1221a = new D5.e(descriptor, new a(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(B5.d dVar, int i6) {
        boolean z6 = !dVar.j(i6) && dVar.i(i6).c();
        this.f1222b = z6;
        return z6;
    }

    public final boolean b() {
        return this.f1222b;
    }

    public final void c(int i6) {
        this.f1221a.a(i6);
    }

    public final int d() {
        return this.f1221a.d();
    }
}
