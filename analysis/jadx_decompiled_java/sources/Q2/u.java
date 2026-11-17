package Q2;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class u implements InterfaceC1868b {

    /* renamed from: b, reason: collision with root package name */
    private volatile Set f4066b = null;

    /* renamed from: a, reason: collision with root package name */
    private volatile Set f4065a = Collections.newSetFromMap(new ConcurrentHashMap());

    u(Collection collection) {
        this.f4065a.addAll(collection);
    }

    static u b(Collection collection) {
        return new u((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator it = this.f4065a.iterator();
            while (it.hasNext()) {
                this.f4066b.add(((InterfaceC1868b) it.next()).get());
            }
            this.f4065a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void a(InterfaceC1868b interfaceC1868b) {
        try {
            if (this.f4066b == null) {
                this.f4065a.add(interfaceC1868b);
            } else {
                this.f4066b.add(interfaceC1868b.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // r3.InterfaceC1868b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f4066b == null) {
            synchronized (this) {
                try {
                    if (this.f4066b == null) {
                        this.f4066b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } finally {
                }
            }
        }
        return Collections.unmodifiableSet(this.f4066b);
    }
}
