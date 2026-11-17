package com.facebook.react.runtime;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.annotations.UnstableReactNativeAPI;
import com.facebook.react.devsupport.interfaces.TracingState;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorInspectorTarget;
import com.facebook.react.devsupport.perfmonitor.PerfMonitorUpdateListener;
import com.facebook.soloader.SoLoader;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@UnstableReactNativeAPI
/* loaded from: classes.dex */
public final class ReactHostInspectorTarget implements PerfMonitorInspectorTarget, Closeable {
    private static final Companion Companion = new Companion(null);
    private final HybridData mHybridData;
    private final Set<PerfMonitorUpdateListener> perfMonitorListeners;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class UIThreadConditionalSyncExecutor implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable command) {
            kotlin.jvm.internal.m.f(command, "command");
            if (UiThreadUtil.isOnUiThread()) {
                command.run();
            } else {
                UiThreadUtil.runOnUiThread(command);
            }
        }
    }

    static {
        SoLoader.t("rninstance");
    }

    public ReactHostInspectorTarget(ReactHostImpl reactHostImpl) {
        kotlin.jvm.internal.m.f(reactHostImpl, "reactHostImpl");
        this.mHybridData = initHybrid(reactHostImpl, new UIThreadConditionalSyncExecutor());
        this.perfMonitorListeners = new LinkedHashSet();
    }

    private final native HybridData initHybrid(ReactHostImpl reactHostImpl, Executor executor);

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorEventDispatcher
    public void addPerfMonitorListener(PerfMonitorUpdateListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.perfMonitorListeners.add(listener);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.mHybridData.resetNative();
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorInspectorTargetBinding
    public TracingState getTracingState() {
        return (TracingState) TracingState.getEntries().get(tracingStateAsInt());
    }

    public final void handleNativePerfIssueAdded(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        Iterator<T> it = this.perfMonitorListeners.iterator();
        while (it.hasNext()) {
            ((PerfMonitorUpdateListener) it.next()).onPerfIssueAdded(name);
        }
    }

    public final boolean isValid() {
        return this.mHybridData.isValid();
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorInspectorTargetBinding
    public boolean pauseAndAnalyzeBackgroundTrace() {
        boolean zStopAndMaybeEmitBackgroundTrace = stopAndMaybeEmitBackgroundTrace();
        Iterator<T> it = this.perfMonitorListeners.iterator();
        while (it.hasNext()) {
            ((PerfMonitorUpdateListener) it.next()).onRecordingStateChanged(TracingState.DISABLED);
        }
        return zStopAndMaybeEmitBackgroundTrace;
    }

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorInspectorTargetBinding
    public void resumeBackgroundTrace() {
        startBackgroundTrace();
        Iterator<T> it = this.perfMonitorListeners.iterator();
        while (it.hasNext()) {
            ((PerfMonitorUpdateListener) it.next()).onRecordingStateChanged(TracingState.ENABLEDINBACKGROUNDMODE);
        }
    }

    public final native void sendDebuggerResumeCommand();

    public final native boolean startBackgroundTrace();

    public final native void stopAndDiscardBackgroundTrace();

    public final native boolean stopAndMaybeEmitBackgroundTrace();

    @Override // com.facebook.react.devsupport.perfmonitor.PerfMonitorInspectorTargetBinding
    public void stopBackgroundTrace() {
        stopAndDiscardBackgroundTrace();
        Iterator<T> it = this.perfMonitorListeners.iterator();
        while (it.hasNext()) {
            ((PerfMonitorUpdateListener) it.next()).onRecordingStateChanged(TracingState.DISABLED);
        }
    }

    public final native int tracingStateAsInt();

    private static /* synthetic */ void getMHybridData$annotations() {
    }
}
