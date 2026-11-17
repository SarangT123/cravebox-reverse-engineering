package f0;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import v4.InterfaceC2005c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1460d {

    /* renamed from: a, reason: collision with root package name */
    private final Map f15351a = new HashMap();

    public synchronized void a() {
        Iterator it = this.f15351a.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC2005c interfaceC2005c = (InterfaceC2005c) ((Map.Entry) it.next()).getValue();
            it.remove();
            if (!interfaceC2005c.e()) {
                interfaceC2005c.dispose();
            }
        }
    }

    public synchronized boolean b(String str) {
        InterfaceC2005c interfaceC2005c = (InterfaceC2005c) this.f15351a.remove(str);
        if (interfaceC2005c == null) {
            return false;
        }
        if (!interfaceC2005c.e()) {
            interfaceC2005c.dispose();
        }
        return true;
    }

    public synchronized void c(String str, InterfaceC2005c interfaceC2005c) {
        InterfaceC2005c interfaceC2005c2 = (InterfaceC2005c) this.f15351a.put(str, interfaceC2005c);
        if (interfaceC2005c2 != null && !interfaceC2005c2.e()) {
            interfaceC2005c2.dispose();
        }
    }
}
