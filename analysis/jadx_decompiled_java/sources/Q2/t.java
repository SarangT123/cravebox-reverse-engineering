package Q2;

import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class t implements InterfaceC1868b {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f4062c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Object f4063a = f4062c;

    /* renamed from: b, reason: collision with root package name */
    private volatile InterfaceC1868b f4064b;

    public t(InterfaceC1868b interfaceC1868b) {
        this.f4064b = interfaceC1868b;
    }

    @Override // r3.InterfaceC1868b
    public Object get() {
        Object obj;
        Object obj2 = this.f4063a;
        Object obj3 = f4062c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f4063a;
                if (obj == obj3) {
                    obj = this.f4064b.get();
                    this.f4063a = obj;
                    this.f4064b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
