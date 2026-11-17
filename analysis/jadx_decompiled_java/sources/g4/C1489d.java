package g4;

import f4.InterfaceC1470a;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: g4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1489d extends WeakReference {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: g4.d$a */
    public interface a {
        C1489d a(InterfaceC1470a interfaceC1470a);
    }

    C1489d(InterfaceC1470a interfaceC1470a) {
        super(interfaceC1470a);
    }

    boolean a(Object obj) {
        InterfaceC1470a interfaceC1470a = (InterfaceC1470a) get();
        return (obj instanceof InterfaceC1470a) && interfaceC1470a != null && interfaceC1470a.a() == ((InterfaceC1470a) obj).a();
    }

    public boolean b() {
        return get() == 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WeakReference)) {
            return false;
        }
        InterfaceC1470a interfaceC1470a = (InterfaceC1470a) get();
        Object obj2 = ((WeakReference) obj).get();
        return interfaceC1470a != null && (obj2 instanceof InterfaceC1470a) && interfaceC1470a.a().equals(((InterfaceC1470a) obj2).a());
    }

    public int hashCode() {
        if (get() != 0) {
            return ((InterfaceC1470a) get()).hashCode();
        }
        return 0;
    }
}
