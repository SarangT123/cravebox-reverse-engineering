package z2;

import B2.AbstractC0288g;
import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: z2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC2156n {

    /* renamed from: a, reason: collision with root package name */
    private static C2154l f18196a;

    static synchronized C2154l a(Context context) {
        try {
            if (f18196a == null) {
                C2152j c2152j = new C2152j(null);
                c2152j.b(AbstractC0288g.a(context));
                f18196a = c2152j.a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f18196a;
    }
}
