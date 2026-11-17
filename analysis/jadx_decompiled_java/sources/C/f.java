package C;

import T4.E;
import java.util.Map;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class f {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f216a;

        public a(String name) {
            m.f(name, "name");
            this.f216a = name;
        }

        public final String a() {
            return this.f216a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return m.b(this.f216a, ((a) obj).f216a);
            }
            return false;
        }

        public int hashCode() {
            return this.f216a.hashCode();
        }

        public String toString() {
            return this.f216a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
    }

    public abstract Map a();

    public abstract Object b(a aVar);

    public final c c() {
        return new c(E.t(a()), false);
    }

    public final f d() {
        return new c(E.t(a()), true);
    }
}
