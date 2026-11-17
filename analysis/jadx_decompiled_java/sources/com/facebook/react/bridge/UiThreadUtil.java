package com.facebook.react.bridge;

import android.os.Handler;
import android.os.Looper;
import com.facebook.react.common.build.ReactBuildConfig;
import g5.InterfaceC1490a;
import kotlin.Lazy;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class UiThreadUtil {
    public static final UiThreadUtil INSTANCE = new UiThreadUtil();
    private static final Lazy mainHandler$delegate = S4.f.a(S4.i.f4412o, new InterfaceC1490a() { // from class: com.facebook.react.bridge.x
        @Override // g5.InterfaceC1490a
        public final Object invoke() {
            return UiThreadUtil.mainHandler_delegate$lambda$0();
        }
    });

    private UiThreadUtil() {
    }

    public static final void assertNotOnUiThread() {
        if (ReactBuildConfig.DEBUG) {
            SoftAssertions.assertCondition(!isOnUiThread(), "Expected not to run on UI thread!");
        }
    }

    public static final void assertOnUiThread() {
        if (ReactBuildConfig.DEBUG) {
            SoftAssertions.assertCondition(isOnUiThread(), "Expected to run on UI thread!");
        }
    }

    private final Handler getMainHandler() {
        return (Handler) mainHandler$delegate.getValue();
    }

    public static final Handler getUiThreadHandler() {
        return INSTANCE.getMainHandler();
    }

    public static final boolean isOnUiThread() {
        return kotlin.jvm.internal.m.b(Looper.getMainLooper().getThread(), Thread.currentThread());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mainHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    public static final void removeOnUiThread(Runnable runnable) {
        kotlin.jvm.internal.m.f(runnable, "runnable");
        INSTANCE.getMainHandler().removeCallbacks(runnable);
    }

    public static final boolean runOnUiThread(Runnable runnable) {
        kotlin.jvm.internal.m.f(runnable, "runnable");
        return INSTANCE.getMainHandler().postDelayed(runnable, 0L);
    }

    public static final boolean runOnUiThread(Runnable runnable, long j6) {
        kotlin.jvm.internal.m.f(runnable, "runnable");
        return INSTANCE.getMainHandler().postDelayed(runnable, j6);
    }
}
