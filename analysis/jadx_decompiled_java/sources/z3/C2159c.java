package z3;

import Q2.q;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: z3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2159c implements i {

    /* renamed from: a, reason: collision with root package name */
    private final String f18199a;

    /* renamed from: b, reason: collision with root package name */
    private final d f18200b;

    C2159c(Set set, d dVar) {
        this.f18199a = d(set);
        this.f18200b = dVar;
    }

    public static /* synthetic */ i b(Q2.d dVar) {
        return new C2159c(dVar.d(f.class), d.a());
    }

    public static Q2.c c() {
        return Q2.c.e(i.class).b(q.o(f.class)).f(new Q2.g() { // from class: z3.b
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return C2159c.b(dVar);
            }
        }).d();
    }

    private static String d(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            sb.append(fVar.b());
            sb.append('/');
            sb.append(fVar.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // z3.i
    public String a() {
        if (this.f18200b.b().isEmpty()) {
            return this.f18199a;
        }
        return this.f18199a + ' ' + d(this.f18200b.b());
    }
}
