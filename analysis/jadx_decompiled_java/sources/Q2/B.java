package Q2;

import com.google.firebase.components.DependencyException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import o3.C1746a;
import r3.InterfaceC1867a;
import r3.InterfaceC1868b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class B implements d {

    /* renamed from: a, reason: collision with root package name */
    private final Set f3999a;

    /* renamed from: b, reason: collision with root package name */
    private final Set f4000b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f4001c;

    /* renamed from: d, reason: collision with root package name */
    private final Set f4002d;

    /* renamed from: e, reason: collision with root package name */
    private final Set f4003e;

    /* renamed from: f, reason: collision with root package name */
    private final Set f4004f;

    /* renamed from: g, reason: collision with root package name */
    private final d f4005g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a implements o3.c {

        /* renamed from: a, reason: collision with root package name */
        private final Set f4006a;

        /* renamed from: b, reason: collision with root package name */
        private final o3.c f4007b;

        public a(Set set, o3.c cVar) {
            this.f4006a = set;
            this.f4007b = cVar;
        }

        @Override // o3.c
        public void a(C1746a c1746a) {
            if (!this.f4006a.contains(c1746a.b())) {
                throw new DependencyException(String.format("Attempting to publish an undeclared event %s.", c1746a));
            }
            this.f4007b.a(c1746a);
        }
    }

    B(c cVar, d dVar) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (q qVar : cVar.g()) {
            if (qVar.e()) {
                if (qVar.g()) {
                    hashSet4.add(qVar.c());
                } else {
                    hashSet.add(qVar.c());
                }
            } else if (qVar.d()) {
                hashSet3.add(qVar.c());
            } else if (qVar.g()) {
                hashSet5.add(qVar.c());
            } else {
                hashSet2.add(qVar.c());
            }
        }
        if (!cVar.k().isEmpty()) {
            hashSet.add(A.b(o3.c.class));
        }
        this.f3999a = Collections.unmodifiableSet(hashSet);
        this.f4000b = Collections.unmodifiableSet(hashSet2);
        this.f4001c = Collections.unmodifiableSet(hashSet3);
        this.f4002d = Collections.unmodifiableSet(hashSet4);
        this.f4003e = Collections.unmodifiableSet(hashSet5);
        this.f4004f = cVar.k();
        this.f4005g = dVar;
    }

    @Override // Q2.d
    public Object a(Class cls) {
        if (!this.f3999a.contains(A.b(cls))) {
            throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objA = this.f4005g.a(cls);
        return !cls.equals(o3.c.class) ? objA : new a(this.f4004f, (o3.c) objA);
    }

    @Override // Q2.d
    public InterfaceC1867a b(A a6) {
        if (this.f4001c.contains(a6)) {
            return this.f4005g.b(a6);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", a6));
    }

    @Override // Q2.d
    public InterfaceC1868b c(Class cls) {
        return f(A.b(cls));
    }

    @Override // Q2.d
    public Object e(A a6) {
        if (this.f3999a.contains(a6)) {
            return this.f4005g.e(a6);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", a6));
    }

    @Override // Q2.d
    public InterfaceC1868b f(A a6) {
        if (this.f4000b.contains(a6)) {
            return this.f4005g.f(a6);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", a6));
    }

    @Override // Q2.d
    public InterfaceC1867a g(Class cls) {
        return b(A.b(cls));
    }

    @Override // Q2.d
    public Set h(A a6) {
        if (this.f4002d.contains(a6)) {
            return this.f4005g.h(a6);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", a6));
    }

    @Override // Q2.d
    public InterfaceC1868b i(A a6) {
        if (this.f4003e.contains(a6)) {
            return this.f4005g.i(a6);
        }
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", a6));
    }
}
