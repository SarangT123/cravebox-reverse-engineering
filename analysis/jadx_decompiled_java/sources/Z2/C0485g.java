package Z2;

import Z2.F;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0485g extends F.d.b {

    /* renamed from: a, reason: collision with root package name */
    private final String f6286a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f6287b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Z2.g$b */
    static final class b extends F.d.b.a {

        /* renamed from: a, reason: collision with root package name */
        private String f6288a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f6289b;

        b() {
        }

        @Override // Z2.F.d.b.a
        public F.d.b a() {
            byte[] bArr;
            String str = this.f6288a;
            if (str != null && (bArr = this.f6289b) != null) {
                return new C0485g(str, bArr);
            }
            StringBuilder sb = new StringBuilder();
            if (this.f6288a == null) {
                sb.append(" filename");
            }
            if (this.f6289b == null) {
                sb.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // Z2.F.d.b.a
        public F.d.b.a b(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.f6289b = bArr;
            return this;
        }

        @Override // Z2.F.d.b.a
        public F.d.b.a c(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.f6288a = str;
            return this;
        }
    }

    @Override // Z2.F.d.b
    public byte[] b() {
        return this.f6287b;
    }

    @Override // Z2.F.d.b
    public String c() {
        return this.f6286a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof F.d.b) {
            F.d.b bVar = (F.d.b) obj;
            if (this.f6286a.equals(bVar.c())) {
                if (Arrays.equals(this.f6287b, bVar instanceof C0485g ? ((C0485g) bVar).f6287b : bVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f6286a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f6287b);
    }

    public String toString() {
        return "File{filename=" + this.f6286a + ", contents=" + Arrays.toString(this.f6287b) + "}";
    }

    private C0485g(String str, byte[] bArr) {
        this.f6286a = str;
        this.f6287b = bArr;
    }
}
