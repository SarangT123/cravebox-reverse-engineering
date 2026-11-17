package i0;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1572a {
    public static ReadableArray a(List list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            writableArrayCreateArray.pushString(((UUID) it.next()).toString());
        }
        return writableArrayCreateArray;
    }

    public static String[] b(ReadableArray readableArray) {
        String[] strArr = new String[readableArray.size()];
        for (int i6 = 0; i6 < readableArray.size(); i6++) {
            strArr[i6] = readableArray.getString(i6);
        }
        return strArr;
    }
}
