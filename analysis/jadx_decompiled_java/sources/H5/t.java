package H5;

import T4.AbstractC0384i;
import T4.AbstractC0390o;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import h5.InterfaceC1569a;
import j5.C1615a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.internal.AbstractC1648c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class t implements Iterable, InterfaceC1569a {

    /* renamed from: n, reason: collision with root package name */
    public static final b f2340n = new b(null);

    /* renamed from: m, reason: collision with root package name */
    private final String[] f2341m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f2342a = new ArrayList(20);

        public final a a(String name, String value) {
            kotlin.jvm.internal.m.f(name, "name");
            kotlin.jvm.internal.m.f(value, "value");
            b bVar = t.f2340n;
            bVar.e(name);
            bVar.f(value, name);
            c(name, value);
            return this;
        }

        public final a b(String line) {
            kotlin.jvm.internal.m.f(line, "line");
            int iW = AbstractC1715h.W(line, ':', 1, false, 4, null);
            if (iW != -1) {
                String strSubstring = line.substring(0, iW);
                kotlin.jvm.internal.m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                String strSubstring2 = line.substring(iW + 1);
                kotlin.jvm.internal.m.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                c(strSubstring, strSubstring2);
                return this;
            }
            if (line.charAt(0) != ':') {
                c(PointerEventHelper.POINTER_TYPE_UNKNOWN, line);
                return this;
            }
            String strSubstring3 = line.substring(1);
            kotlin.jvm.internal.m.e(strSubstring3, "(this as java.lang.String).substring(startIndex)");
            c(PointerEventHelper.POINTER_TYPE_UNKNOWN, strSubstring3);
            return this;
        }

        public final a c(String name, String value) {
            kotlin.jvm.internal.m.f(name, "name");
            kotlin.jvm.internal.m.f(value, "value");
            this.f2342a.add(name);
            this.f2342a.add(AbstractC1715h.J0(value).toString());
            return this;
        }

        public final a d(String name, String value) {
            kotlin.jvm.internal.m.f(name, "name");
            kotlin.jvm.internal.m.f(value, "value");
            t.f2340n.e(name);
            c(name, value);
            return this;
        }

        public final t e() {
            Object[] array = this.f2342a.toArray(new String[0]);
            if (array != null) {
                return new t((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }

        public final String f(String name) {
            kotlin.jvm.internal.m.f(name, "name");
            C1615a c1615aK = j5.d.k(j5.d.j(this.f2342a.size() - 2, 0), 2);
            int iC = c1615aK.c();
            int iD = c1615aK.d();
            int iE = c1615aK.e();
            if (iE >= 0) {
                if (iC > iD) {
                    return null;
                }
            } else if (iC < iD) {
                return null;
            }
            while (!AbstractC1715h.w(name, (String) this.f2342a.get(iC), true)) {
                if (iC == iD) {
                    return null;
                }
                iC += iE;
            }
            return (String) this.f2342a.get(iC + 1);
        }

        public final List g() {
            return this.f2342a;
        }

        public final a h(String name) {
            kotlin.jvm.internal.m.f(name, "name");
            int i6 = 0;
            while (i6 < this.f2342a.size()) {
                if (AbstractC1715h.w(name, (String) this.f2342a.get(i6), true)) {
                    this.f2342a.remove(i6);
                    this.f2342a.remove(i6);
                    i6 -= 2;
                }
                i6 += 2;
            }
            return this;
        }

        public final a i(String name, String value) {
            kotlin.jvm.internal.m.f(name, "name");
            kotlin.jvm.internal.m.f(value, "value");
            b bVar = t.f2340n;
            bVar.e(name);
            bVar.f(value, name);
            h(name);
            c(name, value);
            return this;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(String str) {
            if (!(str.length() > 0)) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char cCharAt = str.charAt(i6);
                if (!('!' <= cCharAt && '~' >= cCharAt)) {
                    throw new IllegalArgumentException(I5.c.q("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i6), str).toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void f(String str, String str2) {
            int length = str.length();
            for (int i6 = 0; i6 < length; i6++) {
                char cCharAt = str.charAt(i6);
                if (!(cCharAt == '\t' || (' ' <= cCharAt && '~' >= cCharAt))) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(I5.c.q("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i6), str2));
                    sb.append(I5.c.E(str2) ? PointerEventHelper.POINTER_TYPE_UNKNOWN : ": " + str);
                    throw new IllegalArgumentException(sb.toString().toString());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String g(String[] strArr, String str) {
            C1615a c1615aK = j5.d.k(j5.d.j(strArr.length - 2, 0), 2);
            int iC = c1615aK.c();
            int iD = c1615aK.d();
            int iE = c1615aK.e();
            if (iE >= 0) {
                if (iC > iD) {
                    return null;
                }
            } else if (iC < iD) {
                return null;
            }
            while (!AbstractC1715h.w(str, strArr[iC], true)) {
                if (iC == iD) {
                    return null;
                }
                iC += iE;
            }
            return strArr[iC + 1];
        }

        public final t a(Map headers) {
            kotlin.jvm.internal.m.f(headers, "headers");
            return h(headers);
        }

        public final t h(Map toHeaders) {
            kotlin.jvm.internal.m.f(toHeaders, "$this$toHeaders");
            String[] strArr = new String[toHeaders.size() * 2];
            int i6 = 0;
            for (Map.Entry entry : toHeaders.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = AbstractC1715h.J0(str).toString();
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string2 = AbstractC1715h.J0(str2).toString();
                e(string);
                f(string2, string);
                strArr[i6] = string;
                strArr[i6 + 1] = string2;
                i6 += 2;
            }
            return new t(strArr, null);
        }

        public final t i(String... namesAndValues) throws CloneNotSupportedException {
            kotlin.jvm.internal.m.f(namesAndValues, "namesAndValues");
            if (!(namesAndValues.length % 2 == 0)) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            Object objClone = namesAndValues.clone();
            if (objClone == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            }
            String[] strArr = (String[]) objClone;
            int length = strArr.length;
            for (int i6 = 0; i6 < length; i6++) {
                String str = strArr[i6];
                if (!(str != null)) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                strArr[i6] = AbstractC1715h.J0(str).toString();
            }
            C1615a c1615aK = j5.d.k(AbstractC0384i.t(strArr), 2);
            int iC = c1615aK.c();
            int iD = c1615aK.d();
            int iE = c1615aK.e();
            if (iE < 0 ? iC >= iD : iC <= iD) {
                while (true) {
                    String str2 = strArr[iC];
                    String str3 = strArr[iC + 1];
                    e(str2);
                    f(str3, str2);
                    if (iC == iD) {
                        break;
                    }
                    iC += iE;
                }
            }
            return new t(strArr, null);
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private t(String[] strArr) {
        this.f2341m = strArr;
    }

    public final int c() {
        return size();
    }

    public final String d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return f2340n.g(this.f2341m, name);
    }

    public final String e(int i6) {
        return this.f2341m[i6 * 2];
    }

    public boolean equals(Object obj) {
        return (obj instanceof t) && Arrays.equals(this.f2341m, ((t) obj).f2341m);
    }

    public final Set f() {
        TreeSet treeSet = new TreeSet(AbstractC1715h.x(kotlin.jvm.internal.D.f16155a));
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            treeSet.add(e(i6));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        kotlin.jvm.internal.m.e(setUnmodifiableSet, "Collections.unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f2341m);
    }

    public final a i() {
        a aVar = new a();
        AbstractC0390o.u(aVar.g(), this.f2341m);
        return aVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        int size = size();
        S4.j[] jVarArr = new S4.j[size];
        for (int i6 = 0; i6 < size; i6++) {
            jVarArr[i6] = S4.o.a(e(i6), l(i6));
        }
        return AbstractC1648c.a(jVarArr);
    }

    public final String l(int i6) {
        return this.f2341m[(i6 * 2) + 1];
    }

    public final List m(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        int size = size();
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            if (AbstractC1715h.w(name, e(i6), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(l(i6));
            }
        }
        if (arrayList == null) {
            return AbstractC0390o.i();
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        kotlin.jvm.internal.m.e(listUnmodifiableList, "Collections.unmodifiableList(result)");
        return listUnmodifiableList;
    }

    public final int size() {
        return this.f2341m.length / 2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            String strE = e(i6);
            String strL = l(i6);
            sb.append(strE);
            sb.append(": ");
            if (I5.c.E(strE)) {
                strL = "██";
            }
            sb.append(strL);
            sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public /* synthetic */ t(String[] strArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(strArr);
    }
}
