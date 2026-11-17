package I0;

import android.os.Looper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static a f2457a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: I0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0053a {
        void a();
    }

    public static synchronized a b() {
        try {
            if (f2457a == null) {
                f2457a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2457a;
    }

    static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public abstract void a(InterfaceC0053a interfaceC0053a);

    public abstract void d(InterfaceC0053a interfaceC0053a);
}
