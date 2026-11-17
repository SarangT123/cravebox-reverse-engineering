package N1;

import H1.g;
import J1.c;
import O1.AbstractC0361k;
import O1.InterfaceC0353c;
import O1.InterfaceC0354d;
import P1.a;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a, reason: collision with root package name */
    private final Context f3403a;

    /* renamed from: b, reason: collision with root package name */
    private final H1.e f3404b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC0354d f3405c;

    /* renamed from: d, reason: collision with root package name */
    private final x f3406d;

    /* renamed from: e, reason: collision with root package name */
    private final Executor f3407e;

    /* renamed from: f, reason: collision with root package name */
    private final P1.a f3408f;

    /* renamed from: g, reason: collision with root package name */
    private final Q1.a f3409g;

    /* renamed from: h, reason: collision with root package name */
    private final Q1.a f3410h;

    /* renamed from: i, reason: collision with root package name */
    private final InterfaceC0353c f3411i;

    public r(Context context, H1.e eVar, InterfaceC0354d interfaceC0354d, x xVar, Executor executor, P1.a aVar, Q1.a aVar2, Q1.a aVar3, InterfaceC0353c interfaceC0353c) {
        this.f3403a = context;
        this.f3404b = eVar;
        this.f3405c = interfaceC0354d;
        this.f3406d = xVar;
        this.f3407e = executor;
        this.f3408f = aVar;
        this.f3409g = aVar2;
        this.f3410h = aVar3;
        this.f3411i = interfaceC0353c;
    }

    public static /* synthetic */ Object b(r rVar, Iterable iterable, G1.p pVar, long j6) {
        rVar.f3405c.m0(iterable);
        rVar.f3405c.d0(pVar, rVar.f3409g.a() + j6);
        return null;
    }

    public static /* synthetic */ Object c(r rVar) {
        rVar.f3411i.i();
        return null;
    }

    public static /* synthetic */ Object e(r rVar, Iterable iterable) {
        rVar.f3405c.j(iterable);
        return null;
    }

    public static /* synthetic */ Object f(r rVar, G1.p pVar, int i6) {
        rVar.f3406d.a(pVar, i6 + 1);
        return null;
    }

    public static /* synthetic */ Object g(r rVar, G1.p pVar, long j6) {
        rVar.f3405c.d0(pVar, rVar.f3409g.a() + j6);
        return null;
    }

    public static /* synthetic */ Object h(r rVar, Map map) {
        rVar.getClass();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            rVar.f3411i.h(((Integer) r0.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) ((Map.Entry) it.next()).getKey());
        }
        return null;
    }

    public static /* synthetic */ void i(final r rVar, final G1.p pVar, final int i6, Runnable runnable) {
        rVar.getClass();
        try {
            try {
                P1.a aVar = rVar.f3408f;
                final InterfaceC0354d interfaceC0354d = rVar.f3405c;
                Objects.requireNonNull(interfaceC0354d);
                aVar.f(new a.InterfaceC0075a() { // from class: N1.i
                    @Override // P1.a.InterfaceC0075a
                    public final Object execute() {
                        return Integer.valueOf(interfaceC0354d.a());
                    }
                });
                if (rVar.k()) {
                    rVar.l(pVar, i6);
                } else {
                    rVar.f3408f.f(new a.InterfaceC0075a() { // from class: N1.j
                        @Override // P1.a.InterfaceC0075a
                        public final Object execute() {
                            return r.f(this.f3384a, pVar, i6);
                        }
                    });
                }
                runnable.run();
            } catch (SynchronizationException unused) {
                rVar.f3406d.a(pVar, i6 + 1);
                runnable.run();
            }
        } catch (Throwable th) {
            runnable.run();
            throw th;
        }
    }

    public G1.i j(H1.m mVar) {
        P1.a aVar = this.f3408f;
        final InterfaceC0353c interfaceC0353c = this.f3411i;
        Objects.requireNonNull(interfaceC0353c);
        return mVar.b(G1.i.a().i(this.f3409g.a()).o(this.f3410h.a()).n("GDT_CLIENT_METRICS").h(new G1.h(E1.c.b("proto"), ((J1.a) aVar.f(new a.InterfaceC0075a() { // from class: N1.h
            @Override // P1.a.InterfaceC0075a
            public final Object execute() {
                return interfaceC0353c.k();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f3403a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public H1.g l(final G1.p pVar, int i6) {
        H1.g gVarA;
        H1.m mVarA = this.f3404b.a(pVar.b());
        H1.g gVarE = H1.g.e(0L);
        final long j6 = 0;
        while (((Boolean) this.f3408f.f(new a.InterfaceC0075a() { // from class: N1.k
            @Override // P1.a.InterfaceC0075a
            public final Object execute() {
                return Boolean.valueOf(this.f3387a.f3405c.b0(pVar));
            }
        })).booleanValue()) {
            final Iterable iterable = (Iterable) this.f3408f.f(new a.InterfaceC0075a() { // from class: N1.l
                @Override // P1.a.InterfaceC0075a
                public final Object execute() {
                    return this.f3389a.f3405c.I(pVar);
                }
            });
            if (!iterable.iterator().hasNext()) {
                return gVarE;
            }
            if (mVarA == null) {
                K1.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", pVar);
                gVarA = H1.g.a();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((AbstractC0361k) it.next()).b());
                }
                if (pVar.e()) {
                    arrayList.add(j(mVarA));
                }
                gVarA = mVarA.a(H1.f.a().b(arrayList).c(pVar.c()).a());
            }
            gVarE = gVarA;
            if (gVarE.c() == g.a.TRANSIENT_ERROR) {
                final G1.p pVar2 = pVar;
                this.f3408f.f(new a.InterfaceC0075a() { // from class: N1.m
                    @Override // P1.a.InterfaceC0075a
                    public final Object execute() {
                        return r.b(this.f3391a, iterable, pVar2, j6);
                    }
                });
                this.f3406d.b(pVar2, i6 + 1, true);
                return gVarE;
            }
            G1.p pVar3 = pVar;
            this.f3408f.f(new a.InterfaceC0075a() { // from class: N1.n
                @Override // P1.a.InterfaceC0075a
                public final Object execute() {
                    return r.e(this.f3395a, iterable);
                }
            });
            if (gVarE.c() == g.a.OK) {
                long jMax = Math.max(j6, gVarE.b());
                if (pVar3.e()) {
                    this.f3408f.f(new a.InterfaceC0075a() { // from class: N1.o
                        @Override // P1.a.InterfaceC0075a
                        public final Object execute() {
                            return r.c(this.f3397a);
                        }
                    });
                }
                j6 = jMax;
            } else if (gVarE.c() == g.a.INVALID_PAYLOAD) {
                final HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strN = ((AbstractC0361k) it2.next()).b().n();
                    if (map.containsKey(strN)) {
                        map.put(strN, Integer.valueOf(((Integer) map.get(strN)).intValue() + 1));
                    } else {
                        map.put(strN, 1);
                    }
                }
                this.f3408f.f(new a.InterfaceC0075a() { // from class: N1.p
                    @Override // P1.a.InterfaceC0075a
                    public final Object execute() {
                        return r.h(this.f3398a, map);
                    }
                });
            }
            pVar = pVar3;
        }
        final G1.p pVar4 = pVar;
        this.f3408f.f(new a.InterfaceC0075a() { // from class: N1.q
            @Override // P1.a.InterfaceC0075a
            public final Object execute() {
                return r.g(this.f3400a, pVar4, j6);
            }
        });
        return gVarE;
    }

    public void m(final G1.p pVar, final int i6, final Runnable runnable) {
        this.f3407e.execute(new Runnable() { // from class: N1.g
            @Override // java.lang.Runnable
            public final void run() {
                r.i(this.f3378m, pVar, i6, runnable);
            }
        });
    }
}
