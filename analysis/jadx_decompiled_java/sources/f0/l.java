package f0;

import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static String f15361a = "0000";

    /* renamed from: b, reason: collision with root package name */
    private static String f15362b = "-0000-1000-8000-00805F9B34FB";

    public static UUID a(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 4) {
            str = f15361a + str + f15362b;
        } else if (str.length() == 8) {
            str = str + f15362b;
        }
        try {
            return UUID.fromString(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static UUID[] b(String... strArr) {
        UUID[] uuidArr = new UUID[strArr.length];
        for (int i6 = 0; i6 < strArr.length; i6++) {
            String str = strArr[i6];
            if (str == null) {
                return null;
            }
            if (str.length() == 4) {
                strArr[i6] = f15361a + strArr[i6] + f15362b;
            } else if (strArr[i6].length() == 8) {
                strArr[i6] = strArr[i6] + f15362b;
            }
            try {
                uuidArr[i6] = UUID.fromString(strArr[i6]);
            } catch (Throwable unused) {
                return null;
            }
        }
        return uuidArr;
    }

    public static String c(UUID uuid) {
        return uuid.toString().toLowerCase();
    }
}
