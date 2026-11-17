package T4;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: T4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0385j {
    public static final Object[] a(Object[] reference, int i6) throws NegativeArraySizeException {
        kotlin.jvm.internal.m.f(reference, "reference");
        Object objNewInstance = Array.newInstance(reference.getClass().getComponentType(), i6);
        kotlin.jvm.internal.m.d(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
        return (Object[]) objNewInstance;
    }

    public static final void b(int i6, int i7) {
        if (i6 <= i7) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i6 + ") is greater than size (" + i7 + ").");
    }
}
