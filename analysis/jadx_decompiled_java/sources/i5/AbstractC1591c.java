package i5;

import com.facebook.react.uimanager.ViewDefaults;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i5.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1591c extends AbstractC1590b {
    public static int a(long j6) {
        return Long.signum(j6);
    }

    public static int b(double d6) {
        if (Double.isNaN(d6)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return d6 > 2.147483647E9d ? ViewDefaults.NUMBER_OF_LINES : d6 < -2.147483648E9d ? androidx.customview.widget.a.INVALID_ID : (int) Math.round(d6);
    }

    public static int c(float f6) {
        if (Float.isNaN(f6)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f6);
    }
}
