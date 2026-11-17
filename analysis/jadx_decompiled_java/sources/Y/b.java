package Y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b implements Z.a, X.a {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f5479c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Z.a f5480a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f5481b = f5479c;

    private b(Z.a aVar) {
        this.f5480a = aVar;
    }

    public static X.a a(Z.a aVar) {
        return aVar instanceof X.a ? (X.a) aVar : new b((Z.a) e.b(aVar));
    }

    public static Z.a b(Z.a aVar) {
        e.b(aVar);
        return aVar instanceof b ? aVar : new b(aVar);
    }

    private static Object c(Object obj, Object obj2) {
        if (obj == f5479c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // Z.a
    public Object get() {
        Object obj;
        Object obj2 = this.f5481b;
        Object obj3 = f5479c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f5481b;
                if (obj == obj3) {
                    obj = this.f5480a.get();
                    this.f5481b = c(this.f5481b, obj);
                    this.f5480a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
