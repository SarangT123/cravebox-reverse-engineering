package T4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class q extends p {
    public static final Collection f(Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        return new C0382g(objArr, false);
    }

    public static final int g(List list, Comparable comparable, int i6, int i7) {
        kotlin.jvm.internal.m.f(list, "<this>");
        o(list.size(), i6, i7);
        int i8 = i7 - 1;
        while (i6 <= i8) {
            int i9 = (i6 + i8) >>> 1;
            int iA = W4.a.a((Comparable) list.get(i9), comparable);
            if (iA < 0) {
                i6 = i9 + 1;
            } else {
                if (iA <= 0) {
                    return i9;
                }
                i8 = i9 - 1;
            }
        }
        return -(i6 + 1);
    }

    public static /* synthetic */ int h(List list, Comparable comparable, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = list.size();
        }
        return g(list, comparable, i6, i7);
    }

    public static List i() {
        return A.f4578m;
    }

    public static int j(List list) {
        kotlin.jvm.internal.m.f(list, "<this>");
        return list.size() - 1;
    }

    public static List k(Object... elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        return elements.length > 0 ? AbstractC0387l.d(elements) : i();
    }

    public static List l(Object... elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        return AbstractC0388m.q(elements);
    }

    public static List m(Object... elements) {
        kotlin.jvm.internal.m.f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new C0382g(elements, true));
    }

    public static final List n(List list) {
        kotlin.jvm.internal.m.f(list, "<this>");
        int size = list.size();
        return size != 0 ? size != 1 ? list : p.d(list.get(0)) : i();
    }

    private static final void o(int i6, int i7, int i8) {
        if (i7 > i8) {
            throw new IllegalArgumentException("fromIndex (" + i7 + ") is greater than toIndex (" + i8 + ").");
        }
        if (i7 < 0) {
            throw new IndexOutOfBoundsException("fromIndex (" + i7 + ") is less than zero.");
        }
        if (i8 <= i6) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i8 + ") is greater than size (" + i6 + ").");
    }

    public static void p() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
