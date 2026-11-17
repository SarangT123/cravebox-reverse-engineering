package L3;

import a4.AbstractC0513e;
import a4.AbstractC0514f;
import a4.C0511c;
import b4.C0695b;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final a f3101m;

    /* renamed from: n, reason: collision with root package name */
    private final Map f3102n;

    /* renamed from: o, reason: collision with root package name */
    private final String f3103o;

    /* renamed from: p, reason: collision with root package name */
    private final byte[] f3104p;

    /* renamed from: q, reason: collision with root package name */
    private final C0511c f3105q;

    /* renamed from: r, reason: collision with root package name */
    private final i f3106r;

    /* renamed from: s, reason: collision with root package name */
    private final C0695b f3107s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum a {
        JSON,
        STRING,
        BYTE_ARRAY,
        BASE64URL,
        JWS_OBJECT,
        SIGNED_JWT
    }

    public k(C0511c c0511c) {
        if (c0511c == null) {
            throw new IllegalArgumentException("The Base64URL-encoded object must not be null");
        }
        this.f3102n = null;
        this.f3103o = null;
        this.f3104p = null;
        this.f3105q = c0511c;
        this.f3106r = null;
        this.f3107s = null;
        this.f3101m = a.BASE64URL;
    }

    private static String a(byte[] bArr) {
        if (bArr != null) {
            return new String(bArr, AbstractC0514f.f6560a);
        }
        return null;
    }

    private static byte[] b(String str) {
        if (str != null) {
            return str.getBytes(AbstractC0514f.f6560a);
        }
        return null;
    }

    public C0511c c() {
        C0511c c0511c = this.f3105q;
        return c0511c != null ? c0511c : C0511c.e(d());
    }

    public byte[] d() {
        byte[] bArr = this.f3104p;
        if (bArr != null) {
            return bArr;
        }
        C0511c c0511c = this.f3105q;
        return c0511c != null ? c0511c.a() : b(toString());
    }

    public Map e() {
        Map map = this.f3102n;
        if (map != null) {
            return map;
        }
        String string = toString();
        if (string == null) {
            return null;
        }
        try {
            return AbstractC0513e.l(string);
        } catch (ParseException unused) {
            return null;
        }
    }

    public String toString() {
        String str = this.f3103o;
        if (str != null) {
            return str;
        }
        i iVar = this.f3106r;
        if (iVar != null) {
            return iVar.a() != null ? this.f3106r.a() : this.f3106r.k();
        }
        Map map = this.f3102n;
        if (map != null) {
            return AbstractC0513e.n(map);
        }
        byte[] bArr = this.f3104p;
        if (bArr != null) {
            return a(bArr);
        }
        C0511c c0511c = this.f3105q;
        if (c0511c != null) {
            return c0511c.c();
        }
        return null;
    }
}
