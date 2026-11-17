package F1;

import F1.q;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class g extends q {

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f1059a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f1060b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends q.a {

        /* renamed from: a, reason: collision with root package name */
        private byte[] f1061a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f1062b;

        b() {
        }

        @Override // F1.q.a
        public q a() {
            return new g(this.f1061a, this.f1062b);
        }

        @Override // F1.q.a
        public q.a b(byte[] bArr) {
            this.f1061a = bArr;
            return this;
        }

        @Override // F1.q.a
        public q.a c(byte[] bArr) {
            this.f1062b = bArr;
            return this;
        }
    }

    @Override // F1.q
    public byte[] b() {
        return this.f1059a;
    }

    @Override // F1.q
    public byte[] c() {
        return this.f1060b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            boolean z6 = qVar instanceof g;
            if (Arrays.equals(this.f1059a, z6 ? ((g) qVar).f1059a : qVar.b())) {
                if (Arrays.equals(this.f1060b, z6 ? ((g) qVar).f1060b : qVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.f1059a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f1060b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f1059a) + ", encryptedBlob=" + Arrays.toString(this.f1060b) + "}";
    }

    private g(byte[] bArr, byte[] bArr2) {
        this.f1059a = bArr;
        this.f1060b = bArr2;
    }
}
