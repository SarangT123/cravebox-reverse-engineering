package m5;

import T4.AbstractC0384i;
import T4.AbstractC0390o;
import j5.C1615a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import l5.AbstractC1678e;
import l5.InterfaceC1677d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class v extends s {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a implements InterfaceC1677d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ CharSequence f16535a;

        public a(CharSequence charSequence) {
            this.f16535a = charSequence;
        }

        @Override // l5.InterfaceC1677d
        public Iterator iterator() {
            return new C1713f(this.f16535a);
        }
    }

    public static final boolean A0(CharSequence charSequence, CharSequence prefix, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(prefix, "prefix");
        return (!z6 && (charSequence instanceof String) && (prefix instanceof String)) ? s.H((String) charSequence, (String) prefix, false, 2, null) : p0(charSequence, 0, prefix, 0, prefix.length(), z6);
    }

    public static /* synthetic */ boolean B0(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return A0(charSequence, charSequence2, z6);
    }

    public static final String C0(CharSequence charSequence, j5.c range) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(range, "range");
        return charSequence.subSequence(range.m().intValue(), range.l().intValue() + 1).toString();
    }

    public static String D0(String str, char c6, String missingDelimiterValue) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iW = W(str, c6, 0, false, 6, null);
        if (iW == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iW + 1, str.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final String E0(String str, String delimiter, String missingDelimiterValue) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(delimiter, "delimiter");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iX = X(str, delimiter, 0, false, 6, null);
        if (iX == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iX + delimiter.length(), str.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String F0(String str, char c6, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = str;
        }
        return D0(str, c6, str2);
    }

    public static /* synthetic */ String G0(String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str3 = str;
        }
        return E0(str, str2, str3);
    }

    public static String H0(String str, char c6, String missingDelimiterValue) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(missingDelimiterValue, "missingDelimiterValue");
        int iC0 = c0(str, c6, 0, false, 6, null);
        if (iC0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iC0 + 1, str.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String I0(String str, char c6, String str2, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            str2 = str;
        }
        return H0(str, c6, str2);
    }

    public static CharSequence J0(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i6 = 0;
        boolean z6 = false;
        while (i6 <= length) {
            boolean zC = AbstractC1709b.c(charSequence.charAt(!z6 ? i6 : length));
            if (z6) {
                if (!zC) {
                    break;
                }
                length--;
            } else if (zC) {
                i6++;
            } else {
                z6 = true;
            }
        }
        return charSequence.subSequence(i6, length + 1);
    }

    public static final boolean K(CharSequence charSequence, char c6, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return W(charSequence, c6, 0, z6, 2, null) >= 0;
    }

    public static final boolean L(CharSequence charSequence, CharSequence other, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(other, "other");
        return other instanceof String ? X(charSequence, (String) other, 0, z6, 2, null) >= 0 : V(charSequence, other, 0, charSequence.length(), z6, false, 16, null) >= 0;
    }

    public static /* synthetic */ boolean M(CharSequence charSequence, char c6, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return K(charSequence, c6, z6);
    }

    public static /* synthetic */ boolean N(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return L(charSequence, charSequence2, z6);
    }

    public static final boolean O(CharSequence charSequence, CharSequence suffix, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(suffix, "suffix");
        return (!z6 && (charSequence instanceof String) && (suffix instanceof String)) ? s.v((String) charSequence, (String) suffix, false, 2, null) : p0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z6);
    }

    public static /* synthetic */ boolean P(CharSequence charSequence, CharSequence charSequence2, boolean z6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z6 = false;
        }
        return O(charSequence, charSequence2, z6);
    }

    private static final S4.j Q(CharSequence charSequence, Collection collection, int i6, boolean z6, boolean z7) {
        CharSequence charSequence2;
        Object next;
        boolean z8;
        Object next2;
        if (!z6 && collection.size() == 1) {
            String str = (String) AbstractC0390o.Z(collection);
            int iX = !z7 ? X(charSequence, str, i6, false, 4, null) : d0(charSequence, str, i6, false, 4, null);
            if (iX < 0) {
                return null;
            }
            return S4.o.a(Integer.valueOf(iX), str);
        }
        CharSequence charSequence3 = charSequence;
        C1615a cVar = !z7 ? new j5.c(j5.d.c(i6, 0), charSequence3.length()) : j5.d.j(j5.d.f(i6, R(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iC = cVar.c();
            int iD = cVar.d();
            int iE = cVar.e();
            if ((iE > 0 && iC <= iD) || (iE < 0 && iD <= iC)) {
                int i7 = iC;
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z8 = z6;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z8 = z6;
                        if (s.y(str2, 0, (String) charSequence3, i7, str2.length(), z8)) {
                            break;
                        }
                        z6 = z8;
                    }
                    String str3 = (String) next2;
                    if (str3 == null) {
                        if (i7 == iD) {
                            break;
                        }
                        i7 += iE;
                        z6 = z8;
                    } else {
                        return S4.o.a(Integer.valueOf(i7), str3);
                    }
                }
            }
        } else {
            boolean z9 = z6;
            int iC2 = cVar.c();
            int iD2 = cVar.d();
            int iE2 = cVar.e();
            if ((iE2 > 0 && iC2 <= iD2) || (iE2 < 0 && iD2 <= iC2)) {
                int i8 = iC2;
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z10 = z9;
                        charSequence2 = charSequence3;
                        z9 = z10;
                        if (p0(str4, 0, charSequence2, i8, str4.length(), z10)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 == null) {
                        if (i8 == iD2) {
                            break;
                        }
                        i8 += iE2;
                        charSequence3 = charSequence2;
                    } else {
                        return S4.o.a(Integer.valueOf(i8), str5);
                    }
                }
            }
        }
        return null;
    }

    public static final int R(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int S(CharSequence charSequence, char c6, int i6, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return (z6 || !(charSequence instanceof String)) ? Y(charSequence, new char[]{c6}, i6, z6) : ((String) charSequence).indexOf(c6, i6);
    }

    public static final int T(CharSequence charSequence, String string, int i6, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(string, "string");
        return (z6 || !(charSequence instanceof String)) ? V(charSequence, string, i6, charSequence.length(), z6, false, 16, null) : ((String) charSequence).indexOf(string, i6);
    }

    private static final int U(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z6, boolean z7) {
        C1615a cVar = !z7 ? new j5.c(j5.d.c(i6, 0), j5.d.f(i7, charSequence.length())) : j5.d.j(j5.d.f(i6, R(charSequence)), j5.d.c(i7, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iC = cVar.c();
            int iD = cVar.d();
            int iE = cVar.e();
            if ((iE <= 0 || iC > iD) && (iE >= 0 || iD > iC)) {
                return -1;
            }
            int i8 = iC;
            while (true) {
                String str = (String) charSequence2;
                boolean z8 = z6;
                if (s.y(str, 0, (String) charSequence, i8, str.length(), z8)) {
                    return i8;
                }
                if (i8 == iD) {
                    return -1;
                }
                i8 += iE;
                z6 = z8;
            }
        } else {
            boolean z9 = z6;
            int iC2 = cVar.c();
            int iD2 = cVar.d();
            int iE2 = cVar.e();
            if ((iE2 <= 0 || iC2 > iD2) && (iE2 >= 0 || iD2 > iC2)) {
                return -1;
            }
            int i9 = iC2;
            while (true) {
                boolean z10 = z9;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z9 = z10;
                if (p0(charSequence4, 0, charSequence3, i9, charSequence2.length(), z10)) {
                    return i9;
                }
                if (i9 == iD2) {
                    return -1;
                }
                i9 += iE2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    static /* synthetic */ int V(CharSequence charSequence, CharSequence charSequence2, int i6, int i7, boolean z6, boolean z7, int i8, Object obj) {
        if ((i8 & 16) != 0) {
            z7 = false;
        }
        return U(charSequence, charSequence2, i6, i7, z6, z7);
    }

    public static /* synthetic */ int W(CharSequence charSequence, char c6, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return S(charSequence, c6, i6, z6);
    }

    public static /* synthetic */ int X(CharSequence charSequence, String str, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = 0;
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return T(charSequence, str, i6, z6);
    }

    public static final int Y(CharSequence charSequence, char[] chars, int i6, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(chars, "chars");
        if (!z6 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC0384i.I(chars), i6);
        }
        int iC = j5.d.c(i6, 0);
        int iR = R(charSequence);
        if (iC > iR) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iC);
            for (char c6 : chars) {
                if (AbstractC1710c.d(c6, cCharAt, z6)) {
                    return iC;
                }
            }
            if (iC == iR) {
                return -1;
            }
            iC++;
        }
    }

    public static boolean Z(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        for (int i6 = 0; i6 < charSequence.length(); i6++) {
            if (!AbstractC1709b.c(charSequence.charAt(i6))) {
                return false;
            }
        }
        return true;
    }

    public static final int a0(CharSequence charSequence, char c6, int i6, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return (z6 || !(charSequence instanceof String)) ? e0(charSequence, new char[]{c6}, i6, z6) : ((String) charSequence).lastIndexOf(c6, i6);
    }

    public static final int b0(CharSequence charSequence, String string, int i6, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(string, "string");
        return (z6 || !(charSequence instanceof String)) ? U(charSequence, string, i6, 0, z6, true) : ((String) charSequence).lastIndexOf(string, i6);
    }

    public static /* synthetic */ int c0(CharSequence charSequence, char c6, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = R(charSequence);
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return a0(charSequence, c6, i6, z6);
    }

    public static /* synthetic */ int d0(CharSequence charSequence, String str, int i6, boolean z6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            i6 = R(charSequence);
        }
        if ((i7 & 4) != 0) {
            z6 = false;
        }
        return b0(charSequence, str, i6, z6);
    }

    public static final int e0(CharSequence charSequence, char[] chars, int i6, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(chars, "chars");
        if (!z6 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(AbstractC0384i.I(chars), i6);
        }
        for (int iF = j5.d.f(i6, R(charSequence)); -1 < iF; iF--) {
            char cCharAt = charSequence.charAt(iF);
            for (char c6 : chars) {
                if (AbstractC1710c.d(c6, cCharAt, z6)) {
                    return iF;
                }
            }
        }
        return -1;
    }

    public static final InterfaceC1677d f0(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return new a(charSequence);
    }

    public static final List g0(CharSequence charSequence) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        return AbstractC1678e.h(f0(charSequence));
    }

    public static final CharSequence h0(CharSequence charSequence, int i6, char c6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        if (i6 < 0) {
            throw new IllegalArgumentException("Desired length " + i6 + " is less than zero.");
        }
        if (i6 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i6);
        int length = i6 - charSequence.length();
        int i7 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c6);
                if (i7 == length) {
                    break;
                }
                i7++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    public static String i0(String str, int i6, char c6) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return h0(str, i6, c6).toString();
    }

    private static final InterfaceC1677d j0(CharSequence charSequence, final char[] cArr, int i6, final boolean z6, int i7) {
        u0(i7);
        return new C1712e(charSequence, i6, i7, new Function2() { // from class: m5.t
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return v.n0(cArr, z6, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    private static final InterfaceC1677d k0(CharSequence charSequence, String[] strArr, int i6, final boolean z6, int i7) {
        u0(i7);
        final List listD = AbstractC0384i.d(strArr);
        return new C1712e(charSequence, i6, i7, new Function2() { // from class: m5.u
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return v.o0(listD, z6, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    static /* synthetic */ InterfaceC1677d l0(CharSequence charSequence, char[] cArr, int i6, boolean z6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        if ((i8 & 8) != 0) {
            i7 = 0;
        }
        return j0(charSequence, cArr, i6, z6, i7);
    }

    static /* synthetic */ InterfaceC1677d m0(CharSequence charSequence, String[] strArr, int i6, boolean z6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            z6 = false;
        }
        if ((i8 & 8) != 0) {
            i7 = 0;
        }
        return k0(charSequence, strArr, i6, z6, i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.j n0(char[] cArr, boolean z6, CharSequence DelimitedRangesSequence, int i6) {
        kotlin.jvm.internal.m.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int iY = Y(DelimitedRangesSequence, cArr, i6, z6);
        if (iY < 0) {
            return null;
        }
        return S4.o.a(Integer.valueOf(iY), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final S4.j o0(List list, boolean z6, CharSequence DelimitedRangesSequence, int i6) {
        kotlin.jvm.internal.m.f(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        S4.j jVarQ = Q(DelimitedRangesSequence, list, i6, z6, false);
        if (jVarQ != null) {
            return S4.o.a(jVarQ.c(), Integer.valueOf(((String) jVarQ.d()).length()));
        }
        return null;
    }

    public static final boolean p0(CharSequence charSequence, int i6, CharSequence other, int i7, int i8, boolean z6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(other, "other");
        if (i7 < 0 || i6 < 0 || i6 > charSequence.length() - i8 || i7 > other.length() - i8) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (!AbstractC1710c.d(charSequence.charAt(i6 + i9), other.charAt(i7 + i9), z6)) {
                return false;
            }
        }
        return true;
    }

    public static String q0(String str, CharSequence prefix) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(prefix, "prefix");
        if (!B0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String r0(String str, CharSequence suffix) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(suffix, "suffix");
        if (!P(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static String s0(String str, CharSequence delimiter) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(delimiter, "delimiter");
        return t0(str, delimiter, delimiter);
    }

    public static final String t0(String str, CharSequence prefix, CharSequence suffix) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(prefix, "prefix");
        kotlin.jvm.internal.m.f(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !B0(str, prefix, false, 2, null) || !P(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void u0(int i6) {
        if (i6 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i6).toString());
    }

    public static final List v0(CharSequence charSequence, char[] delimiters, boolean z6, int i6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return x0(charSequence, String.valueOf(delimiters[0]), z6, i6);
        }
        Iterable iterableC = AbstractC1678e.c(l0(charSequence, delimiters, 0, z6, i6, 2, null));
        ArrayList arrayList = new ArrayList(AbstractC0390o.q(iterableC, 10));
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            arrayList.add(C0(charSequence, (j5.c) it.next()));
        }
        return arrayList;
    }

    public static final List w0(CharSequence charSequence, String[] delimiters, boolean z6, int i6) {
        kotlin.jvm.internal.m.f(charSequence, "<this>");
        kotlin.jvm.internal.m.f(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return x0(charSequence, str, z6, i6);
            }
        }
        Iterable iterableC = AbstractC1678e.c(m0(charSequence, delimiters, 0, z6, i6, 2, null));
        ArrayList arrayList = new ArrayList(AbstractC0390o.q(iterableC, 10));
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            arrayList.add(C0(charSequence, (j5.c) it.next()));
        }
        return arrayList;
    }

    private static final List x0(CharSequence charSequence, String str, boolean z6, int i6) {
        u0(i6);
        int length = 0;
        int iT = T(charSequence, str, 0, z6);
        if (iT == -1 || i6 == 1) {
            return AbstractC0390o.d(charSequence.toString());
        }
        boolean z7 = i6 > 0;
        ArrayList arrayList = new ArrayList(z7 ? j5.d.f(i6, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iT).toString());
            length = str.length() + iT;
            if (z7 && arrayList.size() == i6 - 1) {
                break;
            }
            iT = T(charSequence, str, length, z6);
        } while (iT != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List y0(CharSequence charSequence, char[] cArr, boolean z6, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        return v0(charSequence, cArr, z6, i6);
    }

    public static /* synthetic */ List z0(CharSequence charSequence, String[] strArr, boolean z6, int i6, int i7, Object obj) {
        if ((i7 & 2) != 0) {
            z6 = false;
        }
        if ((i7 & 4) != 0) {
            i6 = 0;
        }
        return w0(charSequence, strArr, z6, i6);
    }
}
