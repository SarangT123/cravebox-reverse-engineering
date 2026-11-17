package com.facebook.react.fabric.mounting;

import S4.v;
import T4.AbstractC0390o;
import android.os.SystemClock;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.mounting.mountitems.DispatchCommandMountItem;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MountItemDispatcher {
    private static final Companion Companion = new Companion(null);
    private static final long FRAME_TIME_NS = 16666666;
    private static final String TAG = "MountItemDispatcher";
    private long batchedExecutionTime;
    private boolean inDispatch;
    private final ItemDispatchListener itemDispatchListener;
    private long lastFrameTimeNanos;
    private final Queue<MountItem> mountItems;
    private final MountingManager mountingManager;
    private final Queue<MountItem> preMountItems;
    private long runStartTime;
    private final Queue<DispatchCommandMountItem> viewCommandMountItems;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final <E> List<E> drainConcurrentItemQueue(Queue<E> queue) {
            if (queue.isEmpty()) {
                return null;
            }
            List listC = AbstractC0390o.c();
            do {
                E ePoll = queue.poll();
                if (ePoll != null) {
                    listC.add(ePoll);
                }
            } while (!queue.isEmpty());
            List<E> listA = AbstractC0390o.a(listC);
            if (listA.isEmpty()) {
                return null;
            }
            return listA;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void printMountItem(MountItem mountItem, String str) {
            List listI;
            List listZ0 = AbstractC1715h.z0(mountItem.toString(), new String[]{ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE}, false, 0, 6, null);
            if (listZ0.isEmpty()) {
                listI = AbstractC0390o.i();
            } else {
                ListIterator listIterator = listZ0.listIterator(listZ0.size());
                while (listIterator.hasPrevious()) {
                    if (((String) listIterator.previous()).length() != 0) {
                        listI = AbstractC0390o.c0(listZ0, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listI = AbstractC0390o.i();
            }
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                AbstractC1855a.m(MountItemDispatcher.TAG, str + ": " + ((String) it.next()));
            }
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface ItemDispatchListener {
        void didDispatchMountItems();

        void didMountItems(List<? extends MountItem> list);

        void willMountItems(List<? extends MountItem> list);
    }

    public MountItemDispatcher(MountingManager mountingManager, ItemDispatchListener itemDispatchListener) {
        m.f(mountingManager, "mountingManager");
        m.f(itemDispatchListener, "itemDispatchListener");
        this.mountingManager = mountingManager;
        this.itemDispatchListener = itemDispatchListener;
        this.viewCommandMountItems = new ConcurrentLinkedQueue();
        this.mountItems = new ConcurrentLinkedQueue();
        this.preMountItems = new ConcurrentLinkedQueue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v dispatchMountItems$lambda$1(MountItemDispatcher mountItemDispatcher, DispatchCommandMountItem command) {
        m.f(command, "command");
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            Companion.printMountItem(command, "dispatchMountItems: Executing viewCommandMountItem");
        }
        try {
            mountItemDispatcher.executeOrEnqueue(command);
        } catch (RetryableMountingLayerException e6) {
            if (command.getRetries() == 0) {
                command.incrementRetries();
                mountItemDispatcher.addViewCommandMountItem(command);
            } else {
                ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("Caught exception executing ViewCommand: " + command, e6));
            }
        } catch (Throwable th) {
            ReactSoftExceptionLogger.logSoftException(TAG, new RuntimeException("Caught exception executing ViewCommand: " + command, th));
        }
        return v.f4429a;
    }

    /* JADX WARN: Finally extract failed */
    private final void dispatchPreMountItemsImpl(long j6) {
        MountItem mountItemPoll;
        C1.a.c(0L, "MountItemDispatcher::premountViews");
        this.inDispatch = true;
        while (System.nanoTime() <= j6 && (mountItemPoll = this.preMountItems.poll()) != null) {
            try {
                if (ReactNativeFeatureFlags.enableFabricLogs()) {
                    Companion.printMountItem(mountItemPoll, "dispatchPreMountItems");
                }
                executeOrEnqueue(mountItemPoll);
            } catch (Throwable th) {
                this.inDispatch = false;
                throw th;
            }
        }
        this.inDispatch = false;
        C1.a.i(0L);
    }

    private final void executeOrEnqueue(MountItem mountItem) {
        if (!this.mountingManager.isWaitingForViewAttach(mountItem.getSurfaceId())) {
            mountItem.execute(this.mountingManager);
            return;
        }
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            AbstractC1855a.o(TAG, "executeOrEnqueue: Item execution delayed, surface %s is not ready yet", Integer.valueOf(mountItem.getSurfaceId()));
        }
        this.mountingManager.getSurfaceManagerEnforced(mountItem.getSurfaceId(), "MountItemDispatcher::executeOrEnqueue").scheduleMountItemOnViewAttach(mountItem);
    }

    private final List<MountItem> getAndResetMountItems() {
        return Companion.drainConcurrentItemQueue(this.mountItems);
    }

    private final List<MountItem> getAndResetPreMountItems() {
        return Companion.drainConcurrentItemQueue(this.preMountItems);
    }

    private final List<DispatchCommandMountItem> getAndResetViewCommandMountItems() {
        return Companion.drainConcurrentItemQueue(this.viewCommandMountItems);
    }

    public final void addMountItem(MountItem mountItem) {
        m.f(mountItem, "mountItem");
        this.mountItems.add(mountItem);
    }

    public final void addPreAllocateMountItem(MountItem mountItem) {
        m.f(mountItem, "mountItem");
        if (!this.mountingManager.surfaceIsStopped(mountItem.getSurfaceId())) {
            this.preMountItems.add(mountItem);
        } else if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT) {
            AbstractC1855a.o(TAG, "Not queueing PreAllocateMountItem: surfaceId stopped: [%d] - %s", Integer.valueOf(mountItem.getSurfaceId()), mountItem.toString());
        }
    }

    public final void addViewCommandMountItem(DispatchCommandMountItem mountItem) {
        m.f(mountItem, "mountItem");
        if (ReactNativeFeatureFlags.disableEarlyViewCommandExecution()) {
            this.mountItems.add(mountItem);
        } else {
            this.viewCommandMountItems.add(mountItem);
        }
    }

    public final void dispatchMountItems(Queue<MountItem> mountItems) {
        m.f(mountItems, "mountItems");
        while (!mountItems.isEmpty()) {
            MountItem mountItemPoll = mountItems.poll();
            if (mountItemPoll == null) {
                throw new IllegalArgumentException("MountItem should not be null");
            }
            MountItem mountItem = mountItemPoll;
            try {
                mountItem.execute(this.mountingManager);
            } catch (RetryableMountingLayerException e6) {
                if (mountItem instanceof DispatchCommandMountItem) {
                    DispatchCommandMountItem dispatchCommandMountItem = (DispatchCommandMountItem) mountItem;
                    if (dispatchCommandMountItem.getRetries() == 0) {
                        dispatchCommandMountItem.incrementRetries();
                        addViewCommandMountItem(dispatchCommandMountItem);
                    }
                } else {
                    Companion.printMountItem(mountItem, "dispatchExternalMountItems: mounting failed with " + e6.getMessage());
                }
            }
        }
    }

    public final void dispatchPreMountItems(long j6) {
        this.lastFrameTimeNanos = j6;
        if (this.preMountItems.isEmpty()) {
            return;
        }
        dispatchPreMountItemsImpl(this.lastFrameTimeNanos + 8333333);
    }

    public final long getBatchedExecutionTime() {
        return this.batchedExecutionTime;
    }

    public final long getRunStartTime() {
        return this.runStartTime;
    }

    public final void tryDispatchMountItems() {
        if (this.inDispatch) {
            return;
        }
        this.inDispatch = true;
        try {
            dispatchMountItems();
            this.inDispatch = false;
            this.itemDispatchListener.didDispatchMountItems();
        } catch (Throwable th) {
            this.inDispatch = false;
            throw th;
        }
    }

    private final void dispatchMountItems() {
        boolean zIsIgnorable;
        this.batchedExecutionTime = 0L;
        this.runStartTime = SystemClock.uptimeMillis();
        List<DispatchCommandMountItem> andResetViewCommandMountItems = getAndResetViewCommandMountItems();
        List<MountItem> andResetMountItems = getAndResetMountItems();
        if (andResetMountItems == null && andResetViewCommandMountItems == null) {
            return;
        }
        this.itemDispatchListener.willMountItems(andResetMountItems);
        Function1 function1 = new Function1() { // from class: com.facebook.react.fabric.mounting.a
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return MountItemDispatcher.dispatchMountItems$lambda$1(this.f10773m, (DispatchCommandMountItem) obj);
            }
        };
        if (andResetViewCommandMountItems != null) {
            C1.a.c(0L, "MountItemDispatcher::mountViews viewCommandMountItems");
            Iterator<DispatchCommandMountItem> it = andResetViewCommandMountItems.iterator();
            while (it.hasNext()) {
                function1.d(it.next());
            }
            C1.a.i(0L);
        }
        List<MountItem> andResetPreMountItems = getAndResetPreMountItems();
        if (andResetPreMountItems != null) {
            C1.a.c(0L, "MountItemDispatcher::mountViews preMountItems");
            for (MountItem mountItem : andResetPreMountItems) {
                if (ReactNativeFeatureFlags.enableFabricLogs()) {
                    Companion.printMountItem(mountItem, "dispatchMountItems: Executing preMountItem");
                }
                executeOrEnqueue(mountItem);
            }
            C1.a.i(0L);
        }
        if (andResetMountItems != null) {
            C1.a.c(0L, "MountItemDispatcher::mountViews mountItems to execute");
            long jUptimeMillis = SystemClock.uptimeMillis();
            Iterator<MountItem> it2 = andResetMountItems.iterator();
            while (it2.hasNext()) {
                MountItem next = it2.next();
                if (ReactNativeFeatureFlags.enableFabricLogs()) {
                    Companion.printMountItem(next, "dispatchMountItems: Executing mountItem");
                }
                DispatchCommandMountItem dispatchCommandMountItem = next instanceof DispatchCommandMountItem ? (DispatchCommandMountItem) next : null;
                if (dispatchCommandMountItem != null) {
                    function1.d(dispatchCommandMountItem);
                } else {
                    try {
                        executeOrEnqueue(next);
                    } finally {
                        if (zIsIgnorable) {
                        }
                    }
                }
            }
            this.batchedExecutionTime += SystemClock.uptimeMillis() - jUptimeMillis;
            C1.a.i(0L);
        }
        this.itemDispatchListener.didMountItems(andResetMountItems);
    }
}
