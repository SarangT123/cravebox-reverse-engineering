package y;

import T4.AbstractC0390o;
import g5.InterfaceC1490a;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function1;
import z.C2137a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public static final x f18076a = new x();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends kotlin.jvm.internal.n implements Function1 {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ o5.K f18077n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(o5.K k6) {
            super(1);
            this.f18077n = k6;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final s d(File it) {
            kotlin.jvm.internal.m.f(it, "it");
            return new w(this.f18077n.g(), it);
        }
    }

    private x() {
    }

    public final InterfaceC2072h a(InterfaceC2062D serializer, z.b bVar, List migrations, o5.K scope, InterfaceC1490a produceFile) {
        kotlin.jvm.internal.m.f(serializer, "serializer");
        kotlin.jvm.internal.m.f(migrations, "migrations");
        kotlin.jvm.internal.m.f(scope, "scope");
        kotlin.jvm.internal.m.f(produceFile, "produceFile");
        C2078n c2078n = new C2078n(serializer, new a(scope), produceFile);
        List listD = AbstractC0390o.d(AbstractC2071g.f17823a.b(migrations));
        InterfaceC2068d c2137a = bVar;
        if (bVar == null) {
            c2137a = new C2137a();
        }
        return new C2074j(c2078n, listD, c2137a, scope);
    }
}
