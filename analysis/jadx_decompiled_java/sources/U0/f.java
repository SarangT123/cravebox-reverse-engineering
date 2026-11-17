package U0;

import T4.AbstractC0384i;
import T4.D;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f4648a = new f();

    private f() {
    }

    public static final byte[] a(String value) {
        m.f(value, "value");
        try {
            Charset charsetForName = Charset.forName("ASCII");
            m.e(charsetForName, "forName(...)");
            byte[] bytes = value.getBytes(charsetForName);
            m.e(bytes, "getBytes(...)");
            return bytes;
        } catch (UnsupportedEncodingException e6) {
            throw new RuntimeException("ASCII not found!", e6);
        }
    }

    public static final boolean b(byte[] byteArray, byte[] pattern, int i6) {
        m.f(byteArray, "byteArray");
        m.f(pattern, "pattern");
        if (pattern.length + i6 > byteArray.length) {
            return false;
        }
        Iterable iterableS = AbstractC0384i.s(pattern);
        if ((iterableS instanceof Collection) && ((Collection) iterableS).isEmpty()) {
            return true;
        }
        Iterator it = iterableS.iterator();
        while (it.hasNext()) {
            int iNextInt = ((D) it).nextInt();
            if (byteArray[i6 + iNextInt] != pattern[iNextInt]) {
                return false;
            }
        }
        return true;
    }

    public static final boolean c(byte[] byteArray, byte[] pattern) {
        m.f(byteArray, "byteArray");
        m.f(pattern, "pattern");
        return b(byteArray, pattern, 0);
    }
}
