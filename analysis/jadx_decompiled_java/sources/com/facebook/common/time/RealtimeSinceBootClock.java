package com.facebook.common.time;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import q0.InterfaceC1818d;
import x0.InterfaceC2037b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1818d
/* loaded from: classes.dex */
public class RealtimeSinceBootClock implements InterfaceC2037b {

    /* renamed from: a, reason: collision with root package name */
    private static final RealtimeSinceBootClock f9874a = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    @InterfaceC1818d
    public static RealtimeSinceBootClock get() {
        return f9874a;
    }

    @Override // x0.InterfaceC2037b
    public long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // x0.InterfaceC2037b
    public long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(now());
    }
}
