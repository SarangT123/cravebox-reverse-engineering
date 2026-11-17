package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class U2 {
    public static InterfaceC1048q a(Object obj) {
        if (obj == null) {
            return InterfaceC1048q.f12132c;
        }
        if (obj instanceof String) {
            return new C1079u((String) obj);
        }
        if (obj instanceof Double) {
            return new C0991j((Double) obj);
        }
        if (obj instanceof Long) {
            return new C0991j(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C0991j(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C0964g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C0955f c0955f = new C0955f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c0955f.z(c0955f.w(), a(it.next()));
            }
            return c0955f;
        }
        C1024n c1024n = new C1024n();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            InterfaceC1048q interfaceC1048qA = a(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c1024n.n((String) string, interfaceC1048qA);
            }
        }
        return c1024n;
    }

    public static InterfaceC1048q b(A3 a32) {
        if (a32 == null) {
            return InterfaceC1048q.f12131b;
        }
        int iO = a32.O() - 1;
        if (iO == 1) {
            return a32.H() ? new C1079u(a32.I()) : InterfaceC1048q.f12138i;
        }
        if (iO == 2) {
            return a32.L() ? new C0991j(Double.valueOf(a32.M())) : new C0991j(null);
        }
        if (iO == 3) {
            return a32.J() ? new C0964g(Boolean.valueOf(a32.K())) : new C0964g(null);
        }
        if (iO != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listE = a32.E();
        ArrayList arrayList = new ArrayList();
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(b((A3) it.next()));
        }
        return new r(a32.G(), arrayList);
    }
}
