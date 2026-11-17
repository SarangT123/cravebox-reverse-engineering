package i2;

import android.content.Context;
import com.google.android.gms.common.util.l;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1579b {

    /* renamed from: a, reason: collision with root package name */
    private static Context f15777a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f15778b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f15777a;
        if (context2 != null && (bool = f15778b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f15778b = null;
        if (l.e()) {
            f15778b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f15778b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f15778b = Boolean.FALSE;
            }
        }
        f15777a = applicationContext;
        return f15778b.booleanValue();
    }
}
