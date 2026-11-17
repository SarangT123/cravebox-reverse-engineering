package h0;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class e {
    e() {
    }

    public WritableArray a(Object obj) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        writableArrayCreateArray.pushNull();
        writableArrayCreateArray.pushMap(b(obj));
        return writableArrayCreateArray;
    }

    public abstract WritableMap b(Object obj);
}
