package h1;

import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class v implements InterfaceC1498B {

    /* renamed from: a, reason: collision with root package name */
    private final Set f15505a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    private final C1514k f15506b = new C1514k();

    private Object b(Object obj) {
        if (obj == null) {
            return obj;
        }
        synchronized (this) {
            this.f15505a.remove(obj);
        }
        return obj;
    }

    @Override // h1.InterfaceC1498B
    public Object get(int i6) {
        return b(this.f15506b.a(i6));
    }

    @Override // h1.InterfaceC1498B
    public Object pop() {
        return b(this.f15506b.f());
    }

    @Override // h1.InterfaceC1498B
    public void put(Object obj) {
        boolean zAdd;
        synchronized (this) {
            zAdd = this.f15505a.add(obj);
        }
        if (zAdd) {
            this.f15506b.e(a(obj), obj);
        }
    }
}
