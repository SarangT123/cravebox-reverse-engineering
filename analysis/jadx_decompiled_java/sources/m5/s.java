package m5;

import T4.AbstractC0378c;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Comparator;
import kotlin.jvm.internal.D;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class s extends r {
    public static final String A(String str, char c6, char c7, boolean z6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        if (!z6) {
            String strReplace = str.replace(c6, c7);
            kotlin.jvm.internal.m.e(strReplace, "replace(...)");
            return strReplace;
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i6 = 0; i6 < str.length(); i6++) {
            char cCharAt = str.charAt(i6);
            if (AbstractC1710c.d(cCharAt, c6, z6)) {
                cCharAt = c7;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static final String B(String str, String oldValue, String newValue, boolean z6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(oldValue, "oldValue");
        kotlin.jvm.internal.m.f(newValue, "newValue");
        int i6 = 0;
        int iT = v.T(str, oldValue, 0, z6);
        if (iT < 0) {
            return str;
        }
        int length = oldValue.length();
        int iC = j5.d.c(length, 1);
        int length2 = (str.length() - length) + newValue.length();
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        do {
            sb.append((CharSequence) str, i6, iT);
            sb.append(newValue);
            i6 = iT + length;
            if (iT >= str.length()) {
                break;
            }
            iT = v.T(str, oldValue, iT + iC, z6);
        } while (iT > 0);
        sb.append((CharSequence) str, i6, str.length());
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String C(String str, char c6, char c7, boolean z6, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        return A(str, c6, c7, z6);
    }

    public static /* synthetic */ String D(String str, String str2, String str3, boolean z6, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            z6 = false;
        }
        return B(str, str2, str3, z6);
    }

    public static boolean E(String str, String prefix, int i6, boolean z6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(prefix, "prefix");
        return !z6 ? str.startsWith(prefix, i6) : y(str, i6, prefix, 0, prefix.length(), z6);
    }

    public static boolean F(String str, String prefix, boolean z6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(prefix, "prefix");
        return !z6 ? str.startsWith(prefix) : y(str, 0, prefix, 0, prefix.length(), z6);
    }

    public static /* synthetic */ boolean G(String str, String str2, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return E(str, str2, i6, z6);
    }

    public static /* synthetic */ boolean H(String str, String str2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return F(str, str2, z6);
    }

    public static String q(char[] cArr) {
        kotlin.jvm.internal.m.f(cArr, "<this>");
        return new String(cArr);
    }

    public static String r(char[] cArr, int i6, int i7) {
        kotlin.jvm.internal.m.f(cArr, "<this>");
        AbstractC0378c.f4585m.a(i6, i7, cArr.length);
        return new String(cArr, i6, i7 - i6);
    }

    public static String s(byte[] bArr) {
        kotlin.jvm.internal.m.f(bArr, "<this>");
        return new String(bArr, C1711d.f16504b);
    }

    public static byte[] t(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        byte[] bytes = str.getBytes(C1711d.f16504b);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        return bytes;
    }

    public static final boolean u(String str, String suffix, boolean z6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(suffix, "suffix");
        return !z6 ? str.endsWith(suffix) : y(str, str.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    public static /* synthetic */ boolean v(String str, String str2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return u(str, str2, z6);
    }

    public static boolean w(String str, String str2, boolean z6) {
        return str == null ? str2 == null : !z6 ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static Comparator x(D d6) {
        kotlin.jvm.internal.m.f(d6, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        kotlin.jvm.internal.m.e(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        return CASE_INSENSITIVE_ORDER;
    }

    public static boolean y(String str, int i6, String other, int i7, int i8, boolean z6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(other, "other");
        return !z6 ? str.regionMatches(i6, other, i7, i8) : str.regionMatches(z6, i6, other, i7, i8);
    }

    public static String z(CharSequence charSequence, int i6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        if (i6 < 0) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i6 + '.').toString());
        }
        if (i6 == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        int i7 = 1;
        if (i6 == 1) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        if (length == 0) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        if (length == 1) {
            char cCharAt = charSequence.charAt(0);
            char[] cArr = new char[i6];
            for (int i8 = 0; i8 < i6; i8++) {
                cArr[i8] = cCharAt;
            }
            return new String(cArr);
        }
        StringBuilder sb = new StringBuilder(charSequence.length() * i6);
        if (1 <= i6) {
            while (true) {
                sb.append(charSequence);
                if (i7 == i6) {
                    break;
                }
                i7++;
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.m.c(string);
        return string;
    }
}
