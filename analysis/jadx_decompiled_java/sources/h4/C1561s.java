package h4;

import h4.InterfaceC1545c;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import l4.InterfaceC1668a;
import v4.InterfaceC2005c;
import x4.InterfaceC2049a;
import x4.InterfaceC2052d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1561s implements InterfaceC1556n {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1668a f15705a;

    /* renamed from: b, reason: collision with root package name */
    final InterfaceC1545c.a f15706b;

    /* renamed from: c, reason: collision with root package name */
    final u4.r f15707c;

    public C1561s(InterfaceC1668a interfaceC1668a, InterfaceC1545c.a aVar, u4.r rVar) {
        this.f15705a = interfaceC1668a;
        this.f15706b = aVar;
        this.f15707c = rVar;
    }

    public static /* synthetic */ void b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC1555m) it.next()).b();
        }
    }

    public static /* synthetic */ u4.o c(C1561s c1561s, d4.z zVar) {
        InterfaceC1545c interfaceC1545cBuild = c1561s.f15706b.a(zVar.f15197a).b(zVar.f15198b).c(zVar.f15199c).build();
        final Set setA = interfaceC1545cBuild.a();
        return g(interfaceC1545cBuild).Y(f(interfaceC1545cBuild)).s(c1561s.e(interfaceC1545cBuild)).z(new InterfaceC2052d() { // from class: h4.p
            @Override // x4.InterfaceC2052d
            public final void accept(Object obj) {
                C1561s.d(setA, (InterfaceC2005c) obj);
            }
        }).v(new InterfaceC2049a() { // from class: h4.q
            @Override // x4.InterfaceC2049a
            public final void run() {
                C1561s.b(setA);
            }
        }).o0(c1561s.f15707c).C0(c1561s.f15707c);
    }

    public static /* synthetic */ void d(Set set, InterfaceC2005c interfaceC2005c) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC1555m) it.next()).c();
        }
    }

    static u4.l f(InterfaceC1545c interfaceC1545c) {
        return interfaceC1545c.c().m();
    }

    static u4.l g(final InterfaceC1545c interfaceC1545c) {
        Objects.requireNonNull(interfaceC1545c);
        return u4.l.O(new Callable() { // from class: h4.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return interfaceC1545c.d();
            }
        });
    }

    @Override // h4.InterfaceC1556n
    public u4.l a(final d4.z zVar) {
        return u4.l.p(new Callable() { // from class: h4.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C1561s.c(this.f15699m, zVar);
            }
        });
    }

    u4.l e(InterfaceC1545c interfaceC1545c) {
        return this.f15705a.a(interfaceC1545c.b());
    }
}
