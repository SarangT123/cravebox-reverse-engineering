package W1;

import android.content.Context;
import b2.C0669e;
import com.google.android.gms.common.api.Status;
import f2.C1466a;
import java.util.Iterator;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final C1466a f5059a = new C1466a("GoogleSignInCommon", new String[0]);

    public static a2.c a(com.google.android.gms.common.api.c cVar, Context context, boolean z6) {
        f5059a.a("Signing out", new Object[0]);
        c(context);
        return z6 ? a2.d.b(Status.f11338r, cVar) : cVar.a(new k(cVar));
    }

    public static a2.c b(com.google.android.gms.common.api.c cVar, Context context, boolean z6) {
        f5059a.a("Revoking access", new Object[0]);
        String strE = c.b(context).e();
        c(context);
        return z6 ? f.a(strE) : cVar.a(new m(cVar));
    }

    private static void c(Context context) {
        p.a(context).b();
        Iterator it = com.google.android.gms.common.api.c.b().iterator();
        while (it.hasNext()) {
            ((com.google.android.gms.common.api.c) it.next()).e();
        }
        C0669e.a();
    }
}
