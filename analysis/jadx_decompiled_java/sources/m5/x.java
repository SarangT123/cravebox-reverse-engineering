package m5;

import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class x extends w {
    public static String K0(String str, int i6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i6 >= 0) {
            String strSubstring = str.substring(j5.d.f(i6, str.length()));
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i6 + " is less than zero.").toString());
    }

    public static String L0(String str, int i6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i6 >= 0) {
            return N0(str, j5.d.c(str.length() - i6, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i6 + " is less than zero.").toString());
    }

    public static char M0(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(v.R(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static String N0(String str, int i6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (i6 >= 0) {
            String strSubstring = str.substring(0, j5.d.f(i6, str.length()));
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i6 + " is less than zero.").toString());
    }
}
