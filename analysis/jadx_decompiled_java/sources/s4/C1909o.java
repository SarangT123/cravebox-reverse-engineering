package s4;

import android.content.SharedPreferences;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s4.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1909o {

    /* renamed from: b, reason: collision with root package name */
    private static C1909o f17276b = new C1909o();

    /* renamed from: a, reason: collision with root package name */
    private SharedPreferences f17277a;

    private SharedPreferences a() {
        if (this.f17277a == null) {
            this.f17277a = io.invertase.firebase.app.a.a().getSharedPreferences("io.invertase.firebase", 0);
        }
        return this.f17277a;
    }

    public static C1909o b() {
        return f17276b;
    }

    public String c(String str, String str2) {
        return a().getString(str, str2);
    }

    public SharedPreferences.Editor d(String str) {
        return a().edit().remove(str);
    }

    public void e(String str, String str2) {
        a().edit().putString(str, str2).apply();
    }
}
