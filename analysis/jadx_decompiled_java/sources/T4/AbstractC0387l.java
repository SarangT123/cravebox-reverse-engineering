package T4;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: T4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0387l extends AbstractC0386k {
    public static List d(Object[] objArr) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        List listA = AbstractC0389n.a(objArr);
        kotlin.jvm.internal.m.e(listA, "asList(...)");
        return listA;
    }

    public static byte[] e(byte[] bArr, byte[] destination, int i6, int i7, int i8) {
        kotlin.jvm.internal.m.f(bArr, "<this>");
        kotlin.jvm.internal.m.f(destination, "destination");
        System.arraycopy(bArr, i7, destination, i6, i8 - i7);
        return destination;
    }

    public static Object[] f(Object[] objArr, Object[] destination, int i6, int i7, int i8) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        kotlin.jvm.internal.m.f(destination, "destination");
        System.arraycopy(objArr, i7, destination, i6, i8 - i7);
        return destination;
    }

    public static /* synthetic */ byte[] g(byte[] bArr, byte[] bArr2, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        if ((i9 & 8) != 0) {
            i8 = bArr.length;
        }
        return e(bArr, bArr2, i6, i7, i8);
    }

    public static /* synthetic */ Object[] h(Object[] objArr, Object[] objArr2, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            i6 = 0;
        }
        if ((i9 & 4) != 0) {
            i7 = 0;
        }
        if ((i9 & 8) != 0) {
            i8 = objArr.length;
        }
        return f(objArr, objArr2, i6, i7, i8);
    }

    public static byte[] i(byte[] bArr, int i6, int i7) {
        kotlin.jvm.internal.m.f(bArr, "<this>");
        AbstractC0385j.b(i7, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i6, i7);
        kotlin.jvm.internal.m.e(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] j(Object[] objArr, int i6, int i7) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        AbstractC0385j.b(i7, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i6, i7);
        kotlin.jvm.internal.m.e(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static final void k(float[] fArr, float f6, int i6, int i7) {
        kotlin.jvm.internal.m.f(fArr, "<this>");
        Arrays.fill(fArr, i6, i7, f6);
    }

    public static void l(Object[] objArr, Object obj, int i6, int i7) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        Arrays.fill(objArr, i6, i7, obj);
    }

    public static /* synthetic */ void m(float[] fArr, float f6, int i6, int i7, int i8, Object obj) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = fArr.length;
        }
        k(fArr, f6, i6, i7);
    }

    public static /* synthetic */ void n(Object[] objArr, Object obj, int i6, int i7, int i8, Object obj2) {
        if ((i8 & 2) != 0) {
            i6 = 0;
        }
        if ((i8 & 4) != 0) {
            i7 = objArr.length;
        }
        l(objArr, obj, i6, i7);
    }

    public static void o(Object[] objArr, Comparator comparator) {
        kotlin.jvm.internal.m.f(objArr, "<this>");
        kotlin.jvm.internal.m.f(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }
}
