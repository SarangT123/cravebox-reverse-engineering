package com.facebook.react.jstasks;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.jstasks.HeadlessJsTaskContext;
import com.facebook.react.modules.appregistry.AppRegistry;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import p1.AbstractC1798a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class HeadlessJsTaskContext {
    public static final Companion Companion = new Companion(null);
    private static final WeakHashMap<ReactContext, HeadlessJsTaskContext> INSTANCES = new WeakHashMap<>();
    private final Map<Integer, HeadlessJsTaskConfig> activeTaskConfigs;
    private final Set<Integer> activeTasks;
    private final Set<HeadlessJsTaskEventListener> headlessJsTaskEventListeners;
    private final AtomicInteger lastTaskId;
    private final WeakReference<ReactContext> reactContext;
    private final SparseArray<Runnable> taskTimeouts;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final HeadlessJsTaskContext getInstance(ReactContext context) {
            m.f(context, "context");
            WeakHashMap weakHashMap = HeadlessJsTaskContext.INSTANCES;
            Object headlessJsTaskContext = weakHashMap.get(context);
            if (headlessJsTaskContext == null) {
                headlessJsTaskContext = new HeadlessJsTaskContext(context, null);
                weakHashMap.put(context, headlessJsTaskContext);
            }
            return (HeadlessJsTaskContext) headlessJsTaskContext;
        }

        private Companion() {
        }
    }

    public /* synthetic */ HeadlessJsTaskContext(ReactContext reactContext, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void finishTask$lambda$4(HeadlessJsTaskContext headlessJsTaskContext, int i6) {
        Iterator<HeadlessJsTaskEventListener> it = headlessJsTaskContext.headlessJsTaskEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onHeadlessJsTaskFinish(i6);
        }
    }

    public static final HeadlessJsTaskContext getInstance(ReactContext reactContext) {
        return Companion.getInstance(reactContext);
    }

    private final void removeTimeout(int i6) {
        Runnable runnable = this.taskTimeouts.get(i6);
        if (runnable != null) {
            UiThreadUtil.removeOnUiThread(runnable);
            this.taskTimeouts.remove(i6);
        }
    }

    private final void scheduleTaskTimeout(final int i6, long j6) {
        Runnable runnable = new Runnable() { // from class: t1.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f17338m.finishTask(i6);
            }
        };
        this.taskTimeouts.append(i6, runnable);
        UiThreadUtil.runOnUiThread(runnable, j6);
    }

    public final synchronized void addTaskEventListener(HeadlessJsTaskEventListener listener) {
        m.f(listener, "listener");
        this.headlessJsTaskEventListeners.add(listener);
        Iterator<Integer> it = this.activeTasks.iterator();
        while (it.hasNext()) {
            listener.onHeadlessJsTaskStart(it.next().intValue());
        }
    }

    public final synchronized void finishTask(final int i6) {
        boolean zRemove = this.activeTasks.remove(Integer.valueOf(i6));
        this.activeTaskConfigs.remove(Integer.valueOf(i6));
        removeTimeout(i6);
        if (zRemove) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: t1.c
                @Override // java.lang.Runnable
                public final void run() {
                    HeadlessJsTaskContext.finishTask$lambda$4(this.f17340m, i6);
                }
            });
        }
    }

    public final boolean hasActiveTasks() {
        return !this.activeTasks.isEmpty();
    }

    public final synchronized boolean isTaskRunning(int i6) {
        return this.activeTasks.contains(Integer.valueOf(i6));
    }

    public final void removeTaskEventListener(HeadlessJsTaskEventListener listener) {
        m.f(listener, "listener");
        this.headlessJsTaskEventListeners.remove(listener);
    }

    public final synchronized boolean retryTask(final int i6) {
        HeadlessJsTaskConfig headlessJsTaskConfig = this.activeTaskConfigs.get(Integer.valueOf(i6));
        if (headlessJsTaskConfig == null) {
            throw new IllegalStateException(("Tried to retrieve non-existent task config with id " + i6 + ".").toString());
        }
        HeadlessJsTaskRetryPolicy retryPolicy = headlessJsTaskConfig.getRetryPolicy();
        if (retryPolicy != null && retryPolicy.canRetry()) {
            removeTimeout(i6);
            final HeadlessJsTaskConfig headlessJsTaskConfig2 = new HeadlessJsTaskConfig(headlessJsTaskConfig.getTaskKey(), headlessJsTaskConfig.getData(), headlessJsTaskConfig.getTimeout(), headlessJsTaskConfig.isAllowedInForeground(), retryPolicy.update());
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: t1.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f17335m.startTask(headlessJsTaskConfig2, i6);
                }
            }, retryPolicy.getDelay());
            return true;
        }
        return false;
    }

    public final synchronized int startTask(HeadlessJsTaskConfig taskConfig) {
        int iIncrementAndGet;
        m.f(taskConfig, "taskConfig");
        iIncrementAndGet = this.lastTaskId.incrementAndGet();
        startTask(taskConfig, iIncrementAndGet);
        return iIncrementAndGet;
    }

    private HeadlessJsTaskContext(ReactContext reactContext) {
        this.reactContext = new WeakReference<>(reactContext);
        this.headlessJsTaskEventListeners = new CopyOnWriteArraySet();
        this.lastTaskId = new AtomicInteger(0);
        this.activeTasks = new CopyOnWriteArraySet();
        this.activeTaskConfigs = new ConcurrentHashMap();
        this.taskTimeouts = new SparseArray<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void startTask(HeadlessJsTaskConfig headlessJsTaskConfig, int i6) {
        try {
            UiThreadUtil.assertOnUiThread();
            ReactContext reactContext = (ReactContext) AbstractC1798a.d(this.reactContext.get(), "Tried to start a task on a react context that has already been destroyed");
            if (reactContext.getLifecycleState() == LifecycleState.RESUMED && !headlessJsTaskConfig.isAllowedInForeground()) {
                throw new IllegalStateException(("Tried to start task " + headlessJsTaskConfig.getTaskKey() + " while in foreground, but this is not allowed.").toString());
            }
            this.activeTasks.add(Integer.valueOf(i6));
            this.activeTaskConfigs.put(Integer.valueOf(i6), new HeadlessJsTaskConfig(headlessJsTaskConfig));
            if (reactContext.hasActiveReactInstance()) {
                ((AppRegistry) reactContext.getJSModule(AppRegistry.class)).startHeadlessTask(i6, headlessJsTaskConfig.getTaskKey(), headlessJsTaskConfig.getData());
            } else {
                ReactSoftExceptionLogger.logSoftException("HeadlessJsTaskContext", new RuntimeException("Cannot start headless task, CatalystInstance not available"));
            }
            if (headlessJsTaskConfig.getTimeout() > 0) {
                scheduleTaskTimeout(i6, headlessJsTaskConfig.getTimeout());
            }
            Iterator<HeadlessJsTaskEventListener> it = this.headlessJsTaskEventListeners.iterator();
            while (it.hasNext()) {
                it.next().onHeadlessJsTaskStart(i6);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
