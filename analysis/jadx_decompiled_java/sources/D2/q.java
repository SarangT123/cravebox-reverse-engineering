package D2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class q {
    static Object a(Object obj, int i6) {
        if (obj != null) {
            return obj;
        }
        StringBuilder sb = new StringBuilder(20);
        sb.append("at index ");
        sb.append(i6);
        throw new NullPointerException(sb.toString());
    }

    static Object[] b(Object... objArr) {
        c(objArr, objArr.length);
        return objArr;
    }

    static Object[] c(Object[] objArr, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            a(objArr[i7], i7);
        }
        return objArr;
    }

    public static Object[] d(Object[] objArr, int i6) {
        return s.b(objArr, i6);
    }
}
