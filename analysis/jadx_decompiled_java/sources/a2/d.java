package a2;

import b2.C0679o;
import c2.AbstractC0733p;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {
    public static c a(e eVar, com.google.android.gms.common.api.c cVar) {
        AbstractC0733p.m(eVar, "Result must not be null");
        AbstractC0733p.b(!eVar.c().l(), "Status code must not be SUCCESS");
        g gVar = new g(cVar, eVar);
        gVar.f(eVar);
        return gVar;
    }

    public static c b(Status status, com.google.android.gms.common.api.c cVar) {
        AbstractC0733p.m(status, "Result must not be null");
        C0679o c0679o = new C0679o(cVar);
        c0679o.f(status);
        return c0679o;
    }
}
