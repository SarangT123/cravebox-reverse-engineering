package com.facebook.react.views.image;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ImageLoadEvent extends Event<ImageLoadEvent> {
    public static final Companion Companion = new Companion(null);
    public static final int ON_ERROR = 1;
    public static final int ON_LOAD = 2;
    public static final int ON_LOAD_END = 3;
    public static final int ON_LOAD_START = 4;
    public static final int ON_PROGRESS = 5;
    private final String errorMessage;
    private final int eventType;
    private final int height;
    private final int loaded;
    private final String sourceUri;
    private final int total;
    private final int width;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ImageLoadEvent createErrorEvent(int i6, Throwable throwable) {
            m.f(throwable, "throwable");
            return createErrorEvent(-1, i6, throwable);
        }

        public final ImageLoadEvent createLoadEndEvent(int i6) {
            return createLoadEndEvent(-1, i6);
        }

        public final ImageLoadEvent createLoadEvent(int i6, String str, int i7, int i8) {
            return createLoadEvent(-1, i6, str, i7, i8);
        }

        public final ImageLoadEvent createLoadStartEvent(int i6) {
            return createLoadStartEvent(-1, i6);
        }

        public final ImageLoadEvent createProgressEvent(int i6, String str, int i7, int i8) {
            return createProgressEvent(-1, i6, str, i7, i8);
        }

        public final String eventNameForType(int i6) {
            if (i6 == 1) {
                return "topError";
            }
            if (i6 == 2) {
                return "topLoad";
            }
            if (i6 == 3) {
                return "topLoadEnd";
            }
            if (i6 == 4) {
                return "topLoadStart";
            }
            if (i6 == 5) {
                return "topProgress";
            }
            throw new IllegalStateException(("Invalid image event: " + i6).toString());
        }

        private Companion() {
        }

        public final ImageLoadEvent createErrorEvent(int i6, int i7, Throwable throwable) {
            m.f(throwable, "throwable");
            return new ImageLoadEvent(i6, i7, 1, throwable.getMessage(), null, 0, 0, 0, 0, null);
        }

        public final ImageLoadEvent createLoadEndEvent(int i6, int i7) {
            return new ImageLoadEvent(i6, i7, 3, null, null, 0, 0, 0, 0, 504, null);
        }

        public final ImageLoadEvent createLoadEvent(int i6, int i7, String str, int i8, int i9) {
            return new ImageLoadEvent(i6, i7, 2, null, str, i8, i9, 0, 0, null);
        }

        public final ImageLoadEvent createLoadStartEvent(int i6, int i7) {
            return new ImageLoadEvent(i6, i7, 4, null, null, 0, 0, 0, 0, 504, null);
        }

        public final ImageLoadEvent createProgressEvent(int i6, int i7, String str, int i8, int i9) {
            return new ImageLoadEvent(i6, i7, 5, null, str, 0, 0, i8, i9, null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ImageEventType {
    }

    public /* synthetic */ ImageLoadEvent(int i6, int i7, int i8, String str, String str2, int i9, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, i7, i8, str, str2, i9, i10, i11, i12);
    }

    public static final ImageLoadEvent createErrorEvent(int i6, int i7, Throwable th) {
        return Companion.createErrorEvent(i6, i7, th);
    }

    private final WritableMap createEventDataSource() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("uri", this.sourceUri);
        writableMapCreateMap.putDouble("width", this.width);
        writableMapCreateMap.putDouble("height", this.height);
        return writableMapCreateMap;
    }

    public static final ImageLoadEvent createLoadEndEvent(int i6) {
        return Companion.createLoadEndEvent(i6);
    }

    public static final ImageLoadEvent createLoadEvent(int i6, int i7, String str, int i8, int i9) {
        return Companion.createLoadEvent(i6, i7, str, i8, i9);
    }

    public static final ImageLoadEvent createLoadStartEvent(int i6) {
        return Companion.createLoadStartEvent(i6);
    }

    public static final ImageLoadEvent createProgressEvent(int i6, int i7, String str, int i8, int i9) {
        return Companion.createProgressEvent(i6, i7, str, i8, i9);
    }

    public static final String eventNameForType(int i6) {
        return Companion.eventNameForType(i6);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public short getCoalescingKey() {
        return (short) this.eventType;
    }

    @Override // com.facebook.react.uimanager.events.Event
    protected WritableMap getEventData() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        int i6 = this.eventType;
        if (i6 == 1) {
            writableMapCreateMap.putString("error", this.errorMessage);
            return writableMapCreateMap;
        }
        if (i6 == 2) {
            writableMapCreateMap.putMap("source", createEventDataSource());
            return writableMapCreateMap;
        }
        if (i6 != 5) {
            return writableMapCreateMap;
        }
        writableMapCreateMap.putInt("loaded", this.loaded);
        writableMapCreateMap.putInt("total", this.total);
        writableMapCreateMap.putDouble(ReactProgressBarViewManager.PROP_PROGRESS, this.loaded / this.total);
        return writableMapCreateMap;
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return Companion.eventNameForType(this.eventType);
    }

    /* synthetic */ ImageLoadEvent(int i6, int i7, int i8, String str, String str2, int i9, int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i6, i7, i8, (i13 & 8) != 0 ? null : str, (i13 & 16) != 0 ? null : str2, (i13 & 32) != 0 ? 0 : i9, (i13 & 64) != 0 ? 0 : i10, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0 ? 0 : i11, (i13 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER) != 0 ? 0 : i12);
    }

    public static final ImageLoadEvent createErrorEvent(int i6, Throwable th) {
        return Companion.createErrorEvent(i6, th);
    }

    public static final ImageLoadEvent createLoadEndEvent(int i6, int i7) {
        return Companion.createLoadEndEvent(i6, i7);
    }

    public static final ImageLoadEvent createLoadEvent(int i6, String str, int i7, int i8) {
        return Companion.createLoadEvent(i6, str, i7, i8);
    }

    public static final ImageLoadEvent createLoadStartEvent(int i6, int i7) {
        return Companion.createLoadStartEvent(i6, i7);
    }

    public static final ImageLoadEvent createProgressEvent(int i6, String str, int i7, int i8) {
        return Companion.createProgressEvent(i6, str, i7, i8);
    }

    private ImageLoadEvent(int i6, int i7, int i8, String str, String str2, int i9, int i10, int i11, int i12) {
        super(i6, i7);
        this.eventType = i8;
        this.errorMessage = str;
        this.sourceUri = str2;
        this.width = i9;
        this.height = i10;
        this.loaded = i11;
        this.total = i12;
    }
}
