package l4;

import java.util.Iterator;
import java.util.concurrent.PriorityBlockingQueue;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class h {

    /* renamed from: a, reason: collision with root package name */
    private final PriorityBlockingQueue f16331a = new PriorityBlockingQueue();

    h() {
    }

    public void a(g gVar) {
        this.f16331a.add(gVar);
    }

    public boolean b() {
        return this.f16331a.isEmpty();
    }

    public boolean c(g gVar) {
        Iterator it = this.f16331a.iterator();
        while (it.hasNext()) {
            g gVar2 = (g) it.next();
            if (gVar2 == gVar) {
                return this.f16331a.remove(gVar2);
            }
        }
        return false;
    }

    public g d() {
        return (g) this.f16331a.take();
    }

    public g e() {
        return (g) this.f16331a.poll();
    }
}
