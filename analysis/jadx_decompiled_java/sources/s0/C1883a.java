package s0;

import S4.o;
import T4.E;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1883a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1883a f17240a = new C1883a();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f17241b = E.j(o.a("mkv", "video/x-matroska"), o.a("glb", "model/gltf-binary"));

    private C1883a() {
    }

    private final String a(String str) {
        int iC0 = AbstractC1715h.c0(str, '.', 0, false, 6, null);
        if (iC0 < 0 || iC0 == str.length() - 1) {
            return null;
        }
        String strSubstring = str.substring(iC0 + 1);
        m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String b(String path) {
        m.f(path, "path");
        String strA = f17240a.a(path);
        if (strA == null) {
            return null;
        }
        Locale US = Locale.US;
        m.e(US, "US");
        String lowerCase = strA.toLowerCase(US);
        m.e(lowerCase, "toLowerCase(...)");
        if (lowerCase == null) {
            return null;
        }
        String strA2 = AbstractC1884b.a(lowerCase);
        return strA2 == null ? (String) f17241b.get(lowerCase) : strA2;
    }

    public static final boolean c(String str) {
        if (str != null) {
            return AbstractC1715h.H(str, "video/", false, 2, null);
        }
        return false;
    }
}
