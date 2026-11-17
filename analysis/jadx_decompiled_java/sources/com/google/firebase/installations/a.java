package com.google.firebase.installations;

import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.firebase.installations.f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final String f13653a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13654b;

    /* renamed from: c, reason: collision with root package name */
    private final long f13655c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends f.a {

        /* renamed from: a, reason: collision with root package name */
        private String f13656a;

        /* renamed from: b, reason: collision with root package name */
        private Long f13657b;

        /* renamed from: c, reason: collision with root package name */
        private Long f13658c;

        b() {
        }

        @Override // com.google.firebase.installations.f.a
        public f a() {
            String str = this.f13656a;
            String str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (str == null) {
                str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN + " token";
            }
            if (this.f13657b == null) {
                str2 = str2 + " tokenExpirationTimestamp";
            }
            if (this.f13658c == null) {
                str2 = str2 + " tokenCreationTimestamp";
            }
            if (str2.isEmpty()) {
                return new a(this.f13656a, this.f13657b.longValue(), this.f13658c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // com.google.firebase.installations.f.a
        public f.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f13656a = str;
            return this;
        }

        @Override // com.google.firebase.installations.f.a
        public f.a c(long j6) {
            this.f13658c = Long.valueOf(j6);
            return this;
        }

        @Override // com.google.firebase.installations.f.a
        public f.a d(long j6) {
            this.f13657b = Long.valueOf(j6);
            return this;
        }
    }

    @Override // com.google.firebase.installations.f
    public String b() {
        return this.f13653a;
    }

    @Override // com.google.firebase.installations.f
    public long c() {
        return this.f13655c;
    }

    @Override // com.google.firebase.installations.f
    public long d() {
        return this.f13654b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f13653a.equals(fVar.b()) && this.f13654b == fVar.d() && this.f13655c == fVar.c()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (this.f13653a.hashCode() ^ 1000003) * 1000003;
        long j6 = this.f13654b;
        long j7 = this.f13655c;
        return ((iHashCode ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003) ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f13653a + ", tokenExpirationTimestamp=" + this.f13654b + ", tokenCreationTimestamp=" + this.f13655c + "}";
    }

    private a(String str, long j6, long j7) {
        this.f13653a = str;
        this.f13654b = j6;
        this.f13655c = j7;
    }
}
