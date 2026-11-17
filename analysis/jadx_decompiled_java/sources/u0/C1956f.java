package u0;

import com.facebook.common.references.SharedReference;
import q0.AbstractC1825k;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1956f extends AbstractC1951a {
    private C1956f(SharedReference sharedReference, AbstractC1951a.c cVar, Throwable th) {
        super(sharedReference, cVar, th);
    }

    @Override // u0.AbstractC1951a
    /* renamed from: k */
    public AbstractC1951a clone() {
        AbstractC1825k.i(Y());
        return new C1956f(this.f17434n, this.f17435o, this.f17436p);
    }

    C1956f(Object obj, g gVar, AbstractC1951a.c cVar, Throwable th) {
        super(obj, gVar, cVar, th, false);
    }
}
