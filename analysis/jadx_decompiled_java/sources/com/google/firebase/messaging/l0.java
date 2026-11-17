package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;
import x2.C2042a;
import y2.AbstractC2124j;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class l0 {

    /* renamed from: a, reason: collision with root package name */
    static final long f13890a = TimeUnit.MINUTES.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    private static final Object f13891b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static C2042a f13892c;

    private static void b(Context context) {
        if (f13892c == null) {
            C2042a c2042a = new C2042a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f13892c = c2042a;
            c2042a.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Intent intent) {
        synchronized (f13891b) {
            try {
                if (f13892c != null && d(intent)) {
                    f(intent, false);
                    f13892c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void e(Context context, q0 q0Var, final Intent intent) {
        synchronized (f13891b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                if (!zD) {
                    f13892c.a(f13890a);
                }
                q0Var.d(intent).c(new InterfaceC2119e() { // from class: com.google.firebase.messaging.k0
                    @Override // y2.InterfaceC2119e
                    public final void a(AbstractC2124j abstractC2124j) {
                        l0.c(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void f(Intent intent, boolean z6) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z6);
    }

    static ComponentName g(Context context, Intent intent) {
        synchronized (f13891b) {
            try {
                b(context);
                boolean zD = d(intent);
                f(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zD) {
                    f13892c.a(f13890a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
