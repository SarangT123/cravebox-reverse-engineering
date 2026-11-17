package N1;

import N1.f;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c extends f.b {

    /* renamed from: a, reason: collision with root package name */
    private final long f3361a;

    /* renamed from: b, reason: collision with root package name */
    private final long f3362b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f3363c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends f.b.a {

        /* renamed from: a, reason: collision with root package name */
        private Long f3364a;

        /* renamed from: b, reason: collision with root package name */
        private Long f3365b;

        /* renamed from: c, reason: collision with root package name */
        private Set f3366c;

        b() {
        }

        @Override // N1.f.b.a
        public f.b a() {
            Long l6 = this.f3364a;
            String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (l6 == null) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN + " delta";
            }
            if (this.f3365b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f3366c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f3364a.longValue(), this.f3365b.longValue(), this.f3366c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // N1.f.b.a
        public f.b.a b(long j6) {
            this.f3364a = Long.valueOf(j6);
            return this;
        }

        @Override // N1.f.b.a
        public f.b.a c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f3366c = set;
            return this;
        }

        @Override // N1.f.b.a
        public f.b.a d(long j6) {
            this.f3365b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // N1.f.b
    long b() {
        return this.f3361a;
    }

    @Override // N1.f.b
    Set c() {
        return this.f3363c;
    }

    @Override // N1.f.b
    long d() {
        return this.f3362b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f.b) {
            f.b bVar = (f.b) obj;
            if (this.f3361a == bVar.b() && this.f3362b == bVar.d() && this.f3363c.equals(bVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j6 = this.f3361a;
        int i6 = (((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003;
        long j7 = this.f3362b;
        return ((i6 ^ ((int) ((j7 >>> 32) ^ j7))) * 1000003) ^ this.f3363c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f3361a + ", maxAllowedDelay=" + this.f3362b + ", flags=" + this.f3363c + "}";
    }

    private c(long j6, long j7, Set set) {
        this.f3361a = j6;
        this.f3362b = j7;
        this.f3363c = set;
    }
}
