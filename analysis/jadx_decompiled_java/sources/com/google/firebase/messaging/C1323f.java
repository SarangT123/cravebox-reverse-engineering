package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.k;
import com.google.firebase.messaging.AbstractC1321d;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import y2.AbstractC2127m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.firebase.messaging.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1323f {

    /* renamed from: a, reason: collision with root package name */
    private final ExecutorService f13838a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f13839b;

    /* renamed from: c, reason: collision with root package name */
    private final N f13840c;

    public C1323f(Context context, N n6, ExecutorService executorService) {
        this.f13838a = executorService;
        this.f13839b = context;
        this.f13840c = n6;
    }

    private boolean b() {
        if (((KeyguardManager) this.f13839b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!com.google.android.gms.common.util.l.c()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f13839b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    if (next.importance == 100) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void c(AbstractC1321d.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f13839b.getSystemService("notification")).notify(aVar.f13824b, aVar.f13825c, aVar.f13823a.b());
    }

    private J d() {
        J jK = J.k(this.f13840c.p("gcm.n.image"));
        if (jK != null) {
            jK.x(this.f13838a);
        }
        return jK;
    }

    private void e(k.e eVar, J j6) {
        if (j6 == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) AbstractC2127m.b(j6.t(), 5L, TimeUnit.SECONDS);
            eVar.n(bitmap);
            eVar.v(new k.b().i(bitmap).h(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            j6.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e6) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e6.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            j6.close();
        }
    }

    boolean a() throws PackageManager.NameNotFoundException {
        if (this.f13840c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        J jD = d();
        AbstractC1321d.a aVarE = AbstractC1321d.e(this.f13839b, this.f13840c);
        e(aVarE.f13823a, jD);
        c(aVarE);
        return true;
    }
}
