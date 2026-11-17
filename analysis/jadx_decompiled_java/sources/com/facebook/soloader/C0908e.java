package com.facebook.soloader;

import android.os.StrictMode;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.soloader.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0908e extends D {

    /* renamed from: a, reason: collision with root package name */
    protected final String f11061a;

    /* renamed from: b, reason: collision with root package name */
    protected q f11062b = null;

    /* renamed from: c, reason: collision with root package name */
    protected Set f11063c = null;

    public C0908e(String str) {
        this.f11061a = str;
    }

    static String g(String str) {
        if ("base".equals(str)) {
            return SoLoader.f11041d.getApplicationInfo().sourceDir;
        }
        String[] strArr = SoLoader.f11041d.getApplicationInfo().splitSourceDirs;
        if (strArr == null) {
            throw new IllegalStateException("No splits avaiable");
        }
        String str2 = "split_" + str + ".apk";
        for (String str3 : strArr) {
            if (str3.endsWith(str2)) {
                return str3;
            }
        }
        throw new IllegalStateException("Could not find " + str + " split");
    }

    @Override // com.facebook.soloader.D
    public String c() {
        return "DirectSplitSoSource";
    }

    @Override // com.facebook.soloader.D
    public int d(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        Set set = this.f11063c;
        if (set == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (set.contains(str)) {
            return h(str, i6);
        }
        return 0;
    }

    @Override // com.facebook.soloader.D
    protected void e(int i6) throws IOException {
        InputStream inputStreamOpen = SoLoader.f11041d.getAssets().open(this.f11061a + ".soloader-manifest");
        try {
            this.f11062b = q.b(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            this.f11063c = new HashSet(this.f11062b.f11091b);
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String f(String str) {
        Set set = this.f11063c;
        if (set == null || this.f11062b == null) {
            throw new IllegalStateException("prepare not called");
        }
        if (!set.contains(str)) {
            return null;
        }
        return g(this.f11061a) + "!/lib/" + this.f11062b.f11090a + "/" + str;
    }

    protected int h(String str, int i6) {
        String strF = f(str);
        strF.getClass();
        System.load(strF);
        return 1;
    }
}
