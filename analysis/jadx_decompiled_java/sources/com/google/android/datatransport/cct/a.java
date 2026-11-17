package com.google.android.datatransport.cct;

import G1.g;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements g {

    /* renamed from: c, reason: collision with root package name */
    static final String f11227c;

    /* renamed from: d, reason: collision with root package name */
    static final String f11228d;

    /* renamed from: e, reason: collision with root package name */
    private static final String f11229e;

    /* renamed from: f, reason: collision with root package name */
    private static final Set f11230f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f11231g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f11232h;

    /* renamed from: a, reason: collision with root package name */
    private final String f11233a;

    /* renamed from: b, reason: collision with root package name */
    private final String f11234b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f11227c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f11228d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f11229e = strA3;
        f11230f = Collections.unmodifiableSet(new HashSet(Arrays.asList(E1.c.b("proto"), E1.c.b("json"))));
        f11231g = new a(strA, null);
        f11232h = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.f11233a = str;
        this.f11234b = str2;
    }

    public static a c(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // G1.g
    public Set a() {
        return f11230f;
    }

    public byte[] b() {
        String str = this.f11234b;
        if (str == null && this.f11233a == null) {
            return null;
        }
        String str2 = this.f11233a;
        if (str == null) {
            str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String d() {
        return this.f11234b;
    }

    public String e() {
        return this.f11233a;
    }

    @Override // G1.f
    public byte[] getExtras() {
        return b();
    }

    @Override // G1.f
    public String getName() {
        return "cct";
    }
}
