package H5;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: H5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0349h {

    /* renamed from: a, reason: collision with root package name */
    private final Map f2154a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2155b;

    public C0349h(String scheme, Map authParams) {
        String lowerCase;
        kotlin.jvm.internal.m.f(scheme, "scheme");
        kotlin.jvm.internal.m.f(authParams, "authParams");
        this.f2155b = scheme;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : authParams.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str != null) {
                Locale US = Locale.US;
                kotlin.jvm.internal.m.e(US, "US");
                lowerCase = str.toLowerCase(US);
                kotlin.jvm.internal.m.e(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            } else {
                lowerCase = null;
            }
            linkedHashMap.put(lowerCase, str2);
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        kotlin.jvm.internal.m.e(mapUnmodifiableMap, "unmodifiableMap<String?, String>(newAuthParams)");
        this.f2154a = mapUnmodifiableMap;
    }

    public final Charset a() {
        String str = (String) this.f2154a.get("charset");
        if (str != null) {
            try {
                Charset charsetForName = Charset.forName(str);
                kotlin.jvm.internal.m.e(charsetForName, "Charset.forName(charset)");
                return charsetForName;
            } catch (Exception unused) {
            }
        }
        Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
        kotlin.jvm.internal.m.e(ISO_8859_1, "ISO_8859_1");
        return ISO_8859_1;
    }

    public final String b() {
        return (String) this.f2154a.get("realm");
    }

    public final String c() {
        return this.f2155b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0349h)) {
            return false;
        }
        C0349h c0349h = (C0349h) obj;
        return kotlin.jvm.internal.m.b(c0349h.f2155b, this.f2155b) && kotlin.jvm.internal.m.b(c0349h.f2154a, this.f2154a);
    }

    public int hashCode() {
        return ((899 + this.f2155b.hashCode()) * 31) + this.f2154a.hashCode();
    }

    public String toString() {
        return this.f2155b + " authParams=" + this.f2154a;
    }
}
