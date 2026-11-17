package y4;

import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import v4.InterfaceC2005c;
import w4.AbstractC2033a;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e implements InterfaceC2005c, InterfaceC2133b {

    /* renamed from: m, reason: collision with root package name */
    List f18173m;

    /* renamed from: n, reason: collision with root package name */
    volatile boolean f18174n;

    @Override // y4.InterfaceC2133b
    public boolean a(InterfaceC2005c interfaceC2005c) {
        AbstractC2161b.e(interfaceC2005c, "Disposable item is null");
        if (this.f18174n) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f18174n) {
                    return false;
                }
                List list = this.f18173m;
                if (list != null && list.remove(interfaceC2005c)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // y4.InterfaceC2133b
    public boolean b(InterfaceC2005c interfaceC2005c) {
        AbstractC2161b.e(interfaceC2005c, "d is null");
        if (!this.f18174n) {
            synchronized (this) {
                try {
                    if (!this.f18174n) {
                        List linkedList = this.f18173m;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f18173m = linkedList;
                        }
                        linkedList.add(interfaceC2005c);
                        return true;
                    }
                } finally {
                }
            }
        }
        interfaceC2005c.dispose();
        return false;
    }

    @Override // y4.InterfaceC2133b
    public boolean c(InterfaceC2005c interfaceC2005c) {
        if (!a(interfaceC2005c)) {
            return false;
        }
        interfaceC2005c.dispose();
        return true;
    }

    void d(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                ((InterfaceC2005c) it.next()).dispose();
            } catch (Throwable th) {
                AbstractC2033a.a(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw M4.f.e((Throwable) arrayList.get(0));
        }
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
        if (this.f18174n) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f18174n) {
                    return;
                }
                this.f18174n = true;
                List list = this.f18173m;
                this.f18173m = null;
                d(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return this.f18174n;
    }
}
