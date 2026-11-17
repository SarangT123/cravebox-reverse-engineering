package t3;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.firebase.f;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1931b {

    /* renamed from: c, reason: collision with root package name */
    private static final String[] f17358c = {"*", "FCM", "GCM", PointerEventHelper.POINTER_TYPE_UNKNOWN};

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f17359a;

    /* renamed from: b, reason: collision with root package name */
    private final String f17360b;

    public C1931b(f fVar) {
        this.f17359a = fVar.m().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f17360b = b(fVar);
    }

    private String a(String str, String str2) {
        return "|T|" + str + "|" + str2;
    }

    private static String b(f fVar) {
        String strF = fVar.r().f();
        if (strF != null) {
            return strF;
        }
        String strC = fVar.r().c();
        if (!strC.startsWith("1:") && !strC.startsWith("2:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private static String c(PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & 255);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    private String d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    private PublicKey e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e6) {
            Log.w("ContentValues", "Invalid key stored " + e6);
            return null;
        }
    }

    private String g() {
        String string;
        synchronized (this.f17359a) {
            string = this.f17359a.getString("|S|id", null);
        }
        return string;
    }

    private String h() {
        synchronized (this.f17359a) {
            try {
                String string = this.f17359a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyE = e(string);
                if (publicKeyE == null) {
                    return null;
                }
                return c(publicKeyE);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String f() {
        synchronized (this.f17359a) {
            try {
                String strG = g();
                if (strG != null) {
                    return strG;
                }
                return h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String i() {
        synchronized (this.f17359a) {
            try {
                for (String str : f17358c) {
                    String string = this.f17359a.getString(a(this.f17360b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
