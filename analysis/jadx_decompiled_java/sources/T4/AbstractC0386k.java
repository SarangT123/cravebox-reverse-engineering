package T4;

import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: T4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0386k extends AbstractC0385j {
    public static boolean c(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            Object obj = objArr[i6];
            Object obj2 = objArr2[i6];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!c((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof S4.p) && (obj2 instanceof S4.p)) {
                    if (!V4.a.c(((S4.p) obj).c(), ((S4.p) obj2).c())) {
                        return false;
                    }
                } else if ((obj instanceof S4.u) && (obj2 instanceof S4.u)) {
                    if (!V4.a.a(((S4.u) obj).c(), ((S4.u) obj2).c())) {
                        return false;
                    }
                } else if ((obj instanceof S4.q) && (obj2 instanceof S4.q)) {
                    if (!V4.a.b(((S4.q) obj).c(), ((S4.q) obj2).c())) {
                        return false;
                    }
                } else if ((obj instanceof S4.r) && (obj2 instanceof S4.r)) {
                    if (!V4.a.d(((S4.r) obj).c(), ((S4.r) obj2).c())) {
                        return false;
                    }
                } else if (!kotlin.jvm.internal.m.b(obj, obj2)) {
                    return false;
                }
            }
        }
        return true;
    }
}
