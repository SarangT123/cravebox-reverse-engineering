package G1;

import G1.p;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class d extends p {

    /* renamed from: a, reason: collision with root package name */
    private final String f1334a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f1335b;

    /* renamed from: c, reason: collision with root package name */
    private final E1.f f1336c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends p.a {

        /* renamed from: a, reason: collision with root package name */
        private String f1337a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f1338b;

        /* renamed from: c, reason: collision with root package name */
        private E1.f f1339c;

        b() {
        }

        @Override // G1.p.a
        public p a() {
            String str = this.f1337a;
            String str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (str == null) {
                str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN + " backendName";
            }
            if (this.f1339c == null) {
                str2 = str2 + " priority";
            }
            if (str2.isEmpty()) {
                return new d(this.f1337a, this.f1338b, this.f1339c);
            }
            throw new IllegalStateException("Missing required properties:" + str2);
        }

        @Override // G1.p.a
        public p.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f1337a = str;
            return this;
        }

        @Override // G1.p.a
        public p.a c(byte[] bArr) {
            this.f1338b = bArr;
            return this;
        }

        @Override // G1.p.a
        public p.a d(E1.f fVar) {
            if (fVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f1339c = fVar;
            return this;
        }
    }

    @Override // G1.p
    public String b() {
        return this.f1334a;
    }

    @Override // G1.p
    public byte[] c() {
        return this.f1335b;
    }

    @Override // G1.p
    public E1.f d() {
        return this.f1336c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f1334a.equals(pVar.b())) {
                if (Arrays.equals(this.f1335b, pVar instanceof d ? ((d) pVar).f1335b : pVar.c()) && this.f1336c.equals(pVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f1334a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f1335b)) * 1000003) ^ this.f1336c.hashCode();
    }

    private d(String str, byte[] bArr, E1.f fVar) {
        this.f1334a = str;
        this.f1335b = bArr;
        this.f1336c = fVar;
    }
}
