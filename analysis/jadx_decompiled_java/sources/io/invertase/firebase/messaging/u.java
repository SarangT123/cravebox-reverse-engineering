package io.invertase.firebase.messaging;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.dialog.AlertFragment;
import com.facebook.react.uimanager.ViewProps;
import com.google.firebase.messaging.W;
import com.microsoft.codepush.react.CodePushConstants;
import java.util.Map;
import s4.AbstractC1907m;
import s4.C1896b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class u {
    public static C1896b a(String str, Exception exc) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("messageId", str);
        writableMapCreateMap.putMap("error", AbstractC1907m.b(exc));
        return new C1896b("messaging_message_send_error", writableMapCreateMap);
    }

    public static C1896b b(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("messageId", str);
        return new C1896b("messaging_message_sent", writableMapCreateMap);
    }

    public static C1896b c() {
        return new C1896b("messaging_message_deleted", Arguments.createMap());
    }

    public static C1896b d(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("token", str);
        return new C1896b("messaging_token_refresh", writableMapCreateMap);
    }

    static W e(ReadableMap readableMap) {
        W.b bVar = new W.b(readableMap.getString("to"));
        if (readableMap.hasKey("ttl")) {
            bVar.f(readableMap.getInt("ttl"));
        }
        if (readableMap.hasKey("messageId")) {
            bVar.d(readableMap.getString("messageId"));
        }
        if (readableMap.hasKey("messageType")) {
            bVar.e(readableMap.getString("messageType"));
        }
        if (readableMap.hasKey("collapseKey")) {
            bVar.c(readableMap.getString("collapseKey"));
        }
        if (readableMap.hasKey("data")) {
            ReadableMap map = readableMap.getMap("data");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                bVar.a(strNextKey, map.getString(strNextKey));
            }
        }
        return bVar.b();
    }

    public static C1896b f(WritableMap writableMap, Boolean bool) {
        return new C1896b(bool.booleanValue() ? "messaging_notification_opened" : "messaging_message_received", writableMap);
    }

    static WritableMap g(W.c cVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (cVar.o() != null) {
            writableMapCreateMap.putString(AlertFragment.ARG_TITLE, cVar.o());
        }
        if (cVar.q() != null) {
            writableMapCreateMap.putString("titleLocKey", cVar.q());
        }
        if (cVar.p() != null) {
            writableMapCreateMap.putArray("titleLocArgs", Arguments.fromJavaArgs((Object[]) cVar.p()));
        }
        if (cVar.a() != null) {
            writableMapCreateMap.putString("body", cVar.a());
        }
        if (cVar.c() != null) {
            writableMapCreateMap.putString("bodyLocKey", cVar.c());
        }
        if (cVar.b() != null) {
            writableMapCreateMap.putArray("bodyLocArgs", Arguments.fromJavaArgs((Object[]) cVar.b()));
        }
        if (cVar.d() != null) {
            writableMapCreateMap2.putString("channelId", cVar.d());
        }
        if (cVar.e() != null) {
            writableMapCreateMap2.putString("clickAction", cVar.e());
        }
        if (cVar.f() != null) {
            writableMapCreateMap2.putString(ViewProps.COLOR, cVar.f());
        }
        if (cVar.g() != null) {
            writableMapCreateMap2.putString("smallIcon", cVar.g());
        }
        if (cVar.h() != null) {
            writableMapCreateMap2.putString("imageUrl", cVar.h().toString());
        }
        if (cVar.i() != null) {
            writableMapCreateMap2.putString("link", cVar.i().toString());
        }
        if (cVar.k() != null) {
            writableMapCreateMap2.putInt(CodePushConstants.LATEST_ROLLBACK_COUNT_KEY, cVar.k().intValue());
        }
        if (cVar.l() != null) {
            writableMapCreateMap2.putInt("priority", cVar.l().intValue());
        }
        if (cVar.m() != null) {
            writableMapCreateMap2.putString("sound", cVar.m());
        }
        if (cVar.n() != null) {
            writableMapCreateMap2.putString("ticker", cVar.n());
        }
        if (cVar.r() != null) {
            writableMapCreateMap2.putInt("visibility", cVar.r().intValue());
        }
        writableMapCreateMap.putMap("android", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    public static C1896b h(W w6, Boolean bool) {
        return new C1896b(bool.booleanValue() ? "messaging_notification_opened" : "messaging_message_received", i(w6));
    }

    static WritableMap i(W w6) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (w6.d() != null) {
            writableMapCreateMap.putString("collapseKey", w6.d());
        }
        if (w6.f() != null) {
            writableMapCreateMap.putString("from", w6.f());
        }
        if (w6.t() != null) {
            writableMapCreateMap.putString("to", w6.t());
        }
        if (w6.i() != null) {
            writableMapCreateMap.putString("messageId", w6.i());
        }
        if (w6.m() != null) {
            writableMapCreateMap.putString("messageType", w6.m());
        }
        if (w6.e().size() > 0) {
            for (Map.Entry entry : w6.e().entrySet()) {
                writableMapCreateMap2.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        writableMapCreateMap.putMap("data", writableMapCreateMap2);
        writableMapCreateMap.putDouble("ttl", w6.v());
        writableMapCreateMap.putDouble("sentTime", w6.r());
        writableMapCreateMap.putInt("priority", w6.q());
        writableMapCreateMap.putInt("originalPriority", w6.o());
        if (w6.n() != null) {
            writableMapCreateMap.putMap("notification", g(w6.n()));
        }
        return writableMapCreateMap;
    }
}
