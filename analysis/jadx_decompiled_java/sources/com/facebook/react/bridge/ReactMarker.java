package com.facebook.react.bridge;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class ReactMarker {
    public static final ReactMarker INSTANCE = new ReactMarker();
    private static final Queue<ReactMarkerRecord> nativeReactMarkerQueue = new ConcurrentLinkedQueue();
    private static final List<MarkerListener> listeners = new CopyOnWriteArrayList();
    private static final List<FabricMarkerListener> fabricMarkerListeners = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface FabricMarkerListener {
        void logFabricMarker(ReactMarkerConstants reactMarkerConstants, String str, int i6, long j6);

        default void logFabricMarker(ReactMarkerConstants name, String str, int i6, long j6, int i7) {
            kotlin.jvm.internal.m.f(name, "name");
            logFabricMarker(name, str, i6, j6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface MarkerListener {
        void logMarker(ReactMarkerConstants reactMarkerConstants, String str, int i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class ReactMarkerRecord {
        private final String markerName;
        private final long markerTime;

        public ReactMarkerRecord(String markerName, long j6) {
            kotlin.jvm.internal.m.f(markerName, "markerName");
            this.markerName = markerName;
            this.markerTime = j6;
        }

        public final String getMarkerName() {
            return this.markerName;
        }

        public final long getMarkerTime() {
            return this.markerTime;
        }
    }

    private ReactMarker() {
    }

    @InterfaceC1858a
    public static final void addFabricListener(FabricMarkerListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        List<FabricMarkerListener> list = fabricMarkerListeners;
        if (list.contains(listener)) {
            return;
        }
        list.add(listener);
    }

    @InterfaceC1858a
    public static final void addListener(MarkerListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        List<MarkerListener> list = listeners;
        if (list.contains(listener)) {
            return;
        }
        list.add(listener);
    }

    @InterfaceC1858a
    public static final void clearFabricMarkerListeners() {
        fabricMarkerListeners.clear();
    }

    @InterfaceC1858a
    public static final void clearMarkerListeners() {
        listeners.clear();
    }

    @InterfaceC1858a
    public static final void logFabricMarker(ReactMarkerConstants name, String str, int i6, long j6, int i7) {
        kotlin.jvm.internal.m.f(name, "name");
        Iterator<FabricMarkerListener> it = fabricMarkerListeners.iterator();
        while (it.hasNext()) {
            it.next().logFabricMarker(name, str, i6, j6, i7);
        }
    }

    @InterfaceC1858a
    public static final void logMarker(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(name, (String) null);
    }

    @InterfaceC1858a
    private static final native void nativeLogMarker(String str, long j6);

    @InterfaceC1858a
    private static final void notifyNativeMarker(ReactMarkerConstants reactMarkerConstants, Long l6) {
        if (!reactMarkerConstants.hasMatchingNameMarker()) {
            return;
        }
        long jLongValue = l6 != null ? l6.longValue() : SystemClock.uptimeMillis();
        if (!ReactNativeJniCommonSoLoader.isInitialized()) {
            nativeReactMarkerQueue.add(new ReactMarkerRecord(reactMarkerConstants.name(), jLongValue));
            return;
        }
        nativeLogMarker(reactMarkerConstants.name(), jLongValue);
        while (true) {
            ReactMarkerRecord reactMarkerRecordPoll = nativeReactMarkerQueue.poll();
            if (reactMarkerRecordPoll == null) {
                return;
            } else {
                nativeLogMarker(reactMarkerRecordPoll.getMarkerName(), reactMarkerRecordPoll.getMarkerTime());
            }
        }
    }

    @InterfaceC1858a
    public static final void removeFabricListener(FabricMarkerListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        fabricMarkerListeners.remove(listener);
    }

    @InterfaceC1858a
    public static final void removeListener(MarkerListener listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        listeners.remove(listener);
    }

    @InterfaceC1858a
    public static final void logMarker(String name, int i6) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(name, (String) null, i6);
    }

    @InterfaceC1858a
    public static final void logFabricMarker(ReactMarkerConstants name, String str, int i6, long j6) {
        kotlin.jvm.internal.m.f(name, "name");
        Iterator<FabricMarkerListener> it = fabricMarkerListeners.iterator();
        while (it.hasNext()) {
            it.next().logFabricMarker(name, str, i6, j6, 0);
        }
    }

    @InterfaceC1858a
    public static final void logMarker(String name, String str) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(name, str, 0);
    }

    @InterfaceC1858a
    public static final void logMarker(String name, String str, int i6) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(ReactMarkerConstants.valueOf(name), str, i6);
    }

    @InterfaceC1858a
    public static final void logFabricMarker(ReactMarkerConstants name, String str, int i6) {
        kotlin.jvm.internal.m.f(name, "name");
        logFabricMarker(name, str, i6, SystemClock.uptimeMillis(), 0);
    }

    @InterfaceC1858a
    public static final void logMarker(ReactMarkerConstants name) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(name, (String) null, 0);
    }

    @InterfaceC1858a
    public static final void logMarker(ReactMarkerConstants name, int i6) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(name, (String) null, i6);
    }

    @InterfaceC1858a
    public static final void logMarker(ReactMarkerConstants name, String str) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(name, str, 0);
    }

    @InterfaceC1858a
    public static final void logMarker(ReactMarkerConstants name, long j6) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(name, null, 0, Long.valueOf(j6));
    }

    @InterfaceC1858a
    public static final void logMarker(ReactMarkerConstants name, String str, int i6) {
        kotlin.jvm.internal.m.f(name, "name");
        logMarker(name, str, i6, null);
    }

    @InterfaceC1858a
    public static final void logMarker(ReactMarkerConstants name, String str, int i6, Long l6) {
        kotlin.jvm.internal.m.f(name, "name");
        logFabricMarker(name, str, i6);
        Iterator<MarkerListener> it = listeners.iterator();
        while (it.hasNext()) {
            it.next().logMarker(name, str, i6);
        }
        notifyNativeMarker(name, l6);
    }
}
