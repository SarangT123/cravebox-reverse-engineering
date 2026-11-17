package M2;

import android.util.Log;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b {

    /* renamed from: c, reason: collision with root package name */
    static final b f3222c = new b("FirebaseAppCheck");

    /* renamed from: a, reason: collision with root package name */
    private final String f3223a;

    /* renamed from: b, reason: collision with root package name */
    private int f3224b = 4;

    public b(String str) {
        this.f3223a = str;
    }

    private boolean a(int i6) {
        return this.f3224b <= i6 || Log.isLoggable(this.f3223a, i6);
    }

    public static b f() {
        return f3222c;
    }

    public void b(String str) {
        c(str, null);
    }

    public void c(String str, Throwable th) {
        if (a(3)) {
            Log.d(this.f3223a, str, th);
        }
    }

    public void d(String str) {
        e(str, null);
    }

    public void e(String str, Throwable th) {
        if (a(6)) {
            Log.e(this.f3223a, str, th);
        }
    }
}
