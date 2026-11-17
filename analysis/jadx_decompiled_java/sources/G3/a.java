package G3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements e {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f1401c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile e f1402a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f1403b = f1401c;

    private a(e eVar) {
        this.f1402a = eVar;
    }

    public static e a(e eVar) {
        d.b(eVar);
        return eVar instanceof a ? eVar : new a(eVar);
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f1401c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj;
        Object obj2 = this.f1403b;
        Object obj3 = f1401c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f1403b;
                if (obj == obj3) {
                    obj = this.f1402a.get();
                    this.f1403b = b(this.f1403b, obj);
                    this.f1402a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
