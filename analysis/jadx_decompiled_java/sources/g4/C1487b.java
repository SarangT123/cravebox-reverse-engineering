package g4;

import f4.InterfaceC1470a;
import g4.C1489d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: g4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1487b implements Map {

    /* renamed from: m, reason: collision with root package name */
    private final HashMap f15423m;

    /* renamed from: n, reason: collision with root package name */
    private final C1489d.a f15424n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: g4.b$a */
    class a implements C1489d.a {
        a() {
        }

        @Override // g4.C1489d.a
        public C1489d a(InterfaceC1470a interfaceC1470a) {
            return new C1489d(interfaceC1470a);
        }
    }

    public C1487b() {
        this(new a());
    }

    private void a() {
        Iterator it = this.f15423m.entrySet().iterator();
        while (it.hasNext()) {
            if (((C1489d) ((Map.Entry) it.next()).getValue()).b()) {
                it.remove();
            }
        }
    }

    @Override // java.util.Map
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1470a get(Object obj) {
        C1489d c1489d = (C1489d) this.f15423m.get(obj);
        if (c1489d != null) {
            return (InterfaceC1470a) c1489d.get();
        }
        return null;
    }

    @Override // java.util.Map
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1470a put(String str, InterfaceC1470a interfaceC1470a) {
        this.f15423m.put(str, this.f15424n.a(interfaceC1470a));
        a();
        return interfaceC1470a;
    }

    @Override // java.util.Map
    public void clear() {
        this.f15423m.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f15423m.containsKey(obj) && get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Iterator it = this.f15423m.values().iterator();
        while (it.hasNext()) {
            if (((C1489d) it.next()).a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC1470a remove(Object obj) {
        C1489d c1489d = (C1489d) this.f15423m.remove(obj);
        a();
        if (c1489d != null) {
            return (InterfaceC1470a) c1489d.get();
        }
        return null;
    }

    @Override // java.util.Map
    public Set entrySet() {
        HashSet hashSet = new HashSet();
        for (Map.Entry entry : this.f15423m.entrySet()) {
            C1489d c1489d = (C1489d) entry.getValue();
            if (!c1489d.b()) {
                hashSet.add(new C1486a((String) entry.getKey(), this.f15424n.a((InterfaceC1470a) c1489d.get())));
            }
        }
        return hashSet;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        a();
        return this.f15423m.isEmpty();
    }

    @Override // java.util.Map
    public Set keySet() {
        return this.f15423m.keySet();
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put((String) entry.getKey(), (InterfaceC1470a) entry.getValue());
        }
    }

    @Override // java.util.Map
    public int size() {
        a();
        return this.f15423m.size();
    }

    @Override // java.util.Map
    public Collection values() {
        ArrayList arrayList = new ArrayList();
        for (C1489d c1489d : this.f15423m.values()) {
            if (!c1489d.b()) {
                arrayList.add((InterfaceC1470a) c1489d.get());
            }
        }
        return arrayList;
    }

    C1487b(C1489d.a aVar) {
        this.f15423m = new HashMap();
        this.f15424n = aVar;
    }
}
