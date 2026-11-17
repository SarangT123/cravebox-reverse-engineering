package u3;

import u3.AbstractC1981f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: u3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C1977b extends AbstractC1981f {

    /* renamed from: a, reason: collision with root package name */
    private final String f17490a;

    /* renamed from: b, reason: collision with root package name */
    private final long f17491b;

    /* renamed from: c, reason: collision with root package name */
    private final AbstractC1981f.b f17492c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: u3.b$b, reason: collision with other inner class name */
    static final class C0262b extends AbstractC1981f.a {

        /* renamed from: a, reason: collision with root package name */
        private String f17493a;

        /* renamed from: b, reason: collision with root package name */
        private long f17494b;

        /* renamed from: c, reason: collision with root package name */
        private AbstractC1981f.b f17495c;

        /* renamed from: d, reason: collision with root package name */
        private byte f17496d;

        C0262b() {
        }

        @Override // u3.AbstractC1981f.a
        public AbstractC1981f a() {
            if (this.f17496d == 1) {
                return new C1977b(this.f17493a, this.f17494b, this.f17495c);
            }
            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
        }

        @Override // u3.AbstractC1981f.a
        public AbstractC1981f.a b(AbstractC1981f.b bVar) {
            this.f17495c = bVar;
            return this;
        }

        @Override // u3.AbstractC1981f.a
        public AbstractC1981f.a c(String str) {
            this.f17493a = str;
            return this;
        }

        @Override // u3.AbstractC1981f.a
        public AbstractC1981f.a d(long j6) {
            this.f17494b = j6;
            this.f17496d = (byte) (this.f17496d | 1);
            return this;
        }
    }

    @Override // u3.AbstractC1981f
    public AbstractC1981f.b b() {
        return this.f17492c;
    }

    @Override // u3.AbstractC1981f
    public String c() {
        return this.f17490a;
    }

    @Override // u3.AbstractC1981f
    public long d() {
        return this.f17491b;
    }

    public boolean equals(Object obj) {
        AbstractC1981f.b bVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC1981f) {
            AbstractC1981f abstractC1981f = (AbstractC1981f) obj;
            String str = this.f17490a;
            if (str != null ? str.equals(abstractC1981f.c()) : abstractC1981f.c() == null) {
                if (this.f17491b == abstractC1981f.d() && ((bVar = this.f17492c) != null ? bVar.equals(abstractC1981f.b()) : abstractC1981f.b() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f17490a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j6 = this.f17491b;
        int i6 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j6 ^ (j6 >>> 32)))) * 1000003;
        AbstractC1981f.b bVar = this.f17492c;
        return i6 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f17490a + ", tokenExpirationTimestamp=" + this.f17491b + ", responseCode=" + this.f17492c + "}";
    }

    private C1977b(String str, long j6, AbstractC1981f.b bVar) {
        this.f17490a = str;
        this.f17491b = j6;
        this.f17492c = bVar;
    }
}
