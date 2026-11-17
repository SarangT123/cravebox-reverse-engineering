package B2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j implements o {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f151c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile o f152a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f153b = f151c;

    private j(o oVar) {
        this.f152a = oVar;
    }

    public static o b(o oVar) {
        return oVar instanceof j ? oVar : new j(oVar);
    }

    @Override // B2.p
    public final Object a() {
        Object objA;
        Object obj = this.f153b;
        Object obj2 = f151c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objA = this.f153b;
                if (objA == obj2) {
                    objA = this.f152a.a();
                    Object obj3 = this.f153b;
                    if (obj3 != obj2 && obj3 != objA) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objA + ". This is likely due to a circular dependency.");
                    }
                    this.f153b = objA;
                    this.f152a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objA;
    }
}
