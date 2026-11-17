package com.facebook.react.animated;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import java.util.List;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class EventAnimationDriver implements RCTModernEventEmitter {
    public String eventName;
    private final List<String> eventPath;
    public ValueAnimatedNode valueNode;
    public int viewTag;

    public EventAnimationDriver(String eventName, int i6, List<String> eventPath, ValueAnimatedNode valueNode) {
        m.f(eventName, "eventName");
        m.f(eventPath, "eventPath");
        m.f(valueNode, "valueNode");
        this.eventName = eventName;
        this.viewTag = i6;
        this.eventPath = eventPath;
        this.valueNode = valueNode;
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveEvent(int i6, String eventName, WritableMap writableMap) throws NumberFormatException {
        m.f(eventName, "eventName");
        receiveEvent(-1, i6, eventName, writableMap);
    }

    @Override // com.facebook.react.uimanager.events.RCTEventEmitter
    public void receiveTouches(String eventName, WritableArray touches, WritableArray changedIndices) {
        m.f(eventName, "eventName");
        m.f(touches, "touches");
        m.f(changedIndices, "changedIndices");
        throw new UnsupportedOperationException("receiveTouches is not support by native animated events");
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int i6, int i7, String eventName, WritableMap writableMap) throws NumberFormatException {
        m.f(eventName, "eventName");
        receiveEvent(i6, i7, eventName, false, 0, writableMap, 2);
    }

    @Override // com.facebook.react.uimanager.events.RCTModernEventEmitter
    public void receiveEvent(int i6, int i7, String eventName, boolean z6, int i8, WritableMap writableMap, int i9) throws NumberFormatException {
        ReadableMap map;
        m.f(eventName, "eventName");
        if (writableMap != null) {
            int size = this.eventPath.size() - 1;
            ReadableArray array = null;
            for (int i10 = 0; i10 < size; i10++) {
                if (writableMap != null) {
                    String str = this.eventPath.get(i10);
                    ReadableType type = writableMap.getType(str);
                    if (type == ReadableType.Map) {
                        map = writableMap.getMap(str);
                        writableMap = map;
                        array = null;
                    } else {
                        if (type != ReadableType.Array) {
                            throw new UnexpectedNativeTypeException("Unexpected type " + type + " for key '" + str + "'");
                        }
                        array = writableMap.getArray(str);
                        writableMap = null;
                    }
                } else {
                    int i11 = Integer.parseInt(this.eventPath.get(i10));
                    ReadableType type2 = array != null ? array.getType(i11) : null;
                    if (type2 == ReadableType.Map) {
                        map = array.getMap(i11);
                        writableMap = map;
                        array = null;
                    } else {
                        if (type2 != ReadableType.Array) {
                            throw new UnexpectedNativeTypeException("Unexpected type " + type2 + " for index '" + i11 + "'");
                        }
                        array = array.getArray(i11);
                        writableMap = null;
                    }
                }
            }
            String str2 = this.eventPath.get(r3.size() - 1);
            if (writableMap != null) {
                this.valueNode.nodeValue = writableMap.getDouble(str2);
                return;
            }
            this.valueNode.nodeValue = array != null ? array.getDouble(Integer.parseInt(str2)) : 0.0d;
            return;
        }
        throw new IllegalArgumentException("Native animated events must have event data.");
    }
}
