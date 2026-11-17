package com.facebook.react.devsupport.perfmonitor;

import android.app.Activity;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.devsupport.interfaces.TracingState;
import g5.InterfaceC1490a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class PerfMonitorOverlayManager implements PerfMonitorUpdateListener {
    private final PerfMonitorDevHelper devHelper;
    private boolean enabled;
    private final InterfaceC1490a onRequestOpenDevTools;
    private int perfIssueCount;
    private TracingState tracingState;
    private PerfMonitorOverlayView view;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TracingState.values().length];
            try {
                iArr[TracingState.ENABLEDINBACKGROUNDMODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TracingState.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TracingState.ENABLEDINCDPMODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PerfMonitorOverlayManager(PerfMonitorDevHelper devHelper, InterfaceC1490a onRequestOpenDevTools) {
        m.f(devHelper, "devHelper");
        m.f(onRequestOpenDevTools, "onRequestOpenDevTools");
        this.devHelper = devHelper;
        this.onRequestOpenDevTools = onRequestOpenDevTools;
        this.tracingState = TracingState.ENABLEDINCDPMODE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void disable$lambda$1(PerfMonitorOverlayManager perfMonitorOverlayManager) {
        PerfMonitorOverlayView perfMonitorOverlayView = perfMonitorOverlayManager.view;
        if (perfMonitorOverlayView != null) {
            perfMonitorOverlayView.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enable$lambda$0(PerfMonitorOverlayManager perfMonitorOverlayManager) {
        Activity currentActivity = perfMonitorOverlayManager.devHelper.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        if (perfMonitorOverlayManager.view == null) {
            perfMonitorOverlayManager.view = new PerfMonitorOverlayView(currentActivity, new PerfMonitorOverlayManager$enable$1$1(perfMonitorOverlayManager));
        }
        PerfMonitorOverlayView perfMonitorOverlayView = perfMonitorOverlayManager.view;
        if (perfMonitorOverlayView != null) {
            perfMonitorOverlayView.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRecordingButtonPress() {
        int i6 = WhenMappings.$EnumSwitchMapping$0[this.tracingState.ordinal()];
        if (i6 == 1) {
            PerfMonitorInspectorTarget inspectorTarget = this.devHelper.getInspectorTarget();
            if (inspectorTarget == null || inspectorTarget.pauseAndAnalyzeBackgroundTrace()) {
                return;
            }
            this.onRequestOpenDevTools.invoke();
            return;
        }
        if (i6 != 2) {
            if (i6 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            PerfMonitorInspectorTarget inspectorTarget2 = this.devHelper.getInspectorTarget();
            if (inspectorTarget2 != null) {
                inspectorTarget2.resumeBackgroundTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onPerfIssueAdded$lambda$5(PerfMonitorOverlayManager perfMonitorOverlayManager) {
        PerfMonitorOverlayView perfMonitorOverlayView = perfMonitorOverlayManager.view;
        if (perfMonitorOverlayView != null) {
            int i6 = perfMonitorOverlayManager.perfIssueCount + 1;
            perfMonitorOverlayManager.perfIssueCount = i6;
            perfMonitorOverlayView.updatePerfIssueCount(i6);
        }
        PerfMonitorOverlayView perfMonitorOverlayView2 = perfMonitorOverlayManager.view;
        if (perfMonitorOverlayView2 != null) {
            perfMonitorOverlayView2.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onRecordingStateChanged$lambda$4(PerfMonitorOverlayManager perfMonitorOverlayManager, TracingState tracingState) {
        PerfMonitorOverlayView perfMonitorOverlayView = perfMonitorOverlayManager.view;
        if (perfMonitorOverlayView != null) {
            perfMonitorOverlayView.updateRecordingState(tracingState);
        }
        PerfMonitorOverlayView perfMonitorOverlayView2 = perfMonitorOverlayManager.view;
        if (perfMonitorOverlayView2 != null) {
            perfMonitorOverlayView2.updatePerfIssueCount(perfMonitorOverlayManager.perfIssueCount);
        }
        PerfMonitorOverlayView perfMonitorOverlayView3 = perfMonitorOverlayManager.view;
        if (perfMonitorOverlayView3 != null) {
            perfMonitorOverlayView3.show();
        }
    }

    public final void disable() {
        this.enabled = false;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.c
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.disable$lambda$1(this.f10757m);
            }
        });
    }

    public final void enable() {
        if (this.enabled) {
            return;
        }
        this.enabled = true;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.d
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.enable$lambda$0(this.f10758m);
            }
        });
    }

    public final boolean isEnabled() {
        return this.enabled;
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener
    public void onPerfIssueAdded(String name) {
        m.f(name, "name");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.a
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.onPerfIssueAdded$lambda$5(this.f10754m);
            }
        });
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener
    public void onRecordingStateChanged(final TracingState state) {
        m.f(state, "state");
        this.tracingState = state;
        if (state != TracingState.DISABLED) {
            this.perfIssueCount = 0;
        }
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.perfmonitor.b
            @Override // java.lang.Runnable
            public final void run() {
                PerfMonitorOverlayManager.onRecordingStateChanged$lambda$4(this.f10755m, state);
            }
        });
    }

    public final void startBackgroundTrace() {
        PerfMonitorInspectorTarget inspectorTarget;
        if (this.enabled && (inspectorTarget = this.devHelper.getInspectorTarget()) != null) {
            inspectorTarget.resumeBackgroundTrace();
            onRecordingStateChanged(inspectorTarget.getTracingState());
        }
    }

    public final void stopBackgroundTrace() {
        PerfMonitorInspectorTarget inspectorTarget;
        if (this.enabled && (inspectorTarget = this.devHelper.getInspectorTarget()) != null) {
            inspectorTarget.stopBackgroundTrace();
            onRecordingStateChanged(inspectorTarget.getTracingState());
        }
    }
}
