package com.facebook.react.views.textinput;

import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.scroll.ScrollEvent;
import com.facebook.react.views.scroll.ScrollEventType;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactTextScrollWatcher implements ScrollWatcher {
    private final ReactEditText editText;
    private final EventDispatcher eventDispatcher;
    private int previousHorizontal;
    private int previousVert;
    private final int surfaceId;

    public ReactTextScrollWatcher(ReactEditText editText) {
        kotlin.jvm.internal.m.f(editText, "editText");
        this.editText = editText;
        ReactContext reactContext = UIManagerHelper.getReactContext(editText);
        this.eventDispatcher = UIManagerHelper.getEventDispatcherForReactTag(reactContext, editText.getId());
        this.surfaceId = UIManagerHelper.getSurfaceId(reactContext);
    }

    @Override // com.facebook.react.views.textinput.ScrollWatcher
    public void onScrollChanged(int i6, int i7, int i8, int i9) {
        if (this.previousHorizontal == i6 && this.previousVert == i7) {
            return;
        }
        ScrollEvent scrollEventObtain = ScrollEvent.Companion.obtain(this.surfaceId, this.editText.getId(), ScrollEventType.SCROLL, i6, i7, 0.0f, 0.0f, 0, 0, this.editText.getWidth(), this.editText.getHeight());
        EventDispatcher eventDispatcher = this.eventDispatcher;
        if (eventDispatcher != null) {
            eventDispatcher.dispatchEvent(scrollEventObtain);
        }
        this.previousHorizontal = i6;
        this.previousVert = i7;
    }
}
