package I1;

import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements Provider {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f2495c = new Object();

    /* renamed from: a, reason: collision with root package name */
    private volatile Provider f2496a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f2497b = f2495c;

    private a(Provider provider) {
        this.f2496a = provider;
    }

    public static Provider a(Provider provider) {
        d.b(provider);
        return provider instanceof a ? provider : new a(provider);
    }

    private static Object b(Object obj, Object obj2) {
        if (obj == f2495c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object obj;
        Object obj2 = this.f2497b;
        Object obj3 = f2495c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f2497b;
                if (obj == obj3) {
                    obj = this.f2496a.get();
                    this.f2497b = b(this.f2497b, obj);
                    this.f2496a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
