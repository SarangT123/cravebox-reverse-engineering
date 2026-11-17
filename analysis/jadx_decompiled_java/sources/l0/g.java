package l0;

import j0.InterfaceC1593a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import k0.InterfaceC1619a;
import k0.c;
import l0.f;
import n0.InterfaceC1720a;
import q0.AbstractC1825k;
import r0.AbstractC1855a;
import v0.C1997a;
import x0.C2039d;
import x0.InterfaceC2036a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g implements k, InterfaceC1720a {

    /* renamed from: r, reason: collision with root package name */
    private static final Class f16232r = g.class;

    /* renamed from: s, reason: collision with root package name */
    private static final long f16233s = TimeUnit.HOURS.toMillis(2);

    /* renamed from: t, reason: collision with root package name */
    private static final long f16234t = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    private final long f16235a;

    /* renamed from: b, reason: collision with root package name */
    private final long f16236b;

    /* renamed from: c, reason: collision with root package name */
    private final CountDownLatch f16237c;

    /* renamed from: d, reason: collision with root package name */
    private long f16238d;

    /* renamed from: e, reason: collision with root package name */
    private final k0.c f16239e;

    /* renamed from: f, reason: collision with root package name */
    final Set f16240f;

    /* renamed from: g, reason: collision with root package name */
    private long f16241g;

    /* renamed from: h, reason: collision with root package name */
    private final long f16242h;

    /* renamed from: i, reason: collision with root package name */
    private final C1997a f16243i;

    /* renamed from: j, reason: collision with root package name */
    private final f f16244j;

    /* renamed from: k, reason: collision with root package name */
    private final j f16245k;

    /* renamed from: l, reason: collision with root package name */
    private final InterfaceC1619a f16246l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f16247m;

    /* renamed from: n, reason: collision with root package name */
    private final b f16248n;

    /* renamed from: o, reason: collision with root package name */
    private final InterfaceC2036a f16249o;

    /* renamed from: p, reason: collision with root package name */
    private final Object f16250p = new Object();

    /* renamed from: q, reason: collision with root package name */
    private boolean f16251q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (g.this.f16250p) {
                g.this.p();
            }
            g.this.f16251q = true;
            g.this.f16237c.countDown();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {

        /* renamed from: a, reason: collision with root package name */
        private boolean f16253a = false;

        /* renamed from: b, reason: collision with root package name */
        private long f16254b = -1;

        /* renamed from: c, reason: collision with root package name */
        private long f16255c = -1;

        b() {
        }

        public synchronized long a() {
            return this.f16255c;
        }

        public synchronized long b() {
            return this.f16254b;
        }

        public synchronized void c(long j6, long j7) {
            if (this.f16253a) {
                this.f16254b += j6;
                this.f16255c += j7;
            }
        }

        public synchronized boolean d() {
            return this.f16253a;
        }

        public synchronized void e() {
            this.f16253a = false;
            this.f16255c = -1L;
            this.f16254b = -1L;
        }

        public synchronized void f(long j6, long j7) {
            this.f16255c = j7;
            this.f16254b = j6;
            this.f16253a = true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final long f16256a;

        /* renamed from: b, reason: collision with root package name */
        public final long f16257b;

        /* renamed from: c, reason: collision with root package name */
        public final long f16258c;

        public c(long j6, long j7, long j8) {
            this.f16256a = j6;
            this.f16257b = j7;
            this.f16258c = j8;
        }
    }

    public g(f fVar, j jVar, c cVar, k0.c cVar2, InterfaceC1619a interfaceC1619a, n0.b bVar, Executor executor, boolean z6) {
        this.f16235a = cVar.f16257b;
        long j6 = cVar.f16258c;
        this.f16236b = j6;
        this.f16238d = j6;
        this.f16243i = C1997a.d();
        this.f16244j = fVar;
        this.f16245k = jVar;
        this.f16241g = -1L;
        this.f16239e = cVar2;
        this.f16242h = cVar.f16256a;
        this.f16246l = interfaceC1619a;
        this.f16248n = new b();
        this.f16249o = C2039d.a();
        this.f16247m = z6;
        this.f16240f = new HashSet();
        if (bVar != null) {
            bVar.a(this);
        }
        if (!z6) {
            this.f16237c = new CountDownLatch(0);
        } else {
            this.f16237c = new CountDownLatch(1);
            executor.execute(new a());
        }
    }

    private InterfaceC1593a l(f.b bVar, k0.d dVar, String str) {
        InterfaceC1593a interfaceC1593aB;
        synchronized (this.f16250p) {
            interfaceC1593aB = bVar.b(dVar);
            this.f16240f.add(str);
            this.f16248n.c(interfaceC1593aB.size(), 1L);
        }
        return interfaceC1593aB;
    }

    private void m(long j6, c.a aVar) throws IOException {
        try {
            Collection<f.a> collectionN = n(this.f16244j.h());
            long jB = this.f16248n.b();
            long j7 = jB - j6;
            int i6 = 0;
            long j8 = 0;
            for (f.a aVar2 : collectionN) {
                if (j8 > j7) {
                    break;
                }
                long jB2 = this.f16244j.b(aVar2);
                this.f16240f.remove(aVar2.getId());
                if (jB2 > 0) {
                    i6++;
                    j8 += jB2;
                    l lVarE = l.a().j(aVar2.getId()).g(aVar).i(jB2).f(jB - j8).e(j6);
                    k0.c cVar = this.f16239e;
                    if (cVar != null) {
                        cVar.a(lVarE);
                    }
                    lVarE.b();
                }
            }
            this.f16248n.c(-j8, -i6);
            this.f16244j.c();
        } catch (IOException e6) {
            this.f16246l.a(InterfaceC1619a.EnumC0239a.EVICTION, f16232r, "evictAboveSize: " + e6.getMessage(), e6);
            throw e6;
        }
    }

    private Collection n(Collection collection) {
        long jNow = this.f16249o.now() + f16233s;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            f.a aVar = (f.a) it.next();
            if (aVar.a() > jNow) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        Collections.sort(arrayList2, this.f16245k.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    private void o() {
        synchronized (this.f16250p) {
            try {
                boolean zP = p();
                s();
                long jB = this.f16248n.b();
                if (jB > this.f16238d && !zP) {
                    this.f16248n.e();
                    p();
                }
                long j6 = this.f16238d;
                if (jB > j6) {
                    m((j6 * 9) / 10, c.a.CACHE_FULL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p() {
        long jNow = this.f16249o.now();
        if (this.f16248n.d()) {
            long j6 = this.f16241g;
            if (j6 != -1 && jNow - j6 <= f16234t) {
                return false;
            }
        }
        return q();
    }

    private boolean q() {
        boolean z6;
        long j6;
        long jNow = this.f16249o.now();
        long j7 = f16233s + jNow;
        Set hashSet = (this.f16247m && this.f16240f.isEmpty()) ? this.f16240f : this.f16247m ? new HashSet() : null;
        try {
            long jF = 0;
            long jMax = -1;
            int iF = 0;
            boolean z7 = false;
            int i6 = 0;
            int i7 = 0;
            z6 = false;
            for (f.a aVar : this.f16244j.h()) {
                try {
                    i6++;
                    jF += aVar.f();
                    if (aVar.a() > j7) {
                        i7++;
                        iF = (int) (iF + aVar.f());
                        j6 = j7;
                        jMax = Math.max(aVar.a() - jNow, jMax);
                        z7 = true;
                    } else {
                        j6 = j7;
                        if (this.f16247m) {
                            AbstractC1825k.g(hashSet);
                            hashSet.add(aVar.getId());
                        }
                    }
                    j7 = j6;
                } catch (IOException e6) {
                    e = e6;
                    this.f16246l.a(InterfaceC1619a.EnumC0239a.GENERIC_IO, f16232r, "calcFileCacheSize: " + e.getMessage(), e);
                    return z6;
                }
            }
            if (z7) {
                this.f16246l.a(InterfaceC1619a.EnumC0239a.READ_INVALID_ENTRY, f16232r, "Future timestamp found in " + i7 + " files , with a total size of " + iF + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j8 = i6;
            if (this.f16248n.a() != j8 || this.f16248n.b() != jF) {
                if (this.f16247m && this.f16240f != hashSet) {
                    AbstractC1825k.g(hashSet);
                    this.f16240f.clear();
                    this.f16240f.addAll(hashSet);
                }
                this.f16248n.f(jF, j8);
            }
            this.f16241g = jNow;
            return true;
        } catch (IOException e7) {
            e = e7;
            z6 = false;
        }
    }

    private f.b r(String str, k0.d dVar) {
        o();
        return this.f16244j.d(str, dVar);
    }

    private void s() {
        if (this.f16243i.f(this.f16244j.isExternal() ? C1997a.EnumC0263a.EXTERNAL : C1997a.EnumC0263a.INTERNAL, this.f16236b - this.f16248n.b())) {
            this.f16238d = this.f16235a;
        } else {
            this.f16238d = this.f16236b;
        }
    }

    @Override // l0.k
    public void a() {
        synchronized (this.f16250p) {
            try {
                this.f16244j.a();
                this.f16240f.clear();
                k0.c cVar = this.f16239e;
                if (cVar != null) {
                    cVar.b();
                }
            } catch (IOException | NullPointerException e6) {
                this.f16246l.a(InterfaceC1619a.EnumC0239a.EVICTION, f16232r, "clearAll: " + e6.getMessage(), e6);
            }
            this.f16248n.e();
        }
    }

    @Override // l0.k
    public boolean b(k0.d dVar) {
        synchronized (this.f16250p) {
            try {
                List listB = k0.e.b(dVar);
                for (int i6 = 0; i6 < listB.size(); i6++) {
                    if (this.f16240f.contains((String) listB.get(i6))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // l0.k
    public boolean c(k0.d dVar) throws Throwable {
        String str;
        IOException e6;
        String str2 = null;
        try {
            try {
                synchronized (this.f16250p) {
                    try {
                        List listB = k0.e.b(dVar);
                        int i6 = 0;
                        while (i6 < listB.size()) {
                            String str3 = (String) listB.get(i6);
                            if (this.f16244j.e(str3, dVar)) {
                                this.f16240f.add(str3);
                                return true;
                            }
                            i6++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th) {
                        str = str2;
                        th = th;
                        try {
                            throw th;
                        } catch (IOException e7) {
                            e6 = e7;
                            l lVarH = l.a().d(dVar).j(str).h(e6);
                            k0.c cVar = this.f16239e;
                            if (cVar != null) {
                                cVar.f(lVarH);
                            }
                            lVarH.b();
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e8) {
            str = null;
            e6 = e8;
        }
    }

    @Override // l0.k
    public InterfaceC1593a d(k0.d dVar) {
        InterfaceC1593a interfaceC1593aG;
        l lVarD = l.a().d(dVar);
        try {
            synchronized (this.f16250p) {
                try {
                    List listB = k0.e.b(dVar);
                    String str = null;
                    interfaceC1593aG = null;
                    for (int i6 = 0; i6 < listB.size(); i6++) {
                        str = (String) listB.get(i6);
                        lVarD.j(str);
                        interfaceC1593aG = this.f16244j.g(str, dVar);
                        if (interfaceC1593aG != null) {
                            break;
                        }
                    }
                    if (interfaceC1593aG == null) {
                        k0.c cVar = this.f16239e;
                        if (cVar != null) {
                            cVar.d(lVarD);
                        }
                        this.f16240f.remove(str);
                    } else {
                        AbstractC1825k.g(str);
                        k0.c cVar2 = this.f16239e;
                        if (cVar2 != null) {
                            cVar2.c(lVarD);
                        }
                        this.f16240f.add(str);
                    }
                } finally {
                }
            }
            return interfaceC1593aG;
        } catch (IOException e6) {
            this.f16246l.a(InterfaceC1619a.EnumC0239a.GENERIC_IO, f16232r, "getResource", e6);
            lVarD.h(e6);
            k0.c cVar3 = this.f16239e;
            if (cVar3 != null) {
                cVar3.f(lVarD);
            }
            return null;
        } finally {
            lVarD.b();
        }
    }

    @Override // l0.k
    public boolean e(k0.d dVar) {
        synchronized (this.f16250p) {
            if (b(dVar)) {
                return true;
            }
            try {
                List listB = k0.e.b(dVar);
                for (int i6 = 0; i6 < listB.size(); i6++) {
                    String str = (String) listB.get(i6);
                    if (this.f16244j.f(str, dVar)) {
                        this.f16240f.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // l0.k
    public void f(k0.d dVar) {
        synchronized (this.f16250p) {
            try {
                List listB = k0.e.b(dVar);
                for (int i6 = 0; i6 < listB.size(); i6++) {
                    String str = (String) listB.get(i6);
                    this.f16244j.remove(str);
                    this.f16240f.remove(str);
                }
            } catch (IOException e6) {
                this.f16246l.a(InterfaceC1619a.EnumC0239a.DELETE_FILE, f16232r, "delete: " + e6.getMessage(), e6);
            }
        }
    }

    @Override // l0.k
    public InterfaceC1593a g(k0.d dVar, k0.j jVar) {
        String strA;
        l lVarD = l.a().d(dVar);
        k0.c cVar = this.f16239e;
        if (cVar != null) {
            cVar.h(lVarD);
        }
        synchronized (this.f16250p) {
            strA = k0.e.a(dVar);
        }
        lVarD.j(strA);
        try {
            try {
                f.b bVarR = r(strA, dVar);
                try {
                    bVarR.c(jVar, dVar);
                    InterfaceC1593a interfaceC1593aL = l(bVarR, dVar, strA);
                    lVarD.i(interfaceC1593aL.size()).f(this.f16248n.b());
                    k0.c cVar2 = this.f16239e;
                    if (cVar2 != null) {
                        cVar2.g(lVarD);
                    }
                    return interfaceC1593aL;
                } finally {
                    if (!bVarR.a()) {
                        AbstractC1855a.i(f16232r, "Failed to delete temp file");
                    }
                }
            } catch (IOException e6) {
                lVarD.h(e6);
                k0.c cVar3 = this.f16239e;
                if (cVar3 != null) {
                    cVar3.e(lVarD);
                }
                AbstractC1855a.j(f16232r, "Failed inserting a file into the cache", e6);
                throw e6;
            }
        } finally {
            lVarD.b();
        }
    }
}
