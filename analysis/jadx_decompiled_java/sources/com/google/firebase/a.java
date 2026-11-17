package com.google.firebase;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a extends n {

    /* renamed from: a, reason: collision with root package name */
    private final long f13510a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13511b;

    /* renamed from: c, reason: collision with root package name */
    private final long f13512c;

    a(long j6, long j7, long j8) {
        this.f13510a = j6;
        this.f13511b = j7;
        this.f13512c = j8;
    }

    @Override // com.google.firebase.n
    public long b() {
        return this.f13511b;
    }

    @Override // com.google.firebase.n
    public long c() {
        return this.f13510a;
    }

    @Override // com.google.firebase.n
    public long d() {
        return this.f13512c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f13510a == nVar.c() && this.f13511b == nVar.b() && this.f13512c == nVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j6 = this.f13510a;
        long j7 = this.f13511b;
        int i6 = (((((int) (j6 ^ (j6 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)))) * 1000003;
        long j8 = this.f13512c;
        return i6 ^ ((int) ((j8 >>> 32) ^ j8));
    }

    public String toString() {
        return "StartupTime{epochMillis=" + this.f13510a + ", elapsedRealtime=" + this.f13511b + ", uptimeMillis=" + this.f13512c + "}";
    }
}
