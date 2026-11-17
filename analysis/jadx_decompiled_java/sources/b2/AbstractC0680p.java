package b2;

import Z1.C0462d;
import c2.AbstractC0733p;
import com.google.android.gms.common.api.a;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0680p {

    /* renamed from: a, reason: collision with root package name */
    private final C0462d[] f9488a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f9489b;

    /* renamed from: c, reason: collision with root package name */
    private final int f9490c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: b2.p$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private InterfaceC0676l f9491a;

        /* renamed from: c, reason: collision with root package name */
        private C0462d[] f9493c;

        /* renamed from: b, reason: collision with root package name */
        private boolean f9492b = true;

        /* renamed from: d, reason: collision with root package name */
        private int f9494d = 0;

        /* synthetic */ a(AbstractC0659U abstractC0659U) {
        }

        public AbstractC0680p a() {
            AbstractC0733p.b(this.f9491a != null, "execute parameter required");
            return new C0658T(this, this.f9493c, this.f9492b, this.f9494d);
        }

        public a b(InterfaceC0676l interfaceC0676l) {
            this.f9491a = interfaceC0676l;
            return this;
        }

        public a c(boolean z6) {
            this.f9492b = z6;
            return this;
        }

        public a d(C0462d... c0462dArr) {
            this.f9493c = c0462dArr;
            return this;
        }
    }

    protected AbstractC0680p(C0462d[] c0462dArr, boolean z6, int i6) {
        this.f9488a = c0462dArr;
        boolean z7 = false;
        if (c0462dArr != null && z6) {
            z7 = true;
        }
        this.f9489b = z7;
        this.f9490c = i6;
    }

    public static a a() {
        return new a(null);
    }

    protected abstract void b(a.b bVar, C2125k c2125k);

    public boolean c() {
        return this.f9489b;
    }

    public final int d() {
        return this.f9490c;
    }

    public final C0462d[] e() {
        return this.f9488a;
    }
}
