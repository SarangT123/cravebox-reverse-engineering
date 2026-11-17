package W1;

import b2.C0679o;
import c2.AbstractC0733p;
import com.google.android.gms.common.api.Status;
import f2.C1466a;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: o, reason: collision with root package name */
    private static final C1466a f5051o = new C1466a("RevokeAccessOperation", new String[0]);

    /* renamed from: m, reason: collision with root package name */
    private final String f5052m;

    /* renamed from: n, reason: collision with root package name */
    private final C0679o f5053n = new C0679o(null);

    public f(String str) {
        this.f5052m = AbstractC0733p.f(str);
    }

    public static a2.c a(String str) {
        if (str == null) {
            return a2.d.a(new Status(4), null);
        }
        f fVar = new f(str);
        new Thread(fVar).start();
        return fVar.f5053n;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        Status status = Status.f11340t;
        try {
            String str = this.f5052m;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50);
            sb.append("https://accounts.google.com/o/oauth2/revoke?token=");
            sb.append(str);
            URL url = new URL(sb.toString());
            int i6 = n2.d.f16621a;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f11338r;
            } else {
                f5051o.b("Unable to revoke access!", new Object[0]);
            }
            C1466a c1466a = f5051o;
            StringBuilder sb2 = new StringBuilder(String.valueOf(responseCode).length() + 15);
            sb2.append("Response Code: ");
            sb2.append(responseCode);
            c1466a.a(sb2.toString(), new Object[0]);
        } catch (IOException e6) {
            f5051o.b("IOException when revoking access: ".concat(String.valueOf(e6.toString())), new Object[0]);
        } catch (Exception e7) {
            f5051o.b("Exception when revoking access: ".concat(String.valueOf(e7.toString())), new Object[0]);
        }
        this.f5053n.f(status);
    }
}
