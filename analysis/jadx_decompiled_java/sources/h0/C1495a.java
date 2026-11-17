package h0;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import e0.C1425a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1495a {
    private void a(StringBuilder sb, String str, String str2) {
        sb.append(",\"");
        sb.append(str);
        sb.append("\":");
        if (str2 == null) {
            sb.append("null");
            return;
        }
        sb.append("\"");
        sb.append(str2);
        sb.append("\"");
    }

    public ReadableArray b(C1425a c1425a) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        writableArrayCreateArray.pushString(c(c1425a));
        writableArrayCreateArray.pushNull();
        return writableArrayCreateArray;
    }

    public String c(C1425a c1425a) {
        Arguments.createArray();
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"errorCode\":");
        sb.append(c1425a.f15203m.f15251m);
        sb.append(",\"attErrorCode\":");
        Integer num = c1425a.f15204n;
        if (num == null || num.intValue() >= 128 || c1425a.f15204n.intValue() < 0) {
            sb.append("null");
        } else {
            sb.append(c1425a.f15204n.intValue());
        }
        sb.append(",\"iosErrorCode\": null");
        sb.append(",\"androidErrorCode\":");
        Integer num2 = c1425a.f15204n;
        if (num2 == null || num2.intValue() < 128) {
            sb.append("null");
        } else {
            sb.append(c1425a.f15204n.intValue());
        }
        a(sb, "reason", c1425a.f15205o);
        a(sb, "deviceID", c1425a.f15206p);
        a(sb, "serviceUUID", c1425a.f15207q);
        a(sb, "characteristicUUID", c1425a.f15208r);
        a(sb, "descriptorUUID", c1425a.f15209s);
        a(sb, "internalMessage", c1425a.f15210t);
        sb.append("}");
        return sb.toString();
    }
}
