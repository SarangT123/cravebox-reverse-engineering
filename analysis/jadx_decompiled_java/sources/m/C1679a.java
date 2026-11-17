package m;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1679a extends g implements Map {

    /* renamed from: t, reason: collision with root package name */
    f f16340t;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: m.a$a, reason: collision with other inner class name */
    class C0246a extends f {
        C0246a() {
        }

        @Override // m.f
        protected void a() {
            C1679a.this.clear();
        }

        @Override // m.f
        protected Object b(int i6, int i7) {
            return C1679a.this.f16389n[(i6 << 1) + i7];
        }

        @Override // m.f
        protected Map c() {
            return C1679a.this;
        }

        @Override // m.f
        protected int d() {
            return C1679a.this.f16390o;
        }

        @Override // m.f
        protected int e(Object obj) {
            return C1679a.this.f(obj);
        }

        @Override // m.f
        protected int f(Object obj) {
            return C1679a.this.h(obj);
        }

        @Override // m.f
        protected void g(Object obj, Object obj2) {
            C1679a.this.put(obj, obj2);
        }

        @Override // m.f
        protected void h(int i6) {
            C1679a.this.j(i6);
        }

        @Override // m.f
        protected Object i(int i6, Object obj) {
            return C1679a.this.k(i6, obj);
        }
    }

    public C1679a() {
    }

    private f m() {
        if (this.f16340t == null) {
            this.f16340t = new C0246a();
        }
        return this.f16340t;
    }

    @Override // java.util.Map
    public Set entrySet() {
        return m().l();
    }

    @Override // java.util.Map
    public Set keySet() {
        return m().m();
    }

    public boolean n(Collection collection) {
        return f.p(this, collection);
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        c(this.f16390o + map.size());
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public Collection values() {
        return m().n();
    }

    public C1679a(int i6) {
        super(i6);
    }
}
