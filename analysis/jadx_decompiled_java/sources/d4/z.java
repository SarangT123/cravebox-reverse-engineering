package d4;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15197a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f15198b;

    /* renamed from: c, reason: collision with root package name */
    public final S f15199c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f15200a = false;

        /* renamed from: b, reason: collision with root package name */
        private boolean f15201b = false;

        /* renamed from: c, reason: collision with root package name */
        private S f15202c = new S(30, TimeUnit.SECONDS);

        public z a() {
            return new z(this.f15200a, this.f15201b, this.f15202c);
        }

        public a b(boolean z6) {
            this.f15200a = z6;
            return this;
        }

        public a c(boolean z6) {
            this.f15201b = z6;
            return this;
        }
    }

    z(boolean z6, boolean z7, S s6) {
        this.f15197a = z6;
        this.f15198b = z7;
        this.f15199c = s6;
    }
}
