package N1;

import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends f {

    /* renamed from: a, reason: collision with root package name */
    private final Q1.a f3359a;

    /* renamed from: b, reason: collision with root package name */
    private final Map f3360b;

    b(Q1.a aVar, Map map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f3359a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f3360b = map;
    }

    @Override // N1.f
    Q1.a e() {
        return this.f3359a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f3359a.equals(fVar.e()) && this.f3360b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // N1.f
    Map h() {
        return this.f3360b;
    }

    public int hashCode() {
        return ((this.f3359a.hashCode() ^ 1000003) * 1000003) ^ this.f3360b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f3359a + ", values=" + this.f3360b + "}";
    }
}
