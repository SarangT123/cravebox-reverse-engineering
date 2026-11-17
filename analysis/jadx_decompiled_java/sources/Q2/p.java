package Q2;

import com.google.firebase.components.DependencyCycleException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class p {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Q2.c f4049a;

        /* renamed from: b, reason: collision with root package name */
        private final Set f4050b = new HashSet();

        /* renamed from: c, reason: collision with root package name */
        private final Set f4051c = new HashSet();

        b(Q2.c cVar) {
            this.f4049a = cVar;
        }

        void a(b bVar) {
            this.f4050b.add(bVar);
        }

        void b(b bVar) {
            this.f4051c.add(bVar);
        }

        Q2.c c() {
            return this.f4049a;
        }

        Set d() {
            return this.f4050b;
        }

        boolean e() {
            return this.f4050b.isEmpty();
        }

        boolean f() {
            return this.f4051c.isEmpty();
        }

        void g(b bVar) {
            this.f4051c.remove(bVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c {

        /* renamed from: a, reason: collision with root package name */
        private final A f4052a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f4053b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f4052a.equals(this.f4052a) && cVar.f4053b == this.f4053b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f4052a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f4053b).hashCode();
        }

        private c(A a6, boolean z6) {
            this.f4052a = a6;
            this.f4053b = z6;
        }
    }

    static void a(List list) {
        Set<b> setC = c(list);
        Set setB = b(setC);
        int i6 = 0;
        while (!setB.isEmpty()) {
            b bVar = (b) setB.iterator().next();
            setB.remove(bVar);
            i6++;
            for (b bVar2 : bVar.d()) {
                bVar2.g(bVar);
                if (bVar2.f()) {
                    setB.add(bVar2);
                }
            }
        }
        if (i6 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 : setC) {
            if (!bVar3.f() && !bVar3.e()) {
                arrayList.add(bVar3.c());
            }
        }
        throw new DependencyCycleException(arrayList);
    }

    private static Set b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set c(List list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (q qVar : bVar.c().g()) {
                            if (qVar.e() && (set = (Set) map.get(new c(qVar.c(), qVar.g()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            Q2.c cVar = (Q2.c) it.next();
            b bVar3 = new b(cVar);
            for (A a6 : cVar.j()) {
                c cVar2 = new c(a6, !cVar.p());
                if (!map.containsKey(cVar2)) {
                    map.put(cVar2, new HashSet());
                }
                Set set2 = (Set) map.get(cVar2);
                if (!set2.isEmpty() && !cVar2.f4053b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", a6));
                }
                set2.add(bVar3);
            }
        }
    }
}
