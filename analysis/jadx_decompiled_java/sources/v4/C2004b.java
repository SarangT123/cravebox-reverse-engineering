package v4;

import M4.i;
import io.reactivex.exceptions.CompositeException;
import java.util.ArrayList;
import w4.AbstractC2033a;
import y4.InterfaceC2133b;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: v4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2004b implements InterfaceC2005c, InterfaceC2133b {

    /* renamed from: m, reason: collision with root package name */
    i f17580m;

    /* renamed from: n, reason: collision with root package name */
    volatile boolean f17581n;

    @Override // y4.InterfaceC2133b
    public boolean a(InterfaceC2005c interfaceC2005c) {
        AbstractC2161b.e(interfaceC2005c, "disposables is null");
        if (this.f17581n) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f17581n) {
                    return false;
                }
                i iVar = this.f17580m;
                if (iVar != null && iVar.e(interfaceC2005c)) {
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    @Override // y4.InterfaceC2133b
    public boolean b(InterfaceC2005c interfaceC2005c) {
        AbstractC2161b.e(interfaceC2005c, "disposable is null");
        if (!this.f17581n) {
            synchronized (this) {
                try {
                    if (!this.f17581n) {
                        i iVar = this.f17580m;
                        if (iVar == null) {
                            iVar = new i();
                            this.f17580m = iVar;
                        }
                        iVar.a(interfaceC2005c);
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

    void d(i iVar) {
        if (iVar == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : iVar.b()) {
            if (obj instanceof InterfaceC2005c) {
                try {
                    ((InterfaceC2005c) obj).dispose();
                } catch (Throwable th) {
                    AbstractC2033a.a(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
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
        if (this.f17581n) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f17581n) {
                    return;
                }
                this.f17581n = true;
                i iVar = this.f17580m;
                this.f17580m = null;
                d(iVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return this.f17581n;
    }
}
