package f4;

import d4.InterfaceC1397P;
import f4.InterfaceC1470a;
import g4.C1487b;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    private final Map f15401a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15402b;

    public n(C1487b c1487b, Z.a aVar) {
        this.f15401a = c1487b;
        this.f15402b = aVar;
    }

    public InterfaceC1397P a(String str) {
        InterfaceC1470a interfaceC1470a = (InterfaceC1470a) this.f15401a.get(str);
        if (interfaceC1470a != null) {
            return interfaceC1470a.a();
        }
        synchronized (this.f15401a) {
            try {
                InterfaceC1470a interfaceC1470a2 = (InterfaceC1470a) this.f15401a.get(str);
                if (interfaceC1470a2 != null) {
                    return interfaceC1470a2.a();
                }
                InterfaceC1470a interfaceC1470aBuild = ((InterfaceC1470a.InterfaceC0227a) this.f15402b.get()).a(str).build();
                InterfaceC1397P interfaceC1397PA = interfaceC1470aBuild.a();
                this.f15401a.put(str, interfaceC1470aBuild);
                return interfaceC1397PA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
