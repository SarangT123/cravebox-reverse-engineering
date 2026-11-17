package r;

import androidx.core.util.Pools$SimplePool;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e extends Pools$SimplePool {

    /* renamed from: c, reason: collision with root package name */
    private final Object f17079c;

    public e(int i6) {
        super(i6);
        this.f17079c = new Object();
    }

    @Override // androidx.core.util.Pools$SimplePool, r.d
    public Object acquire() {
        Object objAcquire;
        synchronized (this.f17079c) {
            objAcquire = super.acquire();
        }
        return objAcquire;
    }

    @Override // androidx.core.util.Pools$SimplePool, r.d
    public boolean release(Object instance) {
        boolean zRelease;
        m.f(instance, "instance");
        synchronized (this.f17079c) {
            zRelease = super.release(instance);
        }
        return zRelease;
    }
}
