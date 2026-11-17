package u0;

import r0.AbstractC1855a;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1953c extends AbstractC1951a {
    C1953c(Object obj, g gVar, AbstractC1951a.c cVar, Throwable th) {
        super(obj, gVar, cVar, th, true);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f17433m) {
                    return;
                }
                Object objF = this.f17434n.f();
                AbstractC1855a.K("FinalizerCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f17434n)), objF == null ? null : objF.getClass().getName());
                this.f17434n.d();
            }
        } finally {
            super.finalize();
        }
    }

    @Override // u0.AbstractC1951a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // u0.AbstractC1951a
    /* renamed from: k */
    public AbstractC1951a clone() {
        return this;
    }
}
