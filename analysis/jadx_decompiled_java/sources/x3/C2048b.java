package x3;

import com.google.firebase.messaging.O;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: x3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2048b {

    /* renamed from: b, reason: collision with root package name */
    private static final C2048b f17739b = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final C2047a f17740a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: x3.b$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private C2047a f17741a = null;

        a() {
        }

        public C2048b a() {
            return new C2048b(this.f17741a);
        }

        public a b(C2047a c2047a) {
            this.f17741a = c2047a;
            return this;
        }
    }

    C2048b(C2047a c2047a) {
        this.f17740a = c2047a;
    }

    public static a b() {
        return new a();
    }

    public C2047a a() {
        return this.f17740a;
    }

    public byte[] c() {
        return O.a(this);
    }
}
