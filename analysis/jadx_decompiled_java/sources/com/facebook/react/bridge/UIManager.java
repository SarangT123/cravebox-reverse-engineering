package com.facebook.react.bridge;

import android.view.View;
import com.facebook.react.uimanager.events.EventDispatcher;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface UIManager extends PerformanceCounter {
    <T extends View> int addRootView(T t6, WritableMap writableMap);

    void addUIManagerEventListener(UIManagerListener uIManagerListener);

    void dispatchCommand(int i6, int i7, ReadableArray readableArray);

    void dispatchCommand(int i6, String str, ReadableArray readableArray);

    EventDispatcher getEventDispatcher();

    void initialize();

    void invalidate();

    void markActiveTouchForTag(int i6, int i7);

    void receiveEvent(int i6, int i7, String str, WritableMap writableMap);

    void receiveEvent(int i6, String str, WritableMap writableMap);

    void removeUIManagerEventListener(UIManagerListener uIManagerListener);

    String resolveCustomDirectEventName(String str);

    View resolveView(int i6);

    void sendAccessibilityEvent(int i6, int i7);

    <T extends View> int startSurface(T t6, String str, WritableMap writableMap, int i6, int i7);

    void stopSurface(int i6);

    void sweepActiveTouchForTag(int i6, int i7);

    void synchronouslyUpdateViewOnUIThread(int i6, ReadableMap readableMap);

    void updateRootLayoutSpecs(int i6, int i7, int i8, int i9, int i10);
}
