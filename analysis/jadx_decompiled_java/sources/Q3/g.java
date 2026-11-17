package Q3;

import java.io.Serializable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements Serializable {

    /* renamed from: o, reason: collision with root package name */
    public static final g f4119o = new g("EC", L3.l.RECOMMENDED);

    /* renamed from: p, reason: collision with root package name */
    public static final g f4120p = new g("RSA", L3.l.REQUIRED);

    /* renamed from: q, reason: collision with root package name */
    public static final g f4121q;

    /* renamed from: r, reason: collision with root package name */
    public static final g f4122r;

    /* renamed from: m, reason: collision with root package name */
    private final String f4123m;

    /* renamed from: n, reason: collision with root package name */
    private final L3.l f4124n;

    static {
        L3.l lVar = L3.l.OPTIONAL;
        f4121q = new g("oct", lVar);
        f4122r = new g("OKP", lVar);
    }

    public g(String str, L3.l lVar) {
        if (str == null) {
            throw new IllegalArgumentException("The key type value must not be null");
        }
        this.f4123m = str;
        this.f4124n = lVar;
    }

    public static g b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The key type to parse must not be null");
        }
        g gVar = f4119o;
        if (str.equals(gVar.a())) {
            return gVar;
        }
        g gVar2 = f4120p;
        if (str.equals(gVar2.a())) {
            return gVar2;
        }
        g gVar3 = f4121q;
        if (str.equals(gVar3.a())) {
            return gVar3;
        }
        g gVar4 = f4122r;
        return str.equals(gVar4.a()) ? gVar4 : new g(str, null);
    }

    public String a() {
        return this.f4123m;
    }

    public boolean equals(Object obj) {
        return (obj instanceof g) && toString().equals(obj.toString());
    }

    public int hashCode() {
        return this.f4123m.hashCode();
    }

    public String toString() {
        return this.f4123m;
    }
}
