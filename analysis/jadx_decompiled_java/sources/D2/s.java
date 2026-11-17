package D2;

import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class s {
    static Object[] a(Object[] objArr, int i6, int i7, Object[] objArr2) {
        return Arrays.copyOfRange(objArr, i6, i7, objArr2.getClass());
    }

    static Object[] b(Object[] objArr, int i6) {
        return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i6);
    }
}
