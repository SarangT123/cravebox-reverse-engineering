package T2;

import W2.AbstractC0409j;
import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final Context f4490a;

    /* renamed from: b, reason: collision with root package name */
    private b f4491b = null;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class b {

        /* renamed from: a, reason: collision with root package name */
        private final String f4492a;

        /* renamed from: b, reason: collision with root package name */
        private final String f4493b;

        private b() throws Resources.NotFoundException {
            int iP = AbstractC0409j.p(f.this.f4490a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iP == 0) {
                if (!f.this.c("flutter_assets/NOTICES.Z")) {
                    this.f4492a = null;
                    this.f4493b = null;
                    return;
                } else {
                    this.f4492a = "Flutter";
                    this.f4493b = null;
                    g.f().i("Development platform is: Flutter");
                    return;
                }
            }
            this.f4492a = "Unity";
            String string = f.this.f4490a.getResources().getString(iP);
            this.f4493b = string;
            g.f().i("Unity Editor version is: " + string);
        }
    }

    public f(Context context) {
        this.f4490a = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str) throws IOException {
        if (this.f4490a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f4490a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private b f() {
        if (this.f4491b == null) {
            this.f4491b = new b();
        }
        return this.f4491b;
    }

    public static boolean g(Context context) {
        return AbstractC0409j.p(context, "com.google.firebase.crashlytics.unity_version", "string") != 0;
    }

    public String d() {
        return f().f4492a;
    }

    public String e() {
        return f().f4493b;
    }
}
