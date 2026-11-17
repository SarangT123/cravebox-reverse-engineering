package e3;

import W2.B;
import android.text.TextUtils;
import b3.C0691a;
import b3.C0692b;
import b3.C0693c;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1441c implements InterfaceC1450l {

    /* renamed from: a, reason: collision with root package name */
    private final String f15293a;

    /* renamed from: b, reason: collision with root package name */
    private final C0692b f15294b;

    /* renamed from: c, reason: collision with root package name */
    private final T2.g f15295c;

    public C1441c(String str, C0692b c0692b) {
        this(str, c0692b, T2.g.f());
    }

    private C0691a b(C0691a c0691a, C1449k c1449k) {
        c(c0691a, "X-CRASHLYTICS-GOOGLE-APP-ID", c1449k.f15326a);
        c(c0691a, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        c(c0691a, "X-CRASHLYTICS-API-CLIENT-VERSION", B.q());
        c(c0691a, "Accept", "application/json");
        c(c0691a, "X-CRASHLYTICS-DEVICE-MODEL", c1449k.f15327b);
        c(c0691a, "X-CRASHLYTICS-OS-BUILD-VERSION", c1449k.f15328c);
        c(c0691a, "X-CRASHLYTICS-OS-DISPLAY-VERSION", c1449k.f15329d);
        c(c0691a, "X-CRASHLYTICS-INSTALLATION-ID", c1449k.f15330e.a().c());
        return c0691a;
    }

    private void c(C0691a c0691a, String str, String str2) {
        if (str2 != null) {
            c0691a.d(str, str2);
        }
    }

    private JSONObject e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e6) {
            this.f15295c.l("Failed to parse settings JSON from " + this.f15293a, e6);
            this.f15295c.k("Settings response " + str);
            return null;
        }
    }

    private Map f(C1449k c1449k) {
        HashMap map = new HashMap();
        map.put("build_version", c1449k.f15333h);
        map.put("display_version", c1449k.f15332g);
        map.put("source", Integer.toString(c1449k.f15334i));
        String str = c1449k.f15331f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    @Override // e3.InterfaceC1450l
    public JSONObject a(C1449k c1449k, boolean z6) {
        X2.i.d();
        if (!z6) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map mapF = f(c1449k);
            C0691a c0691aB = b(d(mapF), c1449k);
            this.f15295c.b("Requesting settings from " + this.f15293a);
            this.f15295c.i("Settings query params were: " + mapF);
            return g(c0691aB.c());
        } catch (IOException e6) {
            this.f15295c.e("Settings request failed.", e6);
            return null;
        }
    }

    protected C0691a d(Map map) {
        return this.f15294b.a(this.f15293a, map).d("User-Agent", "Crashlytics Android SDK/" + B.q()).d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    JSONObject g(C0693c c0693c) {
        int iB = c0693c.b();
        this.f15295c.i("Settings response code was: " + iB);
        if (h(iB)) {
            return e(c0693c.a());
        }
        this.f15295c.d("Settings request failed; (status: " + iB + ") from " + this.f15293a);
        return null;
    }

    boolean h(int i6) {
        return i6 == 200 || i6 == 201 || i6 == 202 || i6 == 203;
    }

    C1441c(String str, C0692b c0692b, T2.g gVar) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f15295c = gVar;
        this.f15294b = c0692b;
        this.f15293a = str;
    }
}
