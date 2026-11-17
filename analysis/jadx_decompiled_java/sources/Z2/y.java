package Z2;

import Z2.F;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class y extends F.e.d.f {

    /* renamed from: a, reason: collision with root package name */
    private final List f6466a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends F.e.d.f.a {

        /* renamed from: a, reason: collision with root package name */
        private List f6467a;

        b() {
        }

        @Override // Z2.F.e.d.f.a
        public F.e.d.f a() {
            List list = this.f6467a;
            if (list != null) {
                return new y(list);
            }
            throw new IllegalStateException("Missing required properties: rolloutAssignments");
        }

        @Override // Z2.F.e.d.f.a
        public F.e.d.f.a b(List list) {
            if (list == null) {
                throw new NullPointerException("Null rolloutAssignments");
            }
            this.f6467a = list;
            return this;
        }
    }

    @Override // Z2.F.e.d.f
    public List b() {
        return this.f6466a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.e.d.f) {
            return this.f6466a.equals(((F.e.d.f) obj).b());
        }
        return false;
    }

    public int hashCode() {
        return this.f6466a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "RolloutsState{rolloutAssignments=" + this.f6466a + "}";
    }

    private y(List list) {
        this.f6466a = list;
    }
}
