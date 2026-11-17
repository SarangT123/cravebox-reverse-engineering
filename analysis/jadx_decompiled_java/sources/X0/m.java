package X0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import q0.InterfaceC1826l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    private final D f5387a;

    /* renamed from: b, reason: collision with root package name */
    private final LinkedHashMap f5388b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private int f5389c = 0;

    public m(D d6) {
        this.f5387a = d6;
    }

    private int f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return this.f5387a.a(obj);
    }

    public synchronized Object a(Object obj) {
        return this.f5388b.get(obj);
    }

    public synchronized int b() {
        return this.f5388b.size();
    }

    public synchronized Object c() {
        return this.f5388b.isEmpty() ? null : this.f5388b.keySet().iterator().next();
    }

    public synchronized ArrayList d(InterfaceC1826l interfaceC1826l) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList(this.f5388b.entrySet().size());
            for (Map.Entry entry : this.f5388b.entrySet()) {
                if (interfaceC1826l == null || interfaceC1826l.apply(entry.getKey())) {
                    arrayList.add(entry);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized int e() {
        return this.f5389c;
    }

    public synchronized Object g(Object obj, Object obj2) {
        Object objRemove;
        objRemove = this.f5388b.remove(obj);
        this.f5389c -= f(objRemove);
        this.f5388b.put(obj, obj2);
        this.f5389c += f(obj2);
        return objRemove;
    }

    public synchronized Object h(Object obj) {
        Object objRemove;
        objRemove = this.f5388b.remove(obj);
        this.f5389c -= f(objRemove);
        return objRemove;
    }

    public synchronized ArrayList i(InterfaceC1826l interfaceC1826l) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            Iterator it = this.f5388b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (interfaceC1826l == null || interfaceC1826l.apply(entry.getKey())) {
                    arrayList.add(entry.getValue());
                    this.f5389c -= f(entry.getValue());
                    it.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized void j() {
        if (this.f5388b.isEmpty()) {
            this.f5389c = 0;
        }
    }
}
