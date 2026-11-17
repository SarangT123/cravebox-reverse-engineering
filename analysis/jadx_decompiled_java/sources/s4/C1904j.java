package s4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1904j {

    /* renamed from: a, reason: collision with root package name */
    private static C1904j f17272a = new C1904j();

    private Bundle c() {
        ApplicationInfo applicationInfo;
        try {
            Context contextA = io.invertase.firebase.app.a.a();
            PackageManager packageManager = contextA.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextA.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) == null) {
                return null;
            }
            return applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public static C1904j d() {
        return f17272a;
    }

    public WritableMap a() {
        Bundle bundleC = c();
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (bundleC != null) {
            for (String str : bundleC.keySet()) {
                if (str.startsWith("rnfirebase_")) {
                    Object obj = bundleC.get(str);
                    if (obj == null) {
                        writableMapCreateMap.putNull(str);
                    } else if (obj instanceof String) {
                        writableMapCreateMap.putString(str, (String) obj);
                    } else if (obj instanceof Boolean) {
                        writableMapCreateMap.putBoolean(str, ((Boolean) obj).booleanValue());
                    }
                }
            }
        }
        return writableMapCreateMap;
    }

    public boolean b(String str, boolean z6) {
        Bundle bundleC = c();
        if (bundleC == null) {
            return z6;
        }
        return bundleC.getBoolean("rnfirebase_" + str, z6);
    }
}
