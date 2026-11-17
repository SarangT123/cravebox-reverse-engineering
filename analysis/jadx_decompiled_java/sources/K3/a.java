package K3;

import android.content.Context;
import android.content.SharedPreferences;
import com.learnium.RNDeviceInfo.RNDeviceModule;
import java.lang.reflect.InvocationTargetException;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final Context f2815a;

    public a(Context context) {
        this.f2815a = context;
    }

    String a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke = Class.forName("com.google.firebase.iid.FirebaseInstanceId").getDeclaredMethod("getInstance", null).invoke(null, null);
        return (String) objInvoke.getClass().getMethod("getId", null).invoke(objInvoke, null);
    }

    String b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke = Class.forName("com.google.android.gms.iid.InstanceID").getDeclaredMethod("getInstance", Context.class).invoke(null, this.f2815a.getApplicationContext());
        return (String) objInvoke.getClass().getMethod("getId", null).invoke(objInvoke, null);
    }

    String c() {
        return RNDeviceModule.getRNDISharedPreferences(this.f2815a).getString("instanceId", "unknown");
    }

    public String d() {
        String strC = c();
        if (strC != "unknown") {
            return strC;
        }
        try {
            String strA = a();
            f(strA);
            return strA;
        } catch (ClassNotFoundException unused) {
            try {
                String strB = b();
                f(strB);
                return strB;
            } catch (ClassNotFoundException unused2) {
                String strE = e();
                f(strE);
                return strE;
            } catch (IllegalAccessException | NoSuchMethodException | SecurityException | InvocationTargetException unused3) {
                System.err.println("N/A: Unsupported version of com.google.android.gms.iid in your project.");
                String strE2 = e();
                f(strE2);
                return strE2;
            }
        } catch (IllegalAccessException | NoSuchMethodException | SecurityException | InvocationTargetException unused4) {
            System.err.println("N/A: Unsupported version of com.google.firebase:firebase-iid in your project.");
            String strB2 = b();
            f(strB2);
            return strB2;
        }
    }

    String e() {
        return UUID.randomUUID().toString();
    }

    void f(String str) {
        SharedPreferences.Editor editorEdit = RNDeviceModule.getRNDISharedPreferences(this.f2815a).edit();
        editorEdit.putString("instanceId", str);
        editorEdit.apply();
    }
}
