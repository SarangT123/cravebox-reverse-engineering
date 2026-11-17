package L3;

import a4.C0511c;
import java.io.Serializable;
import java.text.ParseException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d implements Serializable {

    /* renamed from: m, reason: collision with root package name */
    private k f3034m = null;

    /* renamed from: n, reason: collision with root package name */
    private C0511c[] f3035n = null;

    protected d() {
    }

    public static C0511c[] e(String str) throws ParseException {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(".");
        if (iIndexOf == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing part delimiters", 0);
        }
        int i6 = iIndexOf + 1;
        int iIndexOf2 = strTrim.indexOf(".", i6);
        if (iIndexOf2 == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing second delimiter", 0);
        }
        int i7 = iIndexOf2 + 1;
        int iIndexOf3 = strTrim.indexOf(".", i7);
        if (iIndexOf3 == -1) {
            return new C0511c[]{new C0511c(strTrim.substring(0, iIndexOf)), new C0511c(strTrim.substring(i6, iIndexOf2)), new C0511c(strTrim.substring(i7))};
        }
        int i8 = iIndexOf3 + 1;
        int iIndexOf4 = strTrim.indexOf(".", i8);
        if (iIndexOf4 == -1) {
            throw new ParseException("Invalid serialized JWE object: Missing fourth delimiter", 0);
        }
        if (iIndexOf4 == -1 || strTrim.indexOf(".", iIndexOf4 + 1) == -1) {
            return new C0511c[]{new C0511c(strTrim.substring(0, iIndexOf)), new C0511c(strTrim.substring(i6, iIndexOf2)), new C0511c(strTrim.substring(i7, iIndexOf3)), new C0511c(strTrim.substring(i8, iIndexOf4)), new C0511c(strTrim.substring(iIndexOf4 + 1))};
        }
        throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Too many part delimiters", 0);
    }

    public String a() {
        if (this.f3035n == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (C0511c c0511c : this.f3035n) {
            if (sb.length() > 0) {
                sb.append('.');
            }
            if (c0511c != null) {
                sb.append(c0511c);
            }
        }
        return sb.toString();
    }

    public k b() {
        return this.f3034m;
    }

    protected void c(C0511c... c0511cArr) {
        this.f3035n = c0511cArr;
    }

    protected void d(k kVar) {
        this.f3034m = kVar;
    }
}
