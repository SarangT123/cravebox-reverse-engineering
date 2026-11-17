package c2;

import Z1.C0460b;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0725h {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f9669a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static int f9670b = 9;

    /* renamed from: c, reason: collision with root package name */
    private static m0 f9671c = null;

    /* renamed from: d, reason: collision with root package name */
    static HandlerThread f9672d = null;

    /* renamed from: e, reason: collision with root package name */
    private static Executor f9673e = null;

    /* renamed from: f, reason: collision with root package name */
    private static boolean f9674f = false;

    public static AbstractC0725h a(Context context) {
        synchronized (f9669a) {
            try {
                if (f9671c == null) {
                    f9671c = new m0(context.getApplicationContext(), f9674f ? b().getLooper() : context.getMainLooper(), f9673e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f9671c;
    }

    public static HandlerThread b() {
        synchronized (f9669a) {
            try {
                HandlerThread handlerThread = f9672d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", f9670b);
                f9672d = handlerThread2;
                handlerThread2.start();
                return f9672d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract C0460b c(j0 j0Var, ServiceConnection serviceConnection, String str, Executor executor);

    public final void d(String str, String str2, int i6, ServiceConnection serviceConnection, String str3, boolean z6) {
        e(new j0(str, str2, 4225, z6), serviceConnection, str3);
    }

    protected abstract void e(j0 j0Var, ServiceConnection serviceConnection, String str);
}
