package com.facebook.react.uimanager.events;

import S4.v;
import android.util.LongSparseArray;
import android.view.Choreographer;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.ReactChoreographer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class EventDispatcherImpl implements EventDispatcher, LifecycleEventListener {
    public static final Companion Companion = new Companion(null);
    private static final Comparator<Event<?>> EVENT_COMPARATOR = new Comparator() { // from class: com.facebook.react.uimanager.events.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return EventDispatcherImpl.EVENT_COMPARATOR$lambda$5((Event) obj, (Event) obj2);
        }
    };
    private final ScheduleDispatchFrameCallback currentFrameCallback;
    private final DispatchEventsRunnable dispatchEventsRunnable;
    private final LongSparseArray<Integer> eventCookieToLastEventIdx;
    private final Map<String, Short> eventNameToEventId;
    private final ArrayList<Event<?>> eventStaging;
    private final Object eventsStagingLock;
    private Event<?>[] eventsToDispatch;
    private final Object eventsToDispatchLock;
    private int eventsToDispatchSize;
    private volatile boolean hasDispatchScheduled;
    private final AtomicInteger hasDispatchScheduledCount;
    private final CopyOnWriteArrayList<EventDispatcherListener> listeners;
    private short nextEventTypeId;
    private final CopyOnWriteArrayList<BatchEventDispatchedListener> postEventDispatchListeners;
    private final ReactApplicationContext reactContext;
    private final EventEmitterImpl reactEventEmitter;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long getEventCookie(int i6, short s6, short s7) {
            return ((s6 & 65535) << 32) | i6 | ((s7 & 65535) << 48);
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class DispatchEventsRunnable implements Runnable {
        public DispatchEventsRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C1.a.c(0L, "DispatchEventsRunnable");
            try {
                C1.a.f(0L, "ScheduleDispatchFrameCallback", EventDispatcherImpl.this.hasDispatchScheduledCount.getAndIncrement());
                EventDispatcherImpl.this.hasDispatchScheduled = false;
                Object obj = EventDispatcherImpl.this.eventsToDispatchLock;
                EventDispatcherImpl eventDispatcherImpl = EventDispatcherImpl.this;
                synchronized (obj) {
                    try {
                        if (eventDispatcherImpl.eventsToDispatchSize > 0) {
                            if (eventDispatcherImpl.eventsToDispatchSize > 1) {
                                Arrays.sort(eventDispatcherImpl.eventsToDispatch, 0, eventDispatcherImpl.eventsToDispatchSize, EventDispatcherImpl.EVENT_COMPARATOR);
                            }
                            int i6 = eventDispatcherImpl.eventsToDispatchSize;
                            for (int i7 = 0; i7 < i6; i7++) {
                                Event event = eventDispatcherImpl.eventsToDispatch[i7];
                                if (event != null) {
                                    C1.a.f(0L, event.getEventName(), event.getUniqueID());
                                    event.dispatchModern(eventDispatcherImpl.reactEventEmitter);
                                    event.dispose();
                                }
                            }
                            eventDispatcherImpl.clearEventsToDispatch();
                            eventDispatcherImpl.eventCookieToLastEventIdx.clear();
                        }
                        v vVar = v.f4429a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = EventDispatcherImpl.this.postEventDispatchListeners.iterator();
                m.e(it, "iterator(...)");
                while (it.hasNext()) {
                    ((BatchEventDispatchedListener) it.next()).onBatchEventDispatched();
                }
            } finally {
                C1.a.i(0L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    final class ScheduleDispatchFrameCallback implements Choreographer.FrameCallback {
        private volatile boolean isPosted;
        private boolean shouldStop;

        public ScheduleDispatchFrameCallback() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j6) {
            UiThreadUtil.assertOnUiThread();
            if (this.shouldStop) {
                this.isPosted = false;
            } else {
                post();
            }
            C1.a.c(0L, "ScheduleDispatchFrameCallback");
            try {
                EventDispatcherImpl.this.moveStagedEventsToDispatchQueue();
                if (!EventDispatcherImpl.this.hasDispatchScheduled) {
                    EventDispatcherImpl.this.hasDispatchScheduled = true;
                    C1.a.l(0L, "ScheduleDispatchFrameCallback", EventDispatcherImpl.this.hasDispatchScheduledCount.get());
                    EventDispatcherImpl.this.reactContext.runOnJSQueueThread(EventDispatcherImpl.this.dispatchEventsRunnable);
                }
            } finally {
                C1.a.i(0L);
            }
        }

        public final void maybePost() {
            if (this.isPosted) {
                return;
            }
            this.isPosted = true;
            post();
        }

        public final void maybePostFromNonUI() {
            if (this.isPosted) {
                return;
            }
            if (EventDispatcherImpl.this.reactContext.isOnUiQueueThread()) {
                maybePost();
            } else {
                EventDispatcherImpl.this.reactContext.runOnUiQueueThread(new Runnable() { // from class: com.facebook.react.uimanager.events.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f10979m.maybePost();
                    }
                });
            }
        }

        public final void post() {
            ReactChoreographer.Companion.getInstance().postFrameCallback(ReactChoreographer.CallbackType.TIMERS_EVENTS, EventDispatcherImpl.this.currentFrameCallback);
        }

        public final void stop() {
            this.shouldStop = true;
        }
    }

    public EventDispatcherImpl(ReactApplicationContext reactContext) {
        m.f(reactContext, "reactContext");
        this.reactContext = reactContext;
        this.eventsStagingLock = new Object();
        this.eventsToDispatchLock = new Object();
        this.eventCookieToLastEventIdx = new LongSparseArray<>();
        this.eventNameToEventId = new LinkedHashMap();
        this.dispatchEventsRunnable = new DispatchEventsRunnable();
        this.eventStaging = new ArrayList<>();
        this.listeners = new CopyOnWriteArrayList<>();
        this.postEventDispatchListeners = new CopyOnWriteArrayList<>();
        this.currentFrameCallback = new ScheduleDispatchFrameCallback();
        this.hasDispatchScheduledCount = new AtomicInteger();
        this.eventsToDispatch = new Event[16];
        reactContext.addLifecycleEventListener(this);
        this.reactEventEmitter = new EventEmitterImpl(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int EVENT_COMPARATOR$lambda$5(Event event, Event event2) {
        if (event == null && event2 == null) {
            return 0;
        }
        if (event == null) {
            return -1;
        }
        if (event2 == null) {
            return 1;
        }
        long timestampMs = event.getTimestampMs() - event2.getTimestampMs();
        if (timestampMs == 0) {
            return 0;
        }
        return timestampMs < 0 ? -1 : 1;
    }

    private final void addEventToEventsToDispatch(Event<?> event) {
        int i6 = this.eventsToDispatchSize;
        Event<?>[] eventArr = this.eventsToDispatch;
        if (i6 == eventArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(eventArr, eventArr.length * 2);
            m.e(objArrCopyOf, "copyOf(...)");
            this.eventsToDispatch = (Event[]) objArrCopyOf;
        }
        Event<?>[] eventArr2 = this.eventsToDispatch;
        int i7 = this.eventsToDispatchSize;
        this.eventsToDispatchSize = i7 + 1;
        eventArr2[i7] = event;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearEventsToDispatch() {
        Arrays.fill(this.eventsToDispatch, 0, this.eventsToDispatchSize, (Object) null);
        this.eventsToDispatchSize = 0;
    }

    private final long getEventCookie(int i6, String str, short s6) {
        short sShortValue;
        Short sh = this.eventNameToEventId.get(str);
        if (sh != null) {
            sShortValue = sh.shortValue();
        } else {
            short s7 = this.nextEventTypeId;
            this.nextEventTypeId = (short) (s7 + 1);
            this.eventNameToEventId.put(str, Short.valueOf(s7));
            sShortValue = s7;
        }
        return Companion.getEventCookie(i6, sShortValue, s6);
    }

    private final void maybePostFrameCallbackFromNonUI() {
        this.currentFrameCallback.maybePostFromNonUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void moveStagedEventsToDispatchQueue() {
        synchronized (this.eventsStagingLock) {
            synchronized (this.eventsToDispatchLock) {
                try {
                    int size = this.eventStaging.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        Event<?> event = this.eventStaging.get(i6);
                        m.e(event, "get(...)");
                        Event<?> event2 = event;
                        if (event2.canCoalesce()) {
                            long eventCookie = getEventCookie(event2.getViewTag(), event2.getEventName(), event2.getCoalescingKey());
                            Integer num = this.eventCookieToLastEventIdx.get(eventCookie);
                            Event<?> event3 = null;
                            if (num == null) {
                                this.eventCookieToLastEventIdx.put(eventCookie, Integer.valueOf(this.eventsToDispatchSize));
                            } else {
                                Event<?> event4 = this.eventsToDispatch[num.intValue()];
                                if (event4 == null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                Event<?> eventCoalesce = event2.coalesce(event4);
                                if (eventCoalesce != event4) {
                                    this.eventCookieToLastEventIdx.put(eventCookie, Integer.valueOf(this.eventsToDispatchSize));
                                    this.eventsToDispatch[num.intValue()] = null;
                                    event3 = event4;
                                    event2 = eventCoalesce;
                                } else {
                                    event3 = event2;
                                    event2 = null;
                                }
                            }
                            if (event2 != null) {
                                addEventToEventsToDispatch(event2);
                            }
                            if (event3 != null) {
                                event3.dispose();
                            }
                        } else {
                            addEventToEventsToDispatch(event2);
                        }
                    }
                    v vVar = v.f4429a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.eventStaging.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopFrameCallback() {
        UiThreadUtil.assertOnUiThread();
        this.currentFrameCallback.stop();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void addBatchEventDispatchedListener(BatchEventDispatchedListener listener) {
        m.f(listener, "listener");
        this.postEventDispatchListeners.add(listener);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void addListener(EventDispatcherListener listener) {
        m.f(listener, "listener");
        this.listeners.add(listener);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void dispatchAllEvents() {
        maybePostFrameCallbackFromNonUI();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void dispatchEvent(Event<?> event) {
        m.f(event, "event");
        if (!event.isInitialized()) {
            throw new IllegalArgumentException("Dispatched event hasn't been initialized");
        }
        Iterator<EventDispatcherListener> it = this.listeners.iterator();
        m.e(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().onEventDispatch(event);
        }
        synchronized (this.eventsStagingLock) {
            this.eventStaging.add(event);
            C1.a.l(0L, event.getEventName(), event.getUniqueID());
            v vVar = v.f4429a;
        }
        maybePostFrameCallbackFromNonUI();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void onCatalystInstanceDestroyed() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.uimanager.events.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f10978m.stopFrameCallback();
            }
        });
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        stopFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        stopFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        maybePostFrameCallbackFromNonUI();
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void removeBatchEventDispatchedListener(BatchEventDispatchedListener listener) {
        m.f(listener, "listener");
        this.postEventDispatchListeners.remove(listener);
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcher
    public void removeListener(EventDispatcherListener listener) {
        m.f(listener, "listener");
        this.listeners.remove(listener);
    }
}
