package P5;

import W5.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final W5.k f3658d;

    /* renamed from: e, reason: collision with root package name */
    public static final W5.k f3659e;

    /* renamed from: f, reason: collision with root package name */
    public static final W5.k f3660f;

    /* renamed from: g, reason: collision with root package name */
    public static final W5.k f3661g;

    /* renamed from: h, reason: collision with root package name */
    public static final W5.k f3662h;

    /* renamed from: i, reason: collision with root package name */
    public static final W5.k f3663i;

    /* renamed from: j, reason: collision with root package name */
    public static final a f3664j = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final int f3665a;

    /* renamed from: b, reason: collision with root package name */
    public final W5.k f3666b;

    /* renamed from: c, reason: collision with root package name */
    public final W5.k f3667c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        k.a aVar = W5.k.f5304p;
        f3658d = aVar.g(":");
        f3659e = aVar.g(":status");
        f3660f = aVar.g(":method");
        f3661g = aVar.g(":path");
        f3662h = aVar.g(":scheme");
        f3663i = aVar.g(":authority");
    }

    public b(W5.k name, W5.k value) {
        m.f(name, "name");
        m.f(value, "value");
        this.f3666b = name;
        this.f3667c = value;
        this.f3665a = name.C() + 32 + value.C();
    }

    public final W5.k a() {
        return this.f3666b;
    }

    public final W5.k b() {
        return this.f3667c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return m.b(this.f3666b, bVar.f3666b) && m.b(this.f3667c, bVar.f3667c);
    }

    public int hashCode() {
        W5.k kVar = this.f3666b;
        int iHashCode = (kVar != null ? kVar.hashCode() : 0) * 31;
        W5.k kVar2 = this.f3667c;
        return iHashCode + (kVar2 != null ? kVar2.hashCode() : 0);
    }

    public String toString() {
        return this.f3666b.G() + ": " + this.f3667c.G();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(String name, String value) {
        m.f(name, "name");
        m.f(value, "value");
        k.a aVar = W5.k.f5304p;
        this(aVar.g(name), aVar.g(value));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(W5.k name, String value) {
        this(name, W5.k.f5304p.g(value));
        m.f(name, "name");
        m.f(value, "value");
    }
}
