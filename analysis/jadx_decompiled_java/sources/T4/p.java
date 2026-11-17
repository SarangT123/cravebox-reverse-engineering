package T4;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class p {
    public static List a(List builder) {
        kotlin.jvm.internal.m.f(builder, "builder");
        return ((U4.b) builder).w();
    }

    public static final Object[] b(Object[] objArr, boolean z6) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        if (z6 && kotlin.jvm.internal.m.b(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    public static List c() {
        return new U4.b(0, 1, null);
    }

    public static List d(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.m.e(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static Object[] e(int i6, Object[] array) {
        kotlin.jvm.internal.m.f(array, "array");
        if (i6 < array.length) {
            array[i6] = null;
        }
        return array;
    }
}
