package s4;

import android.content.Context;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import com.google.firebase.m;
import io.invertase.firebase.app.ReactNativeFirebaseAppModule;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1895a {
    public static Map a(com.google.firebase.f fVar) {
        String strQ = fVar.q();
        com.google.firebase.m mVarR = fVar.r();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map3.put(StackTraceHelper.NAME_KEY, strQ);
        map3.put("automaticDataCollectionEnabled", Boolean.valueOf(fVar.x()));
        map2.put("apiKey", mVarR.b());
        map2.put("appId", mVarR.c());
        map2.put("projectId", mVarR.g());
        map2.put("databaseURL", mVarR.d());
        map2.put("measurementId", mVarR.e());
        map2.put("messagingSenderId", mVarR.f());
        map2.put("storageBucket", mVarR.h());
        if (ReactNativeFirebaseAppModule.authDomains.get(strQ) != null) {
            map2.put("authDomain", ReactNativeFirebaseAppModule.authDomains.get(strQ));
        }
        map.put("options", map2);
        map.put("appConfig", map3);
        return map;
    }

    public static WritableMap b(com.google.firebase.f fVar) {
        return Arguments.makeNativeMap((Map<String, ? extends Object>) a(fVar));
    }

    public static com.google.firebase.f c(ReadableMap readableMap, ReadableMap readableMap2, Context context) {
        m.b bVar = new m.b();
        String string = readableMap2.getString(StackTraceHelper.NAME_KEY);
        bVar.b(readableMap.getString("apiKey"));
        bVar.c(readableMap.getString("appId"));
        bVar.g(readableMap.getString("projectId"));
        bVar.d(readableMap.getString("databaseURL"));
        if (readableMap.hasKey("measurementId")) {
            bVar.e(readableMap.getString("measurementId"));
        }
        bVar.h(readableMap.getString("storageBucket"));
        bVar.f(readableMap.getString("messagingSenderId"));
        com.google.firebase.f fVarV = string.equals("[DEFAULT]") ? com.google.firebase.f.v(context, bVar.a()) : com.google.firebase.f.w(context, bVar.a(), string);
        if (readableMap2.hasKey("automaticDataCollectionEnabled")) {
            fVarV.D(Boolean.valueOf(readableMap2.getBoolean("automaticDataCollectionEnabled")));
        }
        if (readableMap2.hasKey("automaticResourceManagement")) {
            fVarV.C(readableMap2.getBoolean("automaticResourceManagement"));
        }
        return fVarV;
    }

    public static WritableMap d(ReadableMap readableMap) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.merge(readableMap);
        return writableMapCreateMap;
    }
}
