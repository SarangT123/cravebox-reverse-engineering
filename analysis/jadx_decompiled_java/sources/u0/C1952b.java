package u0;

import com.facebook.common.references.SharedReference;
import q0.AbstractC1825k;
import r0.AbstractC1855a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1952b extends AbstractC1951a {
    private C1952b(SharedReference sharedReference, AbstractC1951a.c cVar, Throwable th) {
        super(sharedReference, cVar, th);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f17433m) {
                    super.finalize();
                    return;
                }
                Object objF = this.f17434n.f();
                AbstractC1855a.K("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f17434n)), objF == null ? null : objF.getClass().getName());
                AbstractC1951a.c cVar = this.f17435o;
                if (cVar != null) {
                    cVar.a(this.f17434n, this.f17436p);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // u0.AbstractC1951a
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public AbstractC1951a clone() {
        AbstractC1825k.i(Y());
        return new C1952b(this.f17434n, this.f17435o, this.f17436p != null ? new Throwable() : null);
    }

    C1952b(Object obj, g gVar, AbstractC1951a.c cVar, Throwable th) {
        super(obj, gVar, cVar, th, true);
    }
}
