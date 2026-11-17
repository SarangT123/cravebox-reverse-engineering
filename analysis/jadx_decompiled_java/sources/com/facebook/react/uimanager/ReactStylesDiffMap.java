package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactStylesDiffMap {
    private final ReadableMap backingMap;

    public ReactStylesDiffMap(ReadableMap props) {
        kotlin.jvm.internal.m.f(props, "props");
        this.backingMap = props;
    }

    public final ReadableArray getArray(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.getArray(name);
    }

    public final boolean getBoolean(String name, boolean z6) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.isNull(name) ? z6 : this.backingMap.getBoolean(name);
    }

    public final double getDouble(String name, double d6) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.isNull(name) ? d6 : this.backingMap.getDouble(name);
    }

    public final Dynamic getDynamic(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.getDynamic(name);
    }

    public final float getFloat(String name, float f6) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.isNull(name) ? f6 : (float) this.backingMap.getDouble(name);
    }

    public final int getInt(String name, int i6) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.isNull(name) ? i6 : this.backingMap.getInt(name);
    }

    public final ReadableMap getMap(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.getMap(name);
    }

    public final String getString(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.getString(name);
    }

    public final boolean hasKey(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.hasKey(name);
    }

    public final ReadableMap internal_backingMap() {
        return this.backingMap;
    }

    public final boolean isNull(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        return this.backingMap.isNull(name);
    }

    public final Map<String, Object> toMap() {
        return this.backingMap.toHashMap();
    }

    public String toString() {
        return "{ " + ReactStylesDiffMap.class.getSimpleName() + ": " + this.backingMap + " }";
    }
}
