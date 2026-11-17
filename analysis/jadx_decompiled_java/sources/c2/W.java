package c2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import i2.C1582e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f9577a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f9578b;

    /* renamed from: c, reason: collision with root package name */
    private static String f9579c;

    /* renamed from: d, reason: collision with root package name */
    private static int f9580d;

    public static int a(Context context) {
        b(context);
        return f9580d;
    }

    private static void b(Context context) {
        Bundle bundle;
        synchronized (f9577a) {
            try {
                if (f9578b) {
                    return;
                }
                f9578b = true;
                try {
                    bundle = C1582e.a(context).c(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
                } catch (PackageManager.NameNotFoundException e6) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e6);
                }
                if (bundle == null) {
                    return;
                }
                f9579c = bundle.getString("com.google.app.id");
                f9580d = bundle.getInt("com.google.android.gms.version");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
