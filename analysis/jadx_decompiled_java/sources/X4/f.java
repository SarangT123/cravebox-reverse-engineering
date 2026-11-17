package X4;

import X4.i;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface f extends i.b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f5473a = b.f5474m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public static i.b a(f fVar, i.c key) {
            i.b bVarB;
            m.f(key, "key");
            if (!(key instanceof X4.b)) {
                if (f.f5473a != key) {
                    return null;
                }
                m.d(fVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return fVar;
            }
            X4.b bVar = (X4.b) key;
            if (!bVar.a(fVar.getKey()) || (bVarB = bVar.b(fVar)) == null) {
                return null;
            }
            return bVarB;
        }

        public static i b(f fVar, i.c key) {
            m.f(key, "key");
            if (!(key instanceof X4.b)) {
                return f.f5473a == key ? j.f5475m : fVar;
            }
            X4.b bVar = (X4.b) key;
            return (!bVar.a(fVar.getKey()) || bVar.b(fVar) == null) ? fVar : j.f5475m;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b implements i.c {

        /* renamed from: m, reason: collision with root package name */
        static final /* synthetic */ b f5474m = new b();

        private b() {
        }
    }

    e M(e eVar);

    void p0(e eVar);
}
