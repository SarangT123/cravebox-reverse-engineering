package k3;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1626b {

    /* renamed from: a, reason: collision with root package name */
    private final String f16038a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f16039b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: k3.b$b, reason: collision with other inner class name */
    public static final class C0241b {

        /* renamed from: a, reason: collision with root package name */
        private final String f16040a;

        /* renamed from: b, reason: collision with root package name */
        private Map f16041b = null;

        C0241b(String str) {
            this.f16040a = str;
        }

        public C1626b a() {
            return new C1626b(this.f16040a, this.f16041b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f16041b)));
        }

        public C0241b b(Annotation annotation) {
            if (this.f16041b == null) {
                this.f16041b = new HashMap();
            }
            this.f16041b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    public static C0241b a(String str) {
        return new C0241b(str);
    }

    public static C1626b d(String str) {
        return new C1626b(str, Collections.EMPTY_MAP);
    }

    public String b() {
        return this.f16038a;
    }

    public Annotation c(Class cls) {
        return (Annotation) this.f16039b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1626b)) {
            return false;
        }
        C1626b c1626b = (C1626b) obj;
        return this.f16038a.equals(c1626b.f16038a) && this.f16039b.equals(c1626b.f16039b);
    }

    public int hashCode() {
        return (this.f16038a.hashCode() * 31) + this.f16039b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f16038a + ", properties=" + this.f16039b.values() + "}";
    }

    private C1626b(String str, Map map) {
        this.f16038a = str;
        this.f16039b = map;
    }
}
