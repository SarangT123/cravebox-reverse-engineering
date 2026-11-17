package F1;

import F1.e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class o {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class a {
        public abstract o a();

        public abstract a b(F1.a aVar);

        public abstract a c(b bVar);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum b {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);


        /* renamed from: m, reason: collision with root package name */
        private final int f1107m;

        b(int i6) {
            this.f1107m = i6;
        }
    }

    public static a a() {
        return new e.b();
    }

    public abstract F1.a b();

    public abstract b c();
}
