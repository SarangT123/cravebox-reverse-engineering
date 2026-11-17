package com.google.firebase.crashlytics.ndk;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class h {
    private static String a(String str) {
        return str == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : str;
    }

    static String b(String str, String str2, long j6) {
        HashMap map = new HashMap();
        map.put("session_id", str);
        map.put("generator", str2);
        map.put("started_at_seconds", Long.valueOf(j6));
        return new JSONObject(map).toString();
    }

    static String c(String str, String str2, String str3, String str4, int i6, String str5, String str6) {
        HashMap map = new HashMap();
        map.put("app_identifier", str);
        map.put("version_code", str2);
        map.put("version_name", str3);
        map.put("install_uuid", str4);
        map.put("delivery_mechanism", Integer.valueOf(i6));
        map.put("development_platform", a(str5));
        map.put("development_platform_version", a(str6));
        return new JSONObject(map).toString();
    }

    static String d(int i6, String str, int i7, long j6, long j7, boolean z6, int i8, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("arch", Integer.valueOf(i6));
        map.put("build_model", str);
        map.put("available_processors", Integer.valueOf(i7));
        map.put("total_ram", Long.valueOf(j6));
        map.put("disk_space", Long.valueOf(j7));
        map.put("is_emulator", Boolean.valueOf(z6));
        map.put("state", Integer.valueOf(i8));
        map.put("build_manufacturer", str2);
        map.put("build_product", str3);
        return new JSONObject(map).toString();
    }

    static String e(String str, String str2, boolean z6) {
        HashMap map = new HashMap();
        map.put("version", str);
        map.put("build_version", str2);
        map.put("is_rooted", Boolean.valueOf(z6));
        return new JSONObject(map).toString();
    }
}
