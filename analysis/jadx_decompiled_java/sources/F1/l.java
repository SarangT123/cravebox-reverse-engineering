package F1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class l extends v {

    /* renamed from: a, reason: collision with root package name */
    private final long f1099a;

    l(long j6) {
        this.f1099a = j6;
    }

    @Override // F1.v
    public long c() {
        return this.f1099a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v) && this.f1099a == ((v) obj).c();
    }

    public int hashCode() {
        long j6 = this.f1099a;
        return ((int) (j6 ^ (j6 >>> 32))) ^ 1000003;
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f1099a + "}";
    }
}
