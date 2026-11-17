package L2;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import c2.AbstractC0733p;
import com.google.firebase.FirebaseException;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import r3.InterfaceC1868b;
import y2.AbstractC2127m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m {

    /* renamed from: f, reason: collision with root package name */
    private static final String f2991f = "L2.m";

    /* renamed from: a, reason: collision with root package name */
    private final Context f2992a;

    /* renamed from: b, reason: collision with root package name */
    private final String f2993b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2994c;

    /* renamed from: d, reason: collision with root package name */
    private final String f2995d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1868b f2996e;

    public m(com.google.firebase.f fVar) {
        this(fVar.m(), fVar.r(), ((h) I2.e.d(fVar)).n());
    }

    private String d() {
        try {
            Context context = this.f2992a;
            byte[] bArrA = com.google.android.gms.common.util.a.a(context, context.getPackageName());
            if (bArrA != null) {
                return com.google.android.gms.common.util.j.b(bArrA, false);
            }
            Log.e(f2991f, "Could not get fingerprint hash for package: " + this.f2992a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e6) {
            Log.e(f2991f, "No such package: " + this.f2992a.getPackageName(), e6);
            return null;
        }
    }

    private static String f(int i6) {
        if (i6 == 2) {
            return "https://firebaseappcheck.googleapis.com/v1/projects/%s/apps/%s:exchangeDebugToken?key=%s";
        }
        if (i6 == 3) {
            return "https://firebaseappcheck.googleapis.com/v1/projects/%s/apps/%s:exchangePlayIntegrityToken?key=%s";
        }
        if (i6 == 4) {
            return "https://firebaseappcheck.googleapis.com/v1/projects/%s/apps/%s:exchangeRecaptchaEnterpriseToken?key=%s";
        }
        throw new IllegalArgumentException("Unknown token type.");
    }

    private static boolean g(int i6) {
        return i6 >= 200 && i6 < 300;
    }

    private String h(URL url, byte[] bArr, n nVar, boolean z6) {
        HttpURLConnection httpURLConnectionA = a(url);
        try {
            httpURLConnectionA.setDoOutput(true);
            httpURLConnectionA.setFixedLengthStreamingMode(bArr.length);
            httpURLConnectionA.setRequestProperty("Content-Type", "application/json");
            String strE = e();
            if (strE != null) {
                httpURLConnectionA.setRequestProperty("X-Firebase-Client", strE);
            }
            httpURLConnectionA.setRequestProperty("X-Android-Package", this.f2992a.getPackageName());
            httpURLConnectionA.setRequestProperty("X-Android-Cert", d());
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnectionA.getOutputStream(), bArr.length);
            try {
                bufferedOutputStream.write(bArr, 0, bArr.length);
                bufferedOutputStream.close();
                int responseCode = httpURLConnectionA.getResponseCode();
                InputStream inputStream = g(responseCode) ? httpURLConnectionA.getInputStream() : httpURLConnectionA.getErrorStream();
                StringBuilder sb = new StringBuilder();
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    } finally {
                    }
                }
                bufferedReader.close();
                String string = sb.toString();
                if (g(responseCode)) {
                    if (z6) {
                        nVar.c();
                    }
                    httpURLConnectionA.disconnect();
                    return string;
                }
                nVar.d(responseCode);
                l lVarA = l.a(string);
                throw new FirebaseException("Error returned from API. code: " + lVarA.b() + " body: " + lVarA.c());
            } finally {
            }
        } catch (Throwable th) {
            httpURLConnectionA.disconnect();
            throw th;
        }
    }

    HttpURLConnection a(URL url) {
        return (HttpURLConnection) url.openConnection();
    }

    public a b(byte[] bArr, int i6, n nVar) throws FirebaseException {
        if (nVar.a()) {
            return a.a(h(new URL(String.format(f(i6), this.f2995d, this.f2994c, this.f2993b)), bArr, nVar, true));
        }
        throw new FirebaseException("Too many attempts.");
    }

    public String c(byte[] bArr, n nVar) throws FirebaseException {
        if (nVar.a()) {
            return h(new URL(String.format("https://firebaseappcheck.googleapis.com/v1/projects/%s/apps/%s:generatePlayIntegrityChallenge?key=%s", this.f2995d, this.f2994c, this.f2993b)), bArr, nVar, false);
        }
        throw new FirebaseException("Too many attempts.");
    }

    String e() {
        p3.i iVar = (p3.i) this.f2996e.get();
        if (iVar != null) {
            try {
                return (String) AbstractC2127m.a(iVar.a());
            } catch (Exception unused) {
                Log.w(f2991f, "Unable to get heartbeats!");
            }
        }
        return null;
    }

    m(Context context, com.google.firebase.m mVar, InterfaceC1868b interfaceC1868b) {
        AbstractC0733p.l(context);
        AbstractC0733p.l(mVar);
        AbstractC0733p.l(interfaceC1868b);
        this.f2992a = context;
        this.f2993b = mVar.b();
        this.f2994c = mVar.c();
        String strG = mVar.g();
        this.f2995d = strG;
        if (strG != null) {
            this.f2996e = interfaceC1868b;
            return;
        }
        throw new IllegalArgumentException("FirebaseOptions#getProjectId cannot be null.");
    }
}
