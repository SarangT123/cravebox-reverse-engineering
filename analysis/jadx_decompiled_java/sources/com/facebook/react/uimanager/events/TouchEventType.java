package com.facebook.react.uimanager.events;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class TouchEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TouchEventType[] $VALUES;
    public static final Companion Companion;
    private final String jsName;
    public static final TouchEventType START = new TouchEventType("START", 0, "topTouchStart");
    public static final TouchEventType END = new TouchEventType("END", 1, "topTouchEnd");
    public static final TouchEventType MOVE = new TouchEventType("MOVE", 2, "topTouchMove");
    public static final TouchEventType CANCEL = new TouchEventType("CANCEL", 3, "topTouchCancel");

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getJSEventName(TouchEventType type) {
            m.f(type, "type");
            return type.getJsName();
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ TouchEventType[] $values() {
        return new TouchEventType[]{START, END, MOVE, CANCEL};
    }

    static {
        TouchEventType[] touchEventTypeArr$values = $values();
        $VALUES = touchEventTypeArr$values;
        $ENTRIES = Z4.a.a(touchEventTypeArr$values);
        Companion = new Companion(null);
    }

    private TouchEventType(String str, int i6, String str2) {
        this.jsName = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static final String getJSEventName(TouchEventType touchEventType) {
        return Companion.getJSEventName(touchEventType);
    }

    public static TouchEventType valueOf(String str) {
        return (TouchEventType) Enum.valueOf(TouchEventType.class, str);
    }

    public static TouchEventType[] values() {
        return (TouchEventType[]) $VALUES.clone();
    }

    public final String getJsName() {
        return this.jsName;
    }
}
