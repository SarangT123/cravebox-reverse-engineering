package androidx.core.app;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class q {
    private static int a(boolean z6, int i6) {
        int i7;
        if (!z6) {
            i7 = 67108864;
        } else {
            if (Build.VERSION.SDK_INT < 31) {
                return i6;
            }
            i7 = 33554432;
        }
        return i7 | i6;
    }

    public static PendingIntent b(Context context, int i6, Intent intent, int i7, boolean z6) {
        return PendingIntent.getActivity(context, i6, intent, a(z6, i7));
    }
}
