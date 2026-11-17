package H5;

import H5.m;
import T4.AbstractC0390o;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.IOException;
import java.net.CookieHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class w implements n {

    /* renamed from: c, reason: collision with root package name */
    private final CookieHandler f2364c;

    public w(CookieHandler cookieHandler) {
        kotlin.jvm.internal.m.f(cookieHandler, "cookieHandler");
        this.f2364c = cookieHandler;
    }

    private final List a(u uVar, String str) {
        ArrayList arrayList = new ArrayList();
        int length = str.length();
        int i6 = 0;
        while (i6 < length) {
            int iN = I5.c.n(str, ";,", i6, length);
            int iM = I5.c.m(str, '=', i6, iN);
            String strV = I5.c.V(str, i6, iM);
            if (!AbstractC1715h.H(strV, "$", false, 2, null)) {
                String strV2 = iM < iN ? I5.c.V(str, iM + 1, iN) : PointerEventHelper.POINTER_TYPE_UNKNOWN;
                if (AbstractC1715h.H(strV2, "\"", false, 2, null) && AbstractC1715h.v(strV2, "\"", false, 2, null)) {
                    strV2 = strV2.substring(1, strV2.length() - 1);
                    kotlin.jvm.internal.m.e(strV2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                }
                arrayList.add(new m.a().d(strV).e(strV2).b(uVar.h()).a());
            }
            i6 = iN + 1;
        }
        return arrayList;
    }

    @Override // H5.n
    public List loadForRequest(u url) throws IOException {
        kotlin.jvm.internal.m.f(url, "url");
        try {
            Map<String, List<String>> cookieHeaders = this.f2364c.get(url.q(), T4.E.g());
            kotlin.jvm.internal.m.e(cookieHeaders, "cookieHeaders");
            ArrayList arrayList = null;
            for (Map.Entry<String, List<String>> entry : cookieHeaders.entrySet()) {
                String key = entry.getKey();
                List<String> value = entry.getValue();
                if (AbstractC1715h.w("Cookie", key, true) || AbstractC1715h.w("Cookie2", key, true)) {
                    kotlin.jvm.internal.m.e(value, "value");
                    if (!value.isEmpty()) {
                        for (String header : value) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            kotlin.jvm.internal.m.e(header, "header");
                            arrayList.addAll(a(url, header));
                        }
                    }
                }
            }
            if (arrayList == null) {
                return AbstractC0390o.i();
            }
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            kotlin.jvm.internal.m.e(listUnmodifiableList, "Collections.unmodifiableList(cookies)");
            return listUnmodifiableList;
        } catch (IOException e6) {
            R5.j jVarG = R5.j.f4344c.g();
            StringBuilder sb = new StringBuilder();
            sb.append("Loading cookies failed for ");
            u uVarO = url.o("/...");
            kotlin.jvm.internal.m.c(uVarO);
            sb.append(uVarO);
            jVarG.k(sb.toString(), 5, e6);
            return AbstractC0390o.i();
        }
    }

    @Override // H5.n
    public void saveFromResponse(u url, List cookies) throws IOException {
        kotlin.jvm.internal.m.f(url, "url");
        kotlin.jvm.internal.m.f(cookies, "cookies");
        ArrayList arrayList = new ArrayList();
        Iterator it = cookies.iterator();
        while (it.hasNext()) {
            arrayList.add(I5.b.a((m) it.next(), true));
        }
        try {
            this.f2364c.put(url.q(), T4.E.e(S4.o.a("Set-Cookie", arrayList)));
        } catch (IOException e6) {
            R5.j jVarG = R5.j.f4344c.g();
            StringBuilder sb = new StringBuilder();
            sb.append("Saving cookies failed for ");
            u uVarO = url.o("/...");
            kotlin.jvm.internal.m.c(uVarO);
            sb.append(uVarO);
            jVarG.k(sb.toString(), 5, e6);
        }
    }
}
