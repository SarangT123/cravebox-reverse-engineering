package n3;

import n3.InterfaceC1727d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: n3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1724a {

    /* renamed from: a, reason: collision with root package name */
    private int f16623a;

    /* renamed from: b, reason: collision with root package name */
    private InterfaceC1727d.a f16624b = InterfaceC1727d.a.DEFAULT;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: n3.a$a, reason: collision with other inner class name */
    private static final class C0248a implements InterfaceC1727d {

        /* renamed from: a, reason: collision with root package name */
        private final int f16625a;

        /* renamed from: b, reason: collision with root package name */
        private final InterfaceC1727d.a f16626b;

        C0248a(int i6, InterfaceC1727d.a aVar) {
            this.f16625a = i6;
            this.f16626b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return InterfaceC1727d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof InterfaceC1727d)) {
                return false;
            }
            InterfaceC1727d interfaceC1727d = (InterfaceC1727d) obj;
            return this.f16625a == interfaceC1727d.tag() && this.f16626b.equals(interfaceC1727d.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f16625a) + (this.f16626b.hashCode() ^ 2041407134);
        }

        @Override // n3.InterfaceC1727d
        public InterfaceC1727d.a intEncoding() {
            return this.f16626b;
        }

        @Override // n3.InterfaceC1727d
        public int tag() {
            return this.f16625a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f16625a + "intEncoding=" + this.f16626b + ')';
        }
    }

    public static C1724a b() {
        return new C1724a();
    }

    public InterfaceC1727d a() {
        return new C0248a(this.f16623a, this.f16624b);
    }

    public C1724a c(int i6) {
        this.f16623a = i6;
        return this;
    }
}
