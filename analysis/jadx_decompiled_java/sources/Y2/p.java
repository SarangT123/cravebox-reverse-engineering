package Y2;

import W2.AbstractC0409j;
import Y2.p;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final g f5630a;

    /* renamed from: b, reason: collision with root package name */
    private final X2.i f5631b;

    /* renamed from: c, reason: collision with root package name */
    private String f5632c;

    /* renamed from: d, reason: collision with root package name */
    private final a f5633d = new a(false);

    /* renamed from: e, reason: collision with root package name */
    private final a f5634e = new a(true);

    /* renamed from: f, reason: collision with root package name */
    private final k f5635f = new k(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);

    /* renamed from: g, reason: collision with root package name */
    private final AtomicMarkableReference f5636g = new AtomicMarkableReference(null, false);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a {

        /* renamed from: a, reason: collision with root package name */
        final AtomicMarkableReference f5637a;

        /* renamed from: b, reason: collision with root package name */
        private final AtomicReference f5638b = new AtomicReference(null);

        /* renamed from: c, reason: collision with root package name */
        private final boolean f5639c;

        public a(boolean z6) {
            this.f5639c = z6;
            this.f5637a = new AtomicMarkableReference(new e(64, z6 ? 8192 : IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET), false);
        }

        public static /* synthetic */ void a(a aVar) throws Throwable {
            aVar.f5638b.set(null);
            aVar.d();
        }

        private void c() {
            Runnable runnable = new Runnable() { // from class: Y2.o
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    p.a.a(this.f5629m);
                }
            };
            if (com.facebook.jni.a.a(this.f5638b, null, runnable)) {
                p.this.f5631b.f5453b.d(runnable);
            }
        }

        private void d() throws Throwable {
            Map mapA;
            synchronized (this) {
                try {
                    if (this.f5637a.isMarked()) {
                        mapA = ((e) this.f5637a.getReference()).a();
                        AtomicMarkableReference atomicMarkableReference = this.f5637a;
                        atomicMarkableReference.set((e) atomicMarkableReference.getReference(), false);
                    } else {
                        mapA = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mapA != null) {
                p.this.f5630a.r(p.this.f5632c, mapA, this.f5639c);
            }
        }

        public Map b() {
            return ((e) this.f5637a.getReference()).a();
        }

        public boolean e(String str, String str2) {
            synchronized (this) {
                try {
                    if (!((e) this.f5637a.getReference()).d(str, str2)) {
                        return false;
                    }
                    AtomicMarkableReference atomicMarkableReference = this.f5637a;
                    atomicMarkableReference.set((e) atomicMarkableReference.getReference(), true);
                    c();
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public p(String str, c3.g gVar, X2.i iVar) {
        this.f5632c = str;
        this.f5630a = new g(gVar);
        this.f5631b = iVar;
    }

    public static /* synthetic */ void c(p pVar, String str, Map map, List list) throws Throwable {
        if (pVar.j() != null) {
            pVar.f5630a.t(str, pVar.j());
        }
        if (!map.isEmpty()) {
            pVar.f5630a.q(str, map);
        }
        if (list.isEmpty()) {
            return;
        }
        pVar.f5630a.s(str, list);
    }

    public static p k(String str, c3.g gVar, X2.i iVar) {
        g gVar2 = new g(gVar);
        p pVar = new p(str, gVar, iVar);
        ((e) pVar.f5633d.f5637a.getReference()).e(gVar2.i(str, false));
        ((e) pVar.f5634e.f5637a.getReference()).e(gVar2.i(str, true));
        pVar.f5636g.set(gVar2.k(str), false);
        pVar.f5635f.c(gVar2.j(str));
        return pVar;
    }

    public static String l(String str, c3.g gVar) {
        return new g(gVar).k(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() throws Throwable {
        boolean z6;
        String strJ;
        synchronized (this.f5636g) {
            try {
                z6 = false;
                if (this.f5636g.isMarked()) {
                    strJ = j();
                    this.f5636g.set(strJ, false);
                    z6 = true;
                } else {
                    strJ = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z6) {
            this.f5630a.t(this.f5632c, strJ);
        }
    }

    public Map g(Map map) {
        if (map.isEmpty()) {
            return this.f5633d.b();
        }
        HashMap map2 = new HashMap(this.f5633d.b());
        int i6 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String strC = e.c((String) entry.getKey(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            if (map2.size() < 64 || map2.containsKey(strC)) {
                map2.put(strC, e.c((String) entry.getValue(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET));
            } else {
                i6++;
            }
        }
        if (i6 > 0) {
            T2.g.f().k("Ignored " + i6 + " keys when adding event specific keys. Maximum allowable: " + IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        }
        return Collections.unmodifiableMap(map2);
    }

    public Map h() {
        return this.f5634e.b();
    }

    public List i() {
        return this.f5635f.a();
    }

    public String j() {
        return (String) this.f5636g.getReference();
    }

    public boolean n(String str, String str2) {
        return this.f5633d.e(str, str2);
    }

    public boolean o(String str, String str2) {
        return this.f5634e.e(str, str2);
    }

    public void p(final String str) {
        synchronized (this.f5632c) {
            this.f5632c = str;
            final Map mapB = this.f5633d.b();
            final List listB = this.f5635f.b();
            this.f5631b.f5453b.d(new Runnable() { // from class: Y2.l
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    p.c(this.f5622m, str, mapB, listB);
                }
            });
        }
    }

    public void q(String str) {
        String strC = e.c(str, IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
        synchronized (this.f5636g) {
            try {
                if (AbstractC0409j.z(strC, (String) this.f5636g.getReference())) {
                    return;
                }
                this.f5636g.set(strC, true);
                this.f5631b.f5453b.d(new Runnable() { // from class: Y2.n
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f5628m.m();
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean r(List list) {
        synchronized (this.f5635f) {
            try {
                if (!this.f5635f.c(list)) {
                    return false;
                }
                final List listB = this.f5635f.b();
                this.f5631b.f5453b.d(new Runnable() { // from class: Y2.m
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        p pVar = this.f5626m;
                        pVar.f5630a.s(pVar.f5632c, listB);
                    }
                });
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
