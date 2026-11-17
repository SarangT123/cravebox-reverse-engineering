package y;

import T4.AbstractC0390o;
import g5.InterfaceC1490a;
import java.util.List;
import z.C2137a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2073i {

    /* renamed from: a, reason: collision with root package name */
    public static final C2073i f17841a = new C2073i();

    private C2073i() {
    }

    public final InterfaceC2072h a(InterfaceC2062D serializer, z.b bVar, List migrations, o5.K scope, InterfaceC1490a produceFile) {
        kotlin.jvm.internal.m.f(serializer, "serializer");
        kotlin.jvm.internal.m.f(migrations, "migrations");
        kotlin.jvm.internal.m.f(scope, "scope");
        kotlin.jvm.internal.m.f(produceFile, "produceFile");
        return b(new C2078n(serializer, null, produceFile, 2, null), bVar, migrations, scope);
    }

    public final InterfaceC2072h b(I storage, z.b bVar, List migrations, o5.K scope) {
        kotlin.jvm.internal.m.f(storage, "storage");
        kotlin.jvm.internal.m.f(migrations, "migrations");
        kotlin.jvm.internal.m.f(scope, "scope");
        InterfaceC2068d c2137a = bVar;
        if (bVar == null) {
            c2137a = new C2137a();
        }
        return new C2074j(storage, AbstractC0390o.d(AbstractC2071g.f17823a.b(migrations)), c2137a, scope);
    }
}
