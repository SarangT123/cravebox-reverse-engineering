package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class M5 {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ N5 f12497a;

    M5(N5 n52) {
        Objects.requireNonNull(n52);
        this.f12497a = n52;
    }

    final void a() {
        N5 n52 = this.f12497a;
        n52.h();
        X2 x22 = n52.f12243a;
        if (x22.x().A(x22.f().a())) {
            x22.x().f12356m.b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                x22.a().w().a("Detected application was in foreground");
                c(x22.f().a(), false);
            }
        }
    }

    final void b(long j6, boolean z6) {
        N5 n52 = this.f12497a;
        n52.h();
        n52.q();
        X2 x22 = n52.f12243a;
        if (x22.x().A(j6)) {
            x22.x().f12356m.b(true);
            n52.f12243a.L().p();
        }
        x22.x().f12360q.b(j6);
        if (x22.x().f12356m.a()) {
            c(j6, z6);
        }
    }

    final void c(long j6, boolean z6) {
        N5 n52 = this.f12497a;
        n52.h();
        if (n52.f12243a.g()) {
            X2 x22 = n52.f12243a;
            x22.x().f12360q.b(j6);
            x22.a().w().b("Session started, time", Long.valueOf(x22.f().c()));
            long j7 = j6 / 1000;
            X2 x23 = n52.f12243a;
            x23.B().B("auto", "_sid", Long.valueOf(j7), j6);
            x22.x().f12361r.b(j7);
            x22.x().f12356m.b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j7);
            x23.B().u("auto", "_s", j6, bundle);
            String strA = x22.x().f12366w.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strA);
            x23.B().u("auto", "_ssr", j6, bundle2);
        }
    }
}
