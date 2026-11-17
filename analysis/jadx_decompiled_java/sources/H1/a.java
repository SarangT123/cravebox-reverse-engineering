package H1;

import H1.f;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class a extends f {

    /* renamed from: a, reason: collision with root package name */
    private final Iterable f1823a;

    /* renamed from: b, reason: collision with root package name */
    private final byte[] f1824b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends f.a {

        /* renamed from: a, reason: collision with root package name */
        private Iterable f1825a;

        /* renamed from: b, reason: collision with root package name */
        private byte[] f1826b;

        b() {
        }

        @Override // H1.f.a
        public f a() {
            Iterable iterable = this.f1825a;
            String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (iterable == null) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN + " events";
            }
            if (str.isEmpty()) {
                return new a(this.f1825a, this.f1826b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // H1.f.a
        public f.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f1825a = iterable;
            return this;
        }

        @Override // H1.f.a
        public f.a c(byte[] bArr) {
            this.f1826b = bArr;
            return this;
        }
    }

    @Override // H1.f
    public Iterable b() {
        return this.f1823a;
    }

    @Override // H1.f
    public byte[] c() {
        return this.f1824b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f1823a.equals(fVar.b())) {
                if (Arrays.equals(this.f1824b, fVar instanceof a ? ((a) fVar).f1824b : fVar.c())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f1823a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f1824b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f1823a + ", extras=" + Arrays.toString(this.f1824b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f1823a = iterable;
        this.f1824b = bArr;
    }
}
