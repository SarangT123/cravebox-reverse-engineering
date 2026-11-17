package f3;

import java.util.HashMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1469c implements d {

    /* renamed from: a, reason: collision with root package name */
    private final int f15372a;

    public C1469c(int i6) {
        this.f15372a = i6;
    }

    private static boolean b(StackTraceElement[] stackTraceElementArr, int i6, int i7) {
        int i8 = i7 - i6;
        if (i7 + i8 > stackTraceElementArr.length) {
            return false;
        }
        for (int i9 = 0; i9 < i8; i9++) {
            if (!stackTraceElementArr[i6 + i9].equals(stackTraceElementArr[i7 + i9])) {
                return false;
            }
        }
        return true;
    }

    private static StackTraceElement[] c(StackTraceElement[] stackTraceElementArr, int i6) {
        int i7;
        HashMap map = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i8 = 0;
        int i9 = 0;
        int i10 = 1;
        while (i8 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i8];
            Integer num = (Integer) map.get(stackTraceElement);
            if (num == null || !b(stackTraceElementArr, num.intValue(), i8)) {
                stackTraceElementArr2[i9] = stackTraceElementArr[i8];
                i9++;
                i10 = 1;
                i7 = i8;
            } else {
                int iIntValue = i8 - num.intValue();
                if (i10 < i6) {
                    System.arraycopy(stackTraceElementArr, i8, stackTraceElementArr2, i9, iIntValue);
                    i9 += iIntValue;
                    i10++;
                }
                i7 = (iIntValue - 1) + i8;
            }
            map.put(stackTraceElement, Integer.valueOf(i8));
            i8 = i7 + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i9];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i9);
        return stackTraceElementArr3;
    }

    @Override // f3.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        StackTraceElement[] stackTraceElementArrC = c(stackTraceElementArr, this.f15372a);
        return stackTraceElementArrC.length < stackTraceElementArr.length ? stackTraceElementArrC : stackTraceElementArr;
    }
}
