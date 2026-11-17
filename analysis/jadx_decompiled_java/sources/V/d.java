package V;

import W.a;
import W.g;
import W.p;
import W.q;
import W.r;
import W.s;
import android.os.Build;
import android.util.Log;
import android.webkit.WebSettings;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {
    private static p a(WebSettings webSettings) {
        try {
            return s.c().a(webSettings);
        } catch (ClassCastException e6) {
            if (Build.VERSION.SDK_INT != 30 || !"android.webkit.WebSettingsWrapper".equals(webSettings.getClass().getCanonicalName())) {
                throw e6;
            }
            Log.e("WebSettingsCompat", "Error converting WebSettings to Chrome implementation. All AndroidX method calls on this WebSettings instance will be no-op calls. See https://crbug.com/388824130 for more info.", e6);
            return new q();
        }
    }

    public static void b(WebSettings webSettings, int i6) {
        a.h hVar = r.f4979T;
        if (hVar.c()) {
            g.a(webSettings, i6);
        } else {
            if (!hVar.d()) {
                throw r.a();
            }
            a(webSettings).a(i6);
        }
    }

    public static void c(WebSettings webSettings, int i6) {
        if (!r.f4980U.d()) {
            throw r.a();
        }
        a(webSettings).b(i6);
    }

    public static void d(WebSettings webSettings, boolean z6) {
        if (!r.f5025t0.d()) {
            throw r.a();
        }
        a(webSettings).c(z6);
    }
}
