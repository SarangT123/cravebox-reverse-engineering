package io.invertase.firebase.messaging;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.firebase.messaging.W;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import s4.C1909o;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class x implements v {

    /* renamed from: a, reason: collision with root package name */
    private final String f15869a = ",";

    private List d(String str) {
        return new ArrayList(Arrays.asList(str.split(",")));
    }

    private String e(String str, String str2) {
        return str2.replace(str + ",", PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    @Override // io.invertase.firebase.messaging.v
    public WritableMap a(String str) {
        String strC = C1909o.b().c(str, null);
        if (strC != null) {
            try {
                WritableMap writableMapB = a.b(new JSONObject(strC));
                writableMapB.putString("to", str);
                return writableMapB;
            } catch (JSONException e6) {
                e6.printStackTrace();
            }
        }
        return null;
    }

    @Override // io.invertase.firebase.messaging.v
    public void b(String str) {
        C1909o c1909oB = C1909o.b();
        c1909oB.d(str).apply();
        String strC = c1909oB.c("all_notification_ids", PointerEventHelper.POINTER_TYPE_UNKNOWN);
        if (strC.isEmpty()) {
            return;
        }
        c1909oB.e("all_notification_ids", e(str, strC));
    }

    @Override // io.invertase.firebase.messaging.v
    public void c(W w6) {
        try {
            String string = a.d(u.i(w6)).toString();
            C1909o c1909oB = C1909o.b();
            List listD = d(c1909oB.c("all_notification_ids", PointerEventHelper.POINTER_TYPE_UNKNOWN));
            while (listD.size() > 99) {
                b((String) listD.get(0));
                listD.remove(0);
            }
            String strC = c1909oB.c("all_notification_ids", PointerEventHelper.POINTER_TYPE_UNKNOWN);
            c1909oB.e(w6.i(), string);
            c1909oB.e("all_notification_ids", strC + w6.i() + ",");
        } catch (JSONException e6) {
            e6.printStackTrace();
        }
    }
}
