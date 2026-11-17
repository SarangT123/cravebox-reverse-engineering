package v4;

import java.util.concurrent.atomic.AtomicReference;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class e extends AtomicReference implements InterfaceC2005c {
    e(Object obj) {
        super(AbstractC2161b.e(obj, "value is null"));
    }

    protected abstract void a(Object obj);

    @Override // v4.InterfaceC2005c
    public final void dispose() {
        Object andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }

    @Override // v4.InterfaceC2005c
    public final boolean e() {
        return get() == null;
    }
}
