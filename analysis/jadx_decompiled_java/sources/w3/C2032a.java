package w3;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.firebase.b;
import o3.C1746a;
import o3.c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: w3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C2032a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f17663a;

    /* renamed from: b, reason: collision with root package name */
    private final SharedPreferences f17664b;

    /* renamed from: c, reason: collision with root package name */
    private final c f17665c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f17666d;

    public C2032a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.f17663a = contextA;
        this.f17664b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f17665c = cVar;
        this.f17666d = c();
    }

    private static Context a(Context context) {
        return androidx.core.content.a.b(context);
    }

    private boolean c() {
        return this.f17664b.contains("firebase_data_collection_default_enabled") ? this.f17664b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f17663a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f17663a.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    private synchronized void f(boolean z6) {
        if (this.f17666d != z6) {
            this.f17666d = z6;
            this.f17665c.a(new C1746a(b.class, new b(z6)));
        }
    }

    public synchronized boolean b() {
        return this.f17666d;
    }

    public synchronized void e(Boolean bool) {
        try {
            if (bool == null) {
                this.f17664b.edit().remove("firebase_data_collection_default_enabled").apply();
                f(d());
            } else {
                boolean zEquals = Boolean.TRUE.equals(bool);
                this.f17664b.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
                f(zEquals);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
