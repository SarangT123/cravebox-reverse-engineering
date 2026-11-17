package z3;

import Q2.q;
import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class h {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        String a(Object obj);
    }

    public static Q2.c b(String str, String str2) {
        return Q2.c.l(f.a(str, str2), f.class);
    }

    public static Q2.c c(final String str, final a aVar) {
        return Q2.c.m(f.class).b(q.l(Context.class)).f(new Q2.g() { // from class: z3.g
            @Override // Q2.g
            public final Object a(Q2.d dVar) {
                return f.a(str, aVar.a((Context) dVar.a(Context.class)));
            }
        }).d();
    }
}
