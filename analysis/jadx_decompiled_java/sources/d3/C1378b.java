package d3;

import E1.h;
import E1.j;
import G1.u;
import W2.E;
import W2.S;
import Z2.F;
import a3.C0508j;
import android.content.Context;
import e3.InterfaceC1448j;
import java.nio.charset.Charset;
import y2.AbstractC2124j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1378b {

    /* renamed from: c, reason: collision with root package name */
    private static final C0508j f14947c = new C0508j();

    /* renamed from: d, reason: collision with root package name */
    private static final String f14948d = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");

    /* renamed from: e, reason: collision with root package name */
    private static final String f14949e = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* renamed from: f, reason: collision with root package name */
    private static final h f14950f = new h() { // from class: d3.a
        @Override // E1.h
        public final Object apply(Object obj) {
            return C1378b.f14947c.M((F) obj).getBytes(Charset.forName("UTF-8"));
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final C1381e f14951a;

    /* renamed from: b, reason: collision with root package name */
    private final h f14952b;

    C1378b(C1381e c1381e, h hVar) {
        this.f14951a = c1381e;
        this.f14952b = hVar;
    }

    public static C1378b b(Context context, InterfaceC1448j interfaceC1448j, S s6) {
        u.f(context);
        j jVarG = u.c().g(new com.google.android.datatransport.cct.a(f14948d, f14949e));
        E1.c cVarB = E1.c.b("json");
        h hVar = f14950f;
        return new C1378b(new C1381e(jVarG.a("FIREBASE_CRASHLYTICS_REPORT", F.class, cVarB, hVar), interfaceC1448j.b(), s6), hVar);
    }

    private static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i6 = 0; i6 < str.length(); i6++) {
            sb.append(str.charAt(i6));
            if (str2.length() > i6) {
                sb.append(str2.charAt(i6));
            }
        }
        return sb.toString();
    }

    public AbstractC2124j c(E e6, boolean z6) {
        return this.f14951a.i(e6, z6).a();
    }
}
