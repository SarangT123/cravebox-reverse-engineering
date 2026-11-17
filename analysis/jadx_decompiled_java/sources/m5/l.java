package m5;

import T4.AbstractC0390o;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l extends AbstractC1716i {
    private static final Function1 d(final String str) {
        return str.length() == 0 ? new Function1() { // from class: m5.j
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return l.e((String) obj);
            }
        } : new Function1() { // from class: m5.k
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return l.f(str, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e(String line) {
        kotlin.jvm.internal.m.f(line, "line");
        return line;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String str, String line) {
        kotlin.jvm.internal.m.f(line, "line");
        return str + line;
    }

    private static final int g(String str) {
        int length = str.length();
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                i6 = -1;
                break;
            }
            if (!AbstractC1709b.c(str.charAt(i6))) {
                break;
            }
            i6++;
        }
        return i6 == -1 ? str.length() : i6;
    }

    public static final String h(String str, String newIndent) {
        String str2;
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(newIndent, "newIndent");
        List listG0 = v.g0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG0) {
            if (!v.Z((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC0390o.q(arrayList, 10));
        int size = arrayList.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList.get(i7);
            i7++;
            arrayList2.add(Integer.valueOf(g((String) obj2)));
        }
        Integer num = (Integer) AbstractC0390o.W(arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (newIndent.length() * listG0.size());
        Function1 function1D = d(newIndent);
        int iJ = AbstractC0390o.j(listG0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listG0) {
            int i8 = i6 + 1;
            if (i6 < 0) {
                AbstractC0390o.p();
            }
            String str3 = (String) obj3;
            if ((i6 == 0 || i6 == iJ) && v.Z(str3)) {
                str3 = null;
            } else {
                String strK0 = x.K0(str3, iIntValue);
                if (strK0 != null && (str2 = (String) function1D.d(strK0)) != null) {
                    str3 = str2;
                }
            }
            if (str3 != null) {
                arrayList3.add(str3);
            }
            i6 = i8;
        }
        return ((StringBuilder) AbstractC0390o.R(arrayList3, new StringBuilder(length), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, 0, null, null, 124, null)).toString();
    }

    public static final String i(String str, String newIndent, String marginPrefix) {
        String str2;
        String str3;
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(newIndent, "newIndent");
        kotlin.jvm.internal.m.f(marginPrefix, "marginPrefix");
        if (v.Z(marginPrefix)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listG0 = v.g0(str);
        int length = str.length() + (newIndent.length() * listG0.size());
        Function1 function1D = d(newIndent);
        int iJ = AbstractC0390o.j(listG0);
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        for (Object obj : listG0) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                AbstractC0390o.p();
            }
            String str4 = (String) obj;
            String strSubstring = null;
            if ((i6 == 0 || i6 == iJ) && v.Z(str4)) {
                str2 = marginPrefix;
                str4 = null;
            } else {
                int length2 = str4.length();
                int i8 = 0;
                while (true) {
                    if (i8 >= length2) {
                        i8 = -1;
                        break;
                    }
                    if (!AbstractC1709b.c(str4.charAt(i8))) {
                        break;
                    }
                    i8++;
                }
                if (i8 == -1) {
                    str2 = marginPrefix;
                } else {
                    int i9 = i8;
                    str2 = marginPrefix;
                    if (s.G(str4, str2, i9, false, 4, null)) {
                        int length3 = str2.length() + i9;
                        kotlin.jvm.internal.m.d(str4, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str4.substring(length3);
                        kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str3 = (String) function1D.d(strSubstring)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList.add(str4);
            }
            i6 = i7;
            marginPrefix = str2;
        }
        return ((StringBuilder) AbstractC0390o.R(arrayList, new StringBuilder(length), ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, null, null, 0, null, null, 124, null)).toString();
    }

    public static String j(String str) {
        kotlin.jvm.internal.m.f(str, "<this>");
        return h(str, PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    public static final String k(String str, String marginPrefix) {
        kotlin.jvm.internal.m.f(str, "<this>");
        kotlin.jvm.internal.m.f(marginPrefix, "marginPrefix");
        return i(str, PointerEventHelper.POINTER_TYPE_UNKNOWN, marginPrefix);
    }

    public static /* synthetic */ String l(String str, String str2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str2 = "|";
        }
        return k(str, str2);
    }
}
