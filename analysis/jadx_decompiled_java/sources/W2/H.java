package W2;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import y2.AbstractC2124j;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class H {

    /* renamed from: a, reason: collision with root package name */
    private final SharedPreferences f5100a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.firebase.f f5101b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f5102c;

    /* renamed from: d, reason: collision with root package name */
    C2125k f5103d;

    /* renamed from: e, reason: collision with root package name */
    boolean f5104e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f5105f;

    /* renamed from: g, reason: collision with root package name */
    private Boolean f5106g;

    /* renamed from: h, reason: collision with root package name */
    private final C2125k f5107h;

    public H(com.google.firebase.f fVar) {
        Object obj = new Object();
        this.f5102c = obj;
        this.f5103d = new C2125k();
        this.f5104e = false;
        this.f5105f = false;
        this.f5107h = new C2125k();
        Context contextM = fVar.m();
        this.f5101b = fVar;
        this.f5100a = AbstractC0409j.q(contextM);
        Boolean boolB = b();
        this.f5106g = boolB == null ? a(contextM) : boolB;
        synchronized (obj) {
            try {
                if (d()) {
                    this.f5103d.e(null);
                    this.f5104e = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Boolean a(Context context) {
        Boolean boolG = g(context);
        if (boolG == null) {
            this.f5105f = false;
            return null;
        }
        this.f5105f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolG));
    }

    private Boolean b() {
        if (!this.f5100a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f5105f = false;
        return Boolean.valueOf(this.f5100a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private boolean e() {
        try {
            return this.f5101b.x();
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    private void f(boolean z6) {
        T2.g.f().b(String.format("Crashlytics automatic data collection %s by %s.", z6 ? "ENABLED" : "DISABLED", this.f5106g == null ? "global Firebase setting" : this.f5105f ? "firebase_crashlytics_collection_enabled manifest flag" : "API"));
    }

    private static Boolean g(Context context) {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e6) {
            T2.g.f().e("Could not read data collection permission from manifest", e6);
            return null;
        }
    }

    private static void i(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }

    public void c(boolean z6) {
        if (!z6) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.f5107h.e(null);
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        try {
            Boolean bool = this.f5106g;
            zBooleanValue = bool != null ? bool.booleanValue() : e();
            f(zBooleanValue);
        } catch (Throwable th) {
            throw th;
        }
        return zBooleanValue;
    }

    public synchronized void h(Boolean bool) {
        if (bool != null) {
            try {
                this.f5105f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5106g = bool != null ? bool : a(this.f5101b.m());
        i(this.f5100a, bool);
        synchronized (this.f5102c) {
            try {
                if (d()) {
                    if (!this.f5104e) {
                        this.f5103d.e(null);
                        this.f5104e = true;
                    }
                } else if (this.f5104e) {
                    this.f5103d = new C2125k();
                    this.f5104e = false;
                }
            } finally {
            }
        }
    }

    public AbstractC2124j j() {
        AbstractC2124j abstractC2124jA;
        synchronized (this.f5102c) {
            abstractC2124jA = this.f5103d.a();
        }
        return abstractC2124jA;
    }

    public AbstractC2124j k() {
        return X2.b.b(this.f5107h.a(), j());
    }
}
