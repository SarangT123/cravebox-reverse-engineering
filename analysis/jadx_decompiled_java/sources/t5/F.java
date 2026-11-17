package t5;

import com.facebook.react.uimanager.ViewDefaults;
import m5.AbstractC1715h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class F {
    public static final int a(String str, int i6, int i7, int i8) {
        return (int) D.c(str, i6, i7, i8);
    }

    public static final long b(String str, long j6, long j7, long j8) {
        String strD = D.d(str);
        if (strD == null) {
            return j6;
        }
        Long lO = AbstractC1715h.o(strD);
        if (lO == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strD + '\'').toString());
        }
        long jLongValue = lO.longValue();
        if (j7 <= jLongValue && jLongValue <= j8) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j7 + ".." + j8 + ", but is '" + jLongValue + '\'').toString());
    }

    public static final String c(String str, String str2) {
        String strD = D.d(str);
        return strD == null ? str2 : strD;
    }

    public static final boolean d(String str, boolean z6) {
        String strD = D.d(str);
        return strD != null ? Boolean.parseBoolean(strD) : z6;
    }

    public static /* synthetic */ int e(String str, int i6, int i7, int i8, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            i7 = 1;
        }
        if ((i9 & 8) != 0) {
            i8 = ViewDefaults.NUMBER_OF_LINES;
        }
        return D.b(str, i6, i7, i8);
    }

    public static /* synthetic */ long f(String str, long j6, long j7, long j8, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            j7 = 1;
        }
        long j9 = j7;
        if ((i6 & 8) != 0) {
            j8 = Long.MAX_VALUE;
        }
        return D.c(str, j6, j9, j8);
    }
}
