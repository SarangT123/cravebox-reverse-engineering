package Z2;

import Z2.F;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0484f extends F.d {

    /* renamed from: a, reason: collision with root package name */
    private final List f6282a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6283b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z2.f$b */
    static final class b extends F.d.a {

        /* renamed from: a, reason: collision with root package name */
        private List f6284a;

        /* renamed from: b, reason: collision with root package name */
        private String f6285b;

        b() {
        }

        @Override // Z2.F.d.a
        public F.d a() {
            List list = this.f6284a;
            if (list != null) {
                return new C0484f(list, this.f6285b);
            }
            throw new IllegalStateException("Missing required properties: files");
        }

        @Override // Z2.F.d.a
        public F.d.a b(List list) {
            if (list == null) {
                throw new NullPointerException("Null files");
            }
            this.f6284a = list;
            return this;
        }

        @Override // Z2.F.d.a
        public F.d.a c(String str) {
            this.f6285b = str;
            return this;
        }
    }

    @Override // Z2.F.d
    public List b() {
        return this.f6282a;
    }

    @Override // Z2.F.d
    public String c() {
        return this.f6283b;
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.d) {
            F.d dVar = (F.d) obj;
            if (this.f6282a.equals(dVar.b()) && ((str = this.f6283b) != null ? str.equals(dVar.c()) : dVar.c() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f6282a.hashCode() ^ 1000003) * 1000003;
        String str = this.f6283b;
        return iHashCode ^ (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "FilesPayload{files=" + this.f6282a + ", orgId=" + this.f6283b + "}";
    }

    private C0484f(List list, String str) {
        this.f6282a = list;
        this.f6283b = str;
    }
}
