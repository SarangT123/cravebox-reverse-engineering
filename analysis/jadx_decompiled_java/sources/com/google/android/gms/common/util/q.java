package com.google.android.gms.common.util;

import Z1.C0475q;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import i2.C1582e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class q {
    public static boolean a(Context context, int i6) throws PackageManager.NameNotFoundException {
        if (!b(context, i6, "com.google.android.gms")) {
            return false;
        }
        try {
            return C0475q.a(context).b(context.getPackageManager().getPackageInfo("com.google.android.gms", 64));
        } catch (PackageManager.NameNotFoundException unused) {
            if (!Log.isLoggable("UidVerifier", 3)) {
                return false;
            }
            Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
            return false;
        }
    }

    public static boolean b(Context context, int i6, String str) {
        return C1582e.a(context).g(i6, str);
    }
}
