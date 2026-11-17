package androidx.lifecycle;

import androidx.lifecycle.AbstractC0631g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import k.C1617a;
import k.C1618b;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m extends AbstractC0631g {

    /* renamed from: j, reason: collision with root package name */
    public static final a f9167j = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final boolean f9168b;

    /* renamed from: c, reason: collision with root package name */
    private C1617a f9169c;

    /* renamed from: d, reason: collision with root package name */
    private AbstractC0631g.b f9170d;

    /* renamed from: e, reason: collision with root package name */
    private final WeakReference f9171e;

    /* renamed from: f, reason: collision with root package name */
    private int f9172f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f9173g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f9174h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f9175i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final AbstractC0631g.b a(AbstractC0631g.b state1, AbstractC0631g.b bVar) {
            kotlin.jvm.internal.m.f(state1, "state1");
            return (bVar == null || bVar.compareTo(state1) >= 0) ? state1 : bVar;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private AbstractC0631g.b f9176a;

        /* renamed from: b, reason: collision with root package name */
        private InterfaceC0634j f9177b;

        public b(k kVar, AbstractC0631g.b initialState) {
            kotlin.jvm.internal.m.f(initialState, "initialState");
            kotlin.jvm.internal.m.c(kVar);
            this.f9177b = n.f(kVar);
            this.f9176a = initialState;
        }

        public final void a(l lVar, AbstractC0631g.a event) {
            kotlin.jvm.internal.m.f(event, "event");
            AbstractC0631g.b bVarJ = event.j();
            this.f9176a = m.f9167j.a(this.f9176a, bVarJ);
            InterfaceC0634j interfaceC0634j = this.f9177b;
            kotlin.jvm.internal.m.c(lVar);
            interfaceC0634j.c(lVar, event);
            this.f9176a = bVarJ;
        }

        public final AbstractC0631g.b b() {
            return this.f9176a;
        }
    }

    private m(l lVar, boolean z6) {
        this.f9168b = z6;
        this.f9169c = new C1617a();
        this.f9170d = AbstractC0631g.b.INITIALIZED;
        this.f9175i = new ArrayList();
        this.f9171e = new WeakReference(lVar);
    }

    private final void d(l lVar) {
        Iterator itDescendingIterator = this.f9169c.descendingIterator();
        kotlin.jvm.internal.m.e(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.f9174h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            kotlin.jvm.internal.m.e(entry, "next()");
            k kVar = (k) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f9170d) > 0 && !this.f9174h && this.f9169c.contains(kVar)) {
                AbstractC0631g.a aVarA = AbstractC0631g.a.Companion.a(bVar.b());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                l(aVarA.j());
                bVar.a(lVar, aVarA);
                k();
            }
        }
    }

    private final AbstractC0631g.b e(k kVar) {
        b bVar;
        Map.Entry entryN = this.f9169c.n(kVar);
        AbstractC0631g.b bVar2 = null;
        AbstractC0631g.b bVarB = (entryN == null || (bVar = (b) entryN.getValue()) == null) ? null : bVar.b();
        if (!this.f9175i.isEmpty()) {
            bVar2 = (AbstractC0631g.b) this.f9175i.get(r0.size() - 1);
        }
        a aVar = f9167j;
        return aVar.a(aVar.a(this.f9170d, bVarB), bVar2);
    }

    private final void f(String str) {
        if (!this.f9168b || j.c.f().b()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void g(l lVar) {
        C1618b.d dVarE = this.f9169c.e();
        kotlin.jvm.internal.m.e(dVarE, "observerMap.iteratorWithAdditions()");
        while (dVarE.hasNext() && !this.f9174h) {
            Map.Entry entry = (Map.Entry) dVarE.next();
            k kVar = (k) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f9170d) < 0 && !this.f9174h && this.f9169c.contains(kVar)) {
                l(bVar.b());
                AbstractC0631g.a aVarB = AbstractC0631g.a.Companion.b(bVar.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(lVar, aVarB);
                k();
            }
        }
    }

    private final boolean i() {
        if (this.f9169c.size() == 0) {
            return true;
        }
        Map.Entry entryC = this.f9169c.c();
        kotlin.jvm.internal.m.c(entryC);
        AbstractC0631g.b bVarB = ((b) entryC.getValue()).b();
        Map.Entry entryF = this.f9169c.f();
        kotlin.jvm.internal.m.c(entryF);
        AbstractC0631g.b bVarB2 = ((b) entryF.getValue()).b();
        return bVarB == bVarB2 && this.f9170d == bVarB2;
    }

    private final void j(AbstractC0631g.b bVar) {
        AbstractC0631g.b bVar2 = this.f9170d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == AbstractC0631g.b.INITIALIZED && bVar == AbstractC0631g.b.DESTROYED) {
            throw new IllegalStateException(("no event down from " + this.f9170d + " in component " + this.f9171e.get()).toString());
        }
        this.f9170d = bVar;
        if (this.f9173g || this.f9172f != 0) {
            this.f9174h = true;
            return;
        }
        this.f9173g = true;
        n();
        this.f9173g = false;
        if (this.f9170d == AbstractC0631g.b.DESTROYED) {
            this.f9169c = new C1617a();
        }
    }

    private final void k() {
        this.f9175i.remove(r0.size() - 1);
    }

    private final void l(AbstractC0631g.b bVar) {
        this.f9175i.add(bVar);
    }

    private final void n() {
        l lVar = (l) this.f9171e.get();
        if (lVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.f9174h = false;
            AbstractC0631g.b bVar = this.f9170d;
            Map.Entry entryC = this.f9169c.c();
            kotlin.jvm.internal.m.c(entryC);
            if (bVar.compareTo(((b) entryC.getValue()).b()) < 0) {
                d(lVar);
            }
            Map.Entry entryF = this.f9169c.f();
            if (!this.f9174h && entryF != null && this.f9170d.compareTo(((b) entryF.getValue()).b()) > 0) {
                g(lVar);
            }
        }
        this.f9174h = false;
    }

    @Override // androidx.lifecycle.AbstractC0631g
    public void a(k observer) {
        l lVar;
        kotlin.jvm.internal.m.f(observer, "observer");
        f("addObserver");
        AbstractC0631g.b bVar = this.f9170d;
        AbstractC0631g.b bVar2 = AbstractC0631g.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = AbstractC0631g.b.INITIALIZED;
        }
        b bVar3 = new b(observer, bVar2);
        if (((b) this.f9169c.l(observer, bVar3)) == null && (lVar = (l) this.f9171e.get()) != null) {
            boolean z6 = this.f9172f != 0 || this.f9173g;
            AbstractC0631g.b bVarE = e(observer);
            this.f9172f++;
            while (bVar3.b().compareTo(bVarE) < 0 && this.f9169c.contains(observer)) {
                l(bVar3.b());
                AbstractC0631g.a aVarB = AbstractC0631g.a.Companion.b(bVar3.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(lVar, aVarB);
                k();
                bVarE = e(observer);
            }
            if (!z6) {
                n();
            }
            this.f9172f--;
        }
    }

    @Override // androidx.lifecycle.AbstractC0631g
    public AbstractC0631g.b b() {
        return this.f9170d;
    }

    @Override // androidx.lifecycle.AbstractC0631g
    public void c(k observer) {
        kotlin.jvm.internal.m.f(observer, "observer");
        f("removeObserver");
        this.f9169c.m(observer);
    }

    public void h(AbstractC0631g.a event) {
        kotlin.jvm.internal.m.f(event, "event");
        f("handleLifecycleEvent");
        j(event.j());
    }

    public void m(AbstractC0631g.b state) {
        kotlin.jvm.internal.m.f(state, "state");
        f("setCurrentState");
        j(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(l provider) {
        this(provider, true);
        kotlin.jvm.internal.m.f(provider, "provider");
    }
}
