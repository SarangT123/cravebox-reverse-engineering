package k0;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;
import y0.AbstractC2081b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f16027a = new e();

    private e() {
    }

    public static final String a(d key) {
        m.f(key, "key");
        try {
            if (!(key instanceof f)) {
                return f16027a.c(key);
            }
            List listD = ((f) key).d();
            m.e(listD, "getCacheKeys(...)");
            e eVar = f16027a;
            Object obj = listD.get(0);
            m.e(obj, "get(...)");
            return eVar.c((d) obj);
        } catch (UnsupportedEncodingException e6) {
            throw new RuntimeException(e6);
        }
    }

    public static final List b(d key) {
        m.f(key, "key");
        try {
            if (!(key instanceof f)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(key.b() ? key.c() : f16027a.c(key));
                return arrayList;
            }
            List listD = ((f) key).d();
            m.e(listD, "getCacheKeys(...)");
            ArrayList arrayList2 = new ArrayList(listD.size());
            int size = listD.size();
            for (int i6 = 0; i6 < size; i6++) {
                e eVar = f16027a;
                Object obj = listD.get(i6);
                m.e(obj, "get(...)");
                arrayList2.add(eVar.c((d) obj));
            }
            return arrayList2;
        } catch (UnsupportedEncodingException e6) {
            throw new RuntimeException(e6);
        }
    }

    private final String c(d dVar) throws NoSuchAlgorithmException {
        String strC = dVar.c();
        m.e(strC, "getUriString(...)");
        Charset charsetForName = Charset.forName("UTF-8");
        m.e(charsetForName, "forName(...)");
        byte[] bytes = strC.getBytes(charsetForName);
        m.e(bytes, "getBytes(...)");
        String strA = AbstractC2081b.a(bytes);
        m.e(strA, "makeSHA1HashBase64(...)");
        return strA;
    }
}
