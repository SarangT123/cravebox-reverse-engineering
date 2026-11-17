package Z2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class G {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class a {
        public static a b(String str, String str2, String str3, String str4, int i6, T2.f fVar) {
            return new C(str, str2, str3, str4, i6, fVar);
        }

        public abstract String a();

        public abstract int c();

        public abstract T2.f d();

        public abstract String e();

        public abstract String f();

        public abstract String g();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class b {
        public static b c(int i6, String str, int i7, long j6, long j7, boolean z6, int i8, String str2, String str3) {
            return new D(i6, str, i7, j6, j7, z6, i8, str2, str3);
        }

        public abstract int a();

        public abstract int b();

        public abstract long d();

        public abstract boolean e();

        public abstract String f();

        public abstract String g();

        public abstract String h();

        public abstract int i();

        public abstract long j();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class c {
        public static c a(String str, String str2, boolean z6) {
            return new E(str, str2, z6);
        }

        public abstract boolean b();

        public abstract String c();

        public abstract String d();
    }

    public static G b(a aVar, c cVar, b bVar) {
        return new B(aVar, cVar, bVar);
    }

    public abstract a a();

    public abstract b c();

    public abstract c d();
}
