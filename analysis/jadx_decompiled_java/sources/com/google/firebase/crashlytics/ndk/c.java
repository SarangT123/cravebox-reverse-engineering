package com.google.firebase.crashlytics.ndk;

import Z2.G;
import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class c implements T2.a {

    /* renamed from: e, reason: collision with root package name */
    private static c f13608e;

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.ndk.a f13609a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f13610b;

    /* renamed from: c, reason: collision with root package name */
    private String f13611c;

    /* renamed from: d, reason: collision with root package name */
    private a f13612d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface a {
        void a();
    }

    c(com.google.firebase.crashlytics.ndk.a aVar, boolean z6) {
        this.f13609a = aVar;
        this.f13610b = z6;
    }

    public static /* synthetic */ void e(c cVar, String str, String str2, long j6, G g6) {
        cVar.getClass();
        T2.g.f().b("Initializing native session: " + str);
        if (cVar.f13609a.k(str, str2, j6, g6)) {
            return;
        }
        T2.g.f().k("Failed to initialize Crashlytics NDK for session " + str);
    }

    static c f(Context context, boolean z6) {
        c cVar = new c(new com.google.firebase.crashlytics.ndk.a(context, new JniNativeApi(context), new c3.g(context)), z6);
        f13608e = cVar;
        return cVar;
    }

    @Override // T2.a
    public T2.h a(String str) {
        return new g(this.f13609a.d(str));
    }

    @Override // T2.a
    public boolean b() {
        String str = this.f13611c;
        return str != null && c(str);
    }

    @Override // T2.a
    public boolean c(String str) {
        return this.f13609a.j(str);
    }

    @Override // T2.a
    public synchronized void d(final String str, final String str2, final long j6, final G g6) throws Throwable {
        try {
            try {
                this.f13611c = str;
                a aVar = new a() { // from class: com.google.firebase.crashlytics.ndk.b
                    @Override // com.google.firebase.crashlytics.ndk.c.a
                    public final void a() {
                        c.e(this.f13603a, str, str2, j6, g6);
                    }
                };
                this.f13612d = aVar;
                if (this.f13610b) {
                    aVar.a();
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }
}
