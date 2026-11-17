package T3;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j {
    private static String a(int i6) {
        if (i6 == 0) {
            return "EEEE, MMMM d, yyyy";
        }
        if (i6 == 1) {
            return "MMMM d, yyyy";
        }
        if (i6 == 2) {
            return "MMM d, yyyy";
        }
        if (i6 == 3) {
            return "M/d/yy";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i6);
    }

    private static String b(int i6) {
        if (i6 == 0 || i6 == 1) {
            return "h:mm:ss a z";
        }
        if (i6 == 2) {
            return "h:mm:ss a";
        }
        if (i6 == 3) {
            return "h:mm a";
        }
        throw new IllegalArgumentException("Unknown DateFormat style: " + i6);
    }

    public static DateFormat c(int i6, int i7) {
        return new SimpleDateFormat(a(i6) + " " + b(i7), Locale.US);
    }
}
