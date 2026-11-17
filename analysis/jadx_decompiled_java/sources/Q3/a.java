package Q3;

import java.io.Serializable;
import java.security.spec.ECParameterSpec;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements Serializable {

    /* renamed from: p, reason: collision with root package name */
    public static final a f4073p = new a("P-256", "secp256r1", "1.2.840.10045.3.1.7");

    /* renamed from: q, reason: collision with root package name */
    public static final a f4074q = new a("secp256k1", "secp256k1", "1.3.132.0.10");

    /* renamed from: r, reason: collision with root package name */
    public static final a f4075r = new a("P-256K", "secp256k1", "1.3.132.0.10");

    /* renamed from: s, reason: collision with root package name */
    public static final a f4076s = new a("P-384", "secp384r1", "1.3.132.0.34");

    /* renamed from: t, reason: collision with root package name */
    public static final a f4077t = new a("P-521", "secp521r1", "1.3.132.0.35");

    /* renamed from: u, reason: collision with root package name */
    public static final a f4078u = new a("Ed25519", "Ed25519", null);

    /* renamed from: v, reason: collision with root package name */
    public static final a f4079v = new a("Ed448", "Ed448", null);

    /* renamed from: w, reason: collision with root package name */
    public static final a f4080w = new a("X25519", "X25519", null);

    /* renamed from: x, reason: collision with root package name */
    public static final a f4081x = new a("X448", "X448", null);

    /* renamed from: m, reason: collision with root package name */
    private final String f4082m;

    /* renamed from: n, reason: collision with root package name */
    private final String f4083n;

    /* renamed from: o, reason: collision with root package name */
    private final String f4084o;

    public a(String str) {
        this(str, null, null);
    }

    public static a b(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("The cryptographic curve string must not be null or empty");
        }
        a aVar = f4073p;
        if (str.equals(aVar.a())) {
            return aVar;
        }
        a aVar2 = f4075r;
        if (str.equals(aVar2.a())) {
            return aVar2;
        }
        a aVar3 = f4074q;
        if (str.equals(aVar3.a())) {
            return aVar3;
        }
        a aVar4 = f4076s;
        if (str.equals(aVar4.a())) {
            return aVar4;
        }
        a aVar5 = f4077t;
        if (str.equals(aVar5.a())) {
            return aVar5;
        }
        a aVar6 = f4078u;
        if (str.equals(aVar6.a())) {
            return aVar6;
        }
        a aVar7 = f4079v;
        if (str.equals(aVar7.a())) {
            return aVar7;
        }
        a aVar8 = f4080w;
        if (str.equals(aVar8.a())) {
            return aVar8;
        }
        a aVar9 = f4081x;
        return str.equals(aVar9.a()) ? aVar9 : new a(str);
    }

    public String a() {
        return this.f4082m;
    }

    public ECParameterSpec c() {
        return c.a(this);
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && toString().equals(obj.toString());
    }

    public int hashCode() {
        return Objects.hash(a());
    }

    public String toString() {
        return a();
    }

    public a(String str, String str2, String str3) {
        if (str == null) {
            throw new IllegalArgumentException("The JOSE cryptographic curve name must not be null");
        }
        this.f4082m = str;
        this.f4083n = str2;
        this.f4084o = str3;
    }
}
