package Z1;

import android.util.Log;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class T {

    /* renamed from: e, reason: collision with root package name */
    private static final T f6016e = new T(true, 3, 1, null, null, -1);

    /* renamed from: a, reason: collision with root package name */
    final boolean f6017a;

    /* renamed from: b, reason: collision with root package name */
    final String f6018b;

    /* renamed from: c, reason: collision with root package name */
    final Throwable f6019c;

    /* renamed from: d, reason: collision with root package name */
    final int f6020d;

    private T(boolean z6, int i6, int i7, String str, Throwable th, long j6) {
        this.f6017a = z6;
        this.f6020d = i6;
        this.f6018b = str;
        this.f6019c = th;
    }

    static T b() {
        return f6016e;
    }

    static T c(String str) {
        return new T(false, 1, 5, str, null, -1L);
    }

    static T d(String str, Throwable th) {
        return new T(false, 1, 5, str, th, -1L);
    }

    public static T f(int i6, long j6) {
        return new T(true, i6, 1, null, null, j6);
    }

    static T g(int i6, int i7, String str, Throwable th) {
        return new T(false, i6, i7, str, th, -1L);
    }

    String a() {
        return this.f6018b;
    }

    final void e() {
        if (this.f6017a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        Throwable th = this.f6019c;
        if (th != null) {
            Log.d("GoogleCertificatesRslt", a(), th);
        } else {
            Log.d("GoogleCertificatesRslt", a());
        }
    }

    /* synthetic */ T(boolean z6, int i6, int i7, String str, Throwable th, long j6, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
