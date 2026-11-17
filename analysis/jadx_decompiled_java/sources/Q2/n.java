package Q2;

import Q2.n;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import j3.InterfaceC1599a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import r3.InterfaceC1867a;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class n implements d, InterfaceC1599a {

    /* renamed from: i, reason: collision with root package name */
    private static final InterfaceC1868b f4035i = new InterfaceC1868b() { // from class: Q2.j
        @Override // r3.InterfaceC1868b
        public final Object get() {
            return Collections.EMPTY_SET;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final Map f4036a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f4037b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f4038c;

    /* renamed from: d, reason: collision with root package name */
    private final List f4039d;

    /* renamed from: e, reason: collision with root package name */
    private Set f4040e;

    /* renamed from: f, reason: collision with root package name */
    private final s f4041f;

    /* renamed from: g, reason: collision with root package name */
    private final AtomicReference f4042g;

    /* renamed from: h, reason: collision with root package name */
    private final i f4043h;

    public static /* synthetic */ Object j(n nVar, c cVar) {
        nVar.getClass();
        return cVar.h().a(new B(cVar, nVar));
    }

    public static b m(Executor executor) {
        return new b(executor);
    }

    private void n(List list) {
        int i6;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f4039d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((InterfaceC1868b) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f4043h.a(componentRegistrar));
                        it.remove();
                    }
                } catch (InvalidRegistrarException e6) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e6);
                }
            }
            Iterator it2 = list.iterator();
            while (true) {
                i6 = 0;
                if (!it2.hasNext()) {
                    break;
                }
                Object[] array = ((c) it2.next()).j().toArray();
                int length = array.length;
                while (true) {
                    if (i6 < length) {
                        Object obj = array[i6];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f4040e.contains(obj.toString())) {
                                it2.remove();
                                break;
                            }
                            this.f4040e.add(obj.toString());
                        }
                        i6++;
                    }
                }
            }
            if (this.f4036a.isEmpty()) {
                p.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f4036a.keySet());
                arrayList2.addAll(list);
                p.a(arrayList2);
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                final c cVar = (c) it3.next();
                this.f4036a.put(cVar, new t(new InterfaceC1868b() { // from class: Q2.k
                    @Override // r3.InterfaceC1868b
                    public final Object get() {
                        return n.j(this.f4029a, cVar);
                    }
                }));
            }
            arrayList.addAll(t(list));
            arrayList.addAll(u());
            s();
        }
        int size = arrayList.size();
        while (i6 < size) {
            Object obj2 = arrayList.get(i6);
            i6++;
            ((Runnable) obj2).run();
        }
        r();
    }

    private void o(Map map, boolean z6) {
        for (Map.Entry entry : map.entrySet()) {
            c cVar = (c) entry.getKey();
            InterfaceC1868b interfaceC1868b = (InterfaceC1868b) entry.getValue();
            if (cVar.n() || (cVar.o() && z6)) {
                interfaceC1868b.get();
            }
        }
        this.f4041f.f();
    }

    private static List q(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    private void r() {
        Boolean bool = (Boolean) this.f4042g.get();
        if (bool != null) {
            o(this.f4036a, bool.booleanValue());
        }
    }

    private void s() {
        for (c cVar : this.f4036a.keySet()) {
            for (q qVar : cVar.g()) {
                if (qVar.g() && !this.f4038c.containsKey(qVar.c())) {
                    this.f4038c.put(qVar.c(), u.b(Collections.EMPTY_SET));
                } else if (this.f4037b.containsKey(qVar.c())) {
                    continue;
                } else {
                    if (qVar.f()) {
                        throw new MissingDependencyException(String.format("Unsatisfied dependency for component %s: %s", cVar, qVar.c()));
                    }
                    if (!qVar.g()) {
                        this.f4037b.put(qVar.c(), y.e());
                    }
                }
            }
        }
    }

    private List t(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.p()) {
                final InterfaceC1868b interfaceC1868b = (InterfaceC1868b) this.f4036a.get(cVar);
                for (A a6 : cVar.j()) {
                    if (this.f4037b.containsKey(a6)) {
                        final y yVar = (y) ((InterfaceC1868b) this.f4037b.get(a6));
                        arrayList.add(new Runnable() { // from class: Q2.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                yVar.g(interfaceC1868b);
                            }
                        });
                    } else {
                        this.f4037b.put(a6, interfaceC1868b);
                    }
                }
            }
        }
        return arrayList;
    }

    private List u() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f4036a.entrySet()) {
            c cVar = (c) entry.getKey();
            if (!cVar.p()) {
                InterfaceC1868b interfaceC1868b = (InterfaceC1868b) entry.getValue();
                for (A a6 : cVar.j()) {
                    if (!map.containsKey(a6)) {
                        map.put(a6, new HashSet());
                    }
                    ((Set) map.get(a6)).add(interfaceC1868b);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f4038c.containsKey(entry2.getKey())) {
                final u uVar = (u) this.f4038c.get(entry2.getKey());
                for (final InterfaceC1868b interfaceC1868b2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: Q2.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            uVar.a(interfaceC1868b2);
                        }
                    });
                }
            } else {
                this.f4038c.put((A) entry2.getKey(), u.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // Q2.d
    public InterfaceC1867a b(A a6) {
        InterfaceC1868b interfaceC1868bF = f(a6);
        return interfaceC1868bF == null ? y.e() : interfaceC1868bF instanceof y ? (y) interfaceC1868bF : y.f(interfaceC1868bF);
    }

    @Override // Q2.d
    public synchronized InterfaceC1868b f(A a6) {
        z.c(a6, "Null interface requested.");
        return (InterfaceC1868b) this.f4037b.get(a6);
    }

    @Override // Q2.d
    public synchronized InterfaceC1868b i(A a6) {
        u uVar = (u) this.f4038c.get(a6);
        if (uVar != null) {
            return uVar;
        }
        return f4035i;
    }

    public void p(boolean z6) {
        HashMap map;
        if (com.facebook.jni.a.a(this.f4042g, null, Boolean.valueOf(z6))) {
            synchronized (this) {
                map = new HashMap(this.f4036a);
            }
            o(map, z6);
        }
    }

    private n(Executor executor, Iterable iterable, Collection collection, i iVar) {
        this.f4036a = new HashMap();
        this.f4037b = new HashMap();
        this.f4038c = new HashMap();
        this.f4040e = new HashSet();
        this.f4042g = new AtomicReference();
        s sVar = new s(executor);
        this.f4041f = sVar;
        this.f4043h = iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c.q(sVar, s.class, o3.d.class, o3.c.class));
        arrayList.add(c.q(this, InterfaceC1599a.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        this.f4039d = q(iterable);
        n(arrayList);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final Executor f4044a;

        /* renamed from: b, reason: collision with root package name */
        private final List f4045b = new ArrayList();

        /* renamed from: c, reason: collision with root package name */
        private final List f4046c = new ArrayList();

        /* renamed from: d, reason: collision with root package name */
        private i f4047d = i.f4028a;

        b(Executor executor) {
            this.f4044a = executor;
        }

        public b b(c cVar) {
            this.f4046c.add(cVar);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.f4045b.add(new InterfaceC1868b() { // from class: Q2.o
                @Override // r3.InterfaceC1868b
                public final Object get() {
                    return n.b.a(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.f4045b.addAll(collection);
            return this;
        }

        public n e() {
            return new n(this.f4044a, this.f4045b, this.f4046c, this.f4047d);
        }

        public b f(i iVar) {
            this.f4047d = iVar;
            return this;
        }

        public static /* synthetic */ ComponentRegistrar a(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
