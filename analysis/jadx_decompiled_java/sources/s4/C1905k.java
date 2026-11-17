package s4;

import android.content.SharedPreferences;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1905k {

    /* renamed from: b, reason: collision with root package name */
    private static C1905k f17273b = new C1905k();

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f17274a;

    private SharedPreferences e() {
        if (this.f17274a == null) {
            this.f17274a = io.invertase.firebase.app.a.a().getSharedPreferences("io.invertase.firebase", 0);
        }
        return this.f17274a;
    }

    public static C1905k f() {
        return f17273b;
    }

    public void a() {
        e().edit().clear().apply();
    }

    public boolean b(String str) {
        return e().contains(str);
    }

    public WritableMap c() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        for (Map.Entry<String, ?> entry : e().getAll().entrySet()) {
            AbstractC1907m.g(entry.getKey(), entry.getValue(), writableMapCreateMap);
        }
        return writableMapCreateMap;
    }

    public boolean d(String str, boolean z6) {
        return e().getBoolean(str, z6);
    }

    public void g(String str, boolean z6) {
        e().edit().putBoolean(str, z6).apply();
    }

    public void h(String str, String str2) {
        e().edit().putString(str, str2).apply();
    }
}
